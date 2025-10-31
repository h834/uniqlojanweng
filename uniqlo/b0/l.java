package b0;

import a0.e;
import a0.g;
import b0.f;
import b0.p;
import java.util.ArrayList;

/* compiled from: HorizontalWidgetRun.java */
/* loaded from: classes.dex */
public final class l extends p {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f6361k = new int[2];

    /* compiled from: HorizontalWidgetRun.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6362a;

        static {
            int[] iArr = new int[p.b.values().length];
            f6362a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6362a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6362a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(a0.g gVar) {
        super(gVar);
        this.h.f6352e = f.a.LEFT;
        this.f6381i.f6352e = f.a.RIGHT;
        this.f6379f = 0;
    }

    public static void m(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 != 0) {
                if (i14 == 1) {
                    iArr[0] = i15;
                    iArr[1] = (int) ((i15 * f10) + 0.5f);
                    return;
                }
                return;
            }
            iArr[0] = (int) ((i16 * f10) + 0.5f);
            iArr[1] = i16;
            return;
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0248, code lost:
    
        if (r15 != 1) goto L128;
     */
    @Override // b0.p, b0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d dVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        float f10;
        float f11;
        float f12;
        int i10;
        if (a.f6362a[this.f6382j.ordinal()] != 3) {
            g gVar = this.f6378e;
            boolean z14 = gVar.f6356j;
            f fVar = this.h;
            f fVar2 = this.f6381i;
            if (!z14 && this.f6377d == g.b.MATCH_CONSTRAINT) {
                a0.g gVar2 = this.f6375b;
                int i11 = gVar2.f66s;
                if (i11 != 2) {
                    if (i11 == 3) {
                        int i12 = gVar2.f67t;
                        if (i12 != 0 && i12 != 3) {
                            int i13 = gVar2.f34a0;
                            if (i13 != -1) {
                                if (i13 != 0) {
                                    if (i13 != 1) {
                                        i10 = 0;
                                        gVar.d(i10);
                                    } else {
                                        f10 = gVar2.f41e.f6378e.f6354g;
                                        f11 = gVar2.Z;
                                    }
                                } else {
                                    f12 = gVar2.f41e.f6378e.f6354g / gVar2.Z;
                                    i10 = (int) (f12 + 0.5f);
                                    gVar.d(i10);
                                }
                            } else {
                                f10 = gVar2.f41e.f6378e.f6354g;
                                f11 = gVar2.Z;
                            }
                            f12 = f10 * f11;
                            i10 = (int) (f12 + 0.5f);
                            gVar.d(i10);
                        } else {
                            n nVar = gVar2.f41e;
                            f fVar3 = nVar.h;
                            f fVar4 = nVar.f6381i;
                            if (gVar2.K.f29f != null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (gVar2.L.f29f != null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (gVar2.M.f29f != null) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (gVar2.N.f29f != null) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            int i14 = gVar2.f34a0;
                            if (z10 && z11 && z12 && z13) {
                                float f13 = gVar2.Z;
                                boolean z15 = fVar3.f6356j;
                                int[] iArr = f6361k;
                                if (z15 && fVar4.f6356j) {
                                    if (fVar.f6350c && fVar2.f6350c) {
                                        m(iArr, ((f) fVar.f6358l.get(0)).f6354g + fVar.f6353f, ((f) fVar2.f6358l.get(0)).f6354g - fVar2.f6353f, fVar3.f6354g + fVar3.f6353f, fVar4.f6354g - fVar4.f6353f, f13, i14);
                                        gVar.d(iArr[0]);
                                        this.f6375b.f41e.f6378e.d(iArr[1]);
                                        return;
                                    }
                                    return;
                                }
                                boolean z16 = fVar.f6356j;
                                ArrayList arrayList = fVar3.f6358l;
                                if (z16 && fVar2.f6356j) {
                                    if (fVar3.f6350c && fVar4.f6350c) {
                                        m(iArr, fVar.f6354g + fVar.f6353f, fVar2.f6354g - fVar2.f6353f, ((f) arrayList.get(0)).f6354g + fVar3.f6353f, ((f) fVar4.f6358l.get(0)).f6354g - fVar4.f6353f, f13, i14);
                                        gVar.d(iArr[0]);
                                        this.f6375b.f41e.f6378e.d(iArr[1]);
                                    } else {
                                        return;
                                    }
                                }
                                if (fVar.f6350c && fVar2.f6350c && fVar3.f6350c && fVar4.f6350c) {
                                    m(iArr, ((f) fVar.f6358l.get(0)).f6354g + fVar.f6353f, ((f) fVar2.f6358l.get(0)).f6354g - fVar2.f6353f, ((f) arrayList.get(0)).f6354g + fVar3.f6353f, ((f) fVar4.f6358l.get(0)).f6354g - fVar4.f6353f, f13, i14);
                                    gVar.d(iArr[0]);
                                    this.f6375b.f41e.f6378e.d(iArr[1]);
                                } else {
                                    return;
                                }
                            } else if (z10 && z12) {
                                if (fVar.f6350c && fVar2.f6350c) {
                                    float f14 = gVar2.Z;
                                    int i15 = ((f) fVar.f6358l.get(0)).f6354g + fVar.f6353f;
                                    int i16 = ((f) fVar2.f6358l.get(0)).f6354g - fVar2.f6353f;
                                    if (i14 != -1 && i14 != 0) {
                                        if (i14 == 1) {
                                            int g4 = g(i16 - i15, 0);
                                            int i17 = (int) ((g4 / f14) + 0.5f);
                                            int g10 = g(i17, 1);
                                            if (i17 != g10) {
                                                g4 = (int) ((g10 * f14) + 0.5f);
                                            }
                                            gVar.d(g4);
                                            this.f6375b.f41e.f6378e.d(g10);
                                        }
                                    } else {
                                        int g11 = g(i16 - i15, 0);
                                        int i18 = (int) ((g11 * f14) + 0.5f);
                                        int g12 = g(i18, 1);
                                        if (i18 != g12) {
                                            g11 = (int) ((g12 / f14) + 0.5f);
                                        }
                                        gVar.d(g11);
                                        this.f6375b.f41e.f6378e.d(g12);
                                    }
                                } else {
                                    return;
                                }
                            } else if (z11 && z13) {
                                if (fVar3.f6350c && fVar4.f6350c) {
                                    float f15 = gVar2.Z;
                                    int i19 = ((f) fVar3.f6358l.get(0)).f6354g + fVar3.f6353f;
                                    int i20 = ((f) fVar4.f6358l.get(0)).f6354g - fVar4.f6353f;
                                    if (i14 != -1) {
                                        if (i14 == 0) {
                                            int g13 = g(i20 - i19, 1);
                                            int i21 = (int) ((g13 * f15) + 0.5f);
                                            int g14 = g(i21, 0);
                                            if (i21 != g14) {
                                                g13 = (int) ((g14 / f15) + 0.5f);
                                            }
                                            gVar.d(g14);
                                            this.f6375b.f41e.f6378e.d(g13);
                                        }
                                    }
                                    int g15 = g(i20 - i19, 1);
                                    int i22 = (int) ((g15 / f15) + 0.5f);
                                    int g16 = g(i22, 0);
                                    if (i22 != g16) {
                                        g15 = (int) ((g16 * f15) + 0.5f);
                                    }
                                    gVar.d(g16);
                                    this.f6375b.f41e.f6378e.d(g15);
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    a0.g gVar3 = gVar2.W;
                    if (gVar3 != null) {
                        if (gVar3.f39d.f6378e.f6356j) {
                            gVar.d((int) ((r3.f6354g * gVar2.f70x) + 0.5f));
                        }
                    }
                }
            }
            if (fVar.f6350c && fVar2.f6350c) {
                if (fVar.f6356j && fVar2.f6356j && gVar.f6356j) {
                    return;
                }
                boolean z17 = gVar.f6356j;
                ArrayList arrayList2 = fVar.f6358l;
                ArrayList arrayList3 = fVar2.f6358l;
                if (!z17 && this.f6377d == g.b.MATCH_CONSTRAINT) {
                    a0.g gVar4 = this.f6375b;
                    if (gVar4.f66s == 0 && !gVar4.y()) {
                        f fVar5 = (f) arrayList2.get(0);
                        f fVar6 = (f) arrayList3.get(0);
                        int i23 = fVar5.f6354g + fVar.f6353f;
                        int i24 = fVar6.f6354g + fVar2.f6353f;
                        fVar.d(i23);
                        fVar2.d(i24);
                        gVar.d(i24 - i23);
                        return;
                    }
                }
                if (!gVar.f6356j && this.f6377d == g.b.MATCH_CONSTRAINT && this.f6374a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    f fVar7 = (f) arrayList2.get(0);
                    int min = Math.min((((f) arrayList3.get(0)).f6354g + fVar2.f6353f) - (fVar7.f6354g + fVar.f6353f), gVar.f6359m);
                    a0.g gVar5 = this.f6375b;
                    int i25 = gVar5.f69w;
                    int max = Math.max(gVar5.f68v, min);
                    if (i25 > 0) {
                        max = Math.min(i25, max);
                    }
                    gVar.d(max);
                }
                if (!gVar.f6356j) {
                    return;
                }
                f fVar8 = (f) arrayList2.get(0);
                f fVar9 = (f) arrayList3.get(0);
                int i26 = fVar8.f6354g;
                int i27 = fVar.f6353f + i26;
                int i28 = fVar9.f6354g;
                int i29 = fVar2.f6353f + i28;
                float f16 = this.f6375b.g0;
                if (fVar8 == fVar9) {
                    f16 = 0.5f;
                } else {
                    i26 = i27;
                    i28 = i29;
                }
                fVar.d((int) ((((i28 - i26) - gVar.f6354g) * f16) + i26 + 0.5f));
                fVar2.d(fVar.f6354g + gVar.f6354g);
                return;
            }
            return;
        }
        a0.g gVar6 = this.f6375b;
        l(gVar6.K, gVar6.M, 0);
    }

    @Override // b0.p
    public final void d() {
        a0.g gVar;
        a0.g gVar2;
        g.b bVar;
        a0.g gVar3;
        a0.g gVar4;
        g.b bVar2;
        a0.g gVar5 = this.f6375b;
        boolean z10 = gVar5.f33a;
        g gVar6 = this.f6378e;
        if (z10) {
            gVar6.d(gVar5.r());
        }
        boolean z11 = gVar6.f6356j;
        f fVar = this.f6381i;
        f fVar2 = this.h;
        if (!z11) {
            a0.g gVar7 = this.f6375b;
            g.b bVar3 = gVar7.V[0];
            this.f6377d = bVar3;
            if (bVar3 != g.b.MATCH_CONSTRAINT) {
                g.b bVar4 = g.b.MATCH_PARENT;
                if (bVar3 == bVar4 && (gVar4 = gVar7.W) != null && ((bVar2 = gVar4.V[0]) == g.b.FIXED || bVar2 == bVar4)) {
                    int r10 = (gVar4.r() - this.f6375b.K.e()) - this.f6375b.M.e();
                    p.b(fVar2, gVar4.f39d.h, this.f6375b.K.e());
                    p.b(fVar, gVar4.f39d.f6381i, -this.f6375b.M.e());
                    gVar6.d(r10);
                    return;
                }
                if (bVar3 == g.b.FIXED) {
                    gVar6.d(gVar7.r());
                }
            }
        } else {
            g.b bVar5 = this.f6377d;
            g.b bVar6 = g.b.MATCH_PARENT;
            if (bVar5 == bVar6 && (gVar2 = (gVar = this.f6375b).W) != null && ((bVar = gVar2.V[0]) == g.b.FIXED || bVar == bVar6)) {
                p.b(fVar2, gVar2.f39d.h, gVar.K.e());
                p.b(fVar, gVar2.f39d.f6381i, -this.f6375b.M.e());
                return;
            }
        }
        if (gVar6.f6356j) {
            a0.g gVar8 = this.f6375b;
            if (gVar8.f33a) {
                a0.e[] eVarArr = gVar8.S;
                a0.e eVar = eVarArr[0];
                a0.e eVar2 = eVar.f29f;
                if (eVar2 != null && eVarArr[1].f29f != null) {
                    if (gVar8.y()) {
                        fVar2.f6353f = this.f6375b.S[0].e();
                        fVar.f6353f = -this.f6375b.S[1].e();
                        return;
                    }
                    f h = p.h(this.f6375b.S[0]);
                    if (h != null) {
                        p.b(fVar2, h, this.f6375b.S[0].e());
                    }
                    f h10 = p.h(this.f6375b.S[1]);
                    if (h10 != null) {
                        p.b(fVar, h10, -this.f6375b.S[1].e());
                    }
                    fVar2.f6349b = true;
                    fVar.f6349b = true;
                    return;
                }
                if (eVar2 != null) {
                    f h11 = p.h(eVar);
                    if (h11 != null) {
                        p.b(fVar2, h11, this.f6375b.S[0].e());
                        p.b(fVar, fVar2, gVar6.f6354g);
                        return;
                    }
                    return;
                }
                a0.e eVar3 = eVarArr[1];
                if (eVar3.f29f != null) {
                    f h12 = p.h(eVar3);
                    if (h12 != null) {
                        p.b(fVar, h12, -this.f6375b.S[1].e());
                        p.b(fVar2, fVar, -gVar6.f6354g);
                        return;
                    }
                    return;
                }
                if (!(gVar8 instanceof a0.k) && gVar8.W != null && gVar8.j(e.b.CENTER).f29f == null) {
                    a0.g gVar9 = this.f6375b;
                    p.b(fVar2, gVar9.W.f39d.h, gVar9.s());
                    p.b(fVar, fVar2, gVar6.f6354g);
                    return;
                }
                return;
            }
        }
        if (this.f6377d == g.b.MATCH_CONSTRAINT) {
            a0.g gVar10 = this.f6375b;
            int i10 = gVar10.f66s;
            ArrayList arrayList = gVar6.f6357k;
            ArrayList arrayList2 = gVar6.f6358l;
            if (i10 != 2) {
                if (i10 == 3) {
                    if (gVar10.f67t == 3) {
                        fVar2.f6348a = this;
                        fVar.f6348a = this;
                        n nVar = gVar10.f41e;
                        nVar.h.f6348a = this;
                        nVar.f6381i.f6348a = this;
                        gVar6.f6348a = this;
                        if (gVar10.z()) {
                            arrayList2.add(this.f6375b.f41e.f6378e);
                            this.f6375b.f41e.f6378e.f6357k.add(gVar6);
                            n nVar2 = this.f6375b.f41e;
                            nVar2.f6378e.f6348a = this;
                            arrayList2.add(nVar2.h);
                            arrayList2.add(this.f6375b.f41e.f6381i);
                            this.f6375b.f41e.h.f6357k.add(gVar6);
                            this.f6375b.f41e.f6381i.f6357k.add(gVar6);
                        } else if (this.f6375b.y()) {
                            this.f6375b.f41e.f6378e.f6358l.add(gVar6);
                            arrayList.add(this.f6375b.f41e.f6378e);
                        } else {
                            this.f6375b.f41e.f6378e.f6358l.add(gVar6);
                        }
                    } else {
                        g gVar11 = gVar10.f41e.f6378e;
                        arrayList2.add(gVar11);
                        gVar11.f6357k.add(gVar6);
                        this.f6375b.f41e.h.f6357k.add(gVar6);
                        this.f6375b.f41e.f6381i.f6357k.add(gVar6);
                        gVar6.f6349b = true;
                        arrayList.add(fVar2);
                        arrayList.add(fVar);
                        fVar2.f6358l.add(gVar6);
                        fVar.f6358l.add(gVar6);
                    }
                }
            } else {
                a0.g gVar12 = gVar10.W;
                if (gVar12 != null) {
                    g gVar13 = gVar12.f41e.f6378e;
                    arrayList2.add(gVar13);
                    gVar13.f6357k.add(gVar6);
                    gVar6.f6349b = true;
                    arrayList.add(fVar2);
                    arrayList.add(fVar);
                }
            }
        }
        a0.g gVar14 = this.f6375b;
        a0.e[] eVarArr2 = gVar14.S;
        a0.e eVar4 = eVarArr2[0];
        a0.e eVar5 = eVar4.f29f;
        if (eVar5 != null && eVarArr2[1].f29f != null) {
            if (gVar14.y()) {
                fVar2.f6353f = this.f6375b.S[0].e();
                fVar.f6353f = -this.f6375b.S[1].e();
                return;
            }
            f h13 = p.h(this.f6375b.S[0]);
            f h14 = p.h(this.f6375b.S[1]);
            if (h13 != null) {
                h13.b(this);
            }
            if (h14 != null) {
                h14.b(this);
            }
            this.f6382j = p.b.CENTER;
            return;
        }
        if (eVar5 != null) {
            f h15 = p.h(eVar4);
            if (h15 != null) {
                p.b(fVar2, h15, this.f6375b.S[0].e());
                c(fVar, fVar2, 1, gVar6);
                return;
            }
            return;
        }
        a0.e eVar6 = eVarArr2[1];
        if (eVar6.f29f != null) {
            f h16 = p.h(eVar6);
            if (h16 != null) {
                p.b(fVar, h16, -this.f6375b.S[1].e());
                c(fVar2, fVar, -1, gVar6);
                return;
            }
            return;
        }
        if (!(gVar14 instanceof a0.k) && (gVar3 = gVar14.W) != null) {
            p.b(fVar2, gVar3.f39d.h, gVar14.s());
            c(fVar, fVar2, 1, gVar6);
        }
    }

    @Override // b0.p
    public final void e() {
        f fVar = this.h;
        if (fVar.f6356j) {
            this.f6375b.f36b0 = fVar.f6354g;
        }
    }

    @Override // b0.p
    public final void f() {
        this.f6376c = null;
        this.h.c();
        this.f6381i.c();
        this.f6378e.c();
        this.f6380g = false;
    }

    @Override // b0.p
    public final boolean k() {
        if (this.f6377d != g.b.MATCH_CONSTRAINT || this.f6375b.f66s == 0) {
            return true;
        }
        return false;
    }

    public final void n() {
        this.f6380g = false;
        f fVar = this.h;
        fVar.c();
        fVar.f6356j = false;
        f fVar2 = this.f6381i;
        fVar2.c();
        fVar2.f6356j = false;
        this.f6378e.f6356j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f6375b.f51k0;
    }
}
