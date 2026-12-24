package androidx.savedstate;

import android.os.Bundle;
import defpackage.cg0;
import defpackage.cw1;
import defpackage.fn0;
import defpackage.hr1;
import defpackage.jn0;
import defpackage.kr1;
import defpackage.lr1;
import defpackage.mn0;
import defpackage.oa1;
import defpackage.qa1;
import defpackage.xa;
import defpackage.yw1;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class Recreator implements jn0 {
    public final qa1 a;

    public Recreator(qa1 qa1Var) {
        this.a = qa1Var;
    }

    @Override // defpackage.jn0
    public final void g(mn0 mn0Var, fn0 fn0Var) {
        if (fn0Var != fn0.ON_CREATE) {
            cw1.f("Next event must be ON_CREATE");
            return;
        }
        mn0Var.d().f(this);
        qa1 qa1Var = this.a;
        Bundle bundleC = qa1Var.a().c("androidx.savedstate.Restarter");
        if (bundleC == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleC.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            cw1.t("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            return;
        }
        int size = stringArrayList.size();
        int i = 0;
        while (i < size) {
            String str = stringArrayList.get(i);
            i++;
            String str2 = str;
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str2, false, Recreator.class.getClassLoader()).asSubclass(oa1.class);
                clsAsSubclass.getClass();
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(null);
                        objNewInstance.getClass();
                        if (!(qa1Var instanceof lr1)) {
                            cw1.t("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                            return;
                        }
                        kr1 kr1VarC = ((lr1) qa1Var).c();
                        xa xaVarA = qa1Var.a();
                        kr1VarC.getClass();
                        LinkedHashMap linkedHashMap = kr1VarC.a;
                        for (String str3 : new HashSet(linkedHashMap.keySet())) {
                            str3.getClass();
                            hr1 hr1Var = (hr1) linkedHashMap.get(str3);
                            hr1Var.getClass();
                            cg0.f(hr1Var, xaVarA, qa1Var.d());
                        }
                        if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                            xaVarA.f();
                        }
                    } catch (Exception e) {
                        cw1.p(yw1.m("Failed to instantiate ", str2), e);
                        return;
                    }
                } catch (NoSuchMethodException e2) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                }
            } catch (ClassNotFoundException e3) {
                cw1.p(yw1.n("Class ", str2, " wasn't found"), e3);
                return;
            }
        }
    }
}
