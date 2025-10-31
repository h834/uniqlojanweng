package b0;

import a0.e;
import a0.g;
import b0.f;
import b0.p;
import java.util.ArrayList;

/* compiled from: VerticalWidgetRun.java */
/* loaded from: classes.dex */
public final class n extends p {

    /* renamed from: k, reason: collision with root package name */
    public final f f6365k;

    /* renamed from: l, reason: collision with root package name */
    public b0.a f6366l;

    /* compiled from: VerticalWidgetRun.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6367a;

        static {
            int[] iArr = new int[p.b.values().length];
            f6367a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6367a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6367a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(a0.g gVar) {
        super(gVar);
        f fVar = new f(this);
        this.f6365k = fVar;
        this.f6366l = null;
        this.h.f6352e = f.a.TOP;
        this.f6381i.f6352e = f.a.BOTTOM;
        fVar.f6352e = f.a.BASELINE;
        this.f6379f = 1;
    }

    @Override // b0.p, b0.d
    public final void a(d dVar) {
        float f10;
        float f11;
        float f12;
        int i10;
        if (a.f6367a[this.f6382j.ordinal()] != 3) {
            g gVar = this.f6378e;
            if (gVar.f6350c && !gVar.f6356j && this.f6377d == g.b.MATCH_CONSTRAINT) {
                a0.g gVar2 = this.f6375b;
                int i11 = gVar2.f67t;
                if (i11 != 2) {
                    if (i11 == 3) {
                        g gVar3 = gVar2.f39d.f6378e;
                        if (gVar3.f6356j) {
                            int i12 = gVar2.f34a0;
                            if (i12 != -1) {
                                if (i12 != 0) {
                                    if (i12 != 1) {
                                        i10 = 0;
                                        gVar.d(i10);
                                    } else {
                                        f10 = gVar3.f6354g;
                                        f11 = gVar2.Z;
                                    }
                                } else {
                                    f12 = gVar3.f6354g * gVar2.Z;
                                    i10 = (int) (f12 + 0.5f);
                                    gVar.d(i10);
                                }
                            } else {
                                f10 = gVar3.f6354g;
                                f11 = gVar2.Z;
                            }
                            f12 = f10 / f11;
                            i10 = (int) (f12 + 0.5f);
                            gVar.d(i10);
                        }
                    }
                } else {
                    a0.g gVar4 = gVar2.W;
                    if (gVar4 != null) {
                        if (gVar4.f41e.f6378e.f6356j) {
                            gVar.d((int) ((r1.f6354g * gVar2.A) + 0.5f));
                        }
                    }
                }
            }
            f fVar = this.h;
            if (fVar.f6350c) {
                f fVar2 = this.f6381i;
                if (fVar2.f6350c) {
                    if (fVar.f6356j && fVar2.f6356j && gVar.f6356j) {
                        return;
                    }
                    boolean z10 = gVar.f6356j;
                    ArrayList arrayList = fVar.f6358l;
                    ArrayList arrayList2 = fVar2.f6358l;
                    if (!z10 && this.f6377d == g.b.MATCH_CONSTRAINT) {
                        a0.g gVar5 = this.f6375b;
                        if (gVar5.f66s == 0 && !gVar5.z()) {
                            f fVar3 = (f) arrayList.get(0);
                            f fVar4 = (f) arrayList2.get(0);
                            int i13 = fVar3.f6354g + fVar.f6353f;
                            int i14 = fVar4.f6354g + fVar2.f6353f;
                            fVar.d(i13);
                            fVar2.d(i14);
                            gVar.d(i14 - i13);
                            return;
                        }
                    }
                    if (!gVar.f6356j && this.f6377d == g.b.MATCH_CONSTRAINT && this.f6374a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                        f fVar5 = (f) arrayList.get(0);
                        int i15 = (((f) arrayList2.get(0)).f6354g + fVar2.f6353f) - (fVar5.f6354g + fVar.f6353f);
                        int i16 = gVar.f6359m;
                        if (i15 < i16) {
                            gVar.d(i15);
                        } else {
                            gVar.d(i16);
                        }
                    }
                    if (gVar.f6356j && arrayList.size() > 0 && arrayList2.size() > 0) {
                        f fVar6 = (f) arrayList.get(0);
                        f fVar7 = (f) arrayList2.get(0);
                        int i17 = fVar6.f6354g;
                        int i18 = fVar.f6353f + i17;
                        int i19 = fVar7.f6354g;
                        int i20 = fVar2.f6353f + i19;
                        float f13 = this.f6375b.f45h0;
                        if (fVar6 == fVar7) {
                            f13 = 0.5f;
                        } else {
                            i17 = i18;
                            i19 = i20;
                        }
                        fVar.d((int) ((((i19 - i17) - gVar.f6354g) * f13) + i17 + 0.5f));
                        fVar2.d(fVar.f6354g + gVar.f6354g);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        a0.g gVar6 = this.f6375b;
        l(gVar6.L, gVar6.N, 1);
    }

    @Override // b0.p
    public final void d() {
        a0.g gVar;
        a0.g gVar2;
        a0.g gVar3;
        a0.g gVar4;
        a0.g gVar5 = this.f6375b;
        boolean z10 = gVar5.f33a;
        g gVar6 = this.f6378e;
        if (z10) {
            gVar6.d(gVar5.l());
        }
        boolean z11 = gVar6.f6356j;
        f fVar = this.f6381i;
        f fVar2 = this.h;
        if (!z11) {
            a0.g gVar7 = this.f6375b;
            this.f6377d = gVar7.V[1];
            if (gVar7.F) {
                this.f6366l = new b0.a(this);
            }
            g.b bVar = this.f6377d;
            if (bVar != g.b.MATCH_CONSTRAINT) {
                if (bVar == g.b.MATCH_PARENT && (gVar4 = this.f6375b.W) != null && gVar4.V[1] == g.b.FIXED) {
                    int l10 = (gVar4.l() - this.f6375b.L.e()) - this.f6375b.N.e();
                    p.b(fVar2, gVar4.f41e.h, this.f6375b.L.e());
                    p.b(fVar, gVar4.f41e.f6381i, -this.f6375b.N.e());
                    gVar6.d(l10);
                    return;
                }
                if (bVar == g.b.FIXED) {
                    gVar6.d(this.f6375b.l());
                }
            }
        } else if (this.f6377d == g.b.MATCH_PARENT && (gVar2 = (gVar = this.f6375b).W) != null && gVar2.V[1] == g.b.FIXED) {
            p.b(fVar2, gVar2.f41e.h, gVar.L.e());
            p.b(fVar, gVar2.f41e.f6381i, -this.f6375b.N.e());
            return;
        }
        boolean z12 = gVar6.f6356j;
        f fVar3 = this.f6365k;
        if (z12) {
            a0.g gVar8 = this.f6375b;
            if (gVar8.f33a) {
                a0.e[] eVarArr = gVar8.S;
                a0.e eVar = eVarArr[2];
                a0.e eVar2 = eVar.f29f;
                if (eVar2 != null && eVarArr[3].f29f != null) {
                    if (gVar8.z()) {
                        fVar2.f6353f = this.f6375b.S[2].e();
                        fVar.f6353f = -this.f6375b.S[3].e();
                    } else {
                        f h = p.h(this.f6375b.S[2]);
                        if (h != null) {
                            p.b(fVar2, h, this.f6375b.S[2].e());
                        }
                        f h10 = p.h(this.f6375b.S[3]);
                        if (h10 != null) {
                            p.b(fVar, h10, -this.f6375b.S[3].e());
                        }
                        fVar2.f6349b = true;
                        fVar.f6349b = true;
                    }
                    a0.g gVar9 = this.f6375b;
                    if (gVar9.F) {
                        p.b(fVar3, fVar2, gVar9.f40d0);
                        return;
                    }
                    return;
                }
                if (eVar2 != null) {
                    f h11 = p.h(eVar);
                    if (h11 != null) {
                        p.b(fVar2, h11, this.f6375b.S[2].e());
                        p.b(fVar, fVar2, gVar6.f6354g);
                        a0.g gVar10 = this.f6375b;
                        if (gVar10.F) {
                            p.b(fVar3, fVar2, gVar10.f40d0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                a0.e eVar3 = eVarArr[3];
                if (eVar3.f29f != null) {
                    f h12 = p.h(eVar3);
                    if (h12 != null) {
                        p.b(fVar, h12, -this.f6375b.S[3].e());
                        p.b(fVar2, fVar, -gVar6.f6354g);
                    }
                    a0.g gVar11 = this.f6375b;
                    if (gVar11.F) {
                        p.b(fVar3, fVar2, gVar11.f40d0);
                        return;
                    }
                    return;
                }
                a0.e eVar4 = eVarArr[4];
                if (eVar4.f29f != null) {
                    f h13 = p.h(eVar4);
                    if (h13 != null) {
                        p.b(fVar3, h13, 0);
                        p.b(fVar2, fVar3, -this.f6375b.f40d0);
                        p.b(fVar, fVar2, gVar6.f6354g);
                        return;
                    }
                    return;
                }
                if (!(gVar8 instanceof a0.k) && gVar8.W != null && gVar8.j(e.b.CENTER).f29f == null) {
                    a0.g gVar12 = this.f6375b;
                    p.b(fVar2, gVar12.W.f41e.h, gVar12.t());
                    p.b(fVar, fVar2, gVar6.f6354g);
                    a0.g gVar13 = this.f6375b;
                    if (gVar13.F) {
                        p.b(fVar3, fVar2, gVar13.f40d0);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = gVar6.f6358l;
        if (!z12 && this.f6377d == g.b.MATCH_CONSTRAINT) {
            a0.g gVar14 = this.f6375b;
            int i10 = gVar14.f67t;
            ArrayList arrayList2 = gVar6.f6357k;
            if (i10 != 2) {
                if (i10 == 3 && !gVar14.z()) {
                    a0.g gVar15 = this.f6375b;
                    if (gVar15.f66s != 3) {
                        g gVar16 = gVar15.f39d.f6378e;
                        arrayList.add(gVar16);
                        gVar16.f6357k.add(gVar6);
                        gVar6.f6349b = true;
                        arrayList2.add(fVar2);
                        arrayList2.add(fVar);
                    }
                }
            } else {
                a0.g gVar17 = gVar14.W;
                if (gVar17 != null) {
                    g gVar18 = gVar17.f41e.f6378e;
                    arrayList.add(gVar18);
                    gVar18.f6357k.add(gVar6);
                    gVar6.f6349b = true;
                    arrayList2.add(fVar2);
                    arrayList2.add(fVar);
                }
            }
        } else {
            gVar6.b(this);
        }
        a0.g gVar19 = this.f6375b;
        a0.e[] eVarArr2 = gVar19.S;
        a0.e eVar5 = eVarArr2[2];
        a0.e eVar6 = eVar5.f29f;
        if (eVar6 != null && eVarArr2[3].f29f != null) {
            if (gVar19.z()) {
                fVar2.f6353f = this.f6375b.S[2].e();
                fVar.f6353f = -this.f6375b.S[3].e();
            } else {
                f h14 = p.h(this.f6375b.S[2]);
                f h15 = p.h(this.f6375b.S[3]);
                if (h14 != null) {
                    h14.b(this);
                }
                if (h15 != null) {
                    h15.b(this);
                }
                this.f6382j = p.b.CENTER;
            }
            if (this.f6375b.F) {
                c(fVar3, fVar2, 1, this.f6366l);
            }
        } else if (eVar6 != null) {
            f h16 = p.h(eVar5);
            if (h16 != null) {
                p.b(fVar2, h16, this.f6375b.S[2].e());
                c(fVar, fVar2, 1, gVar6);
                if (this.f6375b.F) {
                    c(fVar3, fVar2, 1, this.f6366l);
                }
                g.b bVar2 = this.f6377d;
                g.b bVar3 = g.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3) {
                    a0.g gVar20 = this.f6375b;
                    if (gVar20.Z > 0.0f) {
                        l lVar = gVar20.f39d;
                        if (lVar.f6377d == bVar3) {
                            lVar.f6378e.f6357k.add(gVar6);
                            arrayList.add(this.f6375b.f39d.f6378e);
                            gVar6.f6348a = this;
                        }
                    }
                }
            }
        } else {
            a0.e eVar7 = eVarArr2[3];
            if (eVar7.f29f != null) {
                f h17 = p.h(eVar7);
                if (h17 != null) {
                    p.b(fVar, h17, -this.f6375b.S[3].e());
                    c(fVar2, fVar, -1, gVar6);
                    if (this.f6375b.F) {
                        c(fVar3, fVar2, 1, this.f6366l);
                    }
                }
            } else {
                a0.e eVar8 = eVarArr2[4];
                if (eVar8.f29f != null) {
                    f h18 = p.h(eVar8);
                    if (h18 != null) {
                        p.b(fVar3, h18, 0);
                        c(fVar2, fVar3, -1, this.f6366l);
                        c(fVar, fVar2, 1, gVar6);
                    }
                } else if (!(gVar19 instanceof a0.k) && (gVar3 = gVar19.W) != null) {
                    p.b(fVar2, gVar3.f41e.h, gVar19.t());
                    c(fVar, fVar2, 1, gVar6);
                    if (this.f6375b.F) {
                        c(fVar3, fVar2, 1, this.f6366l);
                    }
                    g.b bVar4 = this.f6377d;
                    g.b bVar5 = g.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5) {
                        a0.g gVar21 = this.f6375b;
                        if (gVar21.Z > 0.0f) {
                            l lVar2 = gVar21.f39d;
                            if (lVar2.f6377d == bVar5) {
                                lVar2.f6378e.f6357k.add(gVar6);
                                arrayList.add(this.f6375b.f39d.f6378e);
                                gVar6.f6348a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.size() == 0) {
            gVar6.f6350c = true;
        }
    }

    @Override // b0.p
    public final void e() {
        f fVar = this.h;
        if (fVar.f6356j) {
            this.f6375b.f38c0 = fVar.f6354g;
        }
    }

    @Override // b0.p
    public final void f() {
        this.f6376c = null;
        this.h.c();
        this.f6381i.c();
        this.f6365k.c();
        this.f6378e.c();
        this.f6380g = false;
    }

    @Override // b0.p
    public final boolean k() {
        if (this.f6377d != g.b.MATCH_CONSTRAINT || this.f6375b.f67t == 0) {
            return true;
        }
        return false;
    }

    public final void m() {
        this.f6380g = false;
        f fVar = this.h;
        fVar.c();
        fVar.f6356j = false;
        f fVar2 = this.f6381i;
        fVar2.c();
        fVar2.f6356j = false;
        f fVar3 = this.f6365k;
        fVar3.c();
        fVar3.f6356j = false;
        this.f6378e.f6356j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f6375b.f51k0;
    }
}
