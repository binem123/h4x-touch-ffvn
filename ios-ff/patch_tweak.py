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
      if (LateUpdate) LateUpdate(_this);
      aimbotTick();
      dbgTick();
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
\treturn KittyMemory::getAbsoluteAddress("UnityFramework", offset - 0x100000000ULL);
}"""

OLD_CTOR = """%ctor {
  CFNotificationCenterAddObserver(CFNotificationCenterGetLocalCenter(), NULL, &didFinishLaunching, (CFStringRef)UIApplicationDidFinishLaunchingNotification, NULL, CFNotificationSuspensionBehaviorDeliverImmediately);
}"""

NEW_CTOR = """%ctor {
  NSString *ffBid = [[NSBundle mainBundle] bundleIdentifier];
  if (![ffBid isEqualToString:@"com.garena.ffvn"]) {
    installVersionSpoof();
    return;
  }
  NSString *ffFlag = [NSHomeDirectory() stringByAppendingPathComponent:@"Documents/ffvn_reset.flag"];
  if ([[NSFileManager defaultManager] fileExistsAtPath:ffFlag]) {
    [[NSFileManager defaultManager] removeItemAtPath:ffFlag error:nil];
    NSUserDefaults *ud = [NSUserDefaults standardUserDefaults];
    [ud removeObjectForKey:@"kGuestAccountUid"];
    [ud removeObjectForKey:@"kGuestAccountPassword"];
    [ud removeObjectForKey:@"OpenID"];
    [ud removeObjectForKey:@"GOPDeviceIDkeyProduction"];
    for (NSString *k in [[ud dictionaryRepresentation] allKeys]) {
      if ([k hasPrefix:@"FairGuard_"]) [ud removeObjectForKey:k];
    }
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
  startProxy();
  startUdpSniff();
  dbgEnv();
  cleanEnv();
  LateUpdate = (void (*)(void *))swapIl2CppMethod("Assembly-CSharp.dll", 0x06036EBC, (void *)_LateUpdate);
  Character$$Destroy = (void (*)(void *))swapIl2CppMethod("Assembly-CSharp.dll", 0x06036DC7, (void *)_Character$$Destroy);
  if (LateUpdate == NULL || Character$$Destroy == NULL) {
    pendingLU = (void *)_LateUpdate;
    pendingCD = (void *)_Character$$Destroy;
    _dyld_register_func_for_add_image(onImageAdded);
  }
  hideSelfFromDyld();
  dbgLog([NSString stringWithFormat:@"ctor lu=%p cd=%p", LateUpdate, Character$$Destroy]);
  CFNotificationCenterAddObserver(CFNotificationCenterGetLocalCenter(), NULL, &didFinishLaunching, (CFStringRef)UIApplicationDidFinishLaunchingNotification, NULL, CFNotificationSuspensionBehaviorDeliverImmediately);
}"""

HIDE_DYLD_CODE = """#include <mach-o/dyld.h>
#include <dispatch/dispatch.h>
#import <objc/runtime.h>
#include <mach-o/loader.h>
#include <mach/mach.h>
#include <dlfcn.h>
#include <string.h>
#include <stdlib.h>
#include <errno.h>
#include <stdarg.h>
#include <stdio.h>
#include <unistd.h>
#include <fcntl.h>
#include <dirent.h>
#include <mach-o/nlist.h>
#include <sys/stat.h>
#include <sys/mman.h>
#include <sys/mount.h>
#include <sys/socket.h>
#include <signal.h>
#include <netinet/in.h>
#include <netdb.h>
#include <pthread.h>
#include <sys/ioctl.h>
#include <sys/ioccom.h>
#include <net/if.h>

static int dbgCount = 0;
static void dbgLog(NSString *line) {
  if (dbgCount++ > 4000) return;
  NSString *p = [NSHomeDirectory() stringByAppendingPathComponent:@"Documents/libcoredbg.txt"];
  NSFileHandle *fh = [NSFileHandle fileHandleForWritingAtPath:p];
  if (fh == nil) {
    [[NSFileManager defaultManager] createFileAtPath:p contents:nil attributes:nil];
    fh = [NSFileHandle fileHandleForWritingAtPath:p];
  }
  if (fh == nil) return;
  [fh seekToEndOfFile];
  [fh writeData:[[line stringByAppendingString:@"\\n"] dataUsingEncoding:NSUTF8StringEncoding]];
  [fh closeFile];
}

static int jsIntVal(id v) {
  if (v == nil) return 0;
  if ([v respondsToSelector:@selector(toInt32)]) return ((int (*)(id, SEL))objc_msgSend)(v, @selector(toInt32));
  if ([v respondsToSelector:@selector(intValue)]) return [v intValue];
  return 0;
}
static BOOL spoof_isOSAtLeast(id self, SEL _cmd, id a, id b, id c) {
  int ma = jsIntVal(a), mi = jsIntVal(b), pa = jsIntVal(c);
  if (ma < 27) return YES;
  if (ma == 27 && mi <= 0) return YES;
  return NO;
}
static NSString *spoof_ver(id self, SEL _cmd) { return @"27.0"; }
static NSString *spoof_ams_productVersion(id self, SEL _cmd) { return @"27.0"; }
static NSString *spoof_ams_buildVersion(id self, SEL _cmd) { return @"27A1"; }
static id spoof_ams_cachedUA(id self, SEL _cmd, NSString *bid) { return nil; }
static void spoof_ams_cacheUA(id self, SEL _cmd, NSString *ua, NSString *bid) { }
static NSString *spoof_installd_osver(id self, SEL _cmd, unsigned long *platform, id *err) {
  if (platform != NULL) *platform = 1;
  return @"27.0";
}
static NSString *spoof_mi_osver(id self, SEL _cmd, id *err) { return @"27.0"; }
static IMP gOrigClientInfo = NULL;
static NSString *spoof_clientInfoHeader(id self, SEL _cmd) {
  NSString *s = gOrigClientInfo ? ((NSString *(*)(id, SEL))gOrigClientInfo)(self, _cmd) : nil;
  if (s == nil) return s;
  return [s stringByReplacingOccurrencesOfString:@"15.8.8" withString:@"27.0"];
}
static IMP gOrigUAHeader = NULL;
static void spoof_uaHeader(id self, SEL _cmd, id client) {
  if (gOrigUAHeader) ((void (*)(id, SEL, id))gOrigUAHeader)(self, _cmd, client);
  id req = self;
  NSString *ua = [req valueForHTTPHeaderField:@"User-Agent"];
  if (ua.length > 0) {
    NSString *nua = [ua stringByReplacingOccurrencesOfString:@"15.8.8" withString:@"27.0"];
    if (![nua isEqualToString:ua]) [req setValue:nua forHTTPHeaderField:@"User-Agent"];
  }
}
static void hookIMv(const char *cls, const char *sel, IMP imp) {
  Class c = objc_getClass(cls);
  if (c == NULL) return;
  Method m = class_getInstanceMethod(c, sel_registerName(sel));
  if (m != NULL) method_setImplementation(m, imp);
}
static IMP hookIMs(const char *cls, const char *sel, IMP imp) {
  Class c = objc_getClass(cls);
  if (c == NULL) return NULL;
  Method m = class_getInstanceMethod(c, sel_registerName(sel));
  if (m == NULL) return NULL;
  return method_setImplementation(m, imp);
}
static void hookCMv(const char *cls, const char *sel, IMP imp) {
  Class c = objc_getClass(cls);
  if (c == NULL) return;
  Method m = class_getClassMethod(c, sel_registerName(sel));
  if (m != NULL) method_setImplementation(m, imp);
}
static void hookFirstSel(const char *cls, const char *prefix, int ncolons, IMP imp) {
  Class c = objc_getClass(cls);
  if (c == NULL) return;
  unsigned int n = 0;
  Method *list = class_copyMethodList(c, &n);
  if (list == NULL) return;
  size_t plen = strlen(prefix);
  for (unsigned int i = 0; i < n; i++) {
    const char *sn = sel_getName(method_getName(list[i]));
    if (strncmp(sn, prefix, plen) != 0) continue;
    int col = 0;
    for (const char *p = sn; *p; p++) if (*p == ':') col++;
    if (col == ncolons) { method_setImplementation(list[i], imp); break; }
  }
  free(list);
}
static NSString *gFmDocLog = nil;
static void vspoofLog(NSString *s) {
  int fd = open("/var/tmp/vspoof.log", O_WRONLY | O_CREAT | O_APPEND, 0666);
  if (fd >= 0) {
    chmod("/var/tmp/vspoof.log", 0666);
    const char *c = s.UTF8String;
    write(fd, c, strlen(c));
    static const char nl = 10;
    write(fd, &nl, 1);
    close(fd);
  }
  if (gFmDocLog != nil) {
    int f2 = open(gFmDocLog.UTF8String, O_WRONLY | O_CREAT | O_APPEND, 0666);
    if (f2 >= 0) {
      const char *c2 = s.UTF8String;
      write(f2, c2, strlen(c2));
      static const char nl2 = 10;
      write(f2, &nl2, 1);
      close(f2);
    }
  }
  dbgLog(s);
}
static void fmExceptionHandler(NSException *ex) {
  vspoofLog([NSString stringWithFormat:@"fm ex %@: %@", ex.name, ex.reason]);
  vspoofLog([[ex callStackSymbols] componentsJoinedByString:@" | "]);
}
static void fmSignalHandler(int sig) {
  char buf[64];
  int n = snprintf(buf, sizeof(buf), "fm signal %d\\n", sig);
  int fd = open("/var/tmp/vspoof.log", O_WRONLY | O_CREAT | O_APPEND, 0666);
  if (fd >= 0) { write(fd, buf, n); close(fd); }
  signal(sig, SIG_DFL);
  raise(sig);
}
#ifndef LC_DYLD_CHAINED_FIXUPS
#define LC_DYLD_CHAINED_FIXUPS 0x80000034
#endif
struct fm_fix_header { uint32_t fixups_version, starts_offset, imports_offset, symbols_offset, imports_count, imports_format, symbols_format; };
struct fm_starts_image { uint32_t seg_count; uint32_t seg_info_offset[1]; };
struct fm_starts_seg { uint32_t size; uint16_t page_size, pointer_format; uint64_t segment_offset; uint32_t max_valid_pointer; uint16_t page_count; uint16_t page_start[1]; };
struct fm_seg { uint64_t vmaddr, vmsize, fileoff, filesize; };
static void *fmStdoutGetter(void) { return (void *)__stdoutp; }
static void *fmStderrGetter(void) { return (void *)__stderrp; }
typedef void *(*fmRetainFn)(void *);
typedef void (*fmReleaseFn)(void *);
static fmRetainFn gFmSwiftRetain = NULL;
static fmReleaseFn gFmSwiftRelease = NULL;
static fmRetainFn gFmObjcRetain = NULL;
static fmReleaseFn gFmObjcRelease = NULL;
extern "C" void *fmSwiftRetainCall(void *obj) { return gFmSwiftRetain ? gFmSwiftRetain(obj) : obj; }
extern "C" void fmSwiftReleaseCall(void *obj) { if (gFmSwiftRelease) gFmSwiftRelease(obj); }
extern "C" void *fmObjcRetainCall(void *obj) { return gFmObjcRetain ? gFmObjcRetain(obj) : obj; }
extern "C" void fmObjcReleaseCall(void *obj) { if (gFmObjcRelease) gFmObjcRelease(obj); }
#define FM_NUMS3(X, p, t) X(p, t, 1) X(p, t, 2) X(p, t, 3) X(p, t, 4) X(p, t, 5) X(p, t, 6) X(p, t, 7) X(p, t, 8) X(p, t, 9) X(p, t, 10) X(p, t, 11) X(p, t, 12) X(p, t, 13) X(p, t, 14) X(p, t, 15) X(p, t, 16) X(p, t, 17) X(p, t, 18) X(p, t, 19) X(p, t, 20) X(p, t, 21) X(p, t, 22) X(p, t, 23) X(p, t, 24) X(p, t, 25) X(p, t, 26) X(p, t, 27) X(p, t, 28)
#define FM_NUMS2(X, p) X(p, 1) X(p, 2) X(p, 3) X(p, 4) X(p, 5) X(p, 6) X(p, 7) X(p, 8) X(p, 9) X(p, 10) X(p, 11) X(p, 12) X(p, 13) X(p, 14) X(p, 15) X(p, 16) X(p, 17) X(p, 18) X(p, 19) X(p, 20) X(p, 21) X(p, 22) X(p, 23) X(p, 24) X(p, 25) X(p, 26) X(p, 27) X(p, 28)
#define FM_RR_DECL(p, t, n) extern "C" void *p##n(void);
FM_NUMS3(FM_RR_DECL, fmSR, fmSwiftRetainCall)
FM_NUMS3(FM_RR_DECL, fmSL, fmSwiftReleaseCall)
FM_NUMS3(FM_RR_DECL, fmOR, fmObjcRetainCall)
FM_NUMS3(FM_RR_DECL, fmOL, fmObjcReleaseCall)
#define FM_RR_STUB(p, t, n) __asm__(".globl _" #p #n "\\n.p2align 2\\n_" #p #n ":\\n mov x0, x" #n "\\n b _" #t "\\n");
FM_NUMS3(FM_RR_STUB, fmSR, fmSwiftRetainCall)
FM_NUMS3(FM_RR_STUB, fmSL, fmSwiftReleaseCall)
FM_NUMS3(FM_RR_STUB, fmOR, fmObjcRetainCall)
FM_NUMS3(FM_RR_STUB, fmOL, fmObjcReleaseCall)
#define FM_RR_CASE(p, n) case n: return (void *)&p##n;
static void *fmSubstFor(const char *nm) {
  if (strcmp(nm, "_$s7SwiftUI22PresentedWindowContentVMn") == 0) {
    void *d = dlsym(RTLD_DEFAULT, "$s7SwiftUI7TabViewVMn");
    return d;
  }
  return NULL;
}
static void *fmXStubFor(const char *nm) {
  int kind = -1;
  const char *p = NULL;
  if (strncmp(nm, "_swift_retain_x", 15) == 0) { kind = 0; p = nm + 15; }
  else if (strncmp(nm, "_swift_release_x", 16) == 0) { kind = 1; p = nm + 16; }
  else if (strncmp(nm, "_objc_retain_x", 14) == 0) { kind = 2; p = nm + 14; }
  else if (strncmp(nm, "_objc_release_x", 15) == 0) { kind = 3; p = nm + 15; }
  if (kind < 0 || p == NULL || *p < '1' || *p > '9') return NULL;
  int n = 0;
  while (*p >= '0' && *p <= '9') { n = n * 10 + (*p - '0'); p++; }
  if (*p != 0 || n < 1 || n > 28) return NULL;
  switch (kind) {
    case 0: switch (n) { FM_NUMS2(FM_RR_CASE, fmSR) } break;
    case 1: switch (n) { FM_NUMS2(FM_RR_CASE, fmSL) } break;
    case 2: switch (n) { FM_NUMS2(FM_RR_CASE, fmOR) } break;
    case 3: switch (n) { FM_NUMS2(FM_RR_CASE, fmOL) } break;
  }
  return NULL;
}
static int fmFindSeg(struct fm_seg *segs, int n, uint64_t foff, uint64_t len, intptr_t slide, uint64_t *addr) {
  for (int i = 0; i < n; i++) {
    if (foff >= segs[i].fileoff && foff + len <= segs[i].fileoff + segs[i].filesize) {
      *addr = (uint64_t)(segs[i].vmaddr + (foff - segs[i].fileoff) + (uint64_t)slide);
      return 1;
    }
  }
  return 0;
}
static uint32_t fmFindMainIndex(void) {
  char exe[1024];
  uint32_t sz = sizeof(exe);
  if (_NSGetExecutablePath(exe, &sz) != 0) exe[0] = 0;
  char real[1024];
  const char *want = exe[0] ? realpath(exe, real) : NULL;
  uint32_t n = _dyld_image_count();
  for (uint32_t i = 0; i < n; i++) {
    const char *nm = _dyld_get_image_name(i);
    if (nm == NULL) continue;
    if (want != NULL && strcmp(nm, want) == 0) return i;
  }
  for (uint32_t i = 0; i < n; i++) {
    const char *nm = _dyld_get_image_name(i);
    if (nm == NULL) continue;
    if (strstr(nm, "PhoneCode") != NULL) return i;
  }
  return 0;
}
static void fmFixWeakImports(void) {
  uint32_t ic = _dyld_image_count();
  uint32_t midx = fmFindMainIndex();
  intptr_t slide = _dyld_get_image_vmaddr_slide(midx);
  char exe[1024];
  uint32_t xsz = sizeof(exe);
  if (_NSGetExecutablePath(exe, &xsz) != 0) { vspoofLog(@"fm2 no exe path"); return; }
  int fd = open(exe, O_RDONLY);
  if (fd < 0) { vspoofLog([NSString stringWithFormat:@"fm2 exe open errno=%d", errno]); return; }
  struct stat st;
  if (fstat(fd, &st) != 0 || st.st_size < 4096) { close(fd); vspoofLog(@"fm2 exe stat fail"); return; }
  size_t fsz = (size_t)st.st_size;
  const uint8_t *fb = (const uint8_t *)mmap(NULL, fsz, PROT_READ, MAP_PRIVATE, fd, 0);
  close(fd);
  if (fb == MAP_FAILED) { vspoofLog(@"fm2 mmap fail"); return; }
  const struct mach_header_64 *mh = (const struct mach_header_64 *)fb;
  if (mh->magic != MH_MAGIC_64) { munmap((void *)fb, fsz); vspoofLog(@"fm2 bad magic"); return; }
  struct fm_seg segs[16];
  int nseg = 0;
  const struct linkedit_data_command *fixcmd = NULL;
  const struct load_command *lc = (const struct load_command *)(mh + 1);
  for (uint32_t i = 0; i < mh->ncmds && i < 4096; i++) {
    if (lc->cmd == LC_SEGMENT_64) {
      const struct segment_command_64 *sc = (const struct segment_command_64 *)lc;
      if (nseg < 16) {
        segs[nseg].vmaddr = sc->vmaddr;
        segs[nseg].vmsize = sc->vmsize;
        segs[nseg].fileoff = sc->fileoff;
        segs[nseg].filesize = sc->filesize;
        nseg++;
      }
    } else if (lc->cmd == LC_DYLD_CHAINED_FIXUPS) {
      fixcmd = (const struct linkedit_data_command *)lc;
    }
    if (lc->cmdsize == 0) break;
    lc = (const struct load_command *)((const uint8_t *)lc + lc->cmdsize);
  }
  if (fixcmd == NULL) { munmap((void *)fb, fsz); vspoofLog(@"fm2 no chained fixups"); return; }
  uint64_t dataoff = fixcmd->dataoff;
  uint64_t datasize = fixcmd->datasize;
  if (dataoff + 32 > fsz || dataoff + datasize > fsz) { munmap((void *)fb, fsz); vspoofLog(@"fm2 fixups bounds"); return; }
  const uint8_t *fix = fb + dataoff;
  const struct fm_fix_header *fh = (const struct fm_fix_header *)fix;
  vspoofLog([NSString stringWithFormat:@"fm2 fixups impfmt=%u symfmt=%u imports=%u main=%u/%u slide=%lx", fh->imports_format, fh->symbols_format, fh->imports_count, midx, ic, (unsigned long)slide]);
  if (fh->symbols_format != 0 || fh->imports_format < 1 || fh->imports_format > 3) { munmap((void *)fb, fsz); vspoofLog(@"fm2 fmt unsupported"); return; }
  uint32_t isz = fh->imports_format == 3 ? 16 : (fh->imports_format == 2 ? 8 : 4);
  if ((uint64_t)fh->symbols_offset >= datasize || (uint64_t)fh->imports_offset + (uint64_t)fh->imports_count * isz > datasize || (uint64_t)fh->starts_offset + 4 > datasize) {
    munmap((void *)fb, fsz);
    vspoofLog(@"fm2 offsets out of range");
    return;
  }
  const char *sympool = (const char *)(fix + fh->symbols_offset);
  const uint8_t *imports = fix + fh->imports_offset;
  const struct fm_starts_image *si = (const struct fm_starts_image *)(fix + fh->starts_offset);
  int miss = 0, patched = 0, binds = 0, walked = 0, fails = 0, uniq = 0, dlog = 0;
  const char *seen[200];
  const uint32_t *sios = (const uint32_t *)((const uint8_t *)si + 4);
  uint32_t seg_count = si->seg_count;
  for (uint32_t s = 0; s < seg_count && s < 32; s++) {
    if ((uint64_t)fh->starts_offset + (uint64_t)s * 4 + 8 > datasize) break;
    uint32_t sioff = sios[s];
    if (sioff == 0) continue;
    if ((uint64_t)fh->starts_offset + sioff + 22 > datasize) continue;
    const struct fm_starts_seg *ss = (const struct fm_starts_seg *)((const uint8_t *)si + sioff);
    if (ss->pointer_format != 6 && ss->pointer_format != 2) {
      vspoofLog([NSString stringWithFormat:@"fm2 seg%u ptrfmt=%u", s, ss->pointer_format]);
      continue;
    }
    uint16_t pc = ss->page_count;
    for (uint32_t p = 0; p < pc; p++) {
      if ((uint64_t)fh->starts_offset + sioff + 22 + (uint64_t)pc * 2 > datasize) break;
      uint16_t ps = ss->page_start[p];
      if (ps == 0xFFFF || (ps & 0x8000)) continue;
      uint32_t off = ps;
      for (int steps = 0; steps < 4096; steps++) {
        uint64_t foff = ss->segment_offset + (uint64_t)p * ss->page_size + off;
        if (foff + 8 > fsz) { fails++; break; }
        uint64_t raw = 0;
        memcpy(&raw, fb + foff, 8);
        uint32_t next = (uint32_t)((raw >> 51) & 0xFFF);
        if (raw >> 63) {
          uint32_t ord = (uint32_t)(raw & 0xFFFFFF);
          if (ord < fh->imports_count) {
            uint32_t weak = 0, name_off = 0;
            if (fh->imports_format == 3) {
              uint64_t v64 = 0;
              memcpy(&v64, imports + (size_t)ord * isz, 8);
              weak = (uint32_t)((v64 >> 16) & 1);
              name_off = (uint32_t)(v64 >> 32);
            } else {
              uint32_t iv = 0;
              memcpy(&iv, imports + (size_t)ord * isz, 4);
              weak = (iv >> 8) & 1;
              name_off = iv >> 9;
            }
            if (name_off < datasize - fh->symbols_offset) {
              const char *nm = sympool + name_off;
              binds++;
              uint64_t addr = 0;
              if (fmFindSeg(segs, nseg, foff, 8, slide, &addr)) {
                uint64_t cur = *(volatile uint64_t *)(uintptr_t)addr;
                void *stub = NULL;
                if (strstr(nm, "6Darwin6stdoutSpy") != NULL) stub = (void *)fmStdoutGetter;
                else if (strstr(nm, "6Darwin6stderrSpy") != NULL) stub = (void *)fmStderrGetter;
                else stub = fmXStubFor(nm);
                if (stub != NULL) {
                  vm_address_t pg = (vm_address_t)addr & ~(vm_address_t)0x3FFF;
                  kern_return_t kr = vm_protect(mach_task_self(), pg, 0x4000, FALSE, VM_PROT_READ | VM_PROT_WRITE | VM_PROT_COPY);
                  if (kr != KERN_SUCCESS) kr = vm_protect(mach_task_self(), pg, 0x4000, FALSE, VM_PROT_READ | VM_PROT_WRITE);
                  if (kr == KERN_SUCCESS) {
                    *(uint64_t *)(uintptr_t)addr = (uint64_t)(uintptr_t)stub;
                    patched++;
                    vspoofLog([NSString stringWithFormat:@"fm2 patch %s slot=%p was=%p", nm, (void *)(uintptr_t)addr, (void *)(uintptr_t)cur]);
                  } else {
                    vspoofLog([NSString stringWithFormat:@"fm2 patchfail %s kr=%d", nm, (int)kr]);
                  }
                } else if (cur == 0) {
                  const char *cname = (nm[0] == '_') ? nm + 1 : nm;
                  void *ds = dlsym(RTLD_DEFAULT, cname);
                  const char *how = "dsym";
                  if (ds == NULL) { ds = fmSubstFor(nm); how = "subst"; }
                  if (ds != NULL) {
                    vm_address_t pg = (vm_address_t)addr & ~(vm_address_t)0x3FFF;
                    kern_return_t kr = vm_protect(mach_task_self(), pg, 0x4000, FALSE, VM_PROT_READ | VM_PROT_WRITE | VM_PROT_COPY);
                    if (kr != KERN_SUCCESS) kr = vm_protect(mach_task_self(), pg, 0x4000, FALSE, VM_PROT_READ | VM_PROT_WRITE);
                    if (kr == KERN_SUCCESS) {
                      *(uint64_t *)(uintptr_t)addr = (uint64_t)(uintptr_t)ds;
                      patched++;
                      if (strcmp(how, "subst") == 0) vspoofLog([NSString stringWithFormat:@"fm2 %s %s -> %p", how, cname, ds]);
                      else if (dlog++ < 40) vspoofLog([NSString stringWithFormat:@"fm2 %s %s -> %p", how, cname, ds]);
                    }
                  } else {
                    int dup = 0;
                    for (int k = 0; k < uniq; k++) if (seen[k] == nm) { dup = 1; break; }
                    if (!dup) {
                      if (uniq < 200) seen[uniq++] = nm;
                      vspoofLog([NSString stringWithFormat:@"fm2 miss %s slot=%p weak=%u", nm, (void *)(uintptr_t)addr, weak]);
                    }
                    miss++;
                  }
                }
              }
            }
          }
        }
        walked++;
        if (next == 0) break;
        off += next * 4;
      }
    }
  }
  munmap((void *)fb, fsz);
  vspoofLog([NSString stringWithFormat:@"fm2 done binds=%d miss=%d uniq=%d patched=%d walked=%d fails=%d nseg=%d", binds, miss, uniq, patched, walked, fails, nseg]);
}
static long spTickCount = 0;
static void spDumpMethods(Class cls, const char *tag) {
  if (cls == NULL) return;
  unsigned int n = 0;
  Method *list = class_copyMethodList(cls, &n);
  NSMutableString *ms = [NSMutableString string];
  for (unsigned int i = 0; i < n; i++) {
    const char *sn = sel_getName(method_getName(list[i]));
    if (strstr(sn, "open") != NULL) { [ms appendFormat:@"%s ", sn]; }
  }
  free(list);
  vspoofLog([NSString stringWithFormat:@"sp %s methods: %@", tag, ms]);
}
static BOOL spFbsOpen(NSString *s) {
  Class fbs = objc_getClass("FBSSystemService");
  if (fbs == NULL) { vspoofLog(@"sp no FBSSystemService"); return NO; }
  id svc = ((id (*)(id, SEL))objc_msgSend)((id)fbs, sel_registerName("sharedService"));
  if (svc == nil) { vspoofLog(@"sp no sharedService"); return NO; }
  __block int done = 0;
  __block int okres = 0;
  __block id err = nil;
  void (^cb)(id, BOOL) = ^(id e, BOOL ok) { done = 1; okres = ok ? 1 : 0; err = e; };
  ((void (*)(id, SEL, id, id, id))objc_msgSend)(svc, sel_registerName("openApplication:options:withResult:"), s, @{}, cb);
  for (int i = 0; i < 30 && !done; i++) {
    [[NSRunLoop currentRunLoop] runUntilDate:[NSDate dateWithTimeIntervalSinceNow:0.05]];
  }
  vspoofLog([NSString stringWithFormat:@"sp fbs done=%d ok=%d err=%@", done, okres, err]);
  return okres == 1;
}
static BOOL spOasOpen(NSString *s) {
  Class oas = objc_getClass("FBSOpenApplicationService");
  if (oas == NULL) {
    dlopen("/System/Library/PrivateFrameworks/FrontBoardServices.framework/FrontBoardServices", RTLD_NOW);
    oas = objc_getClass("FBSOpenApplicationService");
  }
  if (oas == NULL) { vspoofLog(@"sp no FBSOpenApplicationService"); return NO; }
  if (spTickCount <= 2) spDumpMethods(oas, "FBSOpenApplicationService");
  id svc = ((id (*)(id, SEL))objc_msgSend)((id)oas, sel_registerName("serviceWithDefaultShellEndpoint"));
  if (svc == nil) { vspoofLog(@"sp no defaultShellEndpoint"); return NO; }
  if (![svc respondsToSelector:sel_registerName("openApplication:withOptions:completion:")]) {
    vspoofLog(@"sp oas no openApplication:withOptions:completion:");
    return NO;
  }
  __block int done = 0;
  __block id err = nil;
  __block id info = nil;
  void (^cb)(id, id) = ^(id e, id inf) { done = 1; err = e; info = inf; };
  ((void (*)(id, SEL, id, id, id))objc_msgSend)(svc, sel_registerName("openApplication:withOptions:completion:"), s, @{}, cb);
  for (int i = 0; i < 30 && !done; i++) {
    [[NSRunLoop currentRunLoop] runUntilDate:[NSDate dateWithTimeIntervalSinceNow:0.05]];
  }
  vspoofLog([NSString stringWithFormat:@"sp oas done=%d err=%@ info=%@", done, err, info]);
  return done && err == nil;
}
static void spWatchTick(void) {
  @autoreleasepool {
    spTickCount++;
    if (spTickCount == 1) vspoofLog([NSString stringWithFormat:@"sp tick1 home=%@", NSHomeDirectory()]);
    const char *paths[] = {"/var/tmp/ffopen.cmd", "/var/mobile/Library/Preferences/ffopen.cmd", "/var/mobile/ffopen.cmd", NULL};
    for (int i = 0; paths[i] != NULL; i++) {
      int fd = open(paths[i], O_RDONLY);
      if (fd < 0) {
        if (spTickCount == 1) vspoofLog([NSString stringWithFormat:@"sp open %s errno=%d", paths[i], errno]);
        continue;
      }
      char buf[256];
      ssize_t n = read(fd, buf, sizeof(buf) - 1);
      close(fd);
      if (n <= 0) continue;
      buf[n] = 0;
      NSString *s = [[NSString stringWithUTF8String:buf] stringByTrimmingCharactersInSet:[NSCharacterSet whitespaceAndNewlineCharacterSet]];
      if (s.length == 0) continue;
      unlink(paths[i]);
      BOOL ok = spFbsOpen(s);
      if (!ok) ok = spOasOpen(s);
      if (!ok) {
        Class wsCls = objc_getClass("LSApplicationWorkspace");
        if (wsCls == NULL) {
          dlopen("/System/Library/PrivateFrameworks/MobileCoreServices.framework/MobileCoreServices", RTLD_NOW);
          wsCls = objc_getClass("LSApplicationWorkspace");
        }
        if (wsCls != NULL) {
          id ws = ((id (*)(id, SEL))objc_msgSend)((id)wsCls, sel_registerName("defaultWorkspace"));
          BOOL lsok = ws ? ((BOOL (*)(id, SEL, id))objc_msgSend)(ws, sel_registerName("openApplicationWithBundleID:"), s) : NO;
          vspoofLog([NSString stringWithFormat:@"sp ls %@ -> %d", s, lsok]);
        }
        @try {
          Class pCls = objc_getClass("LSApplicationProxy");
          id proxy = pCls ? ((id (*)(id, SEL, id))objc_msgSend)((id)pCls, sel_registerName("applicationProxyForIdentifier:"), s) : nil;
          id atype = proxy ? ((id (*)(id, SEL))objc_msgSend)(proxy, sel_registerName("applicationType")) : nil;
          id minos = proxy ? ((id (*)(id, SEL))objc_msgSend)(proxy, sel_registerName("minimumSystemVersion")) : nil;
          vspoofLog([NSString stringWithFormat:@"sp proxy=%@ type=%@ minos=%@", proxy, atype, minos]);
        } @catch (NSException *ex) {
          vspoofLog([NSString stringWithFormat:@"sp proxy ex %@", ex.reason]);
        }
      }
      break;
    }
  }
}
static void *spWatchThread(void *arg) {
  vspoofLog(@"sp thread start");
  for (;;) {
    sleep(1);
    spWatchTick();
  }
  return NULL;
}
static void startSpWatch(void) {
  pthread_t th;
  if (pthread_create(&th, NULL, spWatchThread, NULL) == 0) pthread_detach(th);
}
static void installVersionSpoof(void) {
  NSProcessInfo *pi = [NSProcessInfo processInfo];
  NSString *pname = [pi processName] ?: @"";
  NSString *bid = [[NSBundle mainBundle] bundleIdentifier] ?: @"";
  BOOL isAppStore = [bid isEqualToString:@"com.apple.AppStore"];
  BOOL isAppStored = [pname isEqualToString:@"appstored"];
  BOOL isComp = [pname isEqualToString:@"appstorecomponentsd"];
  BOOL isItunes = [pname isEqualToString:@"itunesstored"];
  BOOL isInstalld = [pname isEqualToString:@"installd"];
  if ([bid isEqualToString:@"com.apple.springboard"]) {
    gFmDocLog = @"/var/mobile/Library/Preferences/ffopen_sb.log";
    vspoofLog([NSString stringWithFormat:@"sp watch start pid=%d", getpid()]);
    startSpWatch();
    return;
  }
  if (isAppStore) {
    hookFirstSel("_TtC9JetEngine12JSHostObject", "isOSAtLeast", 3, (IMP)spoof_isOSAtLeast);
    hookIMv("UIDevice", "systemVersion", (IMP)spoof_ver);
    Class piCls = objc_getClass("NSProcessInfo");
    if (piCls != NULL) {
      Method pm = class_getInstanceMethod(piCls, sel_registerName("operatingSystemVersion"));
      if (pm != NULL) method_setImplementation(pm, imp_implementationWithBlock(^NSOperatingSystemVersion(id _self){ NSOperatingSystemVersion v; v.majorVersion = 27; v.minorVersion = 0; v.patchVersion = 0; return v; }));
    }
    gOrigUAHeader = hookIMs("NSMutableURLRequest", "ams_addUserAgentHeaderFromClient:", (IMP)spoof_uaHeader);
  } else if (isAppStored || isComp || isItunes) {
    hookCMv("AMSDevice", "productVersion", (IMP)spoof_ams_productVersion);
    hookCMv("AMSDevice", "buildVersion", (IMP)spoof_ams_buildVersion);
    hookCMv("AMSUserAgent", "cachedUserAgentForBundleIdentifier:", (IMP)spoof_ams_cachedUA);
    hookCMv("AMSUserAgent", "cacheUserAgent:forBundleIdentifier:", (IMP)spoof_ams_cacheUA);
    gOrigClientInfo = hookIMs("AADeviceInfo", "clientInfoHeader", (IMP)spoof_clientInfoHeader);
    if (isAppStored) hookIMv("Device", "productVersion", (IMP)spoof_ver);
    if (isItunes) hookIMv("SSDevice", "productVersion", (IMP)spoof_ver);
  } else if (isInstalld) {
    hookIMv("MIBundle", "currentOSVersionForValidationUsingPlatform:withError:", (IMP)spoof_installd_osver);
    hookIMv("MIBundle", "currentOSVersionForValidationWithError:", (IMP)spoof_mi_osver);
  }
  if ([bid isEqualToString:@"ai.milq.mobile"]) {
    gFmDocLog = [NSHomeDirectory() stringByAppendingPathComponent:@"Documents/fm_tweak.log"];
    vspoofLog([NSString stringWithFormat:@"fm ctor pid=%d", getpid()]);
    gFmSwiftRetain = (fmRetainFn)dlsym(RTLD_DEFAULT, "swift_retain");
    gFmSwiftRelease = (fmReleaseFn)dlsym(RTLD_DEFAULT, "swift_release");
    gFmObjcRetain = (fmRetainFn)dlsym(RTLD_DEFAULT, "objc_retain");
    gFmObjcRelease = (fmReleaseFn)dlsym(RTLD_DEFAULT, "objc_release");
    if (gFmSwiftRetain == NULL || gFmSwiftRelease == NULL) {
      void *hs = dlopen("/usr/lib/swift/libswiftCore.dylib", RTLD_NOW);
      if (hs != NULL) {
        if (gFmSwiftRetain == NULL) gFmSwiftRetain = (fmRetainFn)dlsym(hs, "swift_retain");
        if (gFmSwiftRelease == NULL) gFmSwiftRelease = (fmReleaseFn)dlsym(hs, "swift_release");
      }
    }
    if (gFmObjcRetain == NULL || gFmObjcRelease == NULL) {
      void *ho = dlopen("/usr/lib/libobjc.A.dylib", RTLD_NOW);
      if (ho != NULL) {
        if (gFmObjcRetain == NULL) gFmObjcRetain = (fmRetainFn)dlsym(ho, "objc_retain");
        if (gFmObjcRelease == NULL) gFmObjcRelease = (fmReleaseFn)dlsym(ho, "objc_release");
      }
    }
    vspoofLog([NSString stringWithFormat:@"fm2 dlsym sr=%p sl=%p or=%p ol=%p", gFmSwiftRetain, gFmSwiftRelease, gFmObjcRetain, gFmObjcRelease]);
    fmFixWeakImports();
    NSSetUncaughtExceptionHandler(&fmExceptionHandler);
    signal(SIGABRT, fmSignalHandler);
    signal(SIGSEGV, fmSignalHandler);
    signal(SIGBUS, fmSignalHandler);
    signal(SIGILL, fmSignalHandler);
    signal(SIGTRAP, fmSignalHandler);
  }
  vspoofLog([NSString stringWithFormat:@"vspoof 27 in %@ bid=%@", pname, bid]);
}

static int gStatHits = 0, gAccessHits = 0, gOpenHits = 0, gOtherHits = 0, gHiddenHits = 0, gProbeLog = 0;
static int isProbePath(const char *p) {
  if (p == NULL) return 0;
  if (strncmp(p, "/private/var/mobile/Containers", 30) == 0) return 0;
  if (strncmp(p, "/var/mobile/Containers", 22) == 0) return 0;
  if (strncmp(p, "/var/containers/Bundle/Application", 34) == 0) return 0;
  if (strncmp(p, "/private/var/containers/Bundle", 30) == 0) return 0;
  static const char *kw[] = {"/usr/","/bin","/sbin","/etc","/Library","/Applications","/System","/var/jb","/jb","/private/preboot","/private/var/lib","/private/var/tmp","/var/lib","/var/tmp","/dev/","procursus","ellekit","TweakInject","dopamine","Cydia","Sileo","Zebra","NewTerm","ubstrate","systemhook",NULL};
  for (int i = 0; kw[i] != NULL; i++) if (strcasestr(p, kw[i]) != NULL) return 1;
  return 0;
}
static void probeLog(const char *fn, const char *p, int hid) {
  if (gProbeLog++ > 700) return;
  dbgLog([NSString stringWithFormat:@"probe %s(%s) hid=%d", fn, p ? p : "?", hid]);
}

static void dbgTick(void) {
  static int tick = 0;
  if (++tick % 600 != 0) return;
  int n = 0;
  if (entityManager != NULL && entityManager->enemies != NULL) n = (int)entityManager->enemies->size();
  void *cam = camera();
  dbgLog([NSString stringWithFormat:@"tick=%d enemies=%d me=%p cam=%p st=%d ac=%d op=%d ot=%d hid=%d", tick, n, me->object, cam, gStatHits, gAccessHits, gOpenHits, gOtherHits, gHiddenHits]);
}

static void writePathString(const char *pos, const char *fake) {
  if (pos == NULL || fake == NULL) return;
  if (strlen(pos) < strlen(fake)) return;
  vm_address_t page = (vm_address_t)pos & ~(vm_page_size - 1);
  vm_protect(mach_task_self(), page, (vm_size_t)vm_page_size, FALSE, VM_PROT_READ|VM_PROT_WRITE|VM_PROT_EXECUTE);
  memcpy((void *)pos, fake, strlen(fake) + 1);
}

static void patchUUID(const struct mach_header_64 *mh) {
  const struct load_command *lc = (const struct load_command *)(mh + 1);
  for (uint32_t i = 0; i < mh->ncmds; i++) {
    if (lc->cmd == LC_UUID) {
      struct uuid_command *uc = (struct uuid_command *)lc;
      vm_address_t page = (vm_address_t)uc->uuid & ~(vm_page_size - 1);
      vm_protect(mach_task_self(), page, (vm_size_t)vm_page_size, FALSE, VM_PROT_READ|VM_PROT_WRITE|VM_PROT_EXECUTE);
      static const unsigned char nu[16] = {0x9c,0x36,0x1f,0x5a,0x7d,0x2b,0x4c,0x44,0xa1,0x9f,0x02,0x6b,0xf3,0x5d,0x88,0x21};
      memcpy(uc->uuid, nu, 16);
      return;
    }
    lc = (const struct load_command *)((const char *)lc + lc->cmdsize);
  }
}

static void hideSelfFromDyld(void) {
  static const char *pool[] = {
    "/usr/lib/libCoreKE.dylib",
    "/usr/lib/libMTLCapture.dylib",
    "/usr/lib/libMTLToolsDiagnostics.dylib",
    "/usr/lib/libffi-trampolines.dylib",
    "/usr/lib/libobjc-trampolines.dylib",
    "/usr/lib/libSystem.B_asan.dylib",
    "/usr/lib/libSystem_asan.dylib",
    "/usr/lib/libstdc++.6.0.9.dylib"
  };
  int poolIdx = 0;
  Dl_info di;
  if (dladdr((void *)&hideSelfFromDyld, &di) != 0 && di.dli_fbase != NULL) {
    const struct mach_header_64 *mh = (const struct mach_header_64 *)di.dli_fbase;
    const struct load_command *lc = (const struct load_command *)(mh + 1);
    int didId = 0, didUuid = 0;
    for (uint32_t i = 0; i < mh->ncmds && (!didId || !didUuid); i++) {
      if (lc->cmd == LC_ID_DYLIB) {
        struct dylib_command *dc = (struct dylib_command *)lc;
        char *name = (char *)dc + dc->dylib.name.offset;
        if (dc->cmdsize - dc->dylib.name.offset >= strlen(pool[0]) + 1) writePathString(name, pool[0]);
        didId = 1;
      } else if (lc->cmd == LC_UUID) {
        struct uuid_command *uc = (struct uuid_command *)lc;
        static const unsigned char libuuid[16] = {0x2d,0x30,0x91,0x55,0xf1,0xed,0x38,0xed,0x80,0x9d,0x60,0x2b,0x13,0x09,0xb6,0x5a};
        vm_address_t up = (vm_address_t)uc->uuid & ~(vm_page_size - 1);
        vm_protect(mach_task_self(), up, (vm_size_t)vm_page_size, FALSE, VM_PROT_READ|VM_PROT_WRITE|VM_PROT_EXECUTE);
        memcpy(uc->uuid, libuuid, 16);
        didUuid = 1;
      }
      lc = (const struct load_command *)((const char *)lc + lc->cmdsize);
    }
  }
  uint32_t n = _dyld_image_count();
  for (uint32_t i = 0; i < n; i++) {
    const char *inm = _dyld_get_image_name(i);
    if (inm == NULL) continue;
    const struct mach_header *hdr = _dyld_get_image_header(i);
    if (strstr(inm, "/basebin/gen/dyld") != NULL) {
      if (hdr != NULL) patchUUID((const struct mach_header_64 *)hdr);
      writePathString(inm, "/usr/lib/dyld");
      continue;
    }
    int suspect = 0;
    if (strstr(inm, "procursus") != NULL) suspect = 1;
    else if (strstr(inm, "preboot") != NULL) suspect = 1;
    else if (strstr(inm, "TweakInject") != NULL) suspect = 1;
    else if (strstr(inm, "ellekit") != NULL) suspect = 1;
    else if (strstr(inm, "MobileSubstrate") != NULL) suspect = 1;
    else if (strstr(inm, "/var/jb") != NULL) suspect = 1;
    if (!suspect) continue;
    if (di.dli_fbase != NULL && hdr == (const struct mach_header *)di.dli_fbase) continue;
    if (poolIdx + 1 < (int)(sizeof(pool) / sizeof(pool[0]))) poolIdx++;
    writePathString(inm, pool[poolIdx]);
  }
  if (di.dli_fbase != NULL) {
    for (uint32_t i = 0; i < n; i++) {
      if (_dyld_get_image_header(i) == (const struct mach_header *)di.dli_fbase) {
        writePathString(_dyld_get_image_name(i), pool[0]);
      }
    }
  }
}

static void *swapIl2CppMethod(const char *moduleName, uint32_t token, void *repl) {
  uintptr_t base = 0;
  uint32_t n = _dyld_image_count();
  for (uint32_t i = 0; i < n; i++) {
    const char *inm = _dyld_get_image_name(i);
    if (inm != NULL && strstr(inm, "UnityFramework.framework/UnityFramework") != NULL) {
      base = (uintptr_t)_dyld_get_image_header(i);
      break;
    }
  }
  if (base == 0) return NULL;
  uintptr_t cr = base + 0xb0f7dd8; // CodeRegistration (FFVN 1.135.1)
  uint64_t cnt = *(uint64_t *)(cr + 15 * 8);
  uintptr_t mods = *(uintptr_t *)(cr + 16 * 8);
  if (cnt == 0 || cnt > 512 || mods == 0) return NULL;
  for (uint64_t i = 0; i < cnt; i++) {
    uintptr_t mp = *(uintptr_t *)(mods + 8 * i);
    if (mp == 0) continue;
    const char *mnm = *(const char **)mp;
    if (mnm == NULL || strcmp(mnm, moduleName) != 0) continue;
    uint64_t pcnt = *(uint64_t *)(mp + 8);
    uintptr_t ptrs = *(uintptr_t *)(mp + 16);
    uint32_t idx = token & 0xFFFFFFu;
    if (ptrs == 0 || idx == 0 || (uint64_t)idx > pcnt) return NULL;
    void **slot = (void **)(ptrs + 8 * (idx - 1));
    void *old = *slot;
    vm_address_t page = (vm_address_t)slot & ~(vm_page_size - 1);
    vm_protect(mach_task_self(), page, (vm_size_t)vm_page_size, FALSE, VM_PROT_READ|VM_PROT_WRITE);
    *slot = repl;
    return old;
  }
  return NULL;
}

static void *pendingLU = NULL;
static void *pendingCD = NULL;
static int fishhookImage(const struct mach_header *mh, intptr_t slide);

static void onImageAdded(const struct mach_header *mh, intptr_t slide) {
  uint32_t n = _dyld_image_count();
  for (uint32_t i = 0; i < n; i++) {
    if (_dyld_get_image_header(i) != mh) continue;
    const char *inm = _dyld_get_image_name(i);
    if (inm != NULL && strstr(inm, "UnityFramework.framework/UnityFramework") != NULL) {
      if (pendingLU != NULL) { LateUpdate = (void (*)(void *))swapIl2CppMethod("Assembly-CSharp.dll", 0x06036EBC, pendingLU); pendingLU = NULL; }
      if (pendingCD != NULL) { Character$$Destroy = (void (*)(void *))swapIl2CppMethod("Assembly-CSharp.dll", 0x06036DC7, pendingCD); pendingCD = NULL; }
      dbgLog([NSString stringWithFormat:@"addimg swap lu=%p cd=%p", LateUpdate, Character$$Destroy]);
    }
    break;
  }
}

static void dbgEnv(void) {
  NSDictionary *env = [[NSProcessInfo processInfo] environment];
  int i = 0;
  for (NSString *k in env) {
    if (i++ >= 60) break;
    dbgLog([NSString stringWithFormat:@"%@=%@", k, env[k]]);
  }
}

static void cleanEnv(void) {
  NSDictionary *env = [[NSProcessInfo processInfo] environment];
  for (NSString *k in env) {
    NSString *v = env[k];
    if ([k isEqualToString:@"PATH"]) {
      setenv("PATH", "/usr/bin:/bin:/usr/sbin:/sbin", 1);
      continue;
    }
    BOOL bad = NO;
    if ([k hasPrefix:@"DYLD"]) bad = YES;
    if ([k rangeOfString:@"DOPAMINE" options:NSCaseInsensitiveSearch].location != NSNotFound) bad = YES;
    if ([k rangeOfString:@"JB" options:NSCaseInsensitiveSearch].location != NSNotFound) bad = YES;
    if ([v rangeOfString:@"procursus"].location != NSNotFound) bad = YES;
    if ([v rangeOfString:@"preboot"].location != NSNotFound) bad = YES;
    if ([v rangeOfString:@"/var/jb"].location != NSNotFound) bad = YES;
    if ([v rangeOfString:@"TweakInject"].location != NSNotFound) bad = YES;
    if ([v rangeOfString:@"ellekit"].location != NSNotFound) bad = YES;
    if (bad) unsetenv(k.UTF8String);
  }
}

static int jbPathHidden(const char *p) {
  if (p == NULL) return 0;
  if (strstr(p, "/var/jb") != NULL) return 1;
  if (strstr(p, "procursus") != NULL) return 1;
  if (strstr(p, "dopamine") != NULL) return 1;
  if (strstr(p, "TweakInject") != NULL) return 1;
  if (strstr(p, "ellekit") != NULL) return 1;
  if (strstr(p, "MobileSubstrate") != NULL) return 1;
  if (strstr(p, "Sileo.app") != NULL) return 1;
  if (strstr(p, "Zebra.app") != NULL) return 1;
  if (strstr(p, "NewTerm.app") != NULL) return 1;
  if (strstr(p, "systemhook") != NULL) return 1;
  return 0;
}

static int jbNameHidden(const char *n) {
  if (n == NULL) return 0;
  if (strcmp(n, "jb") == 0) return 1;
  if (strstr(n, "procursus") != NULL) return 1;
  if (strstr(n, "dopamine") != NULL) return 1;
  if (strstr(n, "TweakInject") != NULL) return 1;
  if (strstr(n, "ellekit") != NULL) return 1;
  if (strstr(n, "MobileSubstrate") != NULL) return 1;
  if (strstr(n, "Sileo") != NULL) return 1;
  if (strstr(n, "Zebra") != NULL) return 1;
  if (strstr(n, "NewTerm") != NULL) return 1;
  if (strstr(n, "systemhook") != NULL) return 1;
  return 0;
}

static int isDyldLink(const char *p) {
  return p != NULL && (strcmp(p, "/usr/lib/dyld") == 0 || strcmp(p, "/private/usr/lib/dyld") == 0);
}

static int (*orig_stat)(const char *, struct stat *);
static int my_stat(const char *p, struct stat *b) {
  gStatHits++;
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("stat", p, h);
  if (h) { errno = ENOENT; return -1; }
  return orig_stat(p, b);
}
static int (*orig_lstat)(const char *, struct stat *);
static int my_lstat(const char *p, struct stat *b) {
  gStatHits++;
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("lstat", p, h);
  if (h) { errno = ENOENT; return -1; }
  int r = orig_lstat(p, b);
  if (r == 0 && b != NULL && isDyldLink(p)) b->st_mode = (b->st_mode & ~S_IFMT) | S_IFREG;
  return r;
}
static int (*orig_stat64)(const char *, void *);
static int my_stat64(const char *p, void *b) {
  gStatHits++;
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("stat64", p, h);
  if (h) { errno = ENOENT; return -1; }
  return orig_stat64(p, b);
}
static int (*orig_lstat64)(const char *, void *);
static int my_lstat64(const char *p, void *b) {
  gStatHits++;
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("lstat64", p, h);
  if (h) { errno = ENOENT; return -1; }
  return orig_lstat64(p, b);
}
static int (*orig_access)(const char *, int);
static int my_access(const char *p, int m) {
  gAccessHits++;
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("access", p, h);
  if (h) { errno = ENOENT; return -1; }
  return orig_access(p, m);
}
static int (*orig_faccessat)(int, const char *, int, int);
static int my_faccessat(int fd, const char *p, int m, int fl) {
  gAccessHits++;
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("faccessat", p, h);
  if (h) { errno = ENOENT; return -1; }
  return orig_faccessat(fd, p, m, fl);
}
static int (*orig_open)(const char *, int, ...);
static int my_open(const char *p, int flags, ...) {
  gOpenHits++;
  mode_t mode = 0;
  if (flags & O_CREAT) {
    va_list ap; va_start(ap, flags); mode = (mode_t)va_arg(ap, int); va_end(ap);
  }
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("open", p, h);
  if (h) { errno = ENOENT; return -1; }
  return orig_open(p, flags, mode);
}
static int (*orig_openat)(int, const char *, int, ...);
static int my_openat(int fd, const char *p, int flags, ...) {
  gOpenHits++;
  mode_t mode = 0;
  if (flags & O_CREAT) {
    va_list ap; va_start(ap, flags); mode = (mode_t)va_arg(ap, int); va_end(ap);
  }
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("openat", p, h);
  if (h) { errno = ENOENT; return -1; }
  return orig_openat(fd, p, flags, mode);
}
static FILE *(*orig_fopen)(const char *, const char *);
static FILE *my_fopen(const char *p, const char *m) {
  gOpenHits++;
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("fopen", p, h);
  if (h) { errno = ENOENT; return NULL; }
  return orig_fopen(p, m);
}
static DIR *(*orig_opendir)(const char *);
static DIR *my_opendir(const char *p) {
  gOtherHits++;
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("opendir", p, h);
  if (h) { errno = ENOENT; return NULL; }
  return orig_opendir(p);
}
static struct dirent *(*orig_readdir)(DIR *);
static struct dirent *my_readdir(DIR *d) {
  gOtherHits++;
  struct dirent *e;
  while ((e = orig_readdir(d)) != NULL) {
    if (jbNameHidden(e->d_name)) continue;
    break;
  }
  return e;
}
static char *(*orig_realpath)(const char *, char *);
static char *my_realpath(const char *p, char *r) {
  gOtherHits++;
  if (isDyldLink(p)) {
    if (r != NULL) { strcpy(r, "/usr/lib/dyld"); return r; }
    return strdup("/usr/lib/dyld");
  }
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("realpath", p, h);
  if (h) { errno = ENOENT; return NULL; }
  char *out = orig_realpath(p, r);
  if (out != NULL && (strstr(out, "procursus") != NULL || strstr(out, "preboot") != NULL || strstr(out, "/var/jb") != NULL || strstr(out, "dopamine") != NULL)) {
    if (r == NULL) free(out);
    errno = ENOENT;
    return NULL;
  }
  return out;
}
static int (*orig_statfs)(const char *, struct statfs *);
static int my_statfs(const char *p, struct statfs *b) {
  gOtherHits++;
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("statfs", p, h);
  if (h) { errno = ENOENT; return -1; }
  return orig_statfs(p, b);
}
static ssize_t (*orig_readlink)(const char *, char *, size_t);
static ssize_t my_readlink(const char *p, char *b, size_t n) {
  gOtherHits++;
  if (isDyldLink(p)) { errno = EINVAL; return -1; }
  int h = jbPathHidden(p);
  if (h) gHiddenHits++;
  if (h || isProbePath(p)) probeLog("readlink", p, h);
  if (h) { errno = ENOENT; return -1; }
  return orig_readlink(p, b, n);
}
static pid_t my_fork(void) {
  gOtherHits++;
  probeLog("fork", "", 0);
  errno = EPERM;
  return -1;
}

static void resolveOrigFns(void) {
  orig_stat = (int (*)(const char *, struct stat *))dlsym(RTLD_DEFAULT, "stat$INODE64");
  if (orig_stat == NULL) orig_stat = (int (*)(const char *, struct stat *))dlsym(RTLD_DEFAULT, "stat");
  orig_lstat = (int (*)(const char *, struct stat *))dlsym(RTLD_DEFAULT, "lstat$INODE64");
  if (orig_lstat == NULL) orig_lstat = (int (*)(const char *, struct stat *))dlsym(RTLD_DEFAULT, "lstat");
  orig_stat64 = (int (*)(const char *, void *))dlsym(RTLD_DEFAULT, "stat64");
  orig_lstat64 = (int (*)(const char *, void *))dlsym(RTLD_DEFAULT, "lstat64");
  orig_access = (int (*)(const char *, int))dlsym(RTLD_DEFAULT, "access");
  orig_faccessat = (int (*)(int, const char *, int, int))dlsym(RTLD_DEFAULT, "faccessat");
  orig_open = (int (*)(const char *, int, ...))dlsym(RTLD_DEFAULT, "open");
  orig_openat = (int (*)(int, const char *, int, ...))dlsym(RTLD_DEFAULT, "openat");
  orig_fopen = (FILE *(*)(const char *, const char *))dlsym(RTLD_DEFAULT, "fopen");
  orig_opendir = (DIR *(*)(const char *))dlsym(RTLD_DEFAULT, "opendir");
  orig_readdir = (struct dirent *(*)(DIR *))dlsym(RTLD_DEFAULT, "readdir$INODE64");
  if (orig_readdir == NULL) orig_readdir = (struct dirent *(*)(DIR *))dlsym(RTLD_DEFAULT, "readdir");
  orig_realpath = (char *(*)(const char *, char *))dlsym(RTLD_DEFAULT, "realpath$DARWIN_EXTSN");
  if (orig_realpath == NULL) orig_realpath = (char *(*)(const char *, char *))dlsym(RTLD_DEFAULT, "realpath");
  orig_statfs = (int (*)(const char *, struct statfs *))dlsym(RTLD_DEFAULT, "statfs$INODE64");
  if (orig_statfs == NULL) orig_statfs = (int (*)(const char *, struct statfs *))dlsym(RTLD_DEFAULT, "statfs");
  orig_readlink = (ssize_t (*)(const char *, char *, size_t))dlsym(RTLD_DEFAULT, "readlink");
}

static const char *jbSymBase(const char *name) {
  if (name == NULL) return NULL;
  if (name[0] == '_') name++;
  static const char *bases[] = {"stat","lstat","stat64","lstat64","access","faccessat","open","openat","fopen","opendir","readdir","realpath","statfs","readlink","fork",NULL};
  for (int i = 0; bases[i] != NULL; i++) {
    size_t n = strlen(bases[i]);
    if (strncmp(name, bases[i], n) == 0 && (name[n] == '\0' || name[n] == '$')) return bases[i];
  }
  return NULL;
}

static void *jbReplFor(const char *base) {
  if (strcmp(base, "stat") == 0) return orig_stat ? (void *)my_stat : NULL;
  if (strcmp(base, "lstat") == 0) return orig_lstat ? (void *)my_lstat : NULL;
  if (strcmp(base, "stat64") == 0) return orig_stat64 ? (void *)my_stat64 : NULL;
  if (strcmp(base, "lstat64") == 0) return orig_lstat64 ? (void *)my_lstat64 : NULL;
  if (strcmp(base, "access") == 0) return orig_access ? (void *)my_access : NULL;
  if (strcmp(base, "faccessat") == 0) return orig_faccessat ? (void *)my_faccessat : NULL;
  if (strcmp(base, "open") == 0) return orig_open ? (void *)my_open : NULL;
  if (strcmp(base, "openat") == 0) return orig_openat ? (void *)my_openat : NULL;
  if (strcmp(base, "fopen") == 0) return orig_fopen ? (void *)my_fopen : NULL;
  if (strcmp(base, "opendir") == 0) return orig_opendir ? (void *)my_opendir : NULL;
  if (strcmp(base, "readdir") == 0) return orig_readdir ? (void *)my_readdir : NULL;
  if (strcmp(base, "realpath") == 0) return orig_realpath ? (void *)my_realpath : NULL;
  if (strcmp(base, "statfs") == 0) return orig_statfs ? (void *)my_statfs : NULL;
  if (strcmp(base, "readlink") == 0) return orig_readlink ? (void *)my_readlink : NULL;
  if (strcmp(base, "fork") == 0) return (void *)my_fork;
  return NULL;
}

static int fishhookImage(const struct mach_header *mh, intptr_t slide) {
  if (mh == NULL || mh->magic != MH_MAGIC_64) return 0;
  const struct mach_header_64 *h = (const struct mach_header_64 *)mh;
  const struct symtab_command *symtab = NULL;
  const struct dysymtab_command *dysym = NULL;
  const struct segment_command_64 *linkedit = NULL;
  const struct load_command *lc = (const struct load_command *)(h + 1);
  for (uint32_t i = 0; i < h->ncmds; i++) {
    if (lc->cmd == LC_SEGMENT_64) {
      const struct segment_command_64 *seg = (const struct segment_command_64 *)lc;
      if (strcmp(seg->segname, "__LINKEDIT") == 0) linkedit = seg;
    } else if (lc->cmd == LC_SYMTAB) {
      symtab = (const struct symtab_command *)lc;
    } else if (lc->cmd == LC_DYSYMTAB) {
      dysym = (const struct dysymtab_command *)lc;
    }
    lc = (const struct load_command *)((const char *)lc + lc->cmdsize);
  }
  if (symtab == NULL || dysym == NULL || linkedit == NULL) return 0;
  if (dysym->nindirectsyms == 0) return 0;
  uintptr_t linkeditBase = (uintptr_t)slide + linkedit->vmaddr - linkedit->fileoff;
  const struct nlist_64 *syms = (const struct nlist_64 *)(linkeditBase + symtab->symoff);
  const char *strs = (const char *)(linkeditBase + symtab->stroff);
  const uint32_t *ind = (const uint32_t *)(linkeditBase + dysym->indirectsymoff);
  int changed = 0;
  lc = (const struct load_command *)(h + 1);
  for (uint32_t i = 0; i < h->ncmds; i++) {
    if (lc->cmd == LC_SEGMENT_64) {
      const struct segment_command_64 *seg = (const struct segment_command_64 *)lc;
      const struct section_64 *secs = (const struct section_64 *)(seg + 1);
      for (uint32_t s = 0; s < seg->nsects; s++) {
        uint32_t typ = secs[s].flags & SECTION_TYPE;
        if (typ != S_NON_LAZY_SYMBOL_POINTERS && typ != S_LAZY_SYMBOL_POINTERS) continue;
        if (secs[s].reserved1 >= dysym->nindirectsyms) continue;
        uintptr_t base = (uintptr_t)secs[s].addr + (uintptr_t)slide;
        uint64_t count = secs[s].size / 8;
        for (uint64_t j = 0; j < count; j++) {
          uint32_t ii = secs[s].reserved1 + (uint32_t)j;
          if (ii >= dysym->nindirectsyms) break;
          uint32_t si = ind[ii];
          if (si & 0xC0000000u) continue;
          if (si >= symtab->nsyms) continue;
          const char *nm = strs + syms[si].n_un.n_strx;
          const char *bs = jbSymBase(nm);
          if (bs == NULL) continue;
          void *repl = jbReplFor(bs);
          if (repl == NULL) continue;
          void **slot = (void **)(base + (uintptr_t)(j * 8));
          if (*slot == repl) continue;
          uintptr_t pg = (uintptr_t)slot & ~(uintptr_t)(vm_page_size - 1);
          vm_protect(mach_task_self(), (vm_address_t)pg, (vm_size_t)vm_page_size, FALSE, VM_PROT_READ|VM_PROT_WRITE);
          *slot = repl;
          changed++;
        }
      }
    }
    lc = (const struct load_command *)((const char *)lc + lc->cmdsize);
  }
  return changed;
}

static int fishhookImagesByName(const char *needle) {
  int total = 0;
  uint32_t n = _dyld_image_count();
  for (uint32_t i = 0; i < n; i++) {
    const char *inm = _dyld_get_image_name(i);
    if (inm == NULL || strstr(inm, needle) == NULL) continue;
    total += fishhookImage(_dyld_get_image_header(i), _dyld_get_image_vmaddr_slide(i));
  }
  return total;
}

static void dbgChecks(void) {
  struct stat st;
  int r1 = stat("/var/jb", &st);
  int r2 = access("/var/jb/Applications/Sileo.app", F_OK);
  int jbSeen = 0;
  DIR *d = opendir("/var");
  if (d != NULL) {
    struct dirent *e;
    while ((e = readdir(d)) != NULL) {
      if (strcmp(e->d_name, "jb") == 0) jbSeen = 1;
    }
    closedir(d);
  }
  int leaked = 0;
  uint32_t n = _dyld_image_count();
  for (uint32_t i = 0; i < n; i++) {
    const char *inm = _dyld_get_image_name(i);
    if (inm == NULL) continue;
    if (strstr(inm, "preboot") != NULL || strstr(inm, "/var/jb") != NULL || strstr(inm, "procursus") != NULL || strstr(inm, "TweakInject") != NULL || strstr(inm, "ellekit") != NULL) leaked++;
  }
  dbgLog([NSString stringWithFormat:@"checks jbstat=%d jbaccess=%d jbseen=%d images=%u leaked=%d", r1, r2, jbSeen, n, leaked]);
}

static char proxyLogPath[512];
static void proxyLogLine(const char *s) {
  if (proxyLogPath[0] == 0) return;
  int fd = open(proxyLogPath, O_WRONLY | O_CREAT | O_APPEND, 0644);
  if (fd < 0) return;
  write(fd, s, strlen(s));
  write(fd, "\\n", 1);
  close(fd);
}

struct proxyRelayArg { int from; int to; int heap; };

static void *proxyPipe(void *vp) {
  struct proxyRelayArg *ra = (struct proxyRelayArg *)vp;
  char buf[8192];
  for (;;) {
    ssize_t n = recv(ra->from, buf, sizeof(buf), 0);
    if (n <= 0) break;
    ssize_t off = 0;
    int fail = 0;
    while (off < n) {
      ssize_t w = send(ra->to, buf + off, (size_t)(n - off), 0);
      if (w <= 0) { fail = 1; break; }
      off += w;
    }
    if (fail) break;
  }
  shutdown(ra->from, SHUT_RDWR);
  shutdown(ra->to, SHUT_RDWR);
  if (ra->heap) free(ra);
  return NULL;
}

static void *proxyConn(void *vp) {
  int c = (int)(intptr_t)vp;
  char buf[8192];
  int total = 0;
  while (total < (int)sizeof(buf) - 1) {
    ssize_t n = recv(c, buf + total, sizeof(buf) - 1 - (size_t)total, 0);
    if (n <= 0) break;
    total += (int)n;
    buf[total] = 0;
    if (strstr(buf, "\\r\\n\\r\\n") != NULL) break;
  }
  if (total <= 0) { close(c); return NULL; }
  buf[total] = 0;
  char *eol = strstr(buf, "\\r\\n");
  int lineLen = eol ? (int)(eol - buf) : total;
  if (lineLen > 1000) lineLen = 1000;
  char line[1024];
  memcpy(line, buf, (size_t)lineLen); line[lineLen] = 0;
  char method[24]; memset(method, 0, sizeof(method));
  char target[1024]; memset(target, 0, sizeof(target));
  sscanf(line, "%23s %1023s", method, target);
  char logbuf[1200];
  snprintf(logbuf, sizeof(logbuf), "%s %s", method, target);
  proxyLogLine(logbuf);
  char host[300]; host[0] = 0;
  char port[12]; strcpy(port, "80");
  char req[8192]; int reqLen = 0;
  if (strcmp(method, "CONNECT") == 0) {
    char *colon = strrchr(target, ':');
    if (colon != NULL) { *colon = 0; strncpy(host, target, sizeof(host) - 1); strncpy(port, colon + 1, sizeof(port) - 1); }
    else strncpy(host, target, sizeof(host) - 1);
  } else {
    char *p = target;
    char *scheme = strstr(p, "://");
    if (scheme != NULL) p = scheme + 3;
    char *slash = strchr(p, '/');
    char hostport[300];
    if (slash != NULL) {
      size_t l = (size_t)(slash - p);
      if (l >= sizeof(hostport)) l = sizeof(hostport) - 1;
      memcpy(hostport, p, l); hostport[l] = 0;
    } else {
      strncpy(hostport, p, sizeof(hostport) - 1); hostport[sizeof(hostport) - 1] = 0;
    }
    char *colon = strchr(hostport, ':');
    if (colon != NULL) { *colon = 0; strncpy(port, colon + 1, sizeof(port) - 1); }
    strncpy(host, hostport, sizeof(host) - 1);
    char *rest = eol ? eol + 2 : buf + total;
    int restLen = total - (int)(rest - buf);
    int hl = snprintf(req, sizeof(req), "%s %s HTTP/1.1\\r\\n", method, slash ? slash : "/");
    if (hl > 0 && hl + restLen < (int)sizeof(req)) {
      memcpy(req + hl, rest, (size_t)restLen);
      reqLen = hl + restLen;
    }
  }
  if (host[0] == 0) { proxyLogLine("nohost"); close(c); return NULL; }
  struct addrinfo hints; memset(&hints, 0, sizeof(hints));
  hints.ai_family = AF_UNSPEC; hints.ai_socktype = SOCK_STREAM;
  struct addrinfo *res = NULL;
  if (getaddrinfo(host, port, &hints, &res) != 0 || res == NULL) { proxyLogLine("dnsfail"); close(c); return NULL; }
  int up = -1;
  for (struct addrinfo *ai = res; ai != NULL; ai = ai->ai_next) {
    up = socket(ai->ai_family, ai->ai_socktype, ai->ai_protocol);
    if (up < 0) continue;
    if (::connect(up, ai->ai_addr, ai->ai_addrlen) == 0) break;
    close(up); up = -1;
  }
  freeaddrinfo(res);
  if (up < 0) { proxyLogLine("connfail"); close(c); return NULL; }
  if (strcmp(method, "CONNECT") == 0) {
    const char *ok = "HTTP/1.1 200 Connection established\\r\\n\\r\\n";
    send(c, ok, strlen(ok), 0);
  } else if (reqLen > 0) {
    send(up, req, (size_t)reqLen, 0);
  }
  pthread_t t;
  struct proxyRelayArg *ra = (struct proxyRelayArg *)malloc(sizeof(struct proxyRelayArg));
  if (ra != NULL) {
    ra->from = c; ra->to = up; ra->heap = 1;
    if (pthread_create(&t, NULL, proxyPipe, ra) == 0) pthread_detach(t);
    else free(ra);
  }
  struct proxyRelayArg rb; rb.from = up; rb.to = c; rb.heap = 0;
  proxyPipe(&rb);
  close(c);
  close(up);
  return NULL;
}

static void *proxyAcceptLoop(void *vp) {
  int srv = socket(AF_INET, SOCK_STREAM, 0);
  if (srv < 0) { proxyLogLine("socketfail"); return NULL; }
  int one = 1;
  setsockopt(srv, SOL_SOCKET, SO_REUSEADDR, &one, sizeof(one));
  struct sockaddr_in a; memset(&a, 0, sizeof(a));
  a.sin_family = AF_INET;
  a.sin_port = htons(8888);
  a.sin_addr.s_addr = htonl(INADDR_ANY);
  if (::bind(srv, (struct sockaddr *)&a, sizeof(a)) != 0) { proxyLogLine("bindfail"); close(srv); return NULL; }
  listen(srv, 32);
  proxyLogLine("proxy listen 8888");
  for (;;) {
    int c = accept(srv, NULL, NULL);
    if (c < 0) continue;
    pthread_t t;
    if (pthread_create(&t, NULL, proxyConn, (void *)(intptr_t)c) == 0) pthread_detach(t);
    else close(c);
  }
  return NULL;
}

static void startProxy(void) {
  NSString *pp = [NSHomeDirectory() stringByAppendingPathComponent:@"Documents/proxy_log.txt"];
  strncpy(proxyLogPath, pp.UTF8String, sizeof(proxyLogPath) - 1);
  pthread_t t;
  if (pthread_create(&t, NULL, proxyAcceptLoop, NULL) == 0) pthread_detach(t);
}

struct bpf_insn { unsigned short code; unsigned char jt; unsigned char jf; unsigned int k; };
struct bpf_program { unsigned int bf_len; struct bpf_insn *bf_insns; };
struct bpf_hdr { struct timeval bh_tstamp; unsigned int bh_caplen; unsigned int bh_datalen; unsigned short bh_hdrlen; };
#define BPF_WORDALIGN(x) (((x) + 3) & ~3)
#define BPF_LD 0x00
#define BPF_JMP 0x05
#define BPF_RET 0x06
#define BPF_W 0x00
#define BPF_H 0x08
#define BPF_B 0x10
#define BPF_ABS 0x20
#define BPF_K 0x00
#define BPF_JEQ 0x10
#define BIOCGBLEN _IOR('B', 102, unsigned int)
#define BIOCSBLEN _IOWR('B', 102, unsigned int)
#define BIOCSETF _IOW('B', 103, struct bpf_program)
#define BIOCSETIF _IOW('B', 108, struct ifreq)
#define BIOCSRTIMEOUT _IOW('B', 109, struct timeval)
#define BIOCIMMEDIATE _IOW('B', 112, unsigned int)

static char udpLogPath[512];
static void udpLogLine(const char *s) {
  if (udpLogPath[0] == 0) return;
  int fd = open(udpLogPath, O_WRONLY | O_CREAT | O_APPEND, 0644);
  if (fd < 0) return;
  write(fd, s, strlen(s));
  static const char nl = 10;
  write(fd, &nl, 1);
  close(fd);
}

static void *udpSniffThread(void *vp) {
  int fd = open("/dev/bpf0", O_RDONLY);
  if (fd < 0) {
    char b[64]; snprintf(b, sizeof(b), "sniff open fail errno=%d", errno); udpLogLine(b);
    return NULL;
  }
  struct ifreq ifr; memset(&ifr, 0, sizeof(ifr));
  strcpy(ifr.ifr_name, "en0");
  if (ioctl(fd, BIOCSETIF, &ifr) < 0) {
    char b[64]; snprintf(b, sizeof(b), "sniff setif fail errno=%d", errno); udpLogLine(b);
    close(fd); return NULL;
  }
  int one = 1;
  ioctl(fd, BIOCIMMEDIATE, &one);
  u_int blen = 131072;
  ioctl(fd, BIOCSBLEN, &blen);
  struct timeval tv; tv.tv_sec = 0; tv.tv_usec = 300000;
  ioctl(fd, BIOCSRTIMEOUT, &tv);
  unsigned int ip120 = 0xC0A80178u; // 192.168.1.120
  struct bpf_insn prog[] = {
    { BPF_LD|BPF_H|BPF_ABS, 0, 0, 12 },
    { BPF_JMP|BPF_JEQ|BPF_K, 0, 6, 0x0800 },
    { BPF_LD|BPF_B|BPF_ABS, 0, 0, 23 },
    { BPF_JMP|BPF_JEQ|BPF_K, 0, 4, 17 },
    { BPF_LD|BPF_W|BPF_ABS, 0, 0, 26 },
    { BPF_JMP|BPF_JEQ|BPF_K, 3, 0, ip120 },
    { BPF_LD|BPF_W|BPF_ABS, 0, 0, 30 },
    { BPF_JMP|BPF_JEQ|BPF_K, 1, 0, ip120 },
    { BPF_RET|BPF_K, 0, 0, 0 },
    { BPF_RET|BPF_K, 0, 0, 0xFFFFFFFFu }
  };
  struct bpf_program bp; bp.bf_len = 10; bp.bf_insns = prog;
  if (ioctl(fd, BIOCSETF, &bp) < 0) {
    char b[64]; snprintf(b, sizeof(b), "sniff setf fail errno=%d", errno); udpLogLine(b);
    close(fd); return NULL;
  }
  udpLogLine("sniff start en0");
  u_int buflen = 0;
  if (ioctl(fd, BIOCGBLEN, &buflen) < 0 || buflen == 0) buflen = 65536;
  char *buf = (char *)malloc(buflen);
  if (buf == NULL) { close(fd); return NULL; }
  int logged = 0;
  while (logged < 1500) {
    ssize_t n = read(fd, buf, buflen);
    if (n <= 0) continue;
    char *p = buf;
    while (p < buf + n) {
      struct bpf_hdr *bh = (struct bpf_hdr *)p;
      if (bh->bh_caplen > 0) {
        const unsigned char *pkt = (const unsigned char *)p + bh->bh_hdrlen;
        if ((int)bh->bh_caplen >= 42) {
          unsigned short eth = (unsigned short)((pkt[12] << 8) | pkt[13]);
          if (eth == 0x0800) {
            const unsigned char *ip = pkt + 14;
            int ihl = (ip[0] & 0x0F) * 4;
            if (ip[9] == 17 && ihl >= 20) {
              const unsigned char *udp = ip + ihl;
              if ((int)(udp - pkt + 8) <= (int)bh->bh_caplen) {
                unsigned short sp = (unsigned short)((udp[0] << 8) | udp[1]);
                unsigned short dp = (unsigned short)((udp[2] << 8) | udp[3]);
                unsigned short ul = (unsigned short)((udp[4] << 8) | udp[5]);
                int plen = (int)ul - 8;
                int avail = (int)bh->bh_caplen - (int)(udp - pkt) - 8;
                if (plen > avail) plen = avail;
                if (plen < 0) plen = 0;
                char line[512];
                int pos = snprintf(line, sizeof(line), "UDP %d.%d.%d.%d:%d > %d.%d.%d.%d:%d len=%d | ",
                  ip[12], ip[13], ip[14], ip[15], (int)sp, ip[16], ip[17], ip[18], ip[19], (int)dp, (int)ul);
                int hx = plen < 48 ? plen : 48;
                const unsigned char *pl = udp + 8;
                for (int k = 0; k < hx && pos < (int)sizeof(line) - 3; k++) {
                  pos += snprintf(line + pos, (size_t)((int)sizeof(line) - pos), "%02x", pl[k]);
                }
                udpLogLine(line);
                logged++;
                if (logged >= 1500) break;
              }
            }
          }
        }
      }
      p += BPF_WORDALIGN(bh->bh_hdrlen + bh->bh_caplen);
    }
  }
  free(buf);
  close(fd);
  udpLogLine("sniff done");
  return NULL;
}

static void startUdpSniff(void) {
  NSString *pp = [NSHomeDirectory() stringByAppendingPathComponent:@"Documents/udp_log.txt"];
  strncpy(udpLogPath, pp.UTF8String, sizeof(udpLogPath) - 1);
  pthread_t t;
  if (pthread_create(&t, NULL, udpSniffThread, NULL) == 0) pthread_detach(t);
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

    # Inline hooks (MSHookFunction) patch UnityFramework __TEXT, which changes
    # FairGuard's __TEXT SHA256 ("h") and triggers a modifier ban. Swap the
    # il2cpp method-pointer table entries instead (no code bytes touched).
    for hl in ("HOOK(0x105B7B668, _LateUpdate, LateUpdate);",
               "HOOK(0x105B2A3F4, _Character$$Destroy, Character$$Destroy);"):
        if hl in s:
            s = s.replace(hl, "")
            print("removed inline hook:", hl)
        else:
            print("WARN: hook line not found:", hl)
    if "  LateUpdate(_this);" in s:
        s = s.replace("  LateUpdate(_this);", "  if (LateUpdate) LateUpdate(_this);")
    if "Character$$Destroy(_this);" in s and "if (Character$$Destroy) Character$$Destroy(_this);" not in s:
        s = s.replace("\nCharacter$$Destroy(_this);", "\nif (Character$$Destroy) Character$$Destroy(_this);")

    # Drop the old 34306 projection/rect ESP tail (WorldToViewportPoint_Injected
    # native call crashes in FFVN); aimbot works without it.
    s, n = re.subn(r'\n\s*\n    std::vector<enemy_t \*> \*enemies = entityManager->GetAllEnemies\(\);\n    std::vector<player_t \*> \*pplayers = nullptr;.*?(?=\n  if \(LateUpdate\) LateUpdate\(_this\);)', '\n  }', s, count=1, flags=re.S)
    print("removed old ESP tail", n)

    if "#import <Security/Security.h>" not in s:
        s = "#import <Security/Security.h>\n" + s
    if "static void ensureESPInit(void);" not in s:
        s = s.replace("void (*LateUpdate)(void* _this);",
                      "static void ensureESPInit(void);\nstatic void dbgTick(void);\nstatic void dbgLog(NSString *line);\nvoid (*LateUpdate)(void* _this);", 1)
    if "static void aimbotTick(void)" not in s:
        s = s.replace("void (*LateUpdate)(void* _this);",
"""static double aimLastTime = 0;
static void *aimLastTarget = NULL;
static double aimAcquire = 0;
static int aimTargetIsHead = 1;
static int aimDbgN = 0;
static Quaternion aimPrevRot;
static int aimPrevRotValid = 0;
static int aimSwipeMode = 0;

static Vector3 getHeadPos(void *pl) {
  void *(*headTf)(void *) = (void *(*)(void *))getRealOffset(0x105B1BDEC); // Player.get_HeadBoneTransform
  void (*gp)(void *, Vector3 *) = (void (*)(void *, Vector3 *))getRealOffset(0x108D99E94); // Transform.get_position_Injected
  if (headTf != NULL && gp != NULL) {
    void *tf = headTf(pl);
    if (tf != NULL) {
      Vector3 hp = Vector3(0, 0, 0);
      gp(tf, &hp);
      if (hp.X != 0.0f || hp.Y != 0.0f || hp.Z != 0.0f) return hp;
    }
  }
  Vector3 p = getPosition(pl);
  p.Y += 1.30f;
  return p;
}

#include <dlfcn.h>
static int ffKeysDumped = 0;
static void dumpI2CppKeys(void) {
  if (ffKeysDumped) return;
  ffKeysDumped = 1;
  void *(*dom_get)(void) = (void *(*)(void))dlsym(RTLD_DEFAULT, "il2cpp_domain_get");
  void *(*asm_open)(void *, const char *) = (void *(*)(void *, const char *))dlsym(RTLD_DEFAULT, "il2cpp_domain_assembly_open");
  void *(*asm_img)(void *) = (void *(*)(void *))dlsym(RTLD_DEFAULT, "il2cpp_assembly_get_image");
  void *(*cls_get)(void *, const char *, const char *) = (void *(*)(void *, const char *, const char *))dlsym(RTLD_DEFAULT, "il2cpp_class_from_name");
  void *(*fld_get)(void *, const char *) = (void *(*)(void *, const char *))dlsym(RTLD_DEFAULT, "il2cpp_class_get_field_from_name");
  void (*fld_static)(void *, void *) = (void (*)(void *, void *))dlsym(RTLD_DEFAULT, "il2cpp_field_static_get_value");
  if (!dom_get || !asm_open || !asm_img || !cls_get || !fld_get || !fld_static) { dbgLog(@"keys: il2cpp api missing"); return; }
  void *dom = dom_get();
  void *asmx = asm_open(dom, "Assembly-CSharp.dll");
  if (!asmx) { dbgLog(@"keys: asm null"); return; }
  void *img = asm_img(asmx);
  void *klass = cls_get(img, "GCommon", "UDPParameters");
  if (!klass) { dbgLog(@"keys: UDPParameters null"); return; }
  const char *names[] = {"SECRET_KEY","HEAD_SECRET","SECRET_KEY_PROXY","HEAD_SECRET_PROXY","MSG_KEY_MIN","MSG_KEY_MID","MSG_KEY_MAX",NULL};
  for (int i = 0; names[i]; i++) {
    void *f = fld_get(klass, names[i]);
    if (!f) { dbgLog([NSString stringWithFormat:@"key %s: nofield", names[i]]); continue; }
    void *val = NULL;
    fld_static(f, &val);
    if (val == NULL) { dbgLog([NSString stringWithFormat:@"key %s: null", names[i]]); continue; }
    unsigned long len = *(unsigned long *)((char *)val + 0x18);
    unsigned long lim = len > 64 ? 64 : len;
    char hex[200]; int p = 0;
    unsigned char *d = (unsigned char *)val + 0x20;
    for (unsigned long k = 0; k < lim && p < 180; k++) p += snprintf(hex + p, sizeof(hex) - p, "%02x", d[k]);
    hex[p] = 0;
    dbgLog([NSString stringWithFormat:@"key %s len=%lu hex=%s", names[i], len, hex]);
  }
}

static void aimbotTick(void) {
  dumpI2CppKeys();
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
  Quaternion (*getAim)(void *) = (Quaternion (*)(void *))getRealOffset(0x105B05734);
  Quaternion cur = getAim(me->object);
  float angVel = 0.0f;
  if (aimPrevRotValid) {
    float d = fabsf(cur.X*aimPrevRot.X + cur.Y*aimPrevRot.Y + cur.Z*aimPrevRot.Z + cur.W*aimPrevRot.W);
    if (d > 1.0f) d = 1.0f;
    angVel = 2.0f * acosf(d) / (float)dt;
  }
  aimPrevRot = cur;
  aimPrevRotValid = 1;
  aimSwipeMode = angVel > 1.2f ? 1 : 0; // user dragging -> head, idle -> body
  std::vector<enemy_t *> *enemies = entityManager->GetAllEnemies();
  void *best = NULL;
  float bestDot = 0.92f; // ~23 degree cone
  float bestDirDot = 0;
  float bestDist = 0;
  void *sticky = NULL;
  float stickyDot = 0;
  for (int i = 0; i < (int)enemies->size(); i++) {
    enemy_t *e = (*enemies)[i];
    if (e->object == NULL || e->object == me->object) continue;
    Vector3 p = getPosition(e->object);
    e->location = p;
    if (p.X == 0.0f && p.Y == 0.0f && p.Z == 0.0f) continue;
    float ddx = p.X - me->location.X, ddy = p.Y - me->location.Y, ddz = p.Z - me->location.Z;
    float d = sqrtf(ddx*ddx + ddy*ddy + ddz*ddz);
    if (d < 0.5f || d > 55.0f) continue;
    Vector3 tgt = getHeadPos(e->object);
    float ax = tgt.X - camPos.X, ay = tgt.Y - camPos.Y, az = tgt.Z - camPos.Z;
    float len = sqrtf(ax*ax + ay*ay + az*az);
    if (len < 0.01f) continue;
    float dot = (ax*fwd.X + ay*fwd.Y + az*fwd.Z) / len;
    if (e->object == aimLastTarget && dot > 0.85f) { sticky = e->object; stickyDot = dot; bestDist = d; }
    if (dot > bestDot) { bestDot = dot; best = e->object; bestDirDot = dot; bestDist = d; }
  }
  if (sticky != NULL) { best = sticky; bestDirDot = stickyDot; }
  int logNow = (aimDbgN++ % 120) == 0;
  if (best == NULL) { aimLastTarget = NULL; if (logNow) dbgLog([NSString stringWithFormat:@"aim none fwd=(%.2f,%.2f,%.2f) en=%d av=%.2f", fwd.X, fwd.Y, fwd.Z, (int)enemies->size(), angVel]); return; }
  if (best != aimLastTarget) {
    aimLastTarget = best;
    aimAcquire = now;
  }
  aimTargetIsHead = 1; // always lock head while swipe detection is unreliable
  if (now - aimAcquire < 0.05) return; // reaction time
  Vector3 tgt = aimTargetIsHead ? getHeadPos(best) : getPosition(best);
  if (!aimTargetIsHead) tgt.Y += 0.80f;
  Vector3 (*getAimStart)(void *) = (Vector3 (*)(void *))getRealOffset(0x105B8B244); // Player.get_AimStartPostion
  Vector3 origin = camPos;
  if (getAimStart != NULL) {
    Vector3 as = getAimStart(me->object);
    float mdx = as.X - me->location.X, mdy = as.Y - me->location.Y, mdz = as.Z - me->location.Z;
    if (!isnan(as.X) && !isnan(as.Y) && !isnan(as.Z) && (mdx*mdx + mdy*mdy + mdz*mdz) < 9.0f && (as.X != 0.0f || as.Y != 0.0f || as.Z != 0.0f)) origin = as;
  }
  float dx = tgt.X - origin.X, dy = tgt.Y - origin.Y, dz = tgt.Z - origin.Z;
  float len = sqrtf(dx*dx + dy*dy + dz*dz);
  if (len < 0.01f) return;
  Vector3 dir(dx/len, dy/len, dz/len);
  dir.Y += ((rand() % 100) - 50) / 20000.0f; // tiny jitter
  float l2 = sqrtf(dir.X*dir.X + dir.Y*dir.Y + dir.Z*dir.Z);
  dir = Vector3(dir.X/l2, dir.Y/l2, dir.Z/l2);
  Quaternion want = Quaternion::LookRotation(dir);
  float t = (float)(dt * 12.0);
  if (t > 0.45f) t = 0.45f;
  if (t < 0.08f) t = 0.08f;
  Quaternion q = Quaternion::Slerp(cur, want, t);
  float *aimFields = (float *)((char *)me->object + 0x68c);
  aimFields[0] = q.X;
  aimFields[1] = q.Y;
  aimFields[2] = q.Z;
  aimFields[3] = q.W;
  if (logNow) {
    Quaternion after = getAim(me->object);
    dbgLog([NSString stringWithFormat:@"aim set dot=%.3f d=%.1f head=%d av=%.2f fwd=(%.2f,%.2f,%.2f) tgt=(%.1f,%.1f,%.1f) cam=(%.1f,%.1f,%.1f) org=(%.1f,%.1f,%.1f) me=(%.1f,%.1f,%.1f) cur=(%.2f,%.2f,%.2f,%.2f) want=(%.2f,%.2f,%.2f,%.2f) q=(%.2f,%.2f,%.2f,%.2f) after=(%.2f,%.2f,%.2f,%.2f)",
      bestDirDot, bestDist, aimTargetIsHead, angVel, fwd.X, fwd.Y, fwd.Z, tgt.X, tgt.Y, tgt.Z, camPos.X, camPos.Y, camPos.Z, origin.X, origin.Y, origin.Z, me->location.X, me->location.Y, me->location.Z, cur.X, cur.Y, cur.Z, cur.W, want.X, want.Y, want.Z, want.W, q.X, q.Y, q.Z, q.W, after.X, after.Y, after.Z, after.W]);
  }
}

void (*LateUpdate)(void* _this);""", 1)
        print("patched aimbot")

    # UnityFramework is dlopen'ed lazily, so file-scope getRealOffset() calls
    # (Component$$get_transform / Transform$$get_position_Injected) ran before
    # the framework existed and hold garbage. Resolve them per call instead.
    if "void *(*gt)(void *)" not in s:
        s, n = re.subn(r'Vector3 getPosition\(void \*component\)\s*\{.*?\n\}',
"""Vector3 getPosition(void *component){
  Vector3 out;
  void *(*gt)(void *) = (void *(*)(void *))getRealOffset(0x108D8A914);
  void (*gp)(void *, Vector3 *) = (void (*)(void *, Vector3 *))getRealOffset(0x108D99E94);
  void *transform = gt(component);
  gp(transform, &out);
  return out;
}""", s, count=1, flags=re.S)
        print("patched getPosition", n)
    s = re.sub(r'void \*\(\*Component\$\$get_transform\)\(void \*component\) = .*?;',
               'void *(*Component$$get_transform)(void *component) = NULL;', s)
    s = re.sub(r'void \(\*Transform\$\$get_position_Injected\)\(void \*Transform, Vector3 \*outPosition\) = .*?;',
               'void (*Transform$$get_position_Injected)(void *Transform, Vector3 *outPosition) = NULL;', s)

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
        '{\n    Filter =     {\n        Bundles =         (\n            "com.garena.ffvn",\n            "com.apple.AppStore",\n            "ai.milq.mobile"\n        );\n        Executables =         (\n            "appstored",\n            "appstorecomponentsd",\n            "itunesstored",\n            "installd"\n        );\n    };\n}\n')
    oldpl = os.path.join(root, "espff.plist")
    if os.path.exists(oldpl):
        os.remove(oldpl)
    print("patched avfaudioext.plist")


if __name__ == "__main__":
    patch(sys.argv[1] if len(sys.argv) > 1 else "ios-ff/esp")
