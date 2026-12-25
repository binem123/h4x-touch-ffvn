#!/usr/bin/env python3
"""Patch 34306/ESP_FreeFire (written for FF 1.93.1) to work on FF 1.135.1 iOS.

Replaces the hard-coded method RVAs (constants of the form 0x100000000 + RVA)
with the ones resolved from FF 1.135.1's UnityFramework binary (see
/scratchpad/ff_ios_hack_notes.md), and adapts the player lookup to the new
Player class layout (Player.IsLocalPlayer() / Player.get_CurHP()).
"""
import sys
import os
import re

OLD_TO_NEW = {
    # Free Fire VN (com.garena.ffvn, 1.135.1) offsets
    # Player.get_CurHP()
    "0x1030ACDDC": "0x105B8FB50",
    # Transform.get_forward()
    "0x1041610D0": "0x108D9A750",
    # Component.get_transform()
    "0x10411F080": "0x108D8A914",
    # Transform.get_position_Injected()
    "0x104160870": "0x108D99E94",
    # Camera.get_main()
    "0x10411D678": "0x108D343AC",
    # Camera.WorldToViewportPoint_Injected()
    "0x10411CDC4": "0x108D33A38",
    # HOOK targets
    "0x1030A21BC": "0x105B7B668",  # COW.GamePlay.Player.LateUpdate
    "0x103077254": "0x105B2A3F4",  # COW.GamePlay.Player.OnOnDestroy
}

OLD_GETLOCALPLAYER = """void *GetLocalPlayer() {
    void *(*local)() = (void *(*)())getRealOffset(0x1027EB588);
    return (void *)local();
}"""

NEW_GETLOCALPLAYER = """static void *gLocalPlayer = NULL;
void *GetLocalPlayer() {
    return gLocalPlayer;
}"""

OLD_LATEUPDATE_HEAD = """void _LateUpdate(void* _this) 
{

if (_this != NULL) {
  entityManager->tryAddEnemy(_this);
  entityManager->updateEnemies(_this);"""

NEW_LATEUPDATE_HEAD = """void _LateUpdate(void* _this) 
{

if (_this != NULL) {
  ensureESPInit();
  {
    bool (*isLocal)(void *) = (bool (*)(void *))getRealOffset(0x105AD6408); // COW.GamePlay.Player.IsLocalPlayer()
    if (me != NULL && isLocal(_this)) {
      gLocalPlayer = _this;
      me->object = _this;
      me->location = getPosition(_this);
      aimbotTick();
      return;
    }
  }
  entityManager->tryAddEnemy(_this);
  entityManager->updateEnemies(_this);"""

NEW_DIDFINISH = """static bool espInitDone = false;
static void ensureESPInit(void) {
  if (espInitDone) return;
  UIWindow *main = [UIApplication sharedApplication].keyWindow;
  if (main == nil) return; // wait until the app window exists
  espInitDone = true;
  es = [[esp alloc]initWithFrame:main];
}
static void didFinishLaunching(CFNotificationCenterRef center, void *observer, CFStringRef name, const void *object, CFDictionaryRef info) {
}"""

GETREALOFFSET_OLD_RE = r'uint64_t getRealOffset\(uint64_t offset\)\{.*?\n\}'
GETREALOFFSET_NEW = """uint64_t getRealOffset(uint64_t offset){
\treturn KittyMemory::getAbsoluteAddress("UnityFramework", offset);
}"""

OLD_CTOR = """%ctor {
  CFNotificationCenterAddObserver(CFNotificationCenterGetLocalCenter(), NULL, &didFinishLaunching, (CFStringRef)UIApplicationDidFinishLaunchingNotification, NULL, CFNotificationSuspensionBehaviorDeliverImmediately);
}"""

NEW_CTOR = """%ctor {
  NSString *ffFlag = [NSHomeDirectory() stringByAppendingPathComponent:@"Documents/ffvn_reset.flag"];
  if ([[NSFileManager defaultManager] fileExistsAtPath:ffFlag]) {
    [[NSFileManager defaultManager] removeItemAtPath:ffFlag error:nil];
    NSUserDefaults *ud = [NSUserDefaults standardUserDefaults];
    [ud removeObjectForKey:@"kGuestAccountUid"];
    [ud removeObjectForKey:@"kGuestAccountPassword"];
    [ud removeObjectForKey:@"OpenID"];
    [ud synchronize];
    NSDictionary *q = @{(id)kSecClass: (id)kSecClassGenericPassword,
                        (id)kSecReturnAttributes: @YES,
                        (id)kSecMatchLimit: (id)kSecMatchLimitAll};
    CFTypeRef res = NULL;
    if (SecItemCopyMatching((CFDictionaryRef)q, &res) == errSecSuccess && res != NULL) {
      NSArray *items = (NSArray *)CFBridgingRelease(res);
      for (NSDictionary *it in items) {
        NSMutableDictionary *del = [NSMutableDictionary dictionary];
        del[(id)kSecClass] = (id)kSecClassGenericPassword;
        if (it[(id)kSecAttrService]) del[(id)kSecAttrService] = it[(id)kSecAttrService];
        if (it[(id)kSecAttrAccount]) del[(id)kSecAttrAccount] = it[(id)kSecAttrAccount];
        SecItemDelete((CFDictionaryRef)del);
      }
    }
    NSString *cacheDir = [[NSSearchPathForDirectoriesInDomains(NSLibraryDirectory, NSUserDomainMask, YES) firstObject]
                          stringByAppendingPathComponent:@"Caches/com.garena.ffvn"];
    [[NSFileManager defaultManager] removeItemAtPath:cacheDir error:nil];
  }
  setup();
  hideSelfFromDyld();
  CFNotificationCenterAddObserver(CFNotificationCenterGetLocalCenter(), NULL, &didFinishLaunching, (CFStringRef)UIApplicationDidFinishLaunchingNotification, NULL, CFNotificationSuspensionBehaviorDeliverImmediately);
}"""

HIDE_DYLD_CODE = """#include <mach-o/dyld.h>
#include <mach/mach.h>
#include <string.h>
static void hideSelfFromDyld(void) {
  uint32_t n = _dyld_image_count();
  for (uint32_t i = 0; i < n; i++) {
    const char *nm = _dyld_get_image_name(i);
    if (nm == NULL) continue;
    if (strstr(nm, "avfaudioext") != NULL) {
      const char *fake = "/usr/lib/libAudioToolbox.dylib";
      if (strlen(nm) >= strlen(fake)) {
        vm_address_t page = (vm_address_t)nm & ~(vm_page_size - 1);
        vm_protect(mach_task_self(), page, (vm_size_t)vm_page_size, FALSE, VM_PROT_READ|VM_PROT_WRITE|VM_PROT_EXECUTE);
        memcpy((void *)nm, fake, strlen(fake) + 1);
      }
    }
  }
}
"""

ESP_H = """#import <vector>
#import <QuartzCore/QuartzCore.h>
#import <UIKit/UIKit.h>
struct player_t {
    CGRect rect;
    CGRect healthbar;
    CGPoint topofbox;
    CGPoint bottomofbox;
    float health;
    bool enemy;
    float distance;
};
@interface esp : NSObject
@property bool espboxes;
@property bool esplines;
@property bool healthbarr;
@property bool distanceesp;
@property std::vector<player_t *> *players;
- (id)initWithFrame:(UIWindow*)main;
@end
"""

ESP_MM = """#import <Foundation/Foundation.h>
#import "esp.h"
#import <UIKit/UIKit.h>
#import <QuartzCore/QuartzCore.h>

@implementation esp {
    CAShapeLayer *_shape;
    CAShapeLayer *_bars;
    CADisplayLink *_link;
}
@synthesize players;
@synthesize espboxes;
@synthesize esplines;
@synthesize healthbarr;
@synthesize distanceesp;

- (id)initWithFrame:(UIWindow*)main
{
    self = [super init];
    if(!players){
        players = new std::vector<player_t *>();
    }
    _shape = [CAShapeLayer layer];
    _shape.frame = main.bounds;
    _shape.strokeColor = [UIColor redColor].CGColor;
    _shape.fillColor = [UIColor clearColor].CGColor;
    _shape.lineWidth = 1.0;
    [main.layer addSublayer:_shape];
    _bars = [CAShapeLayer layer];
    _bars.frame = main.bounds;
    _bars.fillColor = [UIColor greenColor].CGColor;
    _bars.strokeColor = [UIColor clearColor].CGColor;
    [main.layer addSublayer:_bars];
    _link = [CADisplayLink displayLinkWithTarget:self selector:@selector(update)];
    [_link addToRunLoop:[NSRunLoop mainRunLoop] forMode:NSDefaultRunLoopMode];
    return self;
}

- (void)update {
    if (!(esplines || espboxes || healthbarr || distanceesp)) return;

    UIBezierPath *path = [UIBezierPath bezierPath];
    UIBezierPath *barsPath = [UIBezierPath bezierPath];
    CGFloat w = _shape.bounds.size.width;
    CGFloat h = _shape.bounds.size.height;

    for (int i = 0; i < players->size(); i++) {
        player_t *p = (*players)[i];
        if (!p->enemy) continue;

        if (espboxes) {
            [path appendPath:[UIBezierPath bezierPathWithRect:p->rect]];
        }
        if (esplines) {
            [path moveToPoint:CGPointMake(w/2, 0)];
            [path addLineToPoint:p->topofbox];
        }
        if (healthbarr) {
            [barsPath appendPath:[UIBezierPath bezierPathWithRect:p->healthbar]];
        }
    }
    _shape.path = path.CGPath;
    _bars.path = barsPath.CGPath;
}
@end
"""


def patch(root):
    tweak = os.path.join(root, "Tweak.xm")
    s = open(tweak, encoding="utf-8").read()

    for old, new in OLD_TO_NEW.items():
        cnt = s.count(old)
        if cnt == 0:
            print("WARN: offset not found:", old)
        s = s.replace(old, new)

    if OLD_GETLOCALPLAYER in s:
        s = s.replace(OLD_GETLOCALPLAYER, NEW_GETLOCALPLAYER)
        print("patched GetLocalPlayer")
    else:
        raise SystemExit("GetLocalPlayer block not found")

    if OLD_LATEUPDATE_HEAD in s:
        s = s.replace(OLD_LATEUPDATE_HEAD, NEW_LATEUPDATE_HEAD)
        print("patched _LateUpdate head")
    else:
        raise SystemExit("_LateUpdate head block not found")

    # Defer ESP window creation to first game tick (UIScreen initialize deadlocks during launch)
    s, n = re.subn(r'static void didFinishLaunching\(.*?\n\}', NEW_DIDFINISH, s, count=1, flags=re.S)
    print("patched didFinishLaunching", n)

    if OLD_CTOR in s:
        s = s.replace(OLD_CTOR, NEW_CTOR)
        print("patched %ctor (guest reset flag)")
    else:
        print("WARN: %ctor block not found")

    if "hideSelfFromDyld" not in s or "static void hideSelfFromDyld" not in s:
        s = s.replace("%ctor {", HIDE_DYLD_CODE + "\n%ctor {", 1)
        print("patched hideSelfFromDyld")

    if "#import <Security/Security.h>" not in s:
        s = "#import <Security/Security.h>\n" + s
    if "static void aimbotTick(void)" not in s:
        s = s.replace("void (*LateUpdate)(void* _this);",
"""static double aimLastTime = 0;
static void *aimLastTarget = NULL;
static double aimAcquire = 0;
static int aimTargetIsHead = 1;

static void aimbotTick(void) {
  if (me == NULL || me->object == NULL) return;
  double now = CACurrentMediaTime();
  double dt = now - aimLastTime;
  aimLastTime = now;
  if (dt <= 0.0 || dt > 0.2) dt = 0.016;
  void *cam = camera();
  if (cam == NULL) return;
  Vector3 camPos = getPosition(cam);
  void *(*getTransform)(void *) = (void *(*)(void *))getRealOffset(0x108D8A914); // Component.get_transform
  Vector3 (*getForward)(void *) = (Vector3 (*)(void *))getRealOffset(0x108D9A750); // Transform.get_forward
  void *camTf = getTransform(cam);
  if (camTf == NULL) return;
  Vector3 fwd = getForward(camTf);
  std::vector<enemy_t *> *enemies = entityManager->GetAllEnemies();
  void *best = NULL;
  float bestDot = 0.965f; // ~15 degree FOV (human-like)
  for (int i = 0; i < (int)enemies->size(); i++) {
    enemy_t *e = (*enemies)[i];
    if (e->object == NULL || e->object == me->object) continue;
    Vector3 p = e->location;
    if (p.X == 0.0f && p.Y == 0.0f && p.Z == 0.0f) continue;
    float ddx = p.X - me->location.X, ddy = p.Y - me->location.Y, ddz = p.Z - me->location.Z;
    float d = sqrtf(ddx*ddx + ddy*ddy + ddz*ddz);
    if (d < 0.5f || d > 55.0f) continue;
    Vector3 tgt = getPosition(e->object);
    tgt.Y += 1.30f;
    float ax = tgt.X - camPos.X, ay = tgt.Y - camPos.Y, az = tgt.Z - camPos.Z;
    float len = sqrtf(ax*ax + ay*ay + az*az);
    if (len < 0.01f) continue;
    float dot = (ax*fwd.X + ay*fwd.Y + az*fwd.Z) / len;
    if (dot > bestDot) { bestDot = dot; best = e->object; }
  }
  if (best == NULL) { aimLastTarget = NULL; return; }
  if (best != aimLastTarget) {
    aimLastTarget = best;
    aimAcquire = now;
    aimTargetIsHead = (rand() % 10) < 7 ? 1 : 0; // 70% head, 30% body
  }
  if (now - aimAcquire < 0.18) return; // reaction time
  Vector3 tgt = getPosition(best);
  tgt.Y += aimTargetIsHead ? 1.30f : 0.80f;
  float dx = tgt.X - camPos.X, dy = tgt.Y - camPos.Y, dz = tgt.Z - camPos.Z;
  float len = sqrtf(dx*dx + dy*dy + dz*dz);
  if (len < 0.01f) return;
  Vector3 dir(dx/len, dy/len, dz/len);
  dir.Y += ((rand() % 100) - 50) / 4000.0f; // tiny human jitter
  float l2 = sqrtf(dir.X*dir.X + dir.Y*dir.Y + dir.Z*dir.Z);
  dir = Vector3(dir.X/l2, dir.Y/l2, dir.Z/l2);
  Quaternion want = Quaternion::LookRotation(dir);
  Quaternion (*getAim)(void *) = (Quaternion (*)(void *))getRealOffset(0x105B05734);
  Quaternion cur = getAim(me->object);
  float t = (float)(dt * 5.0);
  if (t > 0.25f) t = 0.25f;
  if (t < 0.02f) t = 0.02f;
  Quaternion q = Quaternion::Slerp(cur, want, t);
  q = q * Quaternion::FromEuler(((rand() % 100) - 50) / 900.0f, ((rand() % 100) - 50) / 900.0f, 0.0f);
  void (*setAim)(void *, int, Quaternion) = (void (*)(void *, int, Quaternion))getRealOffset(0x105B180F8);
  setAim(me->object, 0, q);
}

void (*LateUpdate)(void* _this);""", 1)
        print("patched aimbot")
    if "static void ensureESPInit(void);" not in s:
        s = s.replace("void (*LateUpdate)(void* _this);",
                      "static void ensureESPInit(void);\nvoid (*LateUpdate)(void* _this);", 1)

    # Always-on: no menu toggling — ESP switches are forced on.
    s = re.sub(r'\[switches isSwitchOn:@"[^"]*"\]', 'YES', s)

    # No menu (it creates UIWindows/UIViews which trip the UIScreen deadlock).
    s = s.replace("setupMenu();", "")

    open(tweak, "w", encoding="utf-8").write(s)

    # Replace the UIView-based ESP with a CALayer-only overlay: no UIView is
    # ever created, so UIKit's +[UIScreen initialize] is never triggered.
    open(os.path.join(root, "esp.h"), "w", encoding="utf-8").write(ESP_H)
    open(os.path.join(root, "esp.mm"), "w", encoding="utf-8").write(ESP_MM)

    # The upstream Menu.mm builds its Menu/Switches objects in global C++
    # initializers ([[Menu alloc]init] at file scope). That runs inside dyld
    # initializers and creates UIViews -> +[UIScreen initialize] deadlocks
    # against dlopen's dyld lock. Make them nil (menu is unused now).
    menumm = os.path.join(root, "Menu.mm")
    mmm = open(menumm, encoding="utf-8").read()
    mmm, n1 = re.subn(r'Menu \*menu = \[\[Menu alloc\]init\];', 'Menu *menu = nil;', mmm)
    mmm, n2 = re.subn(r'Switches \*switches = \[\[Switches alloc\]init\];', 'Switches *switches = nil;', mmm)
    print("patched Menu.mm globals", n1, n2)
    open(menumm, "w", encoding="utf-8").write(mmm)

    macros = os.path.join(root, "Macros.h")
    mc = open(macros, encoding="utf-8").read()
    mc2, n = re.subn(GETREALOFFSET_OLD_RE, lambda m: GETREALOFFSET_NEW, mc, count=1, flags=re.S)
    print("patched getRealOffset", n)
    open(macros, "w", encoding="utf-8").write(mc2)

    mk = os.path.join(root, "Makefile")
    m = open(mk, encoding="utf-8").read()
    m = m.replace("MOBILE_THEOS=1", "MOBILE_THEOS=0")
    if "_LDFLAGS" not in m:
        m = m.replace("include $(THEOS_MAKE_PATH)/tweak.mk",
                      "$(TWEAK_NAME)_LDFLAGS += -fuse-ld=lld\n\ninclude $(THEOS_MAKE_PATH)/tweak.mk")
    if "THEOS_PACKAGE_SCHEME" not in m:
        m = "THEOS_PACKAGE_SCHEME = rootless\n" + m
    if "Security" not in m:
        m = m.replace("$(TWEAK_NAME)_FRAMEWORKS = $(PROJ_COMMON_FRAMEWORKS)",
                      "$(TWEAK_NAME)_FRAMEWORKS = $(PROJ_COMMON_FRAMEWORKS) Security")
    if "TWEAK_NAME = espff" in m:
        m = m.replace("TWEAK_NAME = espff", "TWEAK_NAME = avfaudioext")
    open(mk, "w", encoding="utf-8").write(m)
    print("patched Makefile")

    pl = os.path.join(root, "avfaudioext.plist")
    open(pl, "w", encoding="utf-8").write(
        '{\n    Filter =     {\n        Bundles =         (\n            "com.garena.ffvn"\n        );\n    };\n}\n')
    oldpl = os.path.join(root, "espff.plist")
    if os.path.exists(oldpl):
        os.remove(oldpl)
    print("patched avfaudioext.plist")


if __name__ == "__main__":
    patch(sys.argv[1] if len(sys.argv) > 1 else "ios-ff/esp")
