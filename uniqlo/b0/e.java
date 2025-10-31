package b0;

import a0.g;
import androidx.constraintlayout.widget.ConstraintLayout;
import b0.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: DependencyGraph.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final a0.h f6341a;

    /* renamed from: d, reason: collision with root package name */
    public final a0.h f6344d;

    /* renamed from: f, reason: collision with root package name */
    public b.InterfaceC0069b f6346f;

    /* renamed from: g, reason: collision with root package name */
    public final b.a f6347g;
    public final ArrayList<m> h;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6342b = true;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6343c = true;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList<p> f6345e = new ArrayList<>();

    public e(a0.h hVar) {
        new ArrayList();
        this.f6346f = null;
        this.f6347g = new b.a();
        this.h = new ArrayList<>();
        this.f6341a = hVar;
        this.f6344d = hVar;
    }

    public final void a(f fVar, int i10, int i11, ArrayList arrayList, m mVar) {
        p pVar = fVar.f6351d;
        if (pVar.f6376c == null) {
            a0.h hVar = this.f6341a;
            if (pVar != hVar.f39d && pVar != hVar.f41e) {
                if (mVar == null) {
                    mVar = new m(pVar);
                    arrayList.add(mVar);
                }
                pVar.f6376c = mVar;
                mVar.f6364b.add(pVar);
                f fVar2 = pVar.h;
                Iterator it = fVar2.f6357k.iterator();
                while (it.hasNext()) {
                    d dVar = (d) it.next();
                    if (dVar instanceof f) {
                        a((f) dVar, i10, 0, arrayList, mVar);
                    }
                }
                f fVar3 = pVar.f6381i;
                Iterator it2 = fVar3.f6357k.iterator();
                while (it2.hasNext()) {
                    d dVar2 = (d) it2.next();
                    if (dVar2 instanceof f) {
                        a((f) dVar2, i10, 1, arrayList, mVar);
                    }
                }
                if (i10 == 1 && (pVar instanceof n)) {
                    Iterator it3 = ((n) pVar).f6365k.f6357k.iterator();
                    while (it3.hasNext()) {
                        d dVar3 = (d) it3.next();
                        if (dVar3 instanceof f) {
                            a((f) dVar3, i10, 2, arrayList, mVar);
                        }
                    }
                }
                Iterator it4 = fVar2.f6358l.iterator();
                while (it4.hasNext()) {
                    a((f) it4.next(), i10, 0, arrayList, mVar);
                }
                Iterator it5 = fVar3.f6358l.iterator();
                while (it5.hasNext()) {
                    a((f) it5.next(), i10, 1, arrayList, mVar);
                }
                if (i10 == 1 && (pVar instanceof n)) {
                    Iterator it6 = ((n) pVar).f6365k.f6358l.iterator();
                    while (it6.hasNext()) {
                        a((f) it6.next(), i10, 2, arrayList, mVar);
                    }
                }
            }
        }
    }

    public final void b(a0.h hVar) {
        int i10;
        g.b bVar;
        g.b bVar2;
        g.b bVar3;
        Iterator<a0.g> it = hVar.f119s0.iterator();
        while (it.hasNext()) {
            a0.g next = it.next();
            g.b[] bVarArr = next.V;
            g.b bVar4 = bVarArr[0];
            g.b bVar5 = bVarArr[1];
            if (next.f49j0 == 8) {
                next.f33a = true;
            } else {
                float f10 = next.f70x;
                if (f10 < 1.0f && bVar4 == g.b.MATCH_CONSTRAINT) {
                    next.f66s = 2;
                }
                float f11 = next.A;
                if (f11 < 1.0f && bVar5 == g.b.MATCH_CONSTRAINT) {
                    next.f67t = 2;
                }
                if (next.Z > 0.0f) {
                    g.b bVar6 = g.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar6 && (bVar5 == g.b.WRAP_CONTENT || bVar5 == g.b.FIXED)) {
                        next.f66s = 3;
                    } else if (bVar5 == bVar6 && (bVar4 == g.b.WRAP_CONTENT || bVar4 == g.b.FIXED)) {
                        next.f67t = 3;
                    } else if (bVar4 == bVar6 && bVar5 == bVar6) {
                        if (next.f66s == 0) {
                            next.f66s = 3;
                        }
                        if (next.f67t == 0) {
                            next.f67t = 3;
                        }
                    }
                }
                g.b bVar7 = g.b.MATCH_CONSTRAINT;
                a0.e eVar = next.M;
                a0.e eVar2 = next.K;
                if (bVar4 == bVar7 && next.f66s == 1 && (eVar2.f29f == null || eVar.f29f == null)) {
                    bVar4 = g.b.WRAP_CONTENT;
                }
                a0.e eVar3 = next.N;
                a0.e eVar4 = next.L;
                if (bVar5 == bVar7 && next.f67t == 1 && (eVar4.f29f == null || eVar3.f29f == null)) {
                    bVar5 = g.b.WRAP_CONTENT;
                }
                g.b bVar8 = bVar5;
                l lVar = next.f39d;
                lVar.f6377d = bVar4;
                int i11 = next.f66s;
                lVar.f6374a = i11;
                n nVar = next.f41e;
                nVar.f6377d = bVar8;
                int i12 = next.f67t;
                nVar.f6374a = i12;
                g.b bVar9 = g.b.MATCH_PARENT;
                if ((bVar4 != bVar9 && bVar4 != g.b.FIXED && bVar4 != g.b.WRAP_CONTENT) || (bVar8 != bVar9 && bVar8 != g.b.FIXED && bVar8 != g.b.WRAP_CONTENT)) {
                    g.b[] bVarArr2 = hVar.V;
                    a0.e[] eVarArr = next.S;
                    if (bVar4 == bVar7 && (bVar8 == (bVar3 = g.b.WRAP_CONTENT) || bVar8 == g.b.FIXED)) {
                        if (i11 == 3) {
                            if (bVar8 == bVar3) {
                                f(next, bVar3, 0, bVar3, 0);
                            }
                            int l10 = next.l();
                            int i13 = (int) ((l10 * next.Z) + 0.5f);
                            g.b bVar10 = g.b.FIXED;
                            f(next, bVar10, i13, bVar10, l10);
                            next.f39d.f6378e.d(next.r());
                            next.f41e.f6378e.d(next.l());
                            next.f33a = true;
                        } else if (i11 == 1) {
                            f(next, bVar3, 0, bVar8, 0);
                            next.f39d.f6378e.f6359m = next.r();
                        } else {
                            bVar = bVar8;
                            if (i11 == 2) {
                                g.b bVar11 = bVarArr2[0];
                                g.b bVar12 = g.b.FIXED;
                                if (bVar11 == bVar12 || bVar11 == bVar9) {
                                    f(next, bVar12, (int) ((f10 * hVar.r()) + 0.5f), bVar, next.l());
                                    next.f39d.f6378e.d(next.r());
                                    next.f41e.f6378e.d(next.l());
                                    next.f33a = true;
                                }
                            } else if (eVarArr[0].f29f == null || eVarArr[1].f29f == null) {
                                f(next, bVar3, 0, bVar, 0);
                                next.f39d.f6378e.d(next.r());
                                next.f41e.f6378e.d(next.l());
                                next.f33a = true;
                            }
                        }
                    } else {
                        bVar = bVar8;
                    }
                    if (bVar == bVar7 && (bVar4 == (bVar2 = g.b.WRAP_CONTENT) || bVar4 == g.b.FIXED)) {
                        if (i12 == 3) {
                            if (bVar4 == bVar2) {
                                f(next, bVar2, 0, bVar2, 0);
                            }
                            int r10 = next.r();
                            float f12 = next.Z;
                            if (next.f34a0 == -1) {
                                f12 = 1.0f / f12;
                            }
                            g.b bVar13 = g.b.FIXED;
                            f(next, bVar13, r10, bVar13, (int) ((r10 * f12) + 0.5f));
                            next.f39d.f6378e.d(next.r());
                            next.f41e.f6378e.d(next.l());
                            next.f33a = true;
                        } else if (i12 == 1) {
                            f(next, bVar4, 0, bVar2, 0);
                            next.f41e.f6378e.f6359m = next.l();
                        } else if (i12 == 2) {
                            g.b bVar14 = bVarArr2[1];
                            g.b bVar15 = g.b.FIXED;
                            if (bVar14 == bVar15 || bVar14 == bVar9) {
                                f(next, bVar4, next.r(), bVar15, (int) ((f11 * hVar.l()) + 0.5f));
                                next.f39d.f6378e.d(next.r());
                                next.f41e.f6378e.d(next.l());
                                next.f33a = true;
                            }
                        } else if (eVarArr[2].f29f == null || eVarArr[3].f29f == null) {
                            f(next, bVar2, 0, bVar, 0);
                            next.f39d.f6378e.d(next.r());
                            next.f41e.f6378e.d(next.l());
                            next.f33a = true;
                        }
                    }
                    if (bVar4 == bVar7 && bVar == bVar7) {
                        if (i11 != 1 && i12 != 1) {
                            if (i12 == 2 && i11 == 2) {
                                g.b bVar16 = bVarArr2[0];
                                g.b bVar17 = g.b.FIXED;
                                if (bVar16 == bVar17 && bVarArr2[1] == bVar17) {
                                    f(next, bVar17, (int) ((f10 * hVar.r()) + 0.5f), bVar17, (int) ((f11 * hVar.l()) + 0.5f));
                                    next.f39d.f6378e.d(next.r());
                                    next.f41e.f6378e.d(next.l());
                                    next.f33a = true;
                                }
                            }
                        } else {
                            g.b bVar18 = g.b.WRAP_CONTENT;
                            f(next, bVar18, 0, bVar18, 0);
                            next.f39d.f6378e.f6359m = next.r();
                            next.f41e.f6378e.f6359m = next.l();
                        }
                    }
                } else {
                    int r11 = next.r();
                    if (bVar4 == bVar9) {
                        r11 = (hVar.r() - eVar2.f30g) - eVar.f30g;
                        bVar4 = g.b.FIXED;
                    }
                    int l11 = next.l();
                    if (bVar8 == bVar9) {
                        int l12 = (hVar.l() - eVar4.f30g) - eVar3.f30g;
                        bVar8 = g.b.FIXED;
                        i10 = l12;
                    } else {
                        i10 = l11;
                    }
                    f(next, bVar4, r11, bVar8, i10);
                    next.f39d.f6378e.d(next.r());
                    next.f41e.f6378e.d(next.l());
                    next.f33a = true;
                }
            }
        }
    }

    public final void c() {
        ArrayList<p> arrayList = this.f6345e;
        arrayList.clear();
        a0.h hVar = this.f6344d;
        hVar.f39d.f();
        hVar.f41e.f();
        arrayList.add(hVar.f39d);
        arrayList.add(hVar.f41e);
        Iterator<a0.g> it = hVar.f119s0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            a0.g next = it.next();
            if (next instanceof a0.j) {
                arrayList.add(new j(next));
            } else {
                if (next.y()) {
                    if (next.f35b == null) {
                        next.f35b = new c(0, next);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f35b);
                } else {
                    arrayList.add(next.f39d);
                }
                if (next.z()) {
                    if (next.f37c == null) {
                        next.f37c = new c(1, next);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f37c);
                } else {
                    arrayList.add(next.f41e);
                }
                if (next instanceof a0.l) {
                    arrayList.add(new k(next));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().f();
        }
        Iterator<p> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            p next2 = it3.next();
            if (next2.f6375b != hVar) {
                next2.d();
            }
        }
        ArrayList<m> arrayList2 = this.h;
        arrayList2.clear();
        a0.h hVar2 = this.f6341a;
        e(hVar2.f39d, 0, arrayList2);
        e(hVar2.f41e, 1, arrayList2);
        this.f6342b = false;
    }

    public final int d(a0.h hVar, int i10) {
        long j10;
        ArrayList<m> arrayList;
        int i11;
        p pVar;
        p pVar2;
        long max;
        float f10;
        long j11;
        a0.h hVar2 = hVar;
        int i12 = i10;
        ArrayList<m> arrayList2 = this.h;
        int size = arrayList2.size();
        int i13 = 0;
        long j12 = 0;
        while (i13 < size) {
            p pVar3 = arrayList2.get(i13).f6363a;
            if (!(pVar3 instanceof c) ? !(i12 != 0 ? (pVar3 instanceof n) : (pVar3 instanceof l)) : ((c) pVar3).f6379f != i12) {
                j10 = 0;
                arrayList = arrayList2;
                i11 = size;
            } else {
                if (i12 == 0) {
                    pVar = hVar2.f39d;
                } else {
                    pVar = hVar2.f41e;
                }
                f fVar = pVar.h;
                if (i12 == 0) {
                    pVar2 = hVar2.f39d;
                } else {
                    pVar2 = hVar2.f41e;
                }
                f fVar2 = pVar2.f6381i;
                boolean contains = pVar3.h.f6358l.contains(fVar);
                f fVar3 = pVar3.f6381i;
                boolean contains2 = fVar3.f6358l.contains(fVar2);
                long j13 = pVar3.j();
                f fVar4 = pVar3.h;
                if (contains && contains2) {
                    long b9 = m.b(fVar4, 0L);
                    long a10 = m.a(fVar3, 0L);
                    long j14 = b9 - j13;
                    int i14 = fVar3.f6353f;
                    arrayList = arrayList2;
                    i11 = size;
                    if (j14 >= (-i14)) {
                        j14 += i14;
                    }
                    long j15 = j14;
                    long j16 = (-a10) - j13;
                    long j17 = fVar4.f6353f;
                    long j18 = j16 - j17;
                    if (j18 >= j17) {
                        j18 -= j17;
                    }
                    a0.g gVar = pVar3.f6375b;
                    if (i12 == 0) {
                        f10 = gVar.g0;
                    } else if (i12 == 1) {
                        f10 = gVar.f45h0;
                    } else {
                        gVar.getClass();
                        f10 = -1.0f;
                    }
                    if (f10 > 0.0f) {
                        j11 = (((float) j15) / (1.0f - f10)) + (((float) j18) / f10);
                    } else {
                        j11 = 0;
                    }
                    float f11 = (float) j11;
                    j10 = (fVar4.f6353f + ((((f11 * f10) + 0.5f) + j13) + androidx.activity.b.a(1.0f, f10, f11, 0.5f))) - fVar3.f6353f;
                } else {
                    arrayList = arrayList2;
                    i11 = size;
                    if (contains) {
                        max = Math.max(m.b(fVar4, fVar4.f6353f), fVar4.f6353f + j13);
                    } else if (contains2) {
                        max = Math.max(-m.a(fVar3, fVar3.f6353f), (-fVar3.f6353f) + j13);
                    } else {
                        j10 = (pVar3.j() + fVar4.f6353f) - fVar3.f6353f;
                    }
                    j10 = max;
                }
            }
            j12 = Math.max(j12, j10);
            i13++;
            hVar2 = hVar;
            i12 = i10;
            arrayList2 = arrayList;
            size = i11;
        }
        return (int) j12;
    }

    public final void e(p pVar, int i10, ArrayList<m> arrayList) {
        f fVar;
        Iterator it = pVar.h.f6357k.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            fVar = pVar.f6381i;
            if (!hasNext) {
                break;
            }
            d dVar = (d) it.next();
            if (dVar instanceof f) {
                a((f) dVar, i10, 0, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).h, i10, 0, arrayList, null);
            }
        }
        Iterator it2 = fVar.f6357k.iterator();
        while (it2.hasNext()) {
            d dVar2 = (d) it2.next();
            if (dVar2 instanceof f) {
                a((f) dVar2, i10, 1, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f6381i, i10, 1, arrayList, null);
            }
        }
        if (i10 == 1) {
            Iterator it3 = ((n) pVar).f6365k.f6357k.iterator();
            while (it3.hasNext()) {
                d dVar3 = (d) it3.next();
                if (dVar3 instanceof f) {
                    a((f) dVar3, i10, 2, arrayList, null);
                }
            }
        }
    }

    public final void f(a0.g gVar, g.b bVar, int i10, g.b bVar2, int i11) {
        boolean z10;
        b.a aVar = this.f6347g;
        aVar.f6330a = bVar;
        aVar.f6331b = bVar2;
        aVar.f6332c = i10;
        aVar.f6333d = i11;
        ((ConstraintLayout.c) this.f6346f).b(gVar, aVar);
        gVar.O(aVar.f6334e);
        gVar.L(aVar.f6335f);
        gVar.F = aVar.h;
        int i12 = aVar.f6336g;
        gVar.f40d0 = i12;
        if (i12 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        gVar.F = z10;
    }

    public final void g() {
        boolean z10;
        a aVar;
        Iterator<a0.g> it = this.f6341a.f119s0.iterator();
        while (it.hasNext()) {
            a0.g next = it.next();
            if (!next.f33a) {
                g.b[] bVarArr = next.V;
                boolean z11 = false;
                g.b bVar = bVarArr[0];
                g.b bVar2 = bVarArr[1];
                int i10 = next.f66s;
                int i11 = next.f67t;
                g.b bVar3 = g.b.WRAP_CONTENT;
                if (bVar != bVar3 && (bVar != g.b.MATCH_CONSTRAINT || i10 != 1)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (bVar2 == bVar3 || (bVar2 == g.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z11 = true;
                }
                g gVar = next.f39d.f6378e;
                boolean z12 = gVar.f6356j;
                g gVar2 = next.f41e.f6378e;
                boolean z13 = gVar2.f6356j;
                if (z12 && z13) {
                    g.b bVar4 = g.b.FIXED;
                    f(next, bVar4, gVar.f6354g, bVar4, gVar2.f6354g);
                    next.f33a = true;
                } else if (z12 && z11) {
                    f(next, g.b.FIXED, gVar.f6354g, bVar3, gVar2.f6354g);
                    if (bVar2 == g.b.MATCH_CONSTRAINT) {
                        next.f41e.f6378e.f6359m = next.l();
                    } else {
                        next.f41e.f6378e.d(next.l());
                        next.f33a = true;
                    }
                } else if (z13 && z10) {
                    f(next, bVar3, gVar.f6354g, g.b.FIXED, gVar2.f6354g);
                    if (bVar == g.b.MATCH_CONSTRAINT) {
                        next.f39d.f6378e.f6359m = next.r();
                    } else {
                        next.f39d.f6378e.d(next.r());
                        next.f33a = true;
                    }
                }
                if (next.f33a && (aVar = next.f41e.f6366l) != null) {
                    aVar.d(next.f40d0);
                }
            }
        }
    }
}
