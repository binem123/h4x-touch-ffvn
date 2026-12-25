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
    # Player.get_CurHP()
    "0x1030ACDDC": "0x105B93E38",
    # Transform.get_forward()
    "0x1041610D0": "0x108DAA85C",
    # Component.get_transform()
    "0x10411F080": "0x108D9AA20",
    # Transform.get_position_Injected()
    "0x104160870": "0x108DA9FA0",
    # Camera.get_main()
    "0x10411D678": "0x108D444B8",
    # Camera.WorldToViewportPoint_Injected()
    "0x10411CDC4": "0x108D43B44",
    # HOOK targets
    "0x1030A21BC": "0x105B7F950",  # COW.GamePlay.Player.LateUpdate
    "0x103077254": "0x105B2E6DC",  # COW.GamePlay.Player.OnOnDestroy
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
  {
    bool (*isLocal)(void *) = (bool (*)(void *))getRealOffset(0x105ADA6F0); // COW.GamePlay.Player.IsLocalPlayer()
    if (me != NULL && isLocal(_this)) {
      gLocalPlayer = _this;
      me->object = _this;
      me->location = getPosition(_this);
      return;
    }
  }
  entityManager->tryAddEnemy(_this);
  entityManager->updateEnemies(_this);"""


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


if __name__ == "__main__":
    patch(sys.argv[1] if len(sys.argv) > 1 else "ios-ff/esp")
