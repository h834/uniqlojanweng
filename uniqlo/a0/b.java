package a0;

import a0.e;
import a0.g;

/* compiled from: Barrier.java */
/* loaded from: classes.dex */
public final class b extends l {

    /* renamed from: u0, reason: collision with root package name */
    public int f4u0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public boolean f5v0 = true;

    /* renamed from: w0, reason: collision with root package name */
    public int f6w0 = 0;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f7x0 = false;

    @Override // a0.g
    public final boolean B() {
        return this.f7x0;
    }

    @Override // a0.g
    public final boolean C() {
        return this.f7x0;
    }

    public final boolean S() {
        int i10;
        int i11;
        int i12;
        boolean z10 = true;
        int i13 = 0;
        while (true) {
            i10 = this.f111t0;
            if (i13 >= i10) {
                break;
            }
            g gVar = this.f110s0[i13];
            if ((this.f5v0 || gVar.d()) && ((((i11 = this.f4u0) == 0 || i11 == 1) && !gVar.B()) || (((i12 = this.f4u0) == 2 || i12 == 3) && !gVar.C()))) {
                z10 = false;
            }
            i13++;
        }
        if (!z10 || i10 <= 0) {
            return false;
        }
        int i14 = 0;
        boolean z11 = false;
        for (int i15 = 0; i15 < this.f111t0; i15++) {
            g gVar2 = this.f110s0[i15];
            if (this.f5v0 || gVar2.d()) {
                if (!z11) {
                    int i16 = this.f4u0;
                    if (i16 == 0) {
                        i14 = gVar2.j(e.b.LEFT).d();
                    } else if (i16 == 1) {
                        i14 = gVar2.j(e.b.RIGHT).d();
                    } else if (i16 == 2) {
                        i14 = gVar2.j(e.b.TOP).d();
                    } else if (i16 == 3) {
                        i14 = gVar2.j(e.b.BOTTOM).d();
                    }
                    z11 = true;
                }
                int i17 = this.f4u0;
                if (i17 == 0) {
                    i14 = Math.min(i14, gVar2.j(e.b.LEFT).d());
                } else if (i17 == 1) {
                    i14 = Math.max(i14, gVar2.j(e.b.RIGHT).d());
                } else if (i17 == 2) {
                    i14 = Math.min(i14, gVar2.j(e.b.TOP).d());
                } else if (i17 == 3) {
                    i14 = Math.max(i14, gVar2.j(e.b.BOTTOM).d());
                }
            }
        }
        int i18 = i14 + this.f6w0;
        int i19 = this.f4u0;
        if (i19 != 0 && i19 != 1) {
            K(i18, i18);
        } else {
            J(i18, i18);
        }
        this.f7x0 = true;
        return true;
    }

    public final int T() {
        int i10 = this.f4u0;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return 1;
            }
            return -1;
        }
        return 0;
    }

    @Override // a0.g
    public final void c(y.d dVar, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i10;
        int i11;
        int i12;
        int i13;
        e[] eVarArr = this.S;
        e eVar = this.K;
        eVarArr[0] = eVar;
        int i14 = 2;
        e eVar2 = this.L;
        eVarArr[2] = eVar2;
        e eVar3 = this.M;
        eVarArr[1] = eVar3;
        e eVar4 = this.N;
        eVarArr[3] = eVar4;
        for (e eVar5 : eVarArr) {
            eVar5.f31i = dVar.k(eVar5);
        }
        int i15 = this.f4u0;
        if (i15 >= 0 && i15 < 4) {
            e eVar6 = eVarArr[i15];
            if (!this.f7x0) {
                S();
            }
            if (this.f7x0) {
                this.f7x0 = false;
                int i16 = this.f4u0;
                if (i16 != 0 && i16 != 1) {
                    if (i16 == 2 || i16 == 3) {
                        dVar.d(eVar2.f31i, this.f38c0);
                        dVar.d(eVar4.f31i, this.f38c0);
                        return;
                    }
                    return;
                }
                dVar.d(eVar.f31i, this.f36b0);
                dVar.d(eVar3.f31i, this.f36b0);
                return;
            }
            for (int i17 = 0; i17 < this.f111t0; i17++) {
                g gVar = this.f110s0[i17];
                if ((this.f5v0 || gVar.d()) && ((((i13 = this.f4u0) == 0 || i13 == 1) && gVar.V[0] == g.b.MATCH_CONSTRAINT && gVar.K.f29f != null && gVar.M.f29f != null) || ((i13 == 2 || i13 == 3) && gVar.V[1] == g.b.MATCH_CONSTRAINT && gVar.L.f29f != null && gVar.N.f29f != null))) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
            if (!eVar.g() && !eVar3.g()) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (!eVar2.g() && !eVar4.g()) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (!z11 && (((i12 = this.f4u0) == 0 && z12) || ((i12 == 2 && z13) || ((i12 == 1 && z12) || (i12 == 3 && z13))))) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (!z14) {
                i10 = 4;
            } else {
                i10 = 5;
            }
            int i18 = 0;
            while (i18 < this.f111t0) {
                g gVar2 = this.f110s0[i18];
                if (this.f5v0 || gVar2.d()) {
                    y.g k10 = dVar.k(gVar2.S[this.f4u0]);
                    int i19 = this.f4u0;
                    e eVar7 = gVar2.S[i19];
                    eVar7.f31i = k10;
                    e eVar8 = eVar7.f29f;
                    if (eVar8 != null && eVar8.f27d == this) {
                        i11 = eVar7.f30g + 0;
                    } else {
                        i11 = 0;
                    }
                    if (i19 != 0 && i19 != i14) {
                        y.g gVar3 = eVar6.f31i;
                        int i20 = this.f6w0 + i11;
                        y.b l10 = dVar.l();
                        y.g m4 = dVar.m();
                        m4.f36440d = 0;
                        l10.c(gVar3, k10, m4, i20);
                        dVar.c(l10);
                    } else {
                        y.g gVar4 = eVar6.f31i;
                        int i21 = this.f6w0 - i11;
                        y.b l11 = dVar.l();
                        y.g m7 = dVar.m();
                        m7.f36440d = 0;
                        l11.d(gVar4, k10, m7, i21);
                        dVar.c(l11);
                    }
                    dVar.e(eVar6.f31i, k10, this.f6w0 + i11, i10);
                }
                i18++;
                i14 = 2;
            }
            int i22 = this.f4u0;
            if (i22 == 0) {
                dVar.e(eVar3.f31i, eVar.f31i, 0, 8);
                dVar.e(eVar.f31i, this.W.M.f31i, 0, 4);
                dVar.e(eVar.f31i, this.W.K.f31i, 0, 0);
                return;
            }
            if (i22 == 1) {
                dVar.e(eVar.f31i, eVar3.f31i, 0, 8);
                dVar.e(eVar.f31i, this.W.K.f31i, 0, 4);
                dVar.e(eVar.f31i, this.W.M.f31i, 0, 0);
            } else if (i22 == 2) {
                dVar.e(eVar4.f31i, eVar2.f31i, 0, 8);
                dVar.e(eVar2.f31i, this.W.N.f31i, 0, 4);
                dVar.e(eVar2.f31i, this.W.L.f31i, 0, 0);
            } else if (i22 == 3) {
                dVar.e(eVar2.f31i, eVar4.f31i, 0, 8);
                dVar.e(eVar2.f31i, this.W.L.f31i, 0, 4);
                dVar.e(eVar2.f31i, this.W.N.f31i, 0, 0);
            }
        }
    }

    @Override // a0.g
    public final boolean d() {
        return true;
    }

    @Override // a0.g
    public final String toString() {
        String n10 = a.n(new StringBuilder("[Barrier] "), this.f51k0, " {");
        for (int i10 = 0; i10 < this.f111t0; i10++) {
            g gVar = this.f110s0[i10];
            if (i10 > 0) {
                n10 = f.h(n10, ", ");
            }
            StringBuilder o10 = a.o(n10);
            o10.append(gVar.f51k0);
            n10 = o10.toString();
        }
        return f.h(n10, "}");
    }
}
