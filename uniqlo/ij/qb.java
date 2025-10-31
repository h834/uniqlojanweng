package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductItemPriceBindingImpl.java */
/* loaded from: classes2.dex */
public final class qb extends pb implements c.a {
    public static final SparseIntArray N;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.priceViewlayout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qb(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, (TextView) r14[8], (LinearLayout) r14[2], (TextView) r14[4], (RatingBar) r14[3], (TextView) r14[5], (TextView) r14[7]);
        Object[] b02 = h1.v.b0(fVar, view, 10, null, N);
        FlagView flagView = (FlagView) b02[6];
        PriceView priceView = (PriceView) b02[1];
        this.M = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018f  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        String str2;
        float f10;
        boolean z10;
        boolean z11;
        float f11;
        boolean z12;
        h1.l lVar;
        float f12;
        String str3;
        boolean z13;
        boolean z14;
        boolean z15;
        String str4;
        String str5;
        boolean z16;
        boolean z17;
        String str6;
        boolean z18;
        Integer num;
        boolean z19;
        boolean z20;
        String str7;
        String str8;
        float f13;
        String str9;
        h1.l lVar2;
        boolean z21;
        boolean z22;
        String str10;
        h1.l lVar3;
        String str11;
        String str12;
        boolean z23;
        boolean z24;
        String str13;
        String str14;
        long j11;
        float f14;
        h1.q qVar;
        int i10;
        boolean z25;
        h1.p pVar;
        h1.o<String> oVar;
        h1.n nVar;
        h1.o<String> oVar2;
        h1.n nVar2;
        h1.n nVar3;
        h1.o<String> oVar3;
        String str15;
        h1.o<String> oVar4;
        h1.o<String> oVar5;
        h1.p pVar2;
        h1.p pVar3;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        wl.i1 i1Var = this.K;
        if ((57343 & j10) != 0) {
            if ((j10 & 51211) != 0) {
                if (i1Var != null) {
                    oVar4 = i1Var.D1;
                    oVar5 = i1Var.I1;
                    z11 = i1Var.N0;
                    pVar3 = i1Var.C1;
                    z19 = i1Var.L.O();
                    z20 = i1Var.f34561i2;
                    pVar2 = i1Var.H1;
                } else {
                    z11 = false;
                    z19 = false;
                    z20 = false;
                    oVar4 = null;
                    oVar5 = null;
                    pVar2 = null;
                    pVar3 = null;
                }
                k0(0, oVar4);
                k0(1, oVar5);
                k0(3, pVar3);
                k0(11, pVar2);
                if (oVar4 != null) {
                    str7 = oVar4.f15070b;
                } else {
                    str7 = null;
                }
                if (oVar5 != null) {
                    str8 = oVar5.f15070b;
                } else {
                    str8 = null;
                }
                if (pVar3 != null) {
                    f13 = pVar3.f15071b;
                } else {
                    f13 = 0.0f;
                }
                if (pVar2 != null) {
                    f12 = pVar2.f15071b;
                } else {
                    f12 = 0.0f;
                }
            } else {
                z11 = false;
                z19 = false;
                z20 = false;
                str7 = null;
                str8 = null;
                f12 = 0.0f;
                f13 = 0.0f;
            }
            if ((j10 & 49156) != 0) {
                if (i1Var != null) {
                    oVar3 = i1Var.Q1;
                } else {
                    oVar3 = null;
                }
                k0(2, oVar3);
                if (oVar3 != null) {
                    str15 = oVar3.f15070b;
                } else {
                    str15 = null;
                }
                str9 = this.I.getResources().getString(R.string.text_app_review_number_display, str15);
            } else {
                str9 = null;
            }
            if ((j10 & 49424) != 0) {
                if (i1Var != null) {
                    lVar2 = i1Var.f34576l2;
                    nVar3 = i1Var.E1;
                } else {
                    lVar2 = null;
                    nVar3 = null;
                }
                l0(4, lVar2);
                k0(8, nVar3);
                if (nVar3 != null) {
                    z21 = nVar3.f15069b;
                    if ((j10 & 49184) != 0) {
                        if (i1Var != null) {
                            nVar2 = i1Var.H3;
                        } else {
                            nVar2 = null;
                        }
                        k0(5, nVar2);
                        if (nVar2 != null) {
                            z13 = nVar2.f15069b;
                            if ((j10 & 49152) == 0 && i1Var != null) {
                                z22 = i1Var.L.K0();
                            } else {
                                z22 = false;
                            }
                            if ((j10 & 49216) != 0) {
                                if (i1Var != null) {
                                    str10 = str9;
                                    oVar2 = i1Var.O1;
                                    lVar3 = lVar2;
                                } else {
                                    str10 = str9;
                                    lVar3 = lVar2;
                                    oVar2 = null;
                                }
                                k0(6, oVar2);
                                if (oVar2 != null) {
                                    str11 = oVar2.f15070b;
                                    if ((j10 & 49280) == 0) {
                                        if (i1Var != null) {
                                            nVar = i1Var.G1;
                                            str12 = str11;
                                        } else {
                                            str12 = str11;
                                            nVar = null;
                                        }
                                        k0(7, nVar);
                                        if (nVar != null) {
                                            z23 = nVar.f15069b;
                                            if ((j10 & 49664) != 0) {
                                                if (i1Var != null) {
                                                    oVar = i1Var.F1;
                                                    z24 = z23;
                                                } else {
                                                    z24 = z23;
                                                    oVar = null;
                                                }
                                                k0(9, oVar);
                                                if (oVar != null) {
                                                    str13 = oVar.f15070b;
                                                    if ((j10 & 50176) == 0) {
                                                        if (i1Var != null) {
                                                            pVar = i1Var.N1;
                                                            str14 = str13;
                                                        } else {
                                                            str14 = str13;
                                                            pVar = null;
                                                        }
                                                        k0(10, pVar);
                                                        if (pVar != null) {
                                                            f14 = pVar.f15071b;
                                                            j11 = 53248;
                                                            if ((j10 & j11) != 0) {
                                                                if (i1Var != null) {
                                                                    qVar = i1Var.P1;
                                                                } else {
                                                                    qVar = null;
                                                                }
                                                                k0(12, qVar);
                                                                if (qVar != null) {
                                                                    i10 = qVar.f15072b;
                                                                } else {
                                                                    i10 = 0;
                                                                }
                                                                if (i10 > 0) {
                                                                    z25 = true;
                                                                } else {
                                                                    z25 = false;
                                                                }
                                                                str5 = str8;
                                                                z16 = z19;
                                                                z17 = z20;
                                                                f11 = f13;
                                                                z12 = z25;
                                                                f10 = f14;
                                                                str = str10;
                                                                lVar = lVar3;
                                                                str2 = str12;
                                                                str3 = str14;
                                                                str4 = str7;
                                                                z15 = z21;
                                                                z14 = z22;
                                                            } else {
                                                                str5 = str8;
                                                                z16 = z19;
                                                                z17 = z20;
                                                                f11 = f13;
                                                                z15 = z21;
                                                                z14 = z22;
                                                                f10 = f14;
                                                                str = str10;
                                                                lVar = lVar3;
                                                                str2 = str12;
                                                                str3 = str14;
                                                                z12 = false;
                                                                str4 = str7;
                                                            }
                                                            z10 = z24;
                                                        }
                                                    } else {
                                                        str14 = str13;
                                                    }
                                                    j11 = 53248;
                                                    f14 = 0.0f;
                                                    if ((j10 & j11) != 0) {
                                                    }
                                                    z10 = z24;
                                                }
                                            } else {
                                                z24 = z23;
                                            }
                                            str13 = null;
                                            if ((j10 & 50176) == 0) {
                                            }
                                            j11 = 53248;
                                            f14 = 0.0f;
                                            if ((j10 & j11) != 0) {
                                            }
                                            z10 = z24;
                                        }
                                    } else {
                                        str12 = str11;
                                    }
                                    z23 = false;
                                    if ((j10 & 49664) != 0) {
                                    }
                                    str13 = null;
                                    if ((j10 & 50176) == 0) {
                                    }
                                    j11 = 53248;
                                    f14 = 0.0f;
                                    if ((j10 & j11) != 0) {
                                    }
                                    z10 = z24;
                                }
                            } else {
                                str10 = str9;
                                lVar3 = lVar2;
                            }
                            str11 = null;
                            if ((j10 & 49280) == 0) {
                            }
                            z23 = false;
                            if ((j10 & 49664) != 0) {
                            }
                            str13 = null;
                            if ((j10 & 50176) == 0) {
                            }
                            j11 = 53248;
                            f14 = 0.0f;
                            if ((j10 & j11) != 0) {
                            }
                            z10 = z24;
                        }
                    }
                    z13 = false;
                    if ((j10 & 49152) == 0) {
                    }
                    z22 = false;
                    if ((j10 & 49216) != 0) {
                    }
                    str11 = null;
                    if ((j10 & 49280) == 0) {
                    }
                    z23 = false;
                    if ((j10 & 49664) != 0) {
                    }
                    str13 = null;
                    if ((j10 & 50176) == 0) {
                    }
                    j11 = 53248;
                    f14 = 0.0f;
                    if ((j10 & j11) != 0) {
                    }
                    z10 = z24;
                }
            } else {
                lVar2 = null;
            }
            z21 = false;
            if ((j10 & 49184) != 0) {
            }
            z13 = false;
            if ((j10 & 49152) == 0) {
            }
            z22 = false;
            if ((j10 & 49216) != 0) {
            }
            str11 = null;
            if ((j10 & 49280) == 0) {
            }
            z23 = false;
            if ((j10 & 49664) != 0) {
            }
            str13 = null;
            if ((j10 & 50176) == 0) {
            }
            j11 = 53248;
            f14 = 0.0f;
            if ((j10 & j11) != 0) {
            }
            z10 = z24;
        } else {
            str = null;
            str2 = null;
            f10 = 0.0f;
            z10 = false;
            z11 = false;
            f11 = 0.0f;
            z12 = false;
            lVar = null;
            f12 = 0.0f;
            str3 = null;
            z13 = false;
            z14 = false;
            z15 = false;
            str4 = null;
            str5 = null;
            z16 = false;
            z17 = false;
        }
        if ((j10 & 49168) != 0) {
            FlagView flagView = this.C;
            int i11 = FlagView.f11115c;
            z18 = z14;
            Intrinsics.checkNotNullParameter(flagView, "flagView");
            str6 = str;
            num = null;
            flagView.a(lVar, null, Boolean.TRUE);
        } else {
            str6 = str;
            z18 = z14;
            num = null;
        }
        if ((j10 & 49184) != 0) {
            lj.b.w(this.C, z13, num, num);
        }
        if ((j10 & 51211) != 0) {
            PriceView.g(this.D, Float.valueOf(f11), str4, false, Boolean.valueOf(z11), Float.valueOf(f12), str5, z16, z17);
        }
        if ((j10 & 49424) != 0) {
            PriceView.e(this.D, null, lVar, Boolean.valueOf(z15));
        }
        if ((j10 & 49664) != 0) {
            i1.i.c(this.E, str3);
        }
        if ((49280 & j10) != 0) {
            lj.b.w(this.E, z10, null, null);
        }
        if ((32768 & j10) != 0) {
            this.F.setOnClickListener(this.L);
        }
        if ((53248 & j10) != 0) {
            lj.b.w(this.F, z12, null, null);
        }
        if ((49216 & j10) != 0) {
            i1.i.c(this.G, str2);
        }
        if ((50176 & j10) != 0) {
            RatingBar ratingBar = this.H;
            Intrinsics.checkNotNullParameter(ratingBar, "<this>");
            Intrinsics.checkNotNullParameter(ratingBar, "<this>");
            if (f10 % 1 >= 0.5f) {
                ratingBar.setRating(((int) f10) + 0.5f);
            } else {
                ratingBar.setRating((int) f10);
            }
        }
        if ((j10 & 49156) != 0) {
            i1.i.c(this.I, str6);
        }
        if ((j10 & 49152) != 0) {
            lj.b.w(this.J, z18, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 32768L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.i1 i1Var = this.K;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.K1(gk.v.TOP);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        switch (i10) {
            case 0:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 64;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 128;
                }
                return true;
            case 8:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 256;
                }
                return true;
            case 9:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 512;
                }
                return true;
            case 10:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 1024;
                }
                return true;
            case 11:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2048;
                }
                return true;
            case 12:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4096;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // ij.pb
    public final void n0(wl.i1 i1Var) {
        this.K = i1Var;
        synchronized (this) {
            this.M |= 16384;
        }
        o(207);
        f0();
    }
}
