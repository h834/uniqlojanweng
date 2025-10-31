package androidx.lifecycle;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewModelStore.kt */
/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3772a = new LinkedHashMap();

    public final void a() {
        for (p0 p0Var : this.f3772a.values()) {
            p0Var.f3753c = true;
            HashMap hashMap = p0Var.f3751a;
            if (hashMap != null) {
                synchronized (hashMap) {
                    Iterator it = p0Var.f3751a.values().iterator();
                    while (it.hasNext()) {
                        p0.q(it.next());
                    }
                }
            }
            LinkedHashSet linkedHashSet = p0Var.f3752b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    Iterator it2 = p0Var.f3752b.iterator();
                    while (it2.hasNext()) {
                        p0.q((Closeable) it2.next());
                    }
                }
                p0Var.f3752b.clear();
            }
            p0Var.r();
        }
        this.f3772a.clear();
    }
}
