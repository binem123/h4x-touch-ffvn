// ffopen <bundleid> — launch an app from SSH on jailbroken iOS.
// Tries SpringBoardServices SBSLaunchApplicationWithIdentifier first, then
// LSApplicationWorkspace openApplicationWithBundleID.
#import <Foundation/Foundation.h>
#import <objc/runtime.h>
#import <objc/message.h>
#include <dlfcn.h>
#include <stdio.h>

typedef int (*SBSLaunchFn)(CFStringRef, Boolean);
typedef int (*SBSLaunchFWDFn)(CFStringRef, CFDictionaryRef, Boolean);

int main(int argc, char **argv) {
    @autoreleasepool {
        if (argc < 2) {
            fprintf(stderr, "usage: ffopen <bundleid>\n");
            return 2;
        }
        NSString *bid = [NSString stringWithUTF8String:argv[1]];
        int rc = 0;

        void *h = dlopen("/System/Library/PrivateFrameworks/SpringBoardServices.framework/SpringBoardServices", RTLD_NOW);
        fprintf(stderr, "ffopen dlopen=%p err=%s\n", h, dlerror());
        if (h) {
            SBSLaunchFn fn = (SBSLaunchFn)dlsym(h, "SBSLaunchApplicationWithIdentifier");
            fprintf(stderr, "ffopen SBSLaunchApplicationWithIdentifier=%p\n", fn);
            if (fn) {
                int r = fn((__bridge CFStringRef)bid, false);
                fprintf(stderr, "ffopen SBSLaunch=%d\n", r);
                rc = r;
            }
        }

        Class wsCls = objc_getClass("LSApplicationWorkspace");
        fprintf(stderr, "ffopen LSApplicationWorkspace=%p\n", wsCls);
        if (wsCls) {
            id ws = ((id (*)(id, SEL))objc_msgSend)((id)wsCls, sel_registerName("defaultWorkspace"));
            fprintf(stderr, "ffopen ws=%p\n", ws);
            if (ws) {
                BOOL ok = ((BOOL (*)(id, SEL, id))objc_msgSend)(ws, sel_registerName("openApplicationWithBundleID:"), bid);
                fprintf(stderr, "ffopen open=%d\n", ok);
            }
        }
        fflush(stderr);
        [NSThread sleepForTimeInterval:1.0];
        return rc;
    }
}
