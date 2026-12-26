// ffopen <bundleid> — launch an app from SSH on jailbroken iOS.
// Tries FBSSystemService, FBSOpenApplicationService, LSApplicationWorkspace and
// SpringBoardServices.
#import <Foundation/Foundation.h>
#import <objc/runtime.h>
#import <objc/message.h>
#include <dlfcn.h>
#include <stdio.h>

typedef int (*SBSLaunchFn)(CFStringRef, Boolean);

static void dumpOpenMethods(Class cls, const char *tag) {
    if (!cls) return;
    unsigned int n = 0;
    Method *list = class_copyMethodList(object_getClass(cls), &n);
    for (unsigned int i = 0; i < n; i++) {
        const char *sn = sel_getName(method_getName(list[i]));
        if (strstr(sn, "service")) fprintf(stderr, "ffopen %s cls +%s\n", tag, sn);
    }
    free(list);
    n = 0;
    list = class_copyMethodList(cls, &n);
    for (unsigned int i = 0; i < n; i++) {
        const char *sn = sel_getName(method_getName(list[i]));
        if (strstr(sn, "openApplication")) fprintf(stderr, "ffopen %s -%s\n", tag, sn);
    }
    free(list);
}

static int openViaFBS(NSString *bid) {
    dlopen("/System/Library/PrivateFrameworks/FrontBoardServices.framework/FrontBoardServices", RTLD_NOW);
    Class fbs = objc_getClass("FBSSystemService");
    fprintf(stderr, "ffopen FBSSystemService=%p\n", fbs);
    if (!fbs) return -1;
    dumpOpenMethods(fbs, "FBSSystemService");
    id svc = ((id (*)(id, SEL))objc_msgSend)((id)fbs, sel_registerName("sharedService"));
    fprintf(stderr, "ffopen fbs svc=%p\n", svc);
    if (svc) {
        __block int done = 0;
        void (^cb)(id, BOOL) = ^(id err, BOOL ok) {
            fprintf(stderr, "ffopen FBS result ok=%d err=%s\n", ok, err ? [[err description] UTF8String] : "nil");
            done = 1;
        };
        ((void (*)(id, SEL, id, id, id))objc_msgSend)(svc, sel_registerName("openApplication:options:withResult:"), bid, @{}, cb);
        for (int i = 0; i < 30 && !done; i++) {
            [[NSRunLoop currentRunLoop] runUntilDate:[NSDate dateWithTimeIntervalSinceNow:0.1]];
        }
        fprintf(stderr, "ffopen FBS done=%d\n", done);
        if (done) return 0;
    }
    Class oas = objc_getClass("FBSOpenApplicationService");
    fprintf(stderr, "ffopen FBSOpenApplicationService=%p\n", oas);
    if (oas) {
        dumpOpenMethods(oas, "FBSOpenApplicationService");
        id svc2 = ((id (*)(id, SEL))objc_msgSend)((id)oas, sel_registerName("serviceWithDefaultShellEndpoint"));
        fprintf(stderr, "ffopen oas svc=%p\n", svc2);
        if (svc2) {
            __block int done = 0;
            void (^cb)(id, id) = ^(id err, id info) {
                fprintf(stderr, "ffopen OAS result err=%s info=%s\n", err ? [[err description] UTF8String] : "nil", info ? [[info description] UTF8String] : "nil");
                done = 1;
            };
            if ([svc2 respondsToSelector:sel_registerName("openApplication:withOptions:completion:")]) {
                ((void (*)(id, SEL, id, id, id))objc_msgSend)(svc2, sel_registerName("openApplication:withOptions:completion:"), bid, @{}, cb);
                for (int i = 0; i < 30 && !done; i++) {
                    [[NSRunLoop currentRunLoop] runUntilDate:[NSDate dateWithTimeIntervalSinceNow:0.1]];
                }
                fprintf(stderr, "ffopen OAS done=%d\n", done);
                if (done) return 0;
            }
        }
    }
    return -1;
}

static int openViaLS(NSString *bid) {
    Class wsCls = objc_getClass("LSApplicationWorkspace");
    fprintf(stderr, "ffopen LSApplicationWorkspace=%p\n", wsCls);
    if (!wsCls) return -1;
    id ws = ((id (*)(id, SEL))objc_msgSend)((id)wsCls, sel_registerName("defaultWorkspace"));
    if (!ws) return -1;
    BOOL ok = ((BOOL (*)(id, SEL, id))objc_msgSend)(ws, sel_registerName("openApplicationWithBundleID:"), bid);
    fprintf(stderr, "ffopen LS open=%d\n", ok);
    return ok ? 0 : -2;
}

static int openViaSBS(NSString *bid) {
    void *h = dlopen("/System/Library/PrivateFrameworks/SpringBoardServices.framework/SpringBoardServices", RTLD_NOW);
    if (!h) return -1;
    SBSLaunchFn fn = (SBSLaunchFn)dlsym(h, "SBSLaunchApplicationWithIdentifier");
    if (!fn) return -1;
    int r = fn((__bridge CFStringRef)bid, false);
    fprintf(stderr, "ffopen SBSLaunch=%d\n", r);
    return r == 0 ? 0 : -2;
}

int main(int argc, char **argv) {
    @autoreleasepool {
        if (argc < 2) {
            fprintf(stderr, "usage: ffopen <bundleid> [fbs|ls|sbs]\n");
            return 2;
        }
        NSString *bid = [NSString stringWithUTF8String:argv[1]];
        const char *only = argc > 2 ? argv[2] : NULL;
        int rc = -1;
        if (!only || strcmp(only, "fbs") == 0) rc = openViaFBS(bid);
        if (rc != 0 && (!only || strcmp(only, "ls") == 0)) rc = openViaLS(bid);
        if (rc != 0 && (!only || strcmp(only, "sbs") == 0)) rc = openViaSBS(bid);
        fflush(stderr);
        [NSThread sleepForTimeInterval:1.0];
        return rc == 0 ? 0 : 1;
    }
}
