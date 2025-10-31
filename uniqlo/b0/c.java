package b0;

import a0.g;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ChainRun.java */
/* loaded from: classes.dex */
public final class c extends p {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList<p> f6339k;

    /* renamed from: l, reason: collision with root package name */
    public int f6340l;

    public c(int i10, a0.g gVar) {
        super(gVar);
        p pVar;
        boolean z10;
        int i11;
        p pVar2;
        this.f6339k = new ArrayList<>();
        this.f6379f = i10;
        a0.g gVar2 = this.f6375b;
        a0.g n10 = gVar2.n(i10);
        while (n10 != null) {
            gVar2 = n10;
            n10 = n10.n(this.f6379f);
        }
        this.f6375b = gVar2;
        int i12 = this.f6379f;
        if (i12 == 0) {
            pVar = gVar2.f39d;
        } else if (i12 == 1) {
            pVar = gVar2.f41e;
        } else {
            pVar = null;
        }
        ArrayList<p> arrayList = this.f6339k;
        arrayList.add(pVar);
        a0.g m4 = gVar2.m(this.f6379f);
        while (m4 != null) {
            int i13 = this.f6379f;
            if (i13 == 0) {
                pVar2 = m4.f39d;
            } else if (i13 == 1) {
                pVar2 = m4.f41e;
            } else {
                pVar2 = null;
            }
            arrayList.add(pVar2);
            m4 = m4.m(this.f6379f);
        }
        Iterator<p> it = arrayList.iterator();
        while (it.hasNext()) {
            p next = it.next();
            int i14 = this.f6379f;
            if (i14 == 0) {
                next.f6375b.f35b = this;
            } else if (i14 == 1) {
                next.f6375b.f37c = this;
            }
        }
        if (this.f6379f == 0 && ((a0.h) this.f6375b.W).f79x0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && arrayList.size() > 1) {
            this.f6375b = arrayList.get(arrayList.size() - 1).f6375b;
        }
        if (this.f6379f == 0) {
            i11 = this.f6375b.f53l0;
        } else {
            i11 = this.f6375b.f55m0;
        }
        this.f6340l = i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:290:0x03b1, code lost:
    
        r2 = r2 - r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    @Override // b0.p, b0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d dVar) {
        boolean z10;
        int i10;
        ArrayList<p> arrayList;
        int i11;
        int i12;
        int i13;
        int i14;
        float f10;
        int i15;
        boolean z11;
        ArrayList<p> arrayList2;
        int i16;
        int i17;
        int i18;
        float f11;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z12;
        float f12;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        boolean z13;
        boolean z14;
        int i31;
        f fVar = this.h;
        if (fVar.f6356j) {
            f fVar2 = this.f6381i;
            if (fVar2.f6356j) {
                a0.g gVar = this.f6375b.W;
                if (gVar instanceof a0.h) {
                    z10 = ((a0.h) gVar).f79x0;
                } else {
                    z10 = false;
                }
                int i32 = fVar2.f6354g - fVar.f6354g;
                ArrayList<p> arrayList3 = this.f6339k;
                int size = arrayList3.size();
                int i33 = 0;
                while (true) {
                    i10 = -1;
                    if (i33 < size) {
                        if (arrayList3.get(i33).f6375b.f49j0 != 8) {
                            break;
                        } else {
                            i33++;
                        }
                    } else {
                        i33 = -1;
                        break;
                    }
                }
                int i34 = size - 1;
                int i35 = i34;
                while (true) {
                    if (i35 < 0) {
                        break;
                    }
                    if (arrayList3.get(i35).f6375b.f49j0 != 8) {
                        i10 = i35;
                        break;
                    }
                    i35--;
                }
                int i36 = 0;
                while (i36 < 2) {
                    int i37 = 0;
                    i14 = 0;
                    int i38 = 0;
                    int i39 = 0;
                    f10 = 0.0f;
                    while (i37 < size) {
                        p pVar = arrayList3.get(i37);
                        a0.g gVar2 = pVar.f6375b;
                        ArrayList<p> arrayList4 = arrayList3;
                        if (gVar2.f49j0 == 8) {
                            i30 = i33;
                        } else {
                            i39++;
                            if (i37 > 0 && i37 >= i33) {
                                i14 += pVar.h.f6353f;
                            }
                            g gVar3 = pVar.f6378e;
                            int i40 = gVar3.f6354g;
                            i30 = i33;
                            if (pVar.f6377d != g.b.MATCH_CONSTRAINT) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                int i41 = this.f6379f;
                                if (i41 == 0 && !gVar2.f39d.f6378e.f6356j) {
                                    return;
                                }
                                if (i41 == 1 && !gVar2.f41e.f6378e.f6356j) {
                                    return;
                                } else {
                                    z14 = z13;
                                }
                            } else {
                                z14 = z13;
                                if (pVar.f6374a == 1 && i36 == 0) {
                                    i31 = gVar3.f6359m;
                                    i38++;
                                } else if (gVar3.f6356j) {
                                    i31 = i40;
                                }
                                z14 = true;
                                if (z14) {
                                    i38++;
                                    float f13 = gVar2.f57n0[this.f6379f];
                                    if (f13 >= 0.0f) {
                                        f10 += f13;
                                    }
                                } else {
                                    i14 += i31;
                                }
                                if (i37 < i34 && i37 < i10) {
                                    i14 += -pVar.f6381i.f6353f;
                                }
                            }
                            i31 = i40;
                            if (z14) {
                            }
                            if (i37 < i34) {
                                i14 += -pVar.f6381i.f6353f;
                            }
                        }
                        i37++;
                        arrayList3 = arrayList4;
                        i33 = i30;
                    }
                    arrayList = arrayList3;
                    i11 = i33;
                    if (i14 >= i32 && i38 != 0) {
                        i36++;
                        arrayList3 = arrayList;
                        i33 = i11;
                    } else {
                        i12 = i38;
                        i13 = i39;
                        break;
                    }
                }
                arrayList = arrayList3;
                i11 = i33;
                i12 = 0;
                i13 = 0;
                i14 = 0;
                f10 = 0.0f;
                int i42 = fVar.f6354g;
                if (z10) {
                    i42 = fVar2.f6354g;
                }
                if (i14 > i32) {
                    if (z10) {
                        i42 += (int) (((i14 - i32) / 2.0f) + 0.5f);
                    } else {
                        i42 -= (int) (((i14 - i32) / 2.0f) + 0.5f);
                    }
                }
                if (i12 > 0) {
                    float f14 = i32 - i14;
                    int i43 = (int) ((f14 / i12) + 0.5f);
                    int i44 = 0;
                    int i45 = 0;
                    while (i44 < size) {
                        ArrayList<p> arrayList5 = arrayList;
                        p pVar2 = arrayList5.get(i44);
                        int i46 = i43;
                        a0.g gVar4 = pVar2.f6375b;
                        int i47 = i14;
                        int i48 = i42;
                        if (gVar4.f49j0 != 8 && pVar2.f6377d == g.b.MATCH_CONSTRAINT) {
                            g gVar5 = pVar2.f6378e;
                            if (!gVar5.f6356j) {
                                if (f10 > 0.0f) {
                                    z12 = z10;
                                    i26 = (int) (((gVar4.f57n0[this.f6379f] * f14) / f10) + 0.5f);
                                } else {
                                    z12 = z10;
                                    i26 = i46;
                                }
                                if (this.f6379f == 0) {
                                    i27 = gVar4.f69w;
                                    i28 = gVar4.f68v;
                                } else {
                                    i27 = gVar4.f72z;
                                    i28 = gVar4.f71y;
                                }
                                f12 = f14;
                                if (pVar2.f6374a == 1) {
                                    i29 = Math.min(i26, gVar5.f6359m);
                                } else {
                                    i29 = i26;
                                }
                                int max = Math.max(i28, i29);
                                if (i27 > 0) {
                                    max = Math.min(i27, max);
                                }
                                if (max != i26) {
                                    i45++;
                                    i26 = max;
                                }
                                gVar5.d(i26);
                                i44++;
                                i43 = i46;
                                i14 = i47;
                                i42 = i48;
                                z10 = z12;
                                f14 = f12;
                                arrayList = arrayList5;
                            }
                        }
                        z12 = z10;
                        f12 = f14;
                        i44++;
                        i43 = i46;
                        i14 = i47;
                        i42 = i48;
                        z10 = z12;
                        f14 = f12;
                        arrayList = arrayList5;
                    }
                    i15 = i42;
                    z11 = z10;
                    arrayList2 = arrayList;
                    int i49 = i14;
                    if (i45 > 0) {
                        i12 -= i45;
                        int i50 = 0;
                        int i51 = 0;
                        while (i50 < size) {
                            p pVar3 = arrayList2.get(i50);
                            if (pVar3.f6375b.f49j0 == 8) {
                                i25 = i11;
                            } else {
                                i25 = i11;
                                if (i50 > 0 && i50 >= i25) {
                                    i51 += pVar3.h.f6353f;
                                }
                                i51 += pVar3.f6378e.f6354g;
                                if (i50 < i34 && i50 < i10) {
                                    i51 += -pVar3.f6381i.f6353f;
                                }
                            }
                            i50++;
                            i11 = i25;
                        }
                        i16 = i11;
                        i14 = i51;
                    } else {
                        i16 = i11;
                        i14 = i49;
                    }
                    i18 = 2;
                    if (this.f6340l == 2 && i45 == 0) {
                        i17 = 0;
                        this.f6340l = 0;
                    } else {
                        i17 = 0;
                    }
                } else {
                    i15 = i42;
                    z11 = z10;
                    arrayList2 = arrayList;
                    i16 = i11;
                    i17 = 0;
                    i18 = 2;
                }
                if (i14 > i32) {
                    this.f6340l = i18;
                }
                if (i13 > 0 && i12 == 0 && i16 == i10) {
                    this.f6340l = i18;
                }
                int i52 = this.f6340l;
                if (i52 == 1) {
                    if (i13 > 1) {
                        i23 = (i32 - i14) / (i13 - 1);
                    } else if (i13 == 1) {
                        i23 = (i32 - i14) / 2;
                    } else {
                        i23 = i17;
                    }
                    if (i12 > 0) {
                        i23 = i17;
                    }
                    int i53 = i15;
                    for (int i54 = i17; i54 < size; i54++) {
                        if (z11) {
                            i24 = size - (i54 + 1);
                        } else {
                            i24 = i54;
                        }
                        p pVar4 = arrayList2.get(i24);
                        int i55 = pVar4.f6375b.f49j0;
                        f fVar3 = pVar4.f6381i;
                        f fVar4 = pVar4.h;
                        if (i55 == 8) {
                            fVar4.d(i53);
                            fVar3.d(i53);
                        } else {
                            if (i54 > 0) {
                                if (z11) {
                                    i53 -= i23;
                                } else {
                                    i53 += i23;
                                }
                            }
                            if (i54 > 0 && i54 >= i16) {
                                if (z11) {
                                    i53 -= fVar4.f6353f;
                                } else {
                                    i53 += fVar4.f6353f;
                                }
                            }
                            if (z11) {
                                fVar3.d(i53);
                            } else {
                                fVar4.d(i53);
                            }
                            g gVar6 = pVar4.f6378e;
                            int i56 = gVar6.f6354g;
                            if (pVar4.f6377d == g.b.MATCH_CONSTRAINT && pVar4.f6374a == 1) {
                                i56 = gVar6.f6359m;
                            }
                            if (z11) {
                                i53 -= i56;
                            } else {
                                i53 += i56;
                            }
                            if (z11) {
                                fVar4.d(i53);
                            } else {
                                fVar3.d(i53);
                            }
                            pVar4.f6380g = true;
                            if (i54 < i34 && i54 < i10) {
                                if (z11) {
                                    i53 -= -fVar3.f6353f;
                                } else {
                                    i53 += -fVar3.f6353f;
                                }
                            }
                        }
                    }
                    return;
                }
                if (i52 == 0) {
                    int i57 = (i32 - i14) / (i13 + 1);
                    if (i12 > 0) {
                        i57 = i17;
                    }
                    int i58 = i15;
                    for (int i59 = i17; i59 < size; i59++) {
                        if (z11) {
                            i21 = size - (i59 + 1);
                        } else {
                            i21 = i59;
                        }
                        p pVar5 = arrayList2.get(i21);
                        int i60 = pVar5.f6375b.f49j0;
                        f fVar5 = pVar5.f6381i;
                        f fVar6 = pVar5.h;
                        if (i60 == 8) {
                            fVar6.d(i58);
                            fVar5.d(i58);
                        } else {
                            if (z11) {
                                i22 = i58 - i57;
                            } else {
                                i22 = i58 + i57;
                            }
                            if (i59 > 0 && i59 >= i16) {
                                if (z11) {
                                    i22 -= fVar6.f6353f;
                                } else {
                                    i22 += fVar6.f6353f;
                                }
                            }
                            if (z11) {
                                fVar5.d(i22);
                            } else {
                                fVar6.d(i22);
                            }
                            g gVar7 = pVar5.f6378e;
                            int i61 = gVar7.f6354g;
                            if (pVar5.f6377d == g.b.MATCH_CONSTRAINT && pVar5.f6374a == 1) {
                                i61 = Math.min(i61, gVar7.f6359m);
                            }
                            if (z11) {
                                i58 = i22 - i61;
                            } else {
                                i58 = i22 + i61;
                            }
                            if (z11) {
                                fVar6.d(i58);
                            } else {
                                fVar5.d(i58);
                            }
                            if (i59 < i34 && i59 < i10) {
                                if (z11) {
                                    i58 -= -fVar5.f6353f;
                                } else {
                                    i58 += -fVar5.f6353f;
                                }
                            }
                        }
                    }
                    return;
                }
                if (i52 == 2) {
                    if (this.f6379f == 0) {
                        f11 = this.f6375b.g0;
                    } else {
                        f11 = this.f6375b.f45h0;
                    }
                    if (z11) {
                        f11 = 1.0f - f11;
                    }
                    int i62 = (int) (((i32 - i14) * f11) + 0.5f);
                    if (i62 < 0 || i12 > 0) {
                        i62 = i17;
                    }
                    if (z11) {
                        i19 = i15 - i62;
                    } else {
                        i19 = i15 + i62;
                    }
                    for (int i63 = i17; i63 < size; i63++) {
                        if (z11) {
                            i20 = size - (i63 + 1);
                        } else {
                            i20 = i63;
                        }
                        p pVar6 = arrayList2.get(i20);
                        int i64 = pVar6.f6375b.f49j0;
                        f fVar7 = pVar6.f6381i;
                        f fVar8 = pVar6.h;
                        if (i64 == 8) {
                            fVar8.d(i19);
                            fVar7.d(i19);
                        } else {
                            if (i63 > 0 && i63 >= i16) {
                                if (z11) {
                                    i19 -= fVar8.f6353f;
                                } else {
                                    i19 += fVar8.f6353f;
                                }
                            }
                            if (z11) {
                                fVar7.d(i19);
                            } else {
                                fVar8.d(i19);
                            }
                            g gVar8 = pVar6.f6378e;
                            int i65 = gVar8.f6354g;
                            if (pVar6.f6377d == g.b.MATCH_CONSTRAINT && pVar6.f6374a == 1) {
                                i65 = gVar8.f6359m;
                            }
                            i19 += i65;
                            if (z11) {
                                fVar8.d(i19);
                            } else {
                                fVar7.d(i19);
                            }
                            if (i63 < i34 && i63 < i10) {
                                if (z11) {
                                    i19 -= -fVar7.f6353f;
                                } else {
                                    i19 += -fVar7.f6353f;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // b0.p
    public final void d() {
        ArrayList<p> arrayList = this.f6339k;
        Iterator<p> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        a0.g gVar = arrayList.get(0).f6375b;
        a0.g gVar2 = arrayList.get(size - 1).f6375b;
        int i10 = this.f6379f;
        f fVar = this.f6381i;
        f fVar2 = this.h;
        if (i10 == 0) {
            a0.e eVar = gVar.K;
            a0.e eVar2 = gVar2.M;
            f i11 = p.i(eVar, 0);
            int e10 = eVar.e();
            a0.g m4 = m();
            if (m4 != null) {
                e10 = m4.K.e();
            }
            if (i11 != null) {
                p.b(fVar2, i11, e10);
            }
            f i12 = p.i(eVar2, 0);
            int e11 = eVar2.e();
            a0.g n10 = n();
            if (n10 != null) {
                e11 = n10.M.e();
            }
            if (i12 != null) {
                p.b(fVar, i12, -e11);
            }
        } else {
            a0.e eVar3 = gVar.L;
            a0.e eVar4 = gVar2.N;
            f i13 = p.i(eVar3, 1);
            int e12 = eVar3.e();
            a0.g m7 = m();
            if (m7 != null) {
                e12 = m7.L.e();
            }
            if (i13 != null) {
                p.b(fVar2, i13, e12);
            }
            f i14 = p.i(eVar4, 1);
            int e13 = eVar4.e();
            a0.g n11 = n();
            if (n11 != null) {
                e13 = n11.N.e();
            }
            if (i14 != null) {
                p.b(fVar, i14, -e13);
            }
        }
        fVar2.f6348a = this;
        fVar.f6348a = this;
    }

    @Override // b0.p
    public final void e() {
        int i10 = 0;
        while (true) {
            ArrayList<p> arrayList = this.f6339k;
            if (i10 < arrayList.size()) {
                arrayList.get(i10).e();
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // b0.p
    public final void f() {
        this.f6376c = null;
        Iterator<p> it = this.f6339k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // b0.p
    public final long j() {
        ArrayList<p> arrayList = this.f6339k;
        int size = arrayList.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            j10 = r5.f6381i.f6353f + arrayList.get(i10).j() + j10 + r5.h.f6353f;
        }
        return j10;
    }

    @Override // b0.p
    public final boolean k() {
        ArrayList<p> arrayList = this.f6339k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!arrayList.get(i10).k()) {
                return false;
            }
        }
        return true;
    }

    public final a0.g m() {
        int i10 = 0;
        while (true) {
            ArrayList<p> arrayList = this.f6339k;
            if (i10 < arrayList.size()) {
                a0.g gVar = arrayList.get(i10).f6375b;
                if (gVar.f49j0 != 8) {
                    return gVar;
                }
                i10++;
            } else {
                return null;
            }
        }
    }

    public final a0.g n() {
        ArrayList<p> arrayList = this.f6339k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a0.g gVar = arrayList.get(size).f6375b;
            if (gVar.f49j0 != 8) {
                return gVar;
            }
        }
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        if (this.f6379f == 0) {
            str = "horizontal : ";
        } else {
            str = "vertical : ";
        }
        sb2.append(str);
        Iterator<p> it = this.f6339k.iterator();
        while (it.hasNext()) {
            p next = it.next();
            sb2.append("<");
            sb2.append(next);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
