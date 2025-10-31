package a0;

import a0.g;
import androidx.constraintlayout.widget.ConstraintLayout;
import b0.b;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: Flow.java */
/* loaded from: classes.dex */
public final class i extends n {

    /* renamed from: c1, reason: collision with root package name */
    public g[] f84c1;
    public int F0 = -1;
    public int G0 = -1;
    public int H0 = -1;
    public int I0 = -1;
    public int J0 = -1;
    public int K0 = -1;
    public float L0 = 0.5f;
    public float M0 = 0.5f;
    public float N0 = 0.5f;
    public float O0 = 0.5f;
    public float P0 = 0.5f;
    public float Q0 = 0.5f;
    public int R0 = 0;
    public int S0 = 0;
    public int T0 = 2;
    public int U0 = 2;
    public int V0 = 0;
    public int W0 = -1;
    public int X0 = 0;
    public final ArrayList<a> Y0 = new ArrayList<>();
    public g[] Z0 = null;

    /* renamed from: a1, reason: collision with root package name */
    public g[] f82a1 = null;

    /* renamed from: b1, reason: collision with root package name */
    public int[] f83b1 = null;

    /* renamed from: d1, reason: collision with root package name */
    public int f85d1 = 0;

    /* compiled from: Flow.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        public int f86a;

        /* renamed from: d, reason: collision with root package name */
        public e f89d;

        /* renamed from: e, reason: collision with root package name */
        public e f90e;

        /* renamed from: f, reason: collision with root package name */
        public e f91f;

        /* renamed from: g, reason: collision with root package name */
        public e f92g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public int f93i;

        /* renamed from: j, reason: collision with root package name */
        public int f94j;

        /* renamed from: k, reason: collision with root package name */
        public int f95k;

        /* renamed from: q, reason: collision with root package name */
        public int f101q;

        /* renamed from: b, reason: collision with root package name */
        public g f87b = null;

        /* renamed from: c, reason: collision with root package name */
        public int f88c = 0;

        /* renamed from: l, reason: collision with root package name */
        public int f96l = 0;

        /* renamed from: m, reason: collision with root package name */
        public int f97m = 0;

        /* renamed from: n, reason: collision with root package name */
        public int f98n = 0;

        /* renamed from: o, reason: collision with root package name */
        public int f99o = 0;

        /* renamed from: p, reason: collision with root package name */
        public int f100p = 0;

        public a(int i10, e eVar, e eVar2, e eVar3, e eVar4, int i11) {
            this.h = 0;
            this.f93i = 0;
            this.f94j = 0;
            this.f95k = 0;
            this.f101q = 0;
            this.f86a = i10;
            this.f89d = eVar;
            this.f90e = eVar2;
            this.f91f = eVar3;
            this.f92g = eVar4;
            this.h = i.this.f117y0;
            this.f93i = i.this.f113u0;
            this.f94j = i.this.f118z0;
            this.f95k = i.this.f114v0;
            this.f101q = i11;
        }

        public final void a(g gVar) {
            int i10 = this.f86a;
            int i11 = 0;
            i iVar = i.this;
            if (i10 == 0) {
                int V = iVar.V(this.f101q, gVar);
                if (gVar.V[0] == g.b.MATCH_CONSTRAINT) {
                    this.f100p++;
                    V = 0;
                }
                int i12 = iVar.R0;
                if (gVar.f49j0 != 8) {
                    i11 = i12;
                }
                this.f96l = V + i11 + this.f96l;
                int U = iVar.U(this.f101q, gVar);
                if (this.f87b == null || this.f88c < U) {
                    this.f87b = gVar;
                    this.f88c = U;
                    this.f97m = U;
                }
            } else {
                int V2 = iVar.V(this.f101q, gVar);
                int U2 = iVar.U(this.f101q, gVar);
                if (gVar.V[1] == g.b.MATCH_CONSTRAINT) {
                    this.f100p++;
                    U2 = 0;
                }
                int i13 = iVar.S0;
                if (gVar.f49j0 != 8) {
                    i11 = i13;
                }
                this.f97m = U2 + i11 + this.f97m;
                if (this.f87b == null || this.f88c < V2) {
                    this.f87b = gVar;
                    this.f88c = V2;
                    this.f96l = V2;
                }
            }
            this.f99o++;
        }

        public final void b(int i10, boolean z10, boolean z11) {
            i iVar;
            boolean z12;
            int i11;
            int i12;
            int i13;
            g gVar;
            int i14;
            int i15;
            char c10;
            int i16;
            float f10;
            float f11;
            int i17;
            float f12;
            float f13;
            int i18;
            int i19;
            int i20;
            int i21 = this.f99o;
            int i22 = 0;
            while (true) {
                iVar = i.this;
                if (i22 >= i21 || (i20 = this.f98n + i22) >= iVar.f85d1) {
                    break;
                }
                g gVar2 = iVar.f84c1[i20];
                if (gVar2 != null) {
                    gVar2.E();
                }
                i22++;
            }
            if (i21 != 0 && this.f87b != null) {
                if (z11 && i10 == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                int i23 = -1;
                int i24 = -1;
                for (int i25 = 0; i25 < i21; i25++) {
                    if (z10) {
                        i19 = (i21 - 1) - i25;
                    } else {
                        i19 = i25;
                    }
                    int i26 = this.f98n + i19;
                    if (i26 >= iVar.f85d1) {
                        break;
                    }
                    g gVar3 = iVar.f84c1[i26];
                    if (gVar3 != null && gVar3.f49j0 == 0) {
                        if (i23 == -1) {
                            i23 = i25;
                        }
                        i24 = i25;
                    }
                }
                if (this.f86a == 0) {
                    g gVar4 = this.f87b;
                    gVar4.f55m0 = iVar.G0;
                    int i27 = this.f93i;
                    if (i10 > 0) {
                        i27 += iVar.S0;
                    }
                    e eVar = this.f90e;
                    e eVar2 = gVar4.L;
                    eVar2.a(eVar, i27);
                    e eVar3 = gVar4.N;
                    if (z11) {
                        eVar3.a(this.f92g, this.f95k);
                    }
                    if (i10 > 0) {
                        this.f90e.f27d.N.a(eVar2, 0);
                    }
                    if (iVar.U0 == 3 && !gVar4.F) {
                        for (int i28 = 0; i28 < i21; i28++) {
                            if (z10) {
                                i18 = (i21 - 1) - i28;
                            } else {
                                i18 = i28;
                            }
                            int i29 = this.f98n + i18;
                            if (i29 >= iVar.f85d1) {
                                break;
                            }
                            gVar = iVar.f84c1[i29];
                            if (gVar.F) {
                                break;
                            }
                        }
                    }
                    gVar = gVar4;
                    int i30 = 0;
                    g gVar5 = null;
                    while (i30 < i21) {
                        if (z10) {
                            i14 = (i21 - 1) - i30;
                        } else {
                            i14 = i30;
                        }
                        int i31 = this.f98n + i14;
                        if (i31 < iVar.f85d1) {
                            g gVar6 = iVar.f84c1[i31];
                            if (gVar6 == null) {
                                i15 = i21;
                                c10 = 3;
                            } else {
                                e eVar4 = gVar6.K;
                                if (i30 == 0) {
                                    gVar6.g(eVar4, this.f89d, this.h);
                                }
                                if (i14 == 0) {
                                    int i32 = iVar.F0;
                                    if (z10) {
                                        i16 = i32;
                                        f10 = 1.0f - iVar.L0;
                                    } else {
                                        i16 = i32;
                                        f10 = iVar.L0;
                                    }
                                    if (this.f98n == 0) {
                                        int i33 = iVar.H0;
                                        f11 = f10;
                                        if (i33 != -1) {
                                            if (z10) {
                                                f13 = 1.0f - iVar.N0;
                                            } else {
                                                f13 = iVar.N0;
                                            }
                                            f12 = f13;
                                            i17 = i33;
                                            gVar6.f53l0 = i17;
                                            gVar6.g0 = f12;
                                        }
                                    } else {
                                        f11 = f10;
                                    }
                                    if (z11 && (i17 = iVar.J0) != -1) {
                                        if (z10) {
                                            f12 = 1.0f - iVar.P0;
                                        } else {
                                            f12 = iVar.P0;
                                        }
                                    } else {
                                        i17 = i16;
                                        f12 = f11;
                                    }
                                    gVar6.f53l0 = i17;
                                    gVar6.g0 = f12;
                                }
                                if (i30 == i21 - 1) {
                                    i15 = i21;
                                    gVar6.g(gVar6.M, this.f91f, this.f94j);
                                } else {
                                    i15 = i21;
                                }
                                if (gVar5 != null) {
                                    int i34 = iVar.R0;
                                    e eVar5 = gVar5.M;
                                    eVar4.a(eVar5, i34);
                                    if (i30 == i23) {
                                        int i35 = this.h;
                                        if (eVar4.h()) {
                                            eVar4.h = i35;
                                        }
                                    }
                                    eVar5.a(eVar4, 0);
                                    if (i30 == i24 + 1) {
                                        int i36 = this.f94j;
                                        if (eVar5.h()) {
                                            eVar5.h = i36;
                                        }
                                    }
                                }
                                if (gVar6 != gVar4) {
                                    int i37 = iVar.U0;
                                    c10 = 3;
                                    if (i37 == 3 && gVar.F && gVar6 != gVar && gVar6.F) {
                                        gVar6.O.a(gVar.O, 0);
                                    } else {
                                        e eVar6 = gVar6.L;
                                        if (i37 != 0) {
                                            e eVar7 = gVar6.N;
                                            if (i37 != 1) {
                                                if (z12) {
                                                    eVar6.a(this.f90e, this.f93i);
                                                    eVar7.a(this.f92g, this.f95k);
                                                } else {
                                                    eVar6.a(eVar2, 0);
                                                    eVar7.a(eVar3, 0);
                                                }
                                            } else {
                                                eVar7.a(eVar3, 0);
                                            }
                                        } else {
                                            eVar6.a(eVar2, 0);
                                        }
                                    }
                                } else {
                                    c10 = 3;
                                }
                                gVar5 = gVar6;
                            }
                            i30++;
                            i21 = i15;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                g gVar7 = this.f87b;
                gVar7.f53l0 = iVar.F0;
                int i38 = this.h;
                if (i10 > 0) {
                    i38 += iVar.R0;
                }
                e eVar8 = gVar7.M;
                e eVar9 = gVar7.K;
                if (z10) {
                    eVar8.a(this.f91f, i38);
                    if (z11) {
                        eVar9.a(this.f89d, this.f94j);
                    }
                    if (i10 > 0) {
                        this.f91f.f27d.K.a(eVar8, 0);
                    }
                } else {
                    eVar9.a(this.f89d, i38);
                    if (z11) {
                        eVar8.a(this.f91f, this.f94j);
                    }
                    if (i10 > 0) {
                        this.f89d.f27d.M.a(eVar9, 0);
                    }
                }
                int i39 = 0;
                g gVar8 = null;
                while (i39 < i21) {
                    int i40 = this.f98n + i39;
                    if (i40 < iVar.f85d1) {
                        g gVar9 = iVar.f84c1[i40];
                        if (gVar9 == null) {
                            gVar9 = gVar8;
                        } else {
                            e eVar10 = gVar9.L;
                            if (i39 == 0) {
                                gVar9.g(eVar10, this.f90e, this.f93i);
                                int i41 = iVar.G0;
                                float f14 = iVar.M0;
                                if (this.f98n == 0) {
                                    i13 = iVar.I0;
                                    i11 = i41;
                                    i12 = -1;
                                    if (i13 != -1) {
                                        f14 = iVar.O0;
                                        gVar9.f55m0 = i13;
                                        gVar9.f45h0 = f14;
                                    }
                                } else {
                                    i11 = i41;
                                    i12 = -1;
                                }
                                if (z11 && (i13 = iVar.K0) != i12) {
                                    f14 = iVar.Q0;
                                } else {
                                    i13 = i11;
                                }
                                gVar9.f55m0 = i13;
                                gVar9.f45h0 = f14;
                            }
                            if (i39 == i21 - 1) {
                                gVar9.g(gVar9.N, this.f92g, this.f95k);
                            }
                            if (gVar8 != null) {
                                int i42 = iVar.S0;
                                e eVar11 = gVar8.N;
                                eVar10.a(eVar11, i42);
                                if (i39 == i23) {
                                    int i43 = this.f93i;
                                    if (eVar10.h()) {
                                        eVar10.h = i43;
                                    }
                                }
                                eVar11.a(eVar10, 0);
                                if (i39 == i24 + 1) {
                                    int i44 = this.f95k;
                                    if (eVar11.h()) {
                                        eVar11.h = i44;
                                    }
                                }
                            }
                            if (gVar9 != gVar7) {
                                e eVar12 = gVar9.M;
                                e eVar13 = gVar9.K;
                                if (z10) {
                                    int i45 = iVar.T0;
                                    if (i45 != 0) {
                                        if (i45 != 1) {
                                            if (i45 == 2) {
                                                eVar13.a(eVar9, 0);
                                                eVar12.a(eVar8, 0);
                                            }
                                        } else {
                                            eVar13.a(eVar9, 0);
                                        }
                                    } else {
                                        eVar12.a(eVar8, 0);
                                    }
                                    i39++;
                                    gVar8 = gVar9;
                                } else {
                                    int i46 = iVar.T0;
                                    if (i46 != 0) {
                                        if (i46 != 1) {
                                            if (i46 == 2) {
                                                if (z12) {
                                                    eVar13.a(this.f89d, this.h);
                                                    eVar12.a(this.f91f, this.f94j);
                                                } else {
                                                    eVar13.a(eVar9, 0);
                                                    eVar12.a(eVar8, 0);
                                                }
                                            }
                                        } else {
                                            eVar12.a(eVar8, 0);
                                        }
                                    } else {
                                        eVar13.a(eVar9, 0);
                                    }
                                    i39++;
                                    gVar8 = gVar9;
                                }
                            }
                        }
                        i39++;
                        gVar8 = gVar9;
                    } else {
                        return;
                    }
                }
            }
        }

        public final int c() {
            if (this.f86a == 1) {
                return this.f97m - i.this.S0;
            }
            return this.f97m;
        }

        public final int d() {
            if (this.f86a == 0) {
                return this.f96l - i.this.R0;
            }
            return this.f96l;
        }

        public final void e(int i10) {
            int i11 = this.f100p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f99o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = this.f98n;
                int i16 = i15 + i14;
                i iVar = i.this;
                if (i16 >= iVar.f85d1) {
                    break;
                }
                g gVar = iVar.f84c1[i15 + i14];
                if (this.f86a == 0) {
                    if (gVar != null) {
                        g.b[] bVarArr = gVar.V;
                        if (bVarArr[0] == g.b.MATCH_CONSTRAINT && gVar.f66s == 0) {
                            iVar.T(gVar, g.b.FIXED, i13, bVarArr[1], gVar.l());
                        }
                    }
                } else if (gVar != null) {
                    g.b[] bVarArr2 = gVar.V;
                    if (bVarArr2[1] == g.b.MATCH_CONSTRAINT && gVar.f67t == 0) {
                        iVar.T(gVar, bVarArr2[0], gVar.r(), g.b.FIXED, i13);
                    }
                }
            }
            this.f96l = 0;
            this.f97m = 0;
            this.f87b = null;
            this.f88c = 0;
            int i17 = this.f99o;
            for (int i18 = 0; i18 < i17; i18++) {
                int i19 = this.f98n + i18;
                i iVar2 = i.this;
                if (i19 < iVar2.f85d1) {
                    g gVar2 = iVar2.f84c1[i19];
                    if (this.f86a == 0) {
                        int r10 = gVar2.r();
                        int i20 = iVar2.R0;
                        if (gVar2.f49j0 == 8) {
                            i20 = 0;
                        }
                        this.f96l = r10 + i20 + this.f96l;
                        int U = iVar2.U(this.f101q, gVar2);
                        if (this.f87b == null || this.f88c < U) {
                            this.f87b = gVar2;
                            this.f88c = U;
                            this.f97m = U;
                        }
                    } else {
                        int V = iVar2.V(this.f101q, gVar2);
                        int U2 = iVar2.U(this.f101q, gVar2);
                        int i21 = iVar2.S0;
                        if (gVar2.f49j0 == 8) {
                            i21 = 0;
                        }
                        this.f97m = U2 + i21 + this.f97m;
                        if (this.f87b == null || this.f88c < V) {
                            this.f87b = gVar2;
                            this.f88c = V;
                            this.f96l = V;
                        }
                    }
                } else {
                    return;
                }
            }
        }

        public final void f(int i10, e eVar, e eVar2, e eVar3, e eVar4, int i11, int i12, int i13, int i14, int i15) {
            this.f86a = i10;
            this.f89d = eVar;
            this.f90e = eVar2;
            this.f91f = eVar3;
            this.f92g = eVar4;
            this.h = i11;
            this.f93i = i12;
            this.f94j = i13;
            this.f95k = i14;
            this.f101q = i15;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0421  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:277:0x0518 -> B:217:0x052c). Please report as a decompilation issue!!! */
    @Override // a0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int[] iArr;
        a aVar;
        int i19;
        char c10;
        int i20;
        int i21;
        int i22;
        int i23;
        i iVar;
        int i24;
        int i25;
        int i26;
        int i27;
        int[] iArr2;
        int i28;
        int i29;
        boolean z10;
        i iVar2;
        int i30;
        int i31;
        int i32;
        g.b[] bVarArr;
        int i33;
        boolean z11;
        int i34;
        boolean z12;
        int i35;
        int i36;
        ArrayList<a> arrayList;
        boolean z13;
        g.b[] bVarArr2;
        g gVar;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        i iVar3;
        g[] gVarArr;
        int[] iArr3;
        boolean z14;
        int i44;
        int i45;
        int i46;
        int i47;
        boolean z15;
        int i48;
        i iVar4;
        int i49;
        int[] iArr4;
        int i50;
        int i51;
        int i52;
        int i53;
        int i54;
        g gVar2;
        g[] gVarArr2;
        int i55;
        int i56;
        boolean z16;
        int i57;
        int i58;
        boolean z17;
        int i59;
        int i60;
        ArrayList<a> arrayList2;
        boolean z18;
        int i61;
        int i62;
        int[] iArr5;
        g gVar3;
        int i63;
        b.InterfaceC0069b interfaceC0069b;
        boolean z19;
        boolean z20;
        boolean z21;
        if (this.f111t0 > 0) {
            g gVar4 = this.W;
            if (gVar4 != null) {
                interfaceC0069b = ((h) gVar4).f78w0;
            } else {
                interfaceC0069b = null;
            }
            if (interfaceC0069b == null) {
                z19 = false;
            } else {
                for (int i64 = 0; i64 < this.f111t0; i64++) {
                    g gVar5 = this.f110s0[i64];
                    if (gVar5 != null && !(gVar5 instanceof j)) {
                        g.b k10 = gVar5.k(0);
                        g.b k11 = gVar5.k(1);
                        g.b bVar = g.b.MATCH_CONSTRAINT;
                        if (k10 == bVar && gVar5.f66s != 1 && k11 == bVar && gVar5.f67t != 1) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        if (!z20) {
                            if (k10 == bVar) {
                                k10 = g.b.WRAP_CONTENT;
                            }
                            if (k11 == bVar) {
                                k11 = g.b.WRAP_CONTENT;
                            }
                            b.a aVar2 = this.D0;
                            aVar2.f6330a = k10;
                            aVar2.f6331b = k11;
                            aVar2.f6332c = gVar5.r();
                            aVar2.f6333d = gVar5.l();
                            ((ConstraintLayout.c) interfaceC0069b).b(gVar5, aVar2);
                            gVar5.O(aVar2.f6334e);
                            gVar5.L(aVar2.f6335f);
                            int i65 = aVar2.f6336g;
                            gVar5.f40d0 = i65;
                            if (i65 > 0) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            gVar5.F = z21;
                        }
                    }
                }
                z19 = true;
            }
            if (!z19) {
                this.B0 = 0;
                this.C0 = 0;
                this.A0 = false;
                return;
            }
        }
        int i66 = this.f117y0;
        int i67 = this.f118z0;
        int i68 = this.f113u0;
        int i69 = this.f114v0;
        int[] iArr6 = new int[2];
        int i70 = (i11 - i66) - i67;
        int i71 = this.X0;
        if (i71 == 1) {
            i70 = (i13 - i68) - i69;
        }
        int i72 = i70;
        if (i71 == 0) {
            if (this.F0 == -1) {
                this.F0 = 0;
            }
            if (this.G0 == -1) {
                this.G0 = 0;
            }
        } else {
            if (this.F0 == -1) {
                this.F0 = 0;
            }
            if (this.G0 == -1) {
                this.G0 = 0;
            }
        }
        g[] gVarArr3 = this.f110s0;
        int i73 = 0;
        int i74 = 0;
        while (true) {
            i14 = this.f111t0;
            if (i73 >= i14) {
                break;
            }
            if (this.f110s0[i73].f49j0 == 8) {
                i74++;
            }
            i73++;
        }
        if (i74 > 0) {
            gVarArr3 = new g[i14 - i74];
            i14 = 0;
            for (int i75 = 0; i75 < this.f111t0; i75++) {
                g gVar6 = this.f110s0[i75];
                if (gVar6.f49j0 != 8) {
                    gVarArr3[i14] = gVar6;
                    i14++;
                }
            }
        }
        g[] gVarArr4 = gVarArr3;
        this.f84c1 = gVarArr4;
        this.f85d1 = i14;
        int i76 = this.V0;
        ArrayList<a> arrayList3 = this.Y0;
        if (i76 != 0) {
            e eVar = this.L;
            e eVar2 = this.K;
            e eVar3 = this.M;
            e eVar4 = this.N;
            g.b[] bVarArr3 = this.V;
            if (i76 != 1) {
                if (i76 != 2) {
                    if (i76 == 3) {
                        int i77 = this.X0;
                        if (i14 != 0) {
                            arrayList3.clear();
                            i15 = i66;
                            i16 = i67;
                            ArrayList<a> arrayList4 = arrayList3;
                            i17 = i68;
                            int i78 = i14;
                            int i79 = i72;
                            a aVar3 = new a(i77, this.K, this.L, this.M, this.N, i79);
                            arrayList4.add(aVar3);
                            if (i77 == 0) {
                                a aVar4 = aVar3;
                                int i80 = 0;
                                i56 = 0;
                                int i81 = 0;
                                int i82 = 0;
                                while (i82 < i78) {
                                    int i83 = i80 + 1;
                                    g gVar7 = gVarArr4[i82];
                                    int i84 = i79;
                                    int V = V(i84, gVar7);
                                    if (gVar7.V[0] == g.b.MATCH_CONSTRAINT) {
                                        i56++;
                                    }
                                    int i85 = i56;
                                    if ((i81 == i84 || this.R0 + i81 + V > i84) && aVar4.f87b != null) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (!z18 && i82 > 0 && (i63 = this.W0) > 0 && i83 > i63) {
                                        z18 = true;
                                    }
                                    if (z18) {
                                        i62 = i69;
                                        i61 = i84;
                                        iArr5 = iArr6;
                                        gVar3 = gVar7;
                                        a aVar5 = new a(i77, this.K, this.L, this.M, this.N, i61);
                                        aVar5.f98n = i82;
                                        arrayList4.add(aVar5);
                                        aVar4 = aVar5;
                                        i81 = V;
                                        i80 = i83;
                                    } else {
                                        i61 = i84;
                                        i62 = i69;
                                        iArr5 = iArr6;
                                        gVar3 = gVar7;
                                        if (i82 > 0) {
                                            V = this.R0 + V + i81;
                                        }
                                        i81 = V;
                                        i80 = 0;
                                    }
                                    aVar4.a(gVar3);
                                    i82++;
                                    i56 = i85;
                                    i69 = i62;
                                    i79 = i61;
                                    iArr6 = iArr5;
                                }
                                iArr = iArr6;
                                int i86 = i79;
                                i18 = i69;
                                i55 = i86;
                            } else {
                                iArr = iArr6;
                                int i87 = i79;
                                i18 = i69;
                                a aVar6 = aVar3;
                                int i88 = 0;
                                int i89 = 0;
                                int i90 = 0;
                                while (i90 < i78) {
                                    g gVar8 = gVarArr4[i90];
                                    int i91 = i87;
                                    int U = U(i91, gVar8);
                                    if (gVar8.V[1] == g.b.MATCH_CONSTRAINT) {
                                        i88++;
                                    }
                                    int i92 = i88;
                                    if ((i89 == i91 || this.S0 + i89 + U > i91) && aVar6.f87b != null) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    if (!z16 && i90 > 0 && (i58 = this.W0) > 0 && i58 < 0) {
                                        z16 = true;
                                    }
                                    if (z16) {
                                        i57 = i78;
                                        a aVar7 = new a(i77, this.K, this.L, this.M, this.N, i91);
                                        aVar7.f98n = i90;
                                        arrayList4.add(aVar7);
                                        aVar6 = aVar7;
                                    } else {
                                        i57 = i78;
                                        if (i90 > 0) {
                                            i89 = this.S0 + U + i89;
                                            aVar6.a(gVar8);
                                            i90++;
                                            i88 = i92;
                                            i78 = i57;
                                            i87 = i91;
                                        }
                                    }
                                    i89 = U;
                                    aVar6.a(gVar8);
                                    i90++;
                                    i88 = i92;
                                    i78 = i57;
                                    i87 = i91;
                                }
                                i55 = i87;
                                i56 = i88;
                            }
                            int size = arrayList4.size();
                            int i93 = this.f117y0;
                            int i94 = this.f113u0;
                            int i95 = this.f118z0;
                            int i96 = this.f114v0;
                            g.b bVar2 = bVarArr3[0];
                            g.b bVar3 = g.b.WRAP_CONTENT;
                            if (bVar2 != bVar3 && bVarArr3[1] != bVar3) {
                                z17 = false;
                            } else {
                                z17 = true;
                            }
                            if (i56 > 0 && z17) {
                                for (int i97 = 0; i97 < size; i97++) {
                                    a aVar8 = arrayList4.get(i97);
                                    if (i77 == 0) {
                                        aVar8.e(i55 - aVar8.d());
                                    } else {
                                        aVar8.e(i55 - aVar8.c());
                                    }
                                }
                            }
                            int i98 = i93;
                            int i99 = i94;
                            e eVar5 = eVar2;
                            e eVar6 = eVar;
                            e eVar7 = eVar3;
                            e eVar8 = eVar4;
                            int i100 = 0;
                            int i101 = 0;
                            int i102 = 0;
                            while (i100 < size) {
                                int i103 = i96;
                                a aVar9 = arrayList4.get(i100);
                                if (i77 == 0) {
                                    if (i100 < size - 1) {
                                        eVar8 = arrayList4.get(i100 + 1).f87b.L;
                                        arrayList2 = arrayList4;
                                        i60 = 0;
                                    } else {
                                        i60 = this.f114v0;
                                        arrayList2 = arrayList4;
                                        eVar8 = eVar4;
                                    }
                                    e eVar9 = aVar9.f87b.N;
                                    aVar9.f(i77, eVar5, eVar6, eVar7, eVar8, i98, i99, i95, i60, i55);
                                    int max = Math.max(i101, aVar9.d());
                                    int c11 = aVar9.c() + i102;
                                    if (i100 > 0) {
                                        c11 += this.S0;
                                    }
                                    i59 = size;
                                    i101 = max;
                                    i102 = c11;
                                    eVar6 = eVar9;
                                    i96 = i60;
                                    arrayList4 = arrayList2;
                                    i99 = 0;
                                } else {
                                    ArrayList<a> arrayList5 = arrayList4;
                                    if (i100 < size - 1) {
                                        arrayList4 = arrayList5;
                                        i59 = size;
                                        eVar7 = arrayList4.get(i100 + 1).f87b.K;
                                        i95 = 0;
                                    } else {
                                        arrayList4 = arrayList5;
                                        i95 = this.f118z0;
                                        i59 = size;
                                        eVar7 = eVar3;
                                    }
                                    e eVar10 = aVar9.f87b.M;
                                    aVar9.f(i77, eVar5, eVar6, eVar7, eVar8, i98, i99, i95, i103, i55);
                                    int d5 = aVar9.d() + i101;
                                    int max2 = Math.max(i102, aVar9.c());
                                    if (i100 > 0) {
                                        d5 += this.R0;
                                    }
                                    i101 = d5;
                                    i102 = max2;
                                    i96 = i103;
                                    i98 = 0;
                                    eVar5 = eVar10;
                                }
                                i100++;
                                size = i59;
                            }
                            iArr[0] = i101;
                            iArr[1] = i102;
                        }
                    }
                    i15 = i66;
                    i16 = i67;
                    i17 = i68;
                    i18 = i69;
                    iArr = iArr6;
                } else {
                    int i104 = i14;
                    g[] gVarArr5 = gVarArr4;
                    iArr = iArr6;
                    int i105 = this.X0;
                    if (i105 == 0) {
                        int i106 = this.W0;
                        i38 = i104;
                        if (i106 <= 0) {
                            int i107 = 0;
                            int i108 = 0;
                            for (int i109 = 0; i109 < i38; i109++) {
                                if (i109 > 0) {
                                    i107 += this.R0;
                                }
                                g gVar9 = gVarArr5[i109];
                                if (gVar9 != null) {
                                    int V2 = V(i72, gVar9) + i107;
                                    if (V2 > i72) {
                                        break;
                                    }
                                    i108++;
                                    i107 = V2;
                                }
                            }
                            i106 = i108;
                        }
                        i40 = i106;
                        i39 = 0;
                    } else {
                        i38 = i104;
                        i39 = this.W0;
                        if (i39 <= 0) {
                            int i110 = 0;
                            int i111 = 0;
                            for (int i112 = 0; i112 < i38; i112++) {
                                if (i112 > 0) {
                                    i110 += this.S0;
                                }
                                g gVar10 = gVarArr5[i112];
                                if (gVar10 != null) {
                                    int U2 = U(i72, gVar10) + i110;
                                    if (U2 > i72) {
                                        break;
                                    }
                                    i111++;
                                    i110 = U2;
                                }
                            }
                            i39 = i111;
                        }
                        i40 = 0;
                    }
                    if (this.f83b1 == null) {
                        this.f83b1 = new int[2];
                    }
                    if ((i39 == 0 && i105 == 1) || (i40 == 0 && i105 == 0)) {
                        i48 = i11;
                        i54 = i12;
                        i51 = i13;
                        i53 = i105;
                        i49 = i39;
                        i52 = i40;
                        iVar4 = this;
                        iVar2 = iVar4;
                        i24 = i66;
                        i25 = i67;
                        i26 = i68;
                        i27 = i69;
                        iArr4 = iArr;
                        z15 = true;
                        i50 = i10;
                        i10 = i50;
                        iVar3 = iVar4;
                        i45 = i54;
                        i41 = i53;
                        i43 = i52;
                        iArr3 = iArr;
                        iArr = iArr4;
                        z14 = z15;
                        i44 = i48;
                        i30 = i51;
                        i42 = i49;
                        gVarArr = gVarArr5;
                        while (!z14) {
                        }
                        int[] iArr7 = iVar3.f83b1;
                        iArr7[0] = i43;
                        iArr7[1] = i42;
                        i20 = i10;
                        i32 = i44;
                        i31 = i45;
                        iArr2 = iArr;
                        i23 = i30;
                        iVar = iVar2;
                        i19 = 0;
                        i22 = i31;
                        i21 = i32;
                        c10 = 1;
                        int i113 = iArr2[i19] + i24 + i25;
                        int i114 = iArr2[c10] + i26 + i27;
                        if (i20 != 1073741824) {
                        }
                        if (i22 != 1073741824) {
                        }
                        iVar.B0 = i28;
                        iVar.C0 = i29;
                        iVar.O(i28);
                        iVar.L(i29);
                        if (iVar.f111t0 <= 0) {
                        }
                        iVar.A0 = z10;
                    }
                    i30 = i13;
                    i41 = i105;
                    i42 = i39;
                    i43 = i40;
                    iVar3 = this;
                    iVar2 = iVar3;
                    i24 = i66;
                    i25 = i67;
                    i26 = i68;
                    i27 = i69;
                    gVarArr = gVarArr5;
                    iArr3 = iArr;
                    z14 = false;
                    i44 = i11;
                    i45 = i12;
                    while (!z14) {
                        if (i41 == 0) {
                            i46 = i44;
                            i47 = i45;
                            i42 = (int) Math.ceil(i38 / i43);
                        } else {
                            i46 = i44;
                            i47 = i45;
                            i43 = (int) Math.ceil(i38 / i42);
                        }
                        g[] gVarArr6 = iVar3.f82a1;
                        if (gVarArr6 != null && gVarArr6.length >= i43) {
                            Arrays.fill(gVarArr6, (Object) null);
                        } else {
                            iVar3.f82a1 = new g[i43];
                        }
                        g[] gVarArr7 = iVar3.Z0;
                        if (gVarArr7 != null && gVarArr7.length >= i42) {
                            Arrays.fill(gVarArr7, (Object) null);
                        } else {
                            iVar3.Z0 = new g[i42];
                        }
                        for (int i115 = 0; i115 < i43; i115++) {
                            int i116 = 0;
                            while (i116 < i42) {
                                int i117 = (i116 * i43) + i115;
                                int i118 = i30;
                                if (i41 == 1) {
                                    i117 = (i115 * i42) + i116;
                                }
                                int i119 = i117;
                                int i120 = i38;
                                if (i119 >= gVarArr.length || (gVar2 = gVarArr[i119]) == null) {
                                    gVarArr2 = gVarArr;
                                } else {
                                    int V3 = iVar3.V(i72, gVar2);
                                    gVarArr2 = gVarArr;
                                    g gVar11 = iVar3.f82a1[i115];
                                    if (gVar11 == null || gVar11.r() < V3) {
                                        iVar3.f82a1[i115] = gVar2;
                                    }
                                    int U3 = iVar3.U(i72, gVar2);
                                    g gVar12 = iVar3.Z0[i116];
                                    if (gVar12 == null || gVar12.l() < U3) {
                                        iVar3.Z0[i116] = gVar2;
                                    }
                                }
                                i116++;
                                i30 = i118;
                                i38 = i120;
                                gVarArr = gVarArr2;
                            }
                        }
                        int i121 = i30;
                        g[] gVarArr8 = gVarArr;
                        int i122 = i38;
                        int i123 = 0;
                        for (int i124 = 0; i124 < i43; i124++) {
                            g gVar13 = iVar3.f82a1[i124];
                            if (gVar13 != null) {
                                if (i124 > 0) {
                                    i123 += iVar3.R0;
                                }
                                i123 = iVar3.V(i72, gVar13) + i123;
                            }
                        }
                        int i125 = 0;
                        for (int i126 = 0; i126 < i42; i126++) {
                            g gVar14 = iVar3.Z0[i126];
                            if (gVar14 != null) {
                                if (i126 > 0) {
                                    i125 += iVar3.S0;
                                }
                                i125 = iVar3.U(i72, gVar14) + i125;
                            }
                        }
                        iArr3[0] = i123;
                        z15 = true;
                        iArr3[1] = i125;
                        if (i41 == 0) {
                            if (i123 > i72 && i43 > 1) {
                                i43--;
                                i44 = i46;
                                i45 = i47;
                                i30 = i121;
                                i38 = i122;
                                gVarArr = gVarArr8;
                            }
                            i48 = i46;
                            iVar4 = iVar3;
                            i49 = i42;
                            i38 = i122;
                            gVarArr5 = gVarArr8;
                            iArr4 = iArr;
                            i50 = i10;
                            i51 = i121;
                            iArr = iArr3;
                            i52 = i43;
                            i53 = i41;
                            i54 = i47;
                        } else {
                            if (i125 > i72 && i42 > 1) {
                                i42--;
                                i44 = i46;
                                i45 = i47;
                                i30 = i121;
                                i38 = i122;
                                gVarArr = gVarArr8;
                            }
                            i48 = i46;
                            iVar4 = iVar3;
                            i49 = i42;
                            i38 = i122;
                            gVarArr5 = gVarArr8;
                            iArr4 = iArr;
                            i50 = i10;
                            i51 = i121;
                            iArr = iArr3;
                            i52 = i43;
                            i53 = i41;
                            i54 = i47;
                        }
                        i10 = i50;
                        iVar3 = iVar4;
                        i45 = i54;
                        i41 = i53;
                        i43 = i52;
                        iArr3 = iArr;
                        iArr = iArr4;
                        z14 = z15;
                        i44 = i48;
                        i30 = i51;
                        i42 = i49;
                        gVarArr = gVarArr5;
                        while (!z14) {
                        }
                    }
                    int[] iArr72 = iVar3.f83b1;
                    iArr72[0] = i43;
                    iArr72[1] = i42;
                    i20 = i10;
                    i32 = i44;
                    i31 = i45;
                    iArr2 = iArr;
                    i23 = i30;
                    iVar = iVar2;
                    i19 = 0;
                    i22 = i31;
                    i21 = i32;
                    c10 = 1;
                    int i1132 = iArr2[i19] + i24 + i25;
                    int i1142 = iArr2[c10] + i26 + i27;
                    if (i20 != 1073741824) {
                        i28 = i21;
                    } else if (i20 == Integer.MIN_VALUE) {
                        i28 = Math.min(i1132, i21);
                    } else if (i20 == 0) {
                        i28 = i1132;
                    } else {
                        i28 = i19;
                    }
                    if (i22 != 1073741824) {
                        i29 = i23;
                    } else if (i22 == Integer.MIN_VALUE) {
                        i29 = Math.min(i1142, i23);
                    } else if (i22 == 0) {
                        i29 = i1142;
                    } else {
                        i29 = i19;
                    }
                    iVar.B0 = i28;
                    iVar.C0 = i29;
                    iVar.O(i28);
                    iVar.L(i29);
                    if (iVar.f111t0 <= 0) {
                        z10 = c10;
                    } else {
                        z10 = i19;
                    }
                    iVar.A0 = z10;
                }
            } else {
                int i127 = i14;
                i15 = i66;
                i16 = i67;
                i17 = i68;
                i18 = i69;
                iArr = iArr6;
                ArrayList<a> arrayList6 = arrayList3;
                int i128 = this.X0;
                if (i127 != 0) {
                    arrayList6.clear();
                    a aVar10 = new a(i128, this.K, this.L, this.M, this.N, i72);
                    arrayList6.add(aVar10);
                    if (i128 == 0) {
                        i33 = 0;
                        int i129 = 0;
                        int i130 = 0;
                        while (i130 < i127) {
                            g gVar15 = gVarArr4[i130];
                            int V4 = V(i72, gVar15);
                            if (gVar15.V[0] == g.b.MATCH_CONSTRAINT) {
                                i33++;
                            }
                            int i131 = i33;
                            if ((i129 == i72 || this.R0 + i129 + V4 > i72) && aVar10.f87b != null) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (!z13 && i130 > 0 && (i37 = this.W0) > 0 && i130 % i37 == 0) {
                                z13 = true;
                            }
                            if (z13) {
                                bVarArr2 = bVarArr3;
                                gVar = gVar15;
                                aVar10 = new a(i128, this.K, this.L, this.M, this.N, i72);
                                aVar10.f98n = i130;
                                arrayList6.add(aVar10);
                            } else {
                                bVarArr2 = bVarArr3;
                                gVar = gVar15;
                                if (i130 > 0) {
                                    i129 = this.R0 + V4 + i129;
                                    aVar10.a(gVar);
                                    i130++;
                                    i33 = i131;
                                    bVarArr3 = bVarArr2;
                                }
                            }
                            i129 = V4;
                            aVar10.a(gVar);
                            i130++;
                            i33 = i131;
                            bVarArr3 = bVarArr2;
                        }
                        bVarArr = bVarArr3;
                    } else {
                        bVarArr = bVarArr3;
                        i33 = 0;
                        int i132 = 0;
                        int i133 = 0;
                        while (i133 < i127) {
                            g gVar16 = gVarArr4[i133];
                            int U4 = U(i72, gVar16);
                            if (gVar16.V[1] == g.b.MATCH_CONSTRAINT) {
                                i33++;
                            }
                            int i134 = i33;
                            if ((i132 == i72 || this.S0 + i132 + U4 > i72) && aVar10.f87b != null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (!z11 && i133 > 0 && (i34 = this.W0) > 0 && i133 % i34 == 0) {
                                z11 = true;
                            }
                            if (z11) {
                                aVar10 = new a(i128, this.K, this.L, this.M, this.N, i72);
                                aVar10.f98n = i133;
                                arrayList6.add(aVar10);
                            } else if (i133 > 0) {
                                i132 = this.S0 + U4 + i132;
                                aVar10.a(gVar16);
                                i133++;
                                i33 = i134;
                            }
                            i132 = U4;
                            aVar10.a(gVar16);
                            i133++;
                            i33 = i134;
                        }
                    }
                    int size2 = arrayList6.size();
                    int i135 = this.f117y0;
                    int i136 = this.f113u0;
                    int i137 = this.f118z0;
                    int i138 = this.f114v0;
                    g.b bVar4 = bVarArr[0];
                    g.b bVar5 = g.b.WRAP_CONTENT;
                    if (bVar4 != bVar5 && bVarArr[1] != bVar5) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (i33 > 0 && z12) {
                        for (int i139 = 0; i139 < size2; i139++) {
                            a aVar11 = arrayList6.get(i139);
                            if (i128 == 0) {
                                aVar11.e(i72 - aVar11.d());
                            } else {
                                aVar11.e(i72 - aVar11.c());
                            }
                        }
                    }
                    int i140 = i135;
                    int i141 = i136;
                    e eVar11 = eVar2;
                    e eVar12 = eVar;
                    e eVar13 = eVar3;
                    e eVar14 = eVar4;
                    int i142 = 0;
                    int i143 = 0;
                    int i144 = 0;
                    while (i142 < size2) {
                        int i145 = i138;
                        a aVar12 = arrayList6.get(i142);
                        if (i128 == 0) {
                            if (i142 < size2 - 1) {
                                eVar14 = arrayList6.get(i142 + 1).f87b.L;
                                arrayList = arrayList6;
                                i36 = 0;
                            } else {
                                i36 = this.f114v0;
                                arrayList = arrayList6;
                                eVar14 = eVar4;
                            }
                            e eVar15 = aVar12.f87b.N;
                            aVar12.f(i128, eVar11, eVar12, eVar13, eVar14, i140, i141, i137, i36, i72);
                            int max3 = Math.max(i143, aVar12.d());
                            int c12 = aVar12.c() + i144;
                            if (i142 > 0) {
                                c12 += this.S0;
                            }
                            i35 = size2;
                            i143 = max3;
                            i144 = c12;
                            eVar12 = eVar15;
                            i138 = i36;
                            arrayList6 = arrayList;
                            i141 = 0;
                        } else {
                            ArrayList<a> arrayList7 = arrayList6;
                            if (i142 < size2 - 1) {
                                arrayList6 = arrayList7;
                                i35 = size2;
                                eVar13 = arrayList6.get(i142 + 1).f87b.K;
                                i137 = 0;
                            } else {
                                arrayList6 = arrayList7;
                                i137 = this.f118z0;
                                i35 = size2;
                                eVar13 = eVar3;
                            }
                            e eVar16 = aVar12.f87b.M;
                            aVar12.f(i128, eVar11, eVar12, eVar13, eVar14, i140, i141, i137, i145, i72);
                            int d10 = aVar12.d() + i143;
                            int max4 = Math.max(i144, aVar12.c());
                            if (i142 > 0) {
                                d10 += this.R0;
                            }
                            i143 = d10;
                            i144 = max4;
                            i138 = i145;
                            i140 = 0;
                            eVar11 = eVar16;
                        }
                        i142++;
                        size2 = i35;
                    }
                    iArr[0] = i143;
                    iArr[1] = i144;
                }
            }
        } else {
            int i146 = i14;
            i15 = i66;
            i16 = i67;
            i17 = i68;
            i18 = i69;
            iArr = iArr6;
            int i147 = this.X0;
            if (i146 != 0) {
                if (arrayList3.size() == 0) {
                    aVar = new a(i147, this.K, this.L, this.M, this.N, i72);
                    arrayList3.add(aVar);
                } else {
                    aVar = arrayList3.get(0);
                    aVar.f88c = 0;
                    aVar.f87b = null;
                    aVar.f96l = 0;
                    aVar.f97m = 0;
                    aVar.f98n = 0;
                    aVar.f99o = 0;
                    aVar.f100p = 0;
                    aVar.f(i147, this.K, this.L, this.M, this.N, this.f117y0, this.f113u0, this.f118z0, this.f114v0, i72);
                }
                for (int i148 = 0; i148 < i146; i148++) {
                    aVar.a(gVarArr4[i148]);
                }
                i19 = 0;
                iArr[0] = aVar.d();
                c10 = 1;
                iArr[1] = aVar.c();
                i20 = i10;
                i21 = i11;
                i22 = i12;
                i23 = i13;
                iVar = this;
                i24 = i15;
                i25 = i16;
                i26 = i17;
                i27 = i18;
                iArr2 = iArr;
                int i11322 = iArr2[i19] + i24 + i25;
                int i11422 = iArr2[c10] + i26 + i27;
                if (i20 != 1073741824) {
                }
                if (i22 != 1073741824) {
                }
                iVar.B0 = i28;
                iVar.C0 = i29;
                iVar.O(i28);
                iVar.L(i29);
                if (iVar.f111t0 <= 0) {
                }
                iVar.A0 = z10;
            }
        }
        i20 = i10;
        i32 = i11;
        i31 = i12;
        i30 = i13;
        iVar2 = this;
        i24 = i15;
        i25 = i16;
        i26 = i17;
        i27 = i18;
        iArr2 = iArr;
        i23 = i30;
        iVar = iVar2;
        i19 = 0;
        i22 = i31;
        i21 = i32;
        c10 = 1;
        int i113222 = iArr2[i19] + i24 + i25;
        int i114222 = iArr2[c10] + i26 + i27;
        if (i20 != 1073741824) {
        }
        if (i22 != 1073741824) {
        }
        iVar.B0 = i28;
        iVar.C0 = i29;
        iVar.O(i28);
        iVar.L(i29);
        if (iVar.f111t0 <= 0) {
        }
        iVar.A0 = z10;
    }

    public final int U(int i10, g gVar) {
        if (gVar == null) {
            return 0;
        }
        g.b[] bVarArr = gVar.V;
        if (bVarArr[1] == g.b.MATCH_CONSTRAINT) {
            int i11 = gVar.f67t;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (gVar.A * i10);
                if (i12 != gVar.l()) {
                    gVar.f44g = true;
                    T(gVar, bVarArr[0], gVar.r(), g.b.FIXED, i12);
                }
                return i12;
            }
            if (i11 == 1) {
                return gVar.l();
            }
            if (i11 == 3) {
                return (int) ((gVar.r() * gVar.Z) + 0.5f);
            }
        }
        return gVar.l();
    }

    public final int V(int i10, g gVar) {
        if (gVar == null) {
            return 0;
        }
        g.b[] bVarArr = gVar.V;
        if (bVarArr[0] == g.b.MATCH_CONSTRAINT) {
            int i11 = gVar.f66s;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (gVar.f70x * i10);
                if (i12 != gVar.r()) {
                    gVar.f44g = true;
                    T(gVar, g.b.FIXED, i12, bVarArr[1], gVar.l());
                }
                return i12;
            }
            if (i11 == 1) {
                return gVar.r();
            }
            if (i11 == 3) {
                return (int) ((gVar.l() * gVar.Z) + 0.5f);
            }
        }
        return gVar.r();
    }

    @Override // a0.g
    public final void c(y.d dVar, boolean z10) {
        boolean z11;
        boolean z12;
        g gVar;
        float f10;
        int i10;
        boolean z13;
        super.c(dVar, z10);
        g gVar2 = this.W;
        if (gVar2 != null && ((h) gVar2).f79x0) {
            z11 = true;
        } else {
            z11 = false;
        }
        int i11 = this.V0;
        ArrayList<a> arrayList = this.Y0;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        int size = arrayList.size();
                        for (int i12 = 0; i12 < size; i12++) {
                            a aVar = arrayList.get(i12);
                            if (i12 == size - 1) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            aVar.b(i12, z11, z13);
                        }
                    }
                } else if (this.f83b1 != null && this.f82a1 != null && this.Z0 != null) {
                    for (int i13 = 0; i13 < this.f85d1; i13++) {
                        this.f84c1[i13].E();
                    }
                    int[] iArr = this.f83b1;
                    int i14 = iArr[0];
                    int i15 = iArr[1];
                    float f11 = this.L0;
                    g gVar3 = null;
                    int i16 = 0;
                    while (i16 < i14) {
                        if (z11) {
                            i10 = (i14 - i16) - 1;
                            f10 = 1.0f - this.L0;
                        } else {
                            f10 = f11;
                            i10 = i16;
                        }
                        g gVar4 = this.f82a1[i10];
                        if (gVar4 != null && gVar4.f49j0 != 8) {
                            e eVar = gVar4.K;
                            if (i16 == 0) {
                                gVar4.g(eVar, this.K, this.f117y0);
                                gVar4.f53l0 = this.F0;
                                gVar4.g0 = f10;
                            }
                            if (i16 == i14 - 1) {
                                gVar4.g(gVar4.M, this.M, this.f118z0);
                            }
                            if (i16 > 0 && gVar3 != null) {
                                int i17 = this.R0;
                                e eVar2 = gVar3.M;
                                gVar4.g(eVar, eVar2, i17);
                                gVar3.g(eVar2, eVar, 0);
                            }
                            gVar3 = gVar4;
                        }
                        i16++;
                        f11 = f10;
                    }
                    for (int i18 = 0; i18 < i15; i18++) {
                        g gVar5 = this.Z0[i18];
                        if (gVar5 != null && gVar5.f49j0 != 8) {
                            e eVar3 = gVar5.L;
                            if (i18 == 0) {
                                gVar5.g(eVar3, this.L, this.f113u0);
                                gVar5.f55m0 = this.G0;
                                gVar5.f45h0 = this.M0;
                            }
                            if (i18 == i15 - 1) {
                                gVar5.g(gVar5.N, this.N, this.f114v0);
                            }
                            if (i18 > 0 && gVar3 != null) {
                                int i19 = this.S0;
                                e eVar4 = gVar3.N;
                                gVar5.g(eVar3, eVar4, i19);
                                gVar3.g(eVar4, eVar3, 0);
                            }
                            gVar3 = gVar5;
                        }
                    }
                    for (int i20 = 0; i20 < i14; i20++) {
                        for (int i21 = 0; i21 < i15; i21++) {
                            int i22 = (i21 * i14) + i20;
                            if (this.X0 == 1) {
                                i22 = (i20 * i15) + i21;
                            }
                            g[] gVarArr = this.f84c1;
                            if (i22 < gVarArr.length && (gVar = gVarArr[i22]) != null && gVar.f49j0 != 8) {
                                g gVar6 = this.f82a1[i20];
                                g gVar7 = this.Z0[i21];
                                if (gVar != gVar6) {
                                    gVar.g(gVar.K, gVar6.K, 0);
                                    gVar.g(gVar.M, gVar6.M, 0);
                                }
                                if (gVar != gVar7) {
                                    gVar.g(gVar.L, gVar7.L, 0);
                                    gVar.g(gVar.N, gVar7.N, 0);
                                }
                            }
                        }
                    }
                }
            } else {
                int size2 = arrayList.size();
                for (int i23 = 0; i23 < size2; i23++) {
                    a aVar2 = arrayList.get(i23);
                    if (i23 == size2 - 1) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    aVar2.b(i23, z11, z12);
                }
            }
        } else if (arrayList.size() > 0) {
            arrayList.get(0).b(0, z11, true);
        }
        this.A0 = false;
    }
}
