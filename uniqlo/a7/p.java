package a7;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: TargetTracker.java */
/* loaded from: classes.dex */
public final class p implements i {

    /* renamed from: a, reason: collision with root package name */
    public final Set<e7.h<?>> f384a = Collections.newSetFromMap(new WeakHashMap());

    @Override // a7.i
    public final void a() {
        Iterator it = h7.k.d(this.f384a).iterator();
        while (it.hasNext()) {
            ((e7.h) it.next()).a();
        }
    }

    @Override // a7.i
    public final void c() {
        Iterator it = h7.k.d(this.f384a).iterator();
        while (it.hasNext()) {
            ((e7.h) it.next()).c();
        }
    }

    @Override // a7.i
    public final void g() {
        Iterator it = h7.k.d(this.f384a).iterator();
        while (it.hasNext()) {
            ((e7.h) it.next()).g();
        }
    }
}
