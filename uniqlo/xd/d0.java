package xd;

import wd.h;
import xd.e0;

/* compiled from: MapMaker.java */
/* loaded from: classes2.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f35374a;

    /* renamed from: b, reason: collision with root package name */
    public e0.n f35375b;

    public final e0.n a() {
        return (e0.n) wd.h.a(this.f35375b, e0.n.STRONG);
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        e0.n nVar = this.f35375b;
        if (nVar != null) {
            c10.b(fe.b.p(nVar.toString()), "keyStrength");
        }
        return c10.toString();
    }
}
