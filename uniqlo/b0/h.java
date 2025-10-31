package b0;

import a0.e;
import a0.g;
import b0.b;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: Direct.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final b.a f6360a = new b.a();

    public static boolean a(a0.g gVar) {
        a0.h hVar;
        boolean z10;
        boolean z11;
        g.b bVar;
        g.b bVar2;
        g.b[] bVarArr = gVar.V;
        g.b bVar3 = bVarArr[0];
        g.b bVar4 = bVarArr[1];
        a0.g gVar2 = gVar.W;
        if (gVar2 != null) {
            hVar = (a0.h) gVar2;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            g.b bVar5 = hVar.V[0];
            g.b bVar6 = g.b.FIXED;
        }
        if (hVar != null) {
            g.b bVar7 = hVar.V[1];
            g.b bVar8 = g.b.FIXED;
        }
        g.b bVar9 = g.b.FIXED;
        if (bVar3 != bVar9 && !gVar.B() && bVar3 != g.b.WRAP_CONTENT && ((bVar3 != (bVar2 = g.b.MATCH_CONSTRAINT) || gVar.f66s != 0 || gVar.Z != 0.0f || !gVar.u(0)) && (bVar3 != bVar2 || gVar.f66s != 1 || !gVar.v(0, gVar.r())))) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (bVar4 != bVar9 && !gVar.C() && bVar4 != g.b.WRAP_CONTENT && ((bVar4 != (bVar = g.b.MATCH_CONSTRAINT) || gVar.f67t != 0 || gVar.Z != 0.0f || !gVar.u(1)) && (bVar4 != bVar || gVar.f67t != 1 || !gVar.v(1, gVar.l())))) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (gVar.Z > 0.0f && (z10 || z11)) {
            return true;
        }
        if (!z10 || !z11) {
            return false;
        }
        return true;
    }

    public static void b(int i10, a0.g gVar, b.InterfaceC0069b interfaceC0069b, boolean z10) {
        boolean z11;
        a0.e eVar;
        a0.e eVar2;
        char c10;
        a0.e eVar3;
        a0.e eVar4;
        if (gVar.f56n) {
            return;
        }
        if (!(gVar instanceof a0.h) && gVar.A() && a(gVar)) {
            a0.h.V(gVar, interfaceC0069b, new b.a());
        }
        a0.e j10 = gVar.j(e.b.LEFT);
        a0.e j11 = gVar.j(e.b.RIGHT);
        int d5 = j10.d();
        int d10 = j11.d();
        HashSet<a0.e> hashSet = j10.f24a;
        char c11 = 0;
        if (hashSet != null && j10.f26c) {
            Iterator<a0.e> it = hashSet.iterator();
            while (it.hasNext()) {
                a0.e next = it.next();
                a0.g gVar2 = next.f27d;
                int i11 = i10 + 1;
                boolean a10 = a(gVar2);
                if (gVar2.A() && a10) {
                    a0.h.V(gVar2, interfaceC0069b, new b.a());
                }
                a0.e eVar5 = gVar2.K;
                a0.e eVar6 = gVar2.M;
                if ((next == eVar5 && (eVar4 = eVar6.f29f) != null && eVar4.f26c) || (next == eVar6 && (eVar3 = eVar5.f29f) != null && eVar3.f26c)) {
                    c10 = 1;
                } else {
                    c10 = c11;
                }
                g.b bVar = gVar2.V[c11];
                g.b bVar2 = g.b.MATCH_CONSTRAINT;
                if (bVar == bVar2 && !a10) {
                    if (bVar == bVar2 && gVar2.f69w >= 0 && gVar2.f68v >= 0 && ((gVar2.f49j0 == 8 || (gVar2.f66s == 0 && gVar2.Z == 0.0f)) && !gVar2.y() && !gVar2.H && c10 != 0 && !gVar2.y())) {
                        d(i11, gVar, interfaceC0069b, gVar2, z10);
                    }
                } else if (!gVar2.A()) {
                    if (next == eVar5 && eVar6.f29f == null) {
                        int e10 = eVar5.e() + d5;
                        gVar2.J(e10, gVar2.r() + e10);
                        b(i11, gVar2, interfaceC0069b, z10);
                    } else if (next == eVar6 && eVar5.f29f == null) {
                        int e11 = d5 - eVar6.e();
                        gVar2.J(e11 - gVar2.r(), e11);
                        b(i11, gVar2, interfaceC0069b, z10);
                    } else if (c10 != 0 && !gVar2.y()) {
                        c(i11, gVar2, interfaceC0069b, z10);
                    }
                }
                c11 = 0;
            }
        }
        if (gVar instanceof a0.j) {
            return;
        }
        HashSet<a0.e> hashSet2 = j11.f24a;
        if (hashSet2 != null && j11.f26c) {
            Iterator<a0.e> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                a0.e next2 = it2.next();
                a0.g gVar3 = next2.f27d;
                int i12 = i10 + 1;
                boolean a11 = a(gVar3);
                if (gVar3.A() && a11) {
                    a0.h.V(gVar3, interfaceC0069b, new b.a());
                }
                a0.e eVar7 = gVar3.K;
                a0.e eVar8 = gVar3.M;
                if ((next2 == eVar7 && (eVar2 = eVar8.f29f) != null && eVar2.f26c) || (next2 == eVar8 && (eVar = eVar7.f29f) != null && eVar.f26c)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                g.b bVar3 = gVar3.V[0];
                g.b bVar4 = g.b.MATCH_CONSTRAINT;
                if (bVar3 == bVar4 && !a11) {
                    if (bVar3 == bVar4 && gVar3.f69w >= 0 && gVar3.f68v >= 0) {
                        if (gVar3.f49j0 != 8) {
                            if (gVar3.f66s == 0) {
                                if (gVar3.Z == 0.0f) {
                                }
                            }
                        }
                        if (!gVar3.y() && !gVar3.H && z11 && !gVar3.y()) {
                            d(i12, gVar, interfaceC0069b, gVar3, z10);
                        }
                    }
                } else if (!gVar3.A()) {
                    if (next2 == eVar7 && eVar8.f29f == null) {
                        int e12 = eVar7.e() + d10;
                        gVar3.J(e12, gVar3.r() + e12);
                        b(i12, gVar3, interfaceC0069b, z10);
                    } else if (next2 == eVar8 && eVar7.f29f == null) {
                        int e13 = d10 - eVar8.e();
                        gVar3.J(e13 - gVar3.r(), e13);
                        b(i12, gVar3, interfaceC0069b, z10);
                    } else if (z11 && !gVar3.y()) {
                        c(i12, gVar3, interfaceC0069b, z10);
                    }
                }
            }
        }
        gVar.f56n = true;
    }

    public static void c(int i10, a0.g gVar, b.InterfaceC0069b interfaceC0069b, boolean z10) {
        float f10;
        float f11 = gVar.g0;
        a0.e eVar = gVar.K;
        int d5 = eVar.f29f.d();
        a0.e eVar2 = gVar.M;
        int d10 = eVar2.f29f.d();
        int e10 = eVar.e() + d5;
        int e11 = d10 - eVar2.e();
        if (d5 == d10) {
            f11 = 0.5f;
        } else {
            d5 = e10;
            d10 = e11;
        }
        int r10 = gVar.r();
        int i11 = (d10 - d5) - r10;
        if (d5 > d10) {
            i11 = (d5 - d10) - r10;
        }
        if (i11 > 0) {
            f10 = (f11 * i11) + 0.5f;
        } else {
            f10 = f11 * i11;
        }
        int i12 = ((int) f10) + d5;
        int i13 = i12 + r10;
        if (d5 > d10) {
            i13 = i12 - r10;
        }
        gVar.J(i12, i13);
        b(i10 + 1, gVar, interfaceC0069b, z10);
    }

    public static void d(int i10, a0.g gVar, b.InterfaceC0069b interfaceC0069b, a0.g gVar2, boolean z10) {
        int r10;
        float f10 = gVar2.g0;
        a0.e eVar = gVar2.K;
        int e10 = eVar.e() + eVar.f29f.d();
        a0.e eVar2 = gVar2.M;
        int d5 = eVar2.f29f.d() - eVar2.e();
        if (d5 >= e10) {
            int r11 = gVar2.r();
            if (gVar2.f49j0 != 8) {
                int i11 = gVar2.f66s;
                if (i11 == 2) {
                    if (gVar instanceof a0.h) {
                        r10 = gVar.r();
                    } else {
                        r10 = gVar.W.r();
                    }
                    r11 = (int) (gVar2.g0 * 0.5f * r10);
                } else if (i11 == 0) {
                    r11 = d5 - e10;
                }
                r11 = Math.max(gVar2.f68v, r11);
                int i12 = gVar2.f69w;
                if (i12 > 0) {
                    r11 = Math.min(i12, r11);
                }
            }
            int i13 = e10 + ((int) ((f10 * ((d5 - e10) - r11)) + 0.5f));
            gVar2.J(i13, r11 + i13);
            b(i10 + 1, gVar2, interfaceC0069b, z10);
        }
    }

    public static void e(int i10, a0.g gVar, b.InterfaceC0069b interfaceC0069b) {
        float f10;
        float f11 = gVar.f45h0;
        a0.e eVar = gVar.L;
        int d5 = eVar.f29f.d();
        a0.e eVar2 = gVar.N;
        int d10 = eVar2.f29f.d();
        int e10 = eVar.e() + d5;
        int e11 = d10 - eVar2.e();
        if (d5 == d10) {
            f11 = 0.5f;
        } else {
            d5 = e10;
            d10 = e11;
        }
        int l10 = gVar.l();
        int i11 = (d10 - d5) - l10;
        if (d5 > d10) {
            i11 = (d5 - d10) - l10;
        }
        if (i11 > 0) {
            f10 = (f11 * i11) + 0.5f;
        } else {
            f10 = f11 * i11;
        }
        int i12 = (int) f10;
        int i13 = d5 + i12;
        int i14 = i13 + l10;
        if (d5 > d10) {
            i13 = d5 - i12;
            i14 = i13 - l10;
        }
        gVar.K(i13, i14);
        g(i10 + 1, gVar, interfaceC0069b);
    }

    public static void f(int i10, a0.g gVar, b.InterfaceC0069b interfaceC0069b, a0.g gVar2) {
        int l10;
        float f10 = gVar2.f45h0;
        a0.e eVar = gVar2.L;
        int e10 = eVar.e() + eVar.f29f.d();
        a0.e eVar2 = gVar2.N;
        int d5 = eVar2.f29f.d() - eVar2.e();
        if (d5 >= e10) {
            int l11 = gVar2.l();
            if (gVar2.f49j0 != 8) {
                int i11 = gVar2.f67t;
                if (i11 == 2) {
                    if (gVar instanceof a0.h) {
                        l10 = gVar.l();
                    } else {
                        l10 = gVar.W.l();
                    }
                    l11 = (int) (f10 * 0.5f * l10);
                } else if (i11 == 0) {
                    l11 = d5 - e10;
                }
                l11 = Math.max(gVar2.f71y, l11);
                int i12 = gVar2.f72z;
                if (i12 > 0) {
                    l11 = Math.min(i12, l11);
                }
            }
            int i13 = e10 + ((int) ((f10 * ((d5 - e10) - l11)) + 0.5f));
            gVar2.K(i13, l11 + i13);
            g(i10 + 1, gVar2, interfaceC0069b);
        }
    }

    public static void g(int i10, a0.g gVar, b.InterfaceC0069b interfaceC0069b) {
        a0.e eVar;
        boolean z10;
        a0.e eVar2;
        a0.e eVar3;
        char c10;
        a0.e eVar4;
        a0.e eVar5;
        if (gVar.f58o) {
            return;
        }
        if (!(gVar instanceof a0.h) && gVar.A() && a(gVar)) {
            a0.h.V(gVar, interfaceC0069b, new b.a());
        }
        a0.e j10 = gVar.j(e.b.TOP);
        a0.e j11 = gVar.j(e.b.BOTTOM);
        int d5 = j10.d();
        int d10 = j11.d();
        HashSet<a0.e> hashSet = j10.f24a;
        char c11 = 1;
        if (hashSet != null && j10.f26c) {
            Iterator<a0.e> it = hashSet.iterator();
            while (it.hasNext()) {
                a0.e next = it.next();
                a0.g gVar2 = next.f27d;
                int i11 = i10 + 1;
                boolean a10 = a(gVar2);
                if (gVar2.A() && a10) {
                    a0.h.V(gVar2, interfaceC0069b, new b.a());
                }
                a0.e eVar6 = gVar2.L;
                a0.e eVar7 = gVar2.N;
                if ((next == eVar6 && (eVar5 = eVar7.f29f) != null && eVar5.f26c) || (next == eVar7 && (eVar4 = eVar6.f29f) != null && eVar4.f26c)) {
                    c10 = c11;
                } else {
                    c10 = 0;
                }
                g.b bVar = gVar2.V[c11];
                g.b bVar2 = g.b.MATCH_CONSTRAINT;
                if (bVar == bVar2 && !a10) {
                    if (bVar == bVar2 && gVar2.f72z >= 0 && gVar2.f71y >= 0 && ((gVar2.f49j0 == 8 || (gVar2.f67t == 0 && gVar2.Z == 0.0f)) && !gVar2.z() && !gVar2.H && c10 != 0 && !gVar2.z())) {
                        f(i11, gVar, interfaceC0069b, gVar2);
                    }
                } else if (!gVar2.A()) {
                    if (next == eVar6 && eVar7.f29f == null) {
                        int e10 = eVar6.e() + d5;
                        gVar2.K(e10, gVar2.l() + e10);
                        g(i11, gVar2, interfaceC0069b);
                    } else if (next == eVar7 && eVar6.f29f == null) {
                        int e11 = d5 - eVar7.e();
                        gVar2.K(e11 - gVar2.l(), e11);
                        g(i11, gVar2, interfaceC0069b);
                    } else if (c10 != 0 && !gVar2.z()) {
                        e(i11, gVar2, interfaceC0069b);
                    }
                }
                c11 = 1;
            }
        }
        if (gVar instanceof a0.j) {
            return;
        }
        HashSet<a0.e> hashSet2 = j11.f24a;
        if (hashSet2 != null && j11.f26c) {
            Iterator<a0.e> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                a0.e next2 = it2.next();
                a0.g gVar3 = next2.f27d;
                int i12 = i10 + 1;
                boolean a11 = a(gVar3);
                if (gVar3.A() && a11) {
                    a0.h.V(gVar3, interfaceC0069b, new b.a());
                }
                a0.e eVar8 = gVar3.L;
                a0.e eVar9 = gVar3.N;
                if ((next2 == eVar8 && (eVar3 = eVar9.f29f) != null && eVar3.f26c) || (next2 == eVar9 && (eVar2 = eVar8.f29f) != null && eVar2.f26c)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                g.b bVar3 = gVar3.V[1];
                g.b bVar4 = g.b.MATCH_CONSTRAINT;
                if (bVar3 == bVar4 && !a11) {
                    if (bVar3 == bVar4 && gVar3.f72z >= 0 && gVar3.f71y >= 0) {
                        if (gVar3.f49j0 != 8) {
                            if (gVar3.f67t == 0) {
                                if (gVar3.Z == 0.0f) {
                                }
                            }
                        }
                        if (!gVar3.z() && !gVar3.H && z10 && !gVar3.z()) {
                            f(i12, gVar, interfaceC0069b, gVar3);
                        }
                    }
                } else if (!gVar3.A()) {
                    if (next2 == eVar8 && eVar9.f29f == null) {
                        int e12 = eVar8.e() + d10;
                        gVar3.K(e12, gVar3.l() + e12);
                        g(i12, gVar3, interfaceC0069b);
                    } else if (next2 == eVar9 && eVar8.f29f == null) {
                        int e13 = d10 - eVar9.e();
                        gVar3.K(e13 - gVar3.l(), e13);
                        g(i12, gVar3, interfaceC0069b);
                    } else if (z10 && !gVar3.z()) {
                        e(i12, gVar3, interfaceC0069b);
                    }
                }
            }
        }
        a0.e j12 = gVar.j(e.b.BASELINE);
        if (j12.f24a != null && j12.f26c) {
            int d11 = j12.d();
            Iterator<a0.e> it3 = j12.f24a.iterator();
            while (it3.hasNext()) {
                a0.e next3 = it3.next();
                a0.g gVar4 = next3.f27d;
                int i13 = i10 + 1;
                boolean a12 = a(gVar4);
                if (gVar4.A() && a12) {
                    a0.h.V(gVar4, interfaceC0069b, new b.a());
                }
                if (gVar4.V[1] != g.b.MATCH_CONSTRAINT || a12) {
                    if (!gVar4.A() && next3 == (eVar = gVar4.O)) {
                        int e14 = next3.e() + d11;
                        if (gVar4.F) {
                            int i14 = e14 - gVar4.f40d0;
                            int i15 = gVar4.Y + i14;
                            gVar4.f38c0 = i14;
                            gVar4.L.l(i14);
                            gVar4.N.l(i15);
                            eVar.l(e14);
                            gVar4.f54m = true;
                        }
                        g(i13, gVar4, interfaceC0069b);
                    }
                }
            }
        }
        gVar.f58o = true;
    }
}
