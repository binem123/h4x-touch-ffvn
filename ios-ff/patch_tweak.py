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
      return;
    }
  }
  entityManager->tryAddEnemy(_this);
  entityManager->updateEnemies(_this);"""

NEW_DIDFINISH = """static bool espInitDone = false;
static void ensureESPInit(void) {
  if (espInitDone) return;
  UIWindow *main = [UIApplication sharedApplication].keyWindow;
  if (main == nil) return; // wait until the app window exists (UIScreen already initialized)
  espInitDone = true;
  es = [[esp alloc]initWithFrame:main];
  setupMenu();
}
static void didFinishLaunching(CFNotificationCenterRef center, void *observer, CFStringRef name, const void *object, CFDictionaryRef info) {
}"""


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
    if "static void ensureESPInit(void);" not in s:
        s = s.replace("void (*LateUpdate)(void* _this);",
                      "static void ensureESPInit(void);\nvoid (*LateUpdate)(void* _this);", 1)

    # Force UIScreen initialization on the very first main-loop turn (avoids the
    # +[UIScreen initialize] / dyld runtime-lock deadlock seen on FFVN launch).
    if "dispatch_async(dispatch_get_main_queue(), ^{ (void)[UIScreen mainScreen]; });" not in s:
        s = s.replace("%ctor {\n  CFNotificationCenterAddObserver",
                      "%ctor {\n  dispatch_async(dispatch_get_main_queue(), ^{ (void)[UIScreen mainScreen]; });\n  CFNotificationCenterAddObserver",
                      1)

    # Always-on: no menu toggling — ESP switches are forced on.
    s = re.sub(r'\[switches isSwitchOn:@"[^"]*"\]', 'YES', s)

    open(tweak, "w", encoding="utf-8").write(s)

    mk = os.path.join(root, "Makefile")
    m = open(mk, encoding="utf-8").read()
    m = m.replace("MOBILE_THEOS=1", "MOBILE_THEOS=0")
    if "_LDFLAGS" not in m:
        m = m.replace("include $(THEOS_MAKE_PATH)/tweak.mk",
                      "$(TWEAK_NAME)_LDFLAGS += -fuse-ld=lld\n\ninclude $(THEOS_MAKE_PATH)/tweak.mk")
    if "THEOS_PACKAGE_SCHEME" not in m:
        m = "THEOS_PACKAGE_SCHEME = rootless\n" + m
    open(mk, "w", encoding="utf-8").write(m)
    print("patched Makefile")

    pl = os.path.join(root, "espff.plist")
    open(pl, "w", encoding="utf-8").write(
        '{\n    Filter =     {\n        Bundles =         (\n            "com.garena.ffvn"\n        );\n    };\n}\n')
    print("patched espff.plist")


if __name__ == "__main__":
    patch(sys.argv[1] if len(sys.argv) > 1 else "ios-ff/esp")
