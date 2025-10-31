package a0;

import a0.e;
import a0.g;
import androidx.constraintlayout.widget.ConstraintLayout;
import b0.b;
import b0.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: ConstraintWidgetContainer.java */
/* loaded from: classes.dex */
public final class h extends o {
    public int A0;

    /* renamed from: v0, reason: collision with root package name */
    public int f77v0;

    /* renamed from: z0, reason: collision with root package name */
    public int f81z0;

    /* renamed from: t0, reason: collision with root package name */
    public final b0.b f75t0 = new b0.b(this);

    /* renamed from: u0, reason: collision with root package name */
    public final b0.e f76u0 = new b0.e(this);

    /* renamed from: w0, reason: collision with root package name */
    public b.InterfaceC0069b f78w0 = null;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f79x0 = false;

    /* renamed from: y0, reason: collision with root package name */
    public final y.d f80y0 = new y.d();
    public int B0 = 0;
    public int C0 = 0;
    public d[] D0 = new d[4];
    public d[] E0 = new d[4];
    public int F0 = 257;
    public boolean G0 = false;
    public boolean H0 = false;
    public WeakReference<e> I0 = null;
    public WeakReference<e> J0 = null;
    public WeakReference<e> K0 = null;
    public WeakReference<e> L0 = null;
    public final HashSet<g> M0 = new HashSet<>();
    public final b.a N0 = new b.a();

    public static void V(g gVar, b.InterfaceC0069b interfaceC0069b, b.a aVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int i11;
        if (interfaceC0069b == null) {
            return;
        }
        if (gVar.f49j0 != 8 && !(gVar instanceof j) && !(gVar instanceof b)) {
            g.b[] bVarArr = gVar.V;
            aVar.f6330a = bVarArr[0];
            boolean z14 = true;
            aVar.f6331b = bVarArr[1];
            aVar.f6332c = gVar.r();
            aVar.f6333d = gVar.l();
            aVar.f6337i = false;
            aVar.f6338j = 0;
            g.b bVar = aVar.f6330a;
            g.b bVar2 = g.b.MATCH_CONSTRAINT;
            if (bVar == bVar2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (aVar.f6331b == bVar2) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 && gVar.Z > 0.0f) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z11 && gVar.Z > 0.0f) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z10 && gVar.u(0) && gVar.f66s == 0 && !z12) {
                aVar.f6330a = g.b.WRAP_CONTENT;
                if (z11 && gVar.f67t == 0) {
                    aVar.f6330a = g.b.FIXED;
                }
                z10 = false;
            }
            if (z11 && gVar.u(1) && gVar.f67t == 0 && !z13) {
                aVar.f6331b = g.b.WRAP_CONTENT;
                if (z10 && gVar.f66s == 0) {
                    aVar.f6331b = g.b.FIXED;
                }
                z11 = false;
            }
            if (gVar.B()) {
                aVar.f6330a = g.b.FIXED;
                z10 = false;
            }
            if (gVar.C()) {
                aVar.f6331b = g.b.FIXED;
                z11 = false;
            }
            int[] iArr = gVar.u;
            if (z12) {
                if (iArr[0] == 4) {
                    aVar.f6330a = g.b.FIXED;
                } else if (!z11) {
                    g.b bVar3 = aVar.f6331b;
                    g.b bVar4 = g.b.FIXED;
                    if (bVar3 == bVar4) {
                        i11 = aVar.f6333d;
                    } else {
                        aVar.f6330a = g.b.WRAP_CONTENT;
                        ((ConstraintLayout.c) interfaceC0069b).b(gVar, aVar);
                        i11 = aVar.f6335f;
                    }
                    aVar.f6330a = bVar4;
                    aVar.f6332c = (int) (gVar.Z * i11);
                }
            }
            if (z13) {
                if (iArr[1] == 4) {
                    aVar.f6331b = g.b.FIXED;
                } else if (!z10) {
                    g.b bVar5 = aVar.f6330a;
                    g.b bVar6 = g.b.FIXED;
                    if (bVar5 == bVar6) {
                        i10 = aVar.f6332c;
                    } else {
                        aVar.f6331b = g.b.WRAP_CONTENT;
                        ((ConstraintLayout.c) interfaceC0069b).b(gVar, aVar);
                        i10 = aVar.f6334e;
                    }
                    aVar.f6331b = bVar6;
                    if (gVar.f34a0 == -1) {
                        aVar.f6333d = (int) (i10 / gVar.Z);
                    } else {
                        aVar.f6333d = (int) (gVar.Z * i10);
                    }
                }
            }
            ((ConstraintLayout.c) interfaceC0069b).b(gVar, aVar);
            gVar.O(aVar.f6334e);
            gVar.L(aVar.f6335f);
            gVar.F = aVar.h;
            int i12 = aVar.f6336g;
            gVar.f40d0 = i12;
            if (i12 <= 0) {
                z14 = false;
            }
            gVar.F = z14;
            aVar.f6338j = 0;
            return;
        }
        aVar.f6334e = 0;
        aVar.f6335f = 0;
    }

    @Override // a0.o, a0.g
    public final void D() {
        this.f80y0.t();
        this.f81z0 = 0;
        this.A0 = 0;
        super.D();
    }

    @Override // a0.g
    public final void P(boolean z10, boolean z11) {
        super.P(z10, z11);
        int size = this.f119s0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f119s0.get(i10).P(z10, z11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0696 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0820 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x082c A[LOOP:14: B:294:0x082a->B:295:0x082c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x08bc  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x090b  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x061c A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v16 */
    @Override // a0.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R() {
        int i10;
        g.b[] bVarArr;
        e eVar;
        int i11;
        y.d dVar;
        g.b bVar;
        g.b bVar2;
        e eVar2;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z10;
        boolean z11;
        char c10;
        g.b bVar3;
        g.b bVar4;
        boolean z12;
        int i16;
        int i17;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        int max;
        int max2;
        ?? r72;
        int i18;
        int i19;
        int max3;
        int max4;
        g.b bVar5;
        boolean z18;
        g.b bVar6;
        int i20;
        g.b bVar7;
        g.b bVar8;
        char c11;
        b0.o oVar;
        b0.o oVar2;
        boolean z19;
        int b9;
        y.d dVar2;
        boolean z20;
        b0.o oVar3;
        b0.o oVar4;
        int i21;
        int i22;
        boolean z21;
        g.b[] bVarArr2;
        this.f36b0 = 0;
        this.f38c0 = 0;
        this.G0 = false;
        this.H0 = false;
        int size = this.f119s0.size();
        int max5 = Math.max(0, r());
        int max6 = Math.max(0, l());
        g.b[] bVarArr3 = this.V;
        g.b bVar9 = bVarArr3[1];
        g.b bVar10 = bVarArr3[0];
        int i23 = this.f77v0;
        e eVar3 = this.L;
        e eVar4 = this.K;
        if (i23 == 0 && m.b(this.F0, 1)) {
            b.InterfaceC0069b interfaceC0069b = this.f78w0;
            g.b bVar11 = bVarArr3[0];
            g.b bVar12 = bVarArr3[1];
            F();
            ArrayList<g> arrayList = this.f119s0;
            int size2 = arrayList.size();
            for (int i24 = 0; i24 < size2; i24++) {
                arrayList.get(i24).F();
            }
            boolean z22 = this.f79x0;
            if (bVar11 == g.b.FIXED) {
                J(0, r());
            } else {
                eVar4.l(0);
                this.f36b0 = 0;
            }
            boolean z23 = false;
            int i25 = 0;
            boolean z24 = false;
            while (i25 < size2) {
                e eVar5 = eVar4;
                g gVar = arrayList.get(i25);
                int i26 = max6;
                if (gVar instanceof j) {
                    j jVar = (j) gVar;
                    bVarArr2 = bVarArr3;
                    if (jVar.f107w0 == 1) {
                        int i27 = jVar.f104t0;
                        if (i27 != -1) {
                            jVar.R(i27);
                        } else if (jVar.f105u0 != -1 && B()) {
                            jVar.R(r() - jVar.f105u0);
                        } else if (B()) {
                            jVar.R((int) ((jVar.f103s0 * r()) + 0.5f));
                        }
                        z23 = true;
                    }
                } else {
                    bVarArr2 = bVarArr3;
                    if ((gVar instanceof b) && ((b) gVar).T() == 0) {
                        z24 = true;
                    }
                }
                i25++;
                max6 = i26;
                eVar4 = eVar5;
                bVarArr3 = bVarArr2;
            }
            i10 = max6;
            bVarArr = bVarArr3;
            eVar = eVar4;
            if (z23) {
                for (int i28 = 0; i28 < size2; i28++) {
                    g gVar2 = arrayList.get(i28);
                    if (gVar2 instanceof j) {
                        j jVar2 = (j) gVar2;
                        if (jVar2.f107w0 == 1) {
                            b0.h.b(0, jVar2, interfaceC0069b, z22);
                        }
                    }
                }
            }
            b0.h.b(0, this, interfaceC0069b, z22);
            if (z24) {
                for (int i29 = 0; i29 < size2; i29++) {
                    g gVar3 = arrayList.get(i29);
                    if (gVar3 instanceof b) {
                        b bVar13 = (b) gVar3;
                        if (bVar13.T() == 0 && bVar13.S()) {
                            b0.h.b(1, bVar13, interfaceC0069b, z22);
                        }
                    }
                }
            }
            if (bVar12 == g.b.FIXED) {
                K(0, l());
            } else {
                eVar3.l(0);
                this.f38c0 = 0;
            }
            boolean z25 = false;
            boolean z26 = false;
            for (int i30 = 0; i30 < size2; i30++) {
                g gVar4 = arrayList.get(i30);
                if (gVar4 instanceof j) {
                    j jVar3 = (j) gVar4;
                    if (jVar3.f107w0 == 0) {
                        int i31 = jVar3.f104t0;
                        if (i31 != -1) {
                            jVar3.R(i31);
                        } else if (jVar3.f105u0 != -1 && C()) {
                            jVar3.R(l() - jVar3.f105u0);
                        } else if (C()) {
                            jVar3.R((int) ((jVar3.f103s0 * l()) + 0.5f));
                        }
                        z25 = true;
                    }
                } else if ((gVar4 instanceof b) && ((b) gVar4).T() == 1) {
                    z26 = true;
                }
            }
            if (z25) {
                for (int i32 = 0; i32 < size2; i32++) {
                    g gVar5 = arrayList.get(i32);
                    if (gVar5 instanceof j) {
                        j jVar4 = (j) gVar5;
                        if (jVar4.f107w0 == 0) {
                            b0.h.g(1, jVar4, interfaceC0069b);
                        }
                    }
                }
            }
            b0.h.g(0, this, interfaceC0069b);
            if (z26) {
                for (int i33 = 0; i33 < size2; i33++) {
                    g gVar6 = arrayList.get(i33);
                    if (gVar6 instanceof b) {
                        b bVar14 = (b) gVar6;
                        if (bVar14.T() == 1 && bVar14.S()) {
                            b0.h.g(1, bVar14, interfaceC0069b);
                        }
                    }
                }
            }
            for (int i34 = 0; i34 < size2; i34++) {
                g gVar7 = arrayList.get(i34);
                if (gVar7.A() && b0.h.a(gVar7)) {
                    V(gVar7, interfaceC0069b, b0.h.f6360a);
                    if (gVar7 instanceof j) {
                        if (((j) gVar7).f107w0 == 0) {
                            b0.h.g(0, gVar7, interfaceC0069b);
                        } else {
                            b0.h.b(0, gVar7, interfaceC0069b, z22);
                        }
                    } else {
                        b0.h.b(0, gVar7, interfaceC0069b, z22);
                        b0.h.g(0, gVar7, interfaceC0069b);
                    }
                }
            }
            for (int i35 = 0; i35 < size; i35++) {
                g gVar8 = this.f119s0.get(i35);
                if (gVar8.A() && !(gVar8 instanceof j) && !(gVar8 instanceof b) && !(gVar8 instanceof n) && !gVar8.H) {
                    g.b k10 = gVar8.k(0);
                    g.b k11 = gVar8.k(1);
                    g.b bVar15 = g.b.MATCH_CONSTRAINT;
                    if (k10 == bVar15 && gVar8.f66s != 1 && k11 == bVar15 && gVar8.f67t != 1) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    if (!z21) {
                        V(gVar8, this.f78w0, new b.a());
                    }
                }
            }
        } else {
            i10 = max6;
            bVarArr = bVarArr3;
            eVar = eVar4;
        }
        y.d dVar3 = this.f80y0;
        if (size > 2 && ((bVar10 == (bVar6 = g.b.WRAP_CONTENT) || bVar9 == bVar6) && m.b(this.F0, 1024))) {
            b.InterfaceC0069b interfaceC0069b2 = this.f78w0;
            ArrayList<g> arrayList2 = this.f119s0;
            int size3 = arrayList2.size();
            int i36 = 0;
            while (i36 < size3) {
                g gVar9 = arrayList2.get(i36);
                g.b bVar16 = bVarArr[0];
                g.b bVar17 = bVarArr[1];
                g.b[] bVarArr4 = gVar9.V;
                eVar2 = eVar3;
                if (!b0.i.b(bVar16, bVar17, bVarArr4[0], bVarArr4[1]) || (gVar9 instanceof i)) {
                    i20 = max5;
                    i11 = size;
                    dVar = dVar3;
                    bVar7 = bVar9;
                    bVar8 = bVar10;
                    break;
                }
                i36++;
                eVar3 = eVar2;
            }
            eVar2 = eVar3;
            int i37 = 0;
            ArrayList arrayList3 = null;
            ArrayList arrayList4 = null;
            ArrayList arrayList5 = null;
            ArrayList arrayList6 = null;
            ArrayList arrayList7 = null;
            ArrayList arrayList8 = null;
            while (i37 < size3) {
                int i38 = size;
                g gVar10 = arrayList2.get(i37);
                g.b bVar18 = bVar9;
                g.b bVar19 = bVarArr[0];
                int i39 = max5;
                g.b bVar20 = bVarArr[1];
                g.b bVar21 = bVar10;
                g.b[] bVarArr5 = gVar10.V;
                y.d dVar4 = dVar3;
                if (!b0.i.b(bVar19, bVar20, bVarArr5[0], bVarArr5[1])) {
                    V(gVar10, interfaceC0069b2, this.N0);
                }
                boolean z27 = gVar10 instanceof j;
                if (z27) {
                    j jVar5 = (j) gVar10;
                    if (jVar5.f107w0 == 0) {
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        arrayList5.add(jVar5);
                    }
                    if (jVar5.f107w0 == 1) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(jVar5);
                    }
                }
                if (gVar10 instanceof l) {
                    if (gVar10 instanceof b) {
                        b bVar22 = (b) gVar10;
                        if (bVar22.T() == 0) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList4.add(bVar22);
                        }
                        if (bVar22.T() == 1) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(bVar22);
                        }
                    } else {
                        l lVar = (l) gVar10;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(lVar);
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        arrayList6.add(lVar);
                    }
                }
                if (gVar10.K.f29f == null && gVar10.M.f29f == null && !z27 && !(gVar10 instanceof b)) {
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                    }
                    arrayList7.add(gVar10);
                }
                if (gVar10.L.f29f == null && gVar10.N.f29f == null && gVar10.O.f29f == null && !z27 && !(gVar10 instanceof b)) {
                    if (arrayList8 == null) {
                        arrayList8 = new ArrayList();
                    }
                    arrayList8.add(gVar10);
                }
                i37++;
                bVar9 = bVar18;
                size = i38;
                max5 = i39;
                bVar10 = bVar21;
                dVar3 = dVar4;
            }
            i20 = max5;
            i11 = size;
            y.d dVar5 = dVar3;
            bVar7 = bVar9;
            bVar8 = bVar10;
            ArrayList<b0.o> arrayList9 = new ArrayList<>();
            if (arrayList3 != null) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    b0.i.a((j) it.next(), 0, arrayList9, null);
                }
            }
            b0.o oVar5 = null;
            int i40 = 0;
            if (arrayList4 != null) {
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    l lVar2 = (l) it2.next();
                    b0.o a10 = b0.i.a(lVar2, i40, arrayList9, oVar5);
                    lVar2.R(i40, a10, arrayList9);
                    a10.a(arrayList9);
                    oVar5 = null;
                    i40 = 0;
                }
            }
            HashSet<e> hashSet = j(e.b.LEFT).f24a;
            if (hashSet != null) {
                Iterator<e> it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    b0.i.a(it3.next().f27d, 0, arrayList9, null);
                }
            }
            HashSet<e> hashSet2 = j(e.b.RIGHT).f24a;
            if (hashSet2 != null) {
                Iterator<e> it4 = hashSet2.iterator();
                while (it4.hasNext()) {
                    b0.i.a(it4.next().f27d, 0, arrayList9, null);
                }
            }
            HashSet<e> hashSet3 = j(e.b.CENTER).f24a;
            if (hashSet3 != null) {
                Iterator<e> it5 = hashSet3.iterator();
                while (it5.hasNext()) {
                    b0.i.a(it5.next().f27d, 0, arrayList9, null);
                }
            }
            b0.o oVar6 = null;
            if (arrayList7 != null) {
                Iterator it6 = arrayList7.iterator();
                while (it6.hasNext()) {
                    b0.i.a((g) it6.next(), 0, arrayList9, null);
                }
            }
            if (arrayList5 != null) {
                Iterator it7 = arrayList5.iterator();
                while (it7.hasNext()) {
                    b0.i.a((j) it7.next(), 1, arrayList9, null);
                }
            }
            int i41 = 1;
            if (arrayList6 != null) {
                Iterator it8 = arrayList6.iterator();
                while (it8.hasNext()) {
                    l lVar3 = (l) it8.next();
                    b0.o a11 = b0.i.a(lVar3, i41, arrayList9, oVar6);
                    lVar3.R(i41, a11, arrayList9);
                    a11.a(arrayList9);
                    oVar6 = null;
                    i41 = 1;
                }
            }
            HashSet<e> hashSet4 = j(e.b.TOP).f24a;
            if (hashSet4 != null) {
                Iterator<e> it9 = hashSet4.iterator();
                while (it9.hasNext()) {
                    b0.i.a(it9.next().f27d, 1, arrayList9, null);
                }
            }
            HashSet<e> hashSet5 = j(e.b.BASELINE).f24a;
            if (hashSet5 != null) {
                Iterator<e> it10 = hashSet5.iterator();
                while (it10.hasNext()) {
                    b0.i.a(it10.next().f27d, 1, arrayList9, null);
                }
            }
            HashSet<e> hashSet6 = j(e.b.BOTTOM).f24a;
            if (hashSet6 != null) {
                Iterator<e> it11 = hashSet6.iterator();
                while (it11.hasNext()) {
                    b0.i.a(it11.next().f27d, 1, arrayList9, null);
                }
            }
            HashSet<e> hashSet7 = j(e.b.CENTER).f24a;
            if (hashSet7 != null) {
                Iterator<e> it12 = hashSet7.iterator();
                while (it12.hasNext()) {
                    b0.i.a(it12.next().f27d, 1, arrayList9, null);
                }
            }
            if (arrayList8 != null) {
                Iterator it13 = arrayList8.iterator();
                while (it13.hasNext()) {
                    b0.i.a((g) it13.next(), 1, arrayList9, null);
                }
            }
            for (int i42 = 0; i42 < size3; i42++) {
                g gVar11 = arrayList2.get(i42);
                g.b[] bVarArr6 = gVar11.V;
                g.b bVar23 = bVarArr6[0];
                g.b bVar24 = g.b.MATCH_CONSTRAINT;
                if (bVar23 == bVar24 && bVarArr6[1] == bVar24) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                if (z20) {
                    int i43 = gVar11.f63q0;
                    int size4 = arrayList9.size();
                    int i44 = 0;
                    while (true) {
                        if (i44 < size4) {
                            oVar3 = arrayList9.get(i44);
                            if (i43 == oVar3.f6370b) {
                                break;
                            } else {
                                i44++;
                            }
                        } else {
                            oVar3 = null;
                            break;
                        }
                    }
                    int i45 = gVar11.f65r0;
                    int size5 = arrayList9.size();
                    int i46 = 0;
                    while (true) {
                        if (i46 < size5) {
                            oVar4 = arrayList9.get(i46);
                            if (i45 == oVar4.f6370b) {
                                break;
                            } else {
                                i46++;
                            }
                        } else {
                            oVar4 = null;
                            break;
                        }
                    }
                    if (oVar3 != null && oVar4 != null) {
                        oVar3.c(0, oVar4);
                        oVar4.f6371c = 2;
                        arrayList9.remove(oVar3);
                    }
                }
            }
            if (arrayList9.size() <= 1) {
                dVar = dVar5;
            } else {
                if (bVarArr[0] == g.b.WRAP_CONTENT) {
                    Iterator<b0.o> it14 = arrayList9.iterator();
                    int i47 = 0;
                    oVar = null;
                    while (it14.hasNext()) {
                        b0.o next = it14.next();
                        if (next.f6371c == 1) {
                            dVar2 = dVar5;
                        } else {
                            dVar2 = dVar5;
                            int b10 = next.b(dVar2, 0);
                            if (b10 > i47) {
                                oVar = next;
                                dVar5 = dVar2;
                                i47 = b10;
                            }
                        }
                        dVar5 = dVar2;
                    }
                    dVar = dVar5;
                    if (oVar != null) {
                        M(g.b.FIXED);
                        O(i47);
                        c11 = 1;
                        if (bVarArr[c11] == g.b.WRAP_CONTENT) {
                            Iterator<b0.o> it15 = arrayList9.iterator();
                            int i48 = 0;
                            oVar2 = null;
                            while (it15.hasNext()) {
                                b0.o next2 = it15.next();
                                if (next2.f6371c != 0 && (b9 = next2.b(dVar, 1)) > i48) {
                                    oVar2 = next2;
                                    i48 = b9;
                                }
                            }
                            if (oVar2 != null) {
                                N(g.b.FIXED);
                                L(i48);
                                if (oVar == null || oVar2 != null) {
                                    z19 = true;
                                    if (!z19) {
                                        g.b bVar25 = g.b.WRAP_CONTENT;
                                        bVar2 = bVar8;
                                        if (bVar2 == bVar25) {
                                            i21 = i20;
                                            if (i21 < r() && i21 > 0) {
                                                O(i21);
                                                this.G0 = true;
                                            } else {
                                                i14 = r();
                                                bVar = bVar7;
                                                if (bVar != bVar25) {
                                                    i22 = i10;
                                                    if (i22 < l() && i22 > 0) {
                                                        L(i22);
                                                        this.H0 = true;
                                                    } else {
                                                        i15 = l();
                                                        z10 = true;
                                                        if (W(64) && !W(128)) {
                                                            z11 = false;
                                                        } else {
                                                            z11 = true;
                                                        }
                                                        dVar.getClass();
                                                        dVar.f36422g = false;
                                                        if (this.F0 == 0 && z11) {
                                                            c10 = 1;
                                                            dVar.f36422g = true;
                                                        } else {
                                                            c10 = 1;
                                                        }
                                                        ArrayList<g> arrayList10 = this.f119s0;
                                                        bVar3 = bVarArr[0];
                                                        bVar4 = g.b.WRAP_CONTENT;
                                                        if (bVar3 == bVar4 && bVarArr[c10] != bVar4) {
                                                            z12 = false;
                                                        } else {
                                                            z12 = true;
                                                        }
                                                        this.B0 = 0;
                                                        this.C0 = 0;
                                                        i16 = i11;
                                                        for (i17 = 0; i17 < i16; i17++) {
                                                            g gVar12 = this.f119s0.get(i17);
                                                            if (gVar12 instanceof o) {
                                                                ((o) gVar12).R();
                                                            }
                                                        }
                                                        boolean W = W(64);
                                                        boolean z28 = z10;
                                                        int i49 = 0;
                                                        z13 = true;
                                                        while (z13) {
                                                            int i50 = i49 + 1;
                                                            try {
                                                                dVar.t();
                                                                this.B0 = 0;
                                                                this.C0 = 0;
                                                                h(dVar);
                                                                for (int i51 = 0; i51 < i16; i51++) {
                                                                    this.f119s0.get(i51).h(dVar);
                                                                }
                                                                T(dVar);
                                                                try {
                                                                    WeakReference<e> weakReference = this.I0;
                                                                    if (weakReference != null && weakReference.get() != null) {
                                                                        e eVar6 = eVar2;
                                                                        try {
                                                                            eVar2 = eVar6;
                                                                            dVar.f(dVar.k(this.I0.get()), dVar.k(eVar6), 0, 5);
                                                                            this.I0 = null;
                                                                        } catch (Exception e10) {
                                                                            e = e10;
                                                                            eVar2 = eVar6;
                                                                            z13 = true;
                                                                            e.printStackTrace();
                                                                            z15 = z13;
                                                                            System.out.println("EXCEPTION : " + e);
                                                                            boolean[] zArr = m.f112a;
                                                                            if (!z15) {
                                                                            }
                                                                            if (z12) {
                                                                                int i52 = 0;
                                                                                int i53 = 0;
                                                                                while (i19 < i16) {
                                                                                }
                                                                                max3 = Math.max(this.e0, i53);
                                                                                max4 = Math.max(this.f43f0, i52);
                                                                                bVar5 = g.b.WRAP_CONTENT;
                                                                                if (bVar2 == bVar5) {
                                                                                    O(max3);
                                                                                    bVarArr[0] = bVar5;
                                                                                    z17 = true;
                                                                                    z16 = true;
                                                                                }
                                                                                if (bVar == bVar5) {
                                                                                    L(max4);
                                                                                    bVarArr[1] = bVar5;
                                                                                    z17 = true;
                                                                                    z16 = true;
                                                                                }
                                                                            }
                                                                            max = Math.max(this.e0, r());
                                                                            if (max > r()) {
                                                                            }
                                                                            max2 = Math.max(this.f43f0, l());
                                                                            if (max2 <= l()) {
                                                                            }
                                                                            if (!z16) {
                                                                            }
                                                                            z28 = z16;
                                                                            i18 = 8;
                                                                            if (i50 > i18) {
                                                                            }
                                                                            i49 = i50;
                                                                        }
                                                                    }
                                                                    WeakReference<e> weakReference2 = this.K0;
                                                                    if (weakReference2 != null && weakReference2.get() != null) {
                                                                        dVar.f(dVar.k(this.N), dVar.k(this.K0.get()), 0, 5);
                                                                        this.K0 = null;
                                                                    }
                                                                    WeakReference<e> weakReference3 = this.J0;
                                                                    if (weakReference3 != null && weakReference3.get() != null) {
                                                                        e eVar7 = eVar;
                                                                        try {
                                                                            eVar = eVar7;
                                                                            dVar.f(dVar.k(this.J0.get()), dVar.k(eVar7), 0, 5);
                                                                            try {
                                                                                this.J0 = null;
                                                                            } catch (Exception e11) {
                                                                                e = e11;
                                                                                z13 = true;
                                                                                e.printStackTrace();
                                                                                z15 = z13;
                                                                                System.out.println("EXCEPTION : " + e);
                                                                                boolean[] zArr2 = m.f112a;
                                                                                if (!z15) {
                                                                                }
                                                                                if (z12) {
                                                                                }
                                                                                max = Math.max(this.e0, r());
                                                                                if (max > r()) {
                                                                                }
                                                                                max2 = Math.max(this.f43f0, l());
                                                                                if (max2 <= l()) {
                                                                                }
                                                                                if (!z16) {
                                                                                }
                                                                                z28 = z16;
                                                                                i18 = 8;
                                                                                if (i50 > i18) {
                                                                                }
                                                                                i49 = i50;
                                                                            }
                                                                        } catch (Exception e12) {
                                                                            e = e12;
                                                                            eVar = eVar7;
                                                                            z13 = true;
                                                                            e.printStackTrace();
                                                                            z15 = z13;
                                                                            System.out.println("EXCEPTION : " + e);
                                                                            boolean[] zArr22 = m.f112a;
                                                                            if (!z15) {
                                                                            }
                                                                            if (z12) {
                                                                            }
                                                                            max = Math.max(this.e0, r());
                                                                            if (max > r()) {
                                                                            }
                                                                            max2 = Math.max(this.f43f0, l());
                                                                            if (max2 <= l()) {
                                                                            }
                                                                            if (!z16) {
                                                                            }
                                                                            z28 = z16;
                                                                            i18 = 8;
                                                                            if (i50 > i18) {
                                                                            }
                                                                            i49 = i50;
                                                                        }
                                                                    }
                                                                    WeakReference<e> weakReference4 = this.L0;
                                                                    if (weakReference4 != null && weakReference4.get() != null) {
                                                                        dVar.f(dVar.k(this.M), dVar.k(this.L0.get()), 0, 5);
                                                                        this.L0 = null;
                                                                    }
                                                                    dVar.p();
                                                                    z15 = true;
                                                                } catch (Exception e13) {
                                                                    e = e13;
                                                                }
                                                            } catch (Exception e14) {
                                                                e = e14;
                                                            }
                                                            boolean[] zArr222 = m.f112a;
                                                            if (!z15) {
                                                                zArr222[2] = false;
                                                                boolean W2 = W(64);
                                                                Q(dVar, W2);
                                                                int size6 = this.f119s0.size();
                                                                int i54 = 0;
                                                                z17 = false;
                                                                while (i54 < size6) {
                                                                    int i55 = size6;
                                                                    g gVar13 = this.f119s0.get(i54);
                                                                    gVar13.Q(dVar, W2);
                                                                    boolean z29 = W2;
                                                                    boolean z30 = z28;
                                                                    if (gVar13.f46i == -1 && gVar13.f48j == -1) {
                                                                        z18 = false;
                                                                    } else {
                                                                        z18 = true;
                                                                    }
                                                                    if (z18) {
                                                                        z17 = true;
                                                                    }
                                                                    i54++;
                                                                    size6 = i55;
                                                                    W2 = z29;
                                                                    z28 = z30;
                                                                }
                                                                z16 = z28;
                                                            } else {
                                                                z16 = z28;
                                                                Q(dVar, W);
                                                                for (int i56 = 0; i56 < i16; i56++) {
                                                                    this.f119s0.get(i56).Q(dVar, W);
                                                                }
                                                                z17 = false;
                                                            }
                                                            if (z12 && i50 < 8 && zArr222[2]) {
                                                                int i522 = 0;
                                                                int i532 = 0;
                                                                for (i19 = 0; i19 < i16; i19++) {
                                                                    g gVar14 = this.f119s0.get(i19);
                                                                    i532 = Math.max(i532, gVar14.r() + gVar14.f36b0);
                                                                    i522 = Math.max(i522, gVar14.l() + gVar14.f38c0);
                                                                }
                                                                max3 = Math.max(this.e0, i532);
                                                                max4 = Math.max(this.f43f0, i522);
                                                                bVar5 = g.b.WRAP_CONTENT;
                                                                if (bVar2 == bVar5 && r() < max3) {
                                                                    O(max3);
                                                                    bVarArr[0] = bVar5;
                                                                    z17 = true;
                                                                    z16 = true;
                                                                }
                                                                if (bVar == bVar5 && l() < max4) {
                                                                    L(max4);
                                                                    bVarArr[1] = bVar5;
                                                                    z17 = true;
                                                                    z16 = true;
                                                                }
                                                            }
                                                            max = Math.max(this.e0, r());
                                                            if (max > r()) {
                                                                O(max);
                                                                bVarArr[0] = g.b.FIXED;
                                                                z17 = true;
                                                                z16 = true;
                                                            }
                                                            max2 = Math.max(this.f43f0, l());
                                                            if (max2 <= l()) {
                                                                L(max2);
                                                                r72 = 1;
                                                                bVarArr[1] = g.b.FIXED;
                                                                z17 = true;
                                                                z16 = true;
                                                            } else {
                                                                r72 = 1;
                                                            }
                                                            if (!z16) {
                                                                g.b bVar26 = bVarArr[0];
                                                                g.b bVar27 = g.b.WRAP_CONTENT;
                                                                if (bVar26 == bVar27 && i14 > 0 && r() > i14) {
                                                                    this.G0 = r72;
                                                                    bVarArr[0] = g.b.FIXED;
                                                                    O(i14);
                                                                    z17 = r72;
                                                                    z16 = z17;
                                                                }
                                                                if (bVarArr[r72] == bVar27 && i15 > 0 && l() > i15) {
                                                                    this.H0 = r72;
                                                                    bVarArr[r72] = g.b.FIXED;
                                                                    L(i15);
                                                                    i18 = 8;
                                                                    z28 = true;
                                                                    z17 = true;
                                                                    if (i50 > i18) {
                                                                        z13 = false;
                                                                    } else {
                                                                        z13 = z17;
                                                                    }
                                                                    i49 = i50;
                                                                }
                                                            }
                                                            z28 = z16;
                                                            i18 = 8;
                                                            if (i50 > i18) {
                                                            }
                                                            i49 = i50;
                                                        }
                                                        z14 = z28;
                                                        this.f119s0 = arrayList10;
                                                        if (z14) {
                                                            bVarArr[0] = bVar2;
                                                            bVarArr[1] = bVar;
                                                        }
                                                        G(dVar.f36426l);
                                                    }
                                                } else {
                                                    i22 = i10;
                                                }
                                                i15 = i22;
                                                z10 = true;
                                                if (W(64)) {
                                                }
                                                z11 = true;
                                                dVar.getClass();
                                                dVar.f36422g = false;
                                                if (this.F0 == 0) {
                                                }
                                                c10 = 1;
                                                ArrayList<g> arrayList102 = this.f119s0;
                                                bVar3 = bVarArr[0];
                                                bVar4 = g.b.WRAP_CONTENT;
                                                if (bVar3 == bVar4) {
                                                }
                                                z12 = true;
                                                this.B0 = 0;
                                                this.C0 = 0;
                                                i16 = i11;
                                                while (i17 < i16) {
                                                }
                                                boolean W3 = W(64);
                                                boolean z282 = z10;
                                                int i492 = 0;
                                                z13 = true;
                                                while (z13) {
                                                }
                                                z14 = z282;
                                                this.f119s0 = arrayList102;
                                                if (z14) {
                                                }
                                                G(dVar.f36426l);
                                            }
                                        } else {
                                            i21 = i20;
                                        }
                                        i14 = i21;
                                        bVar = bVar7;
                                        if (bVar != bVar25) {
                                        }
                                        i15 = i22;
                                        z10 = true;
                                        if (W(64)) {
                                        }
                                        z11 = true;
                                        dVar.getClass();
                                        dVar.f36422g = false;
                                        if (this.F0 == 0) {
                                        }
                                        c10 = 1;
                                        ArrayList<g> arrayList1022 = this.f119s0;
                                        bVar3 = bVarArr[0];
                                        bVar4 = g.b.WRAP_CONTENT;
                                        if (bVar3 == bVar4) {
                                        }
                                        z12 = true;
                                        this.B0 = 0;
                                        this.C0 = 0;
                                        i16 = i11;
                                        while (i17 < i16) {
                                        }
                                        boolean W32 = W(64);
                                        boolean z2822 = z10;
                                        int i4922 = 0;
                                        z13 = true;
                                        while (z13) {
                                        }
                                        z14 = z2822;
                                        this.f119s0 = arrayList1022;
                                        if (z14) {
                                        }
                                        G(dVar.f36426l);
                                    }
                                    i12 = i10;
                                    bVar = bVar7;
                                    i13 = i20;
                                    bVar2 = bVar8;
                                }
                            }
                        }
                        oVar2 = null;
                        if (oVar == null) {
                        }
                        z19 = true;
                        if (!z19) {
                        }
                    }
                } else {
                    dVar = dVar5;
                }
                c11 = 1;
                oVar = null;
                if (bVarArr[c11] == g.b.WRAP_CONTENT) {
                }
                oVar2 = null;
                if (oVar == null) {
                }
                z19 = true;
                if (!z19) {
                }
            }
            z19 = false;
            if (!z19) {
            }
        } else {
            i11 = size;
            dVar = dVar3;
            bVar = bVar9;
            bVar2 = bVar10;
            eVar2 = eVar3;
            i12 = i10;
            i13 = max5;
        }
        i14 = i13;
        i15 = i12;
        z10 = false;
        if (W(64)) {
        }
        z11 = true;
        dVar.getClass();
        dVar.f36422g = false;
        if (this.F0 == 0) {
        }
        c10 = 1;
        ArrayList<g> arrayList10222 = this.f119s0;
        bVar3 = bVarArr[0];
        bVar4 = g.b.WRAP_CONTENT;
        if (bVar3 == bVar4) {
        }
        z12 = true;
        this.B0 = 0;
        this.C0 = 0;
        i16 = i11;
        while (i17 < i16) {
        }
        boolean W322 = W(64);
        boolean z28222 = z10;
        int i49222 = 0;
        z13 = true;
        while (z13) {
        }
        z14 = z28222;
        this.f119s0 = arrayList10222;
        if (z14) {
        }
        G(dVar.f36426l);
    }

    public final void S(int i10, g gVar) {
        if (i10 == 0) {
            int i11 = this.B0 + 1;
            d[] dVarArr = this.E0;
            if (i11 >= dVarArr.length) {
                this.E0 = (d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
            }
            d[] dVarArr2 = this.E0;
            int i12 = this.B0;
            dVarArr2[i12] = new d(gVar, 0, this.f79x0);
            this.B0 = i12 + 1;
            return;
        }
        if (i10 == 1) {
            int i13 = this.C0 + 1;
            d[] dVarArr3 = this.D0;
            if (i13 >= dVarArr3.length) {
                this.D0 = (d[]) Arrays.copyOf(dVarArr3, dVarArr3.length * 2);
            }
            d[] dVarArr4 = this.D0;
            int i14 = this.C0;
            dVarArr4[i14] = new d(gVar, 1, this.f79x0);
            this.C0 = i14 + 1;
        }
    }

    public final void T(y.d dVar) {
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean W = W(64);
        c(dVar, W);
        int size = this.f119s0.size();
        boolean z14 = false;
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = this.f119s0.get(i11);
            boolean[] zArr = gVar.U;
            zArr[0] = false;
            zArr[1] = false;
            if (gVar instanceof b) {
                z14 = true;
            }
        }
        if (z14) {
            for (int i12 = 0; i12 < size; i12++) {
                g gVar2 = this.f119s0.get(i12);
                if (gVar2 instanceof b) {
                    b bVar = (b) gVar2;
                    for (int i13 = 0; i13 < bVar.f111t0; i13++) {
                        g gVar3 = bVar.f110s0[i13];
                        if (bVar.f5v0 || gVar3.d()) {
                            int i14 = bVar.f4u0;
                            if (i14 != 0 && i14 != 1) {
                                if (i14 == 2 || i14 == 3) {
                                    gVar3.U[1] = true;
                                }
                            } else {
                                gVar3.U[0] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet<g> hashSet = this.M0;
        hashSet.clear();
        for (int i15 = 0; i15 < size; i15++) {
            g gVar4 = this.f119s0.get(i15);
            gVar4.getClass();
            if (!(gVar4 instanceof n) && !(gVar4 instanceof j)) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (z13) {
                if (gVar4 instanceof n) {
                    hashSet.add(gVar4);
                } else {
                    gVar4.c(dVar, W);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator<g> it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                n nVar = (n) it.next();
                int i16 = 0;
                while (true) {
                    if (i16 < nVar.f111t0) {
                        if (hashSet.contains(nVar.f110s0[i16])) {
                            z12 = true;
                            break;
                        }
                        i16++;
                    } else {
                        z12 = false;
                        break;
                    }
                }
                if (z12) {
                    nVar.c(dVar, W);
                    hashSet.remove(nVar);
                    break;
                }
            }
            if (size2 == hashSet.size()) {
                Iterator<g> it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    it2.next().c(dVar, W);
                }
                hashSet.clear();
            }
        }
        if (y.d.f36414p) {
            HashSet<g> hashSet2 = new HashSet<>();
            for (int i17 = 0; i17 < size; i17++) {
                g gVar5 = this.f119s0.get(i17);
                gVar5.getClass();
                if (!(gVar5 instanceof n) && !(gVar5 instanceof j)) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11) {
                    hashSet2.add(gVar5);
                }
            }
            if (this.V[0] == g.b.WRAP_CONTENT) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            b(this, dVar, hashSet2, i10, false);
            Iterator<g> it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                g next = it3.next();
                m.a(this, dVar, next);
                next.c(dVar, W);
            }
        } else {
            for (int i18 = 0; i18 < size; i18++) {
                g gVar6 = this.f119s0.get(i18);
                if (gVar6 instanceof h) {
                    g.b[] bVarArr = gVar6.V;
                    g.b bVar2 = bVarArr[0];
                    g.b bVar3 = bVarArr[1];
                    g.b bVar4 = g.b.WRAP_CONTENT;
                    if (bVar2 == bVar4) {
                        gVar6.M(g.b.FIXED);
                    }
                    if (bVar3 == bVar4) {
                        gVar6.N(g.b.FIXED);
                    }
                    gVar6.c(dVar, W);
                    if (bVar2 == bVar4) {
                        gVar6.M(bVar2);
                    }
                    if (bVar3 == bVar4) {
                        gVar6.N(bVar3);
                    }
                } else {
                    m.a(this, dVar, gVar6);
                    if (!(gVar6 instanceof n) && !(gVar6 instanceof j)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (!z10) {
                        gVar6.c(dVar, W);
                    }
                }
            }
        }
        if (this.B0 > 0) {
            c.a(this, dVar, null, 0);
        }
        if (this.C0 > 0) {
            c.a(this, dVar, null, 1);
        }
    }

    public final boolean U(int i10, boolean z10) {
        boolean z11;
        g.b bVar;
        boolean z12 = true;
        boolean z13 = z10 & true;
        b0.e eVar = this.f76u0;
        h hVar = eVar.f6341a;
        g.b k10 = hVar.k(0);
        g.b k11 = hVar.k(1);
        int s10 = hVar.s();
        int t7 = hVar.t();
        ArrayList<p> arrayList = eVar.f6345e;
        if (z13 && (k10 == (bVar = g.b.WRAP_CONTENT) || k11 == bVar)) {
            Iterator<p> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p next = it.next();
                if (next.f6379f == i10 && !next.k()) {
                    z13 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z13 && k10 == g.b.WRAP_CONTENT) {
                    hVar.M(g.b.FIXED);
                    hVar.O(eVar.d(hVar, 0));
                    hVar.f39d.f6378e.d(hVar.r());
                }
            } else if (z13 && k11 == g.b.WRAP_CONTENT) {
                hVar.N(g.b.FIXED);
                hVar.L(eVar.d(hVar, 1));
                hVar.f41e.f6378e.d(hVar.l());
            }
        }
        g.b[] bVarArr = hVar.V;
        if (i10 == 0) {
            g.b bVar2 = bVarArr[0];
            if (bVar2 == g.b.FIXED || bVar2 == g.b.MATCH_PARENT) {
                int r10 = hVar.r() + s10;
                hVar.f39d.f6381i.d(r10);
                hVar.f39d.f6378e.d(r10 - s10);
                z11 = true;
            }
            z11 = false;
        } else {
            g.b bVar3 = bVarArr[1];
            if (bVar3 == g.b.FIXED || bVar3 == g.b.MATCH_PARENT) {
                int l10 = hVar.l() + t7;
                hVar.f41e.f6381i.d(l10);
                hVar.f41e.f6378e.d(l10 - t7);
                z11 = true;
            }
            z11 = false;
        }
        eVar.g();
        Iterator<p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            p next2 = it2.next();
            if (next2.f6379f == i10 && (next2.f6375b != hVar || next2.f6380g)) {
                next2.e();
            }
        }
        Iterator<p> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            p next3 = it3.next();
            if (next3.f6379f == i10 && (z11 || next3.f6375b != hVar)) {
                if (!next3.h.f6356j || !next3.f6381i.f6356j || (!(next3 instanceof b0.c) && !next3.f6378e.f6356j)) {
                    z12 = false;
                    break;
                }
            }
        }
        hVar.M(k10);
        hVar.N(k11);
        return z12;
    }

    public final boolean W(int i10) {
        if ((this.F0 & i10) == i10) {
            return true;
        }
        return false;
    }

    @Override // a0.g
    public final void o(StringBuilder sb2) {
        sb2.append(this.f50k + ":{\n");
        StringBuilder sb3 = new StringBuilder("  actualWidth:");
        sb3.append(this.X);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.Y);
        sb2.append("\n");
        Iterator<g> it = this.f119s0.iterator();
        while (it.hasNext()) {
            it.next().o(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }
}
