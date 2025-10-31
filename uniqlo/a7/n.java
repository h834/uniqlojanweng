package a7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: RequestTracker.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final Set<d7.b> f375a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f376b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public boolean f377c;

    public final boolean a(d7.b bVar) {
        boolean z10 = true;
        if (bVar == null) {
            return true;
        }
        boolean remove = this.f375a.remove(bVar);
        if (!this.f376b.remove(bVar) && !remove) {
            z10 = false;
        }
        if (z10) {
            bVar.clear();
        }
        return z10;
    }

    public final void b() {
        Iterator it = h7.k.d(this.f375a).iterator();
        while (it.hasNext()) {
            d7.b bVar = (d7.b) it.next();
            if (!bVar.e() && !bVar.c()) {
                bVar.clear();
                if (!this.f377c) {
                    bVar.d();
                } else {
                    this.f376b.add(bVar);
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{numRequests=");
        sb2.append(this.f375a.size());
        sb2.append(", isPaused=");
        return a0.f.m(sb2, this.f377c, "}");
    }
}
