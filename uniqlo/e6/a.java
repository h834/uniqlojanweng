package e6;

import f6.c;
import java.util.ArrayList;

/* compiled from: AnimatablePathValueParser.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final c.a f12509a = c.a.a("k", "x", "y");

    public static t2.c a(f6.d dVar, u5.c cVar) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        if (dVar.s0() == c.b.BEGIN_ARRAY) {
            dVar.a();
            while (dVar.e0()) {
                if (dVar.s0() == c.b.BEGIN_OBJECT) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                arrayList.add(new x5.g(cVar, n.a(dVar, cVar, g6.g.c(), fe.b.f13768b, z10)));
            }
            dVar.C();
            o.b(arrayList);
        } else {
            arrayList.add(new h6.a(m.b(dVar, g6.g.c())));
        }
        return new t2.c(arrayList);
    }

    public static a6.h b(f6.d dVar, u5.c cVar) {
        dVar.h();
        t2.c cVar2 = null;
        a6.b bVar = null;
        boolean z10 = false;
        a6.b bVar2 = null;
        while (dVar.s0() != c.b.END_OBJECT) {
            int u02 = dVar.u0(f12509a);
            if (u02 != 0) {
                if (u02 != 1) {
                    if (u02 != 2) {
                        dVar.y0();
                        dVar.B0();
                    } else if (dVar.s0() == c.b.STRING) {
                        dVar.B0();
                        z10 = true;
                    } else {
                        bVar = nd.d.k(dVar, cVar, true);
                    }
                } else if (dVar.s0() == c.b.STRING) {
                    dVar.B0();
                    z10 = true;
                } else {
                    bVar2 = nd.d.k(dVar, cVar, true);
                }
            } else {
                cVar2 = a(dVar, cVar);
            }
        }
        dVar.M();
        if (z10) {
            cVar.a("Lottie doesn't support expressions.");
        }
        if (cVar2 != null) {
            return cVar2;
        }
        return new a6.f(bVar2, bVar);
    }
}
