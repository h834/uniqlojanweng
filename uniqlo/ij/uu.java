package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.ja.catalogue.view.widget.RatingView;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: ViewHomeNewRecommendationItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class uu extends tu implements c.a {

    @NonNull
    public final ConstraintLayout R;

    @NonNull
    public final RatingView S;
    public final mj.c T;
    public final mj.c U;
    public long V;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uu(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ChipImagesView) r15[3], (FavoriteCheckBox) r15[2], (FlagView) r15[9], (FlagView) r15[7], (TextView) r15[4], (PriceView) r15[8], (ImageView) r15[1], (TextView) r15[6], (TextView) r15[5]);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, null);
        this.V = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.R = constraintLayout;
        constraintLayout.setTag(null);
        RatingView ratingView = (RatingView) b02[10];
        this.S = ratingView;
        ratingView.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.T = new mj.c(this, 1);
        this.U = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0288  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        List<xl.g0> list;
        String str;
        String str2;
        String str3;
        String str4;
        List<String> list2;
        Float f10;
        Boolean bool;
        String ratingAverage;
        String str5;
        Float f11;
        String str6;
        boolean z10;
        String str7;
        boolean z11;
        String str8;
        String str9;
        boolean z12;
        boolean z13;
        long j11;
        boolean z14;
        String str10;
        long j12;
        boolean z15;
        long j13;
        String str11;
        long j14;
        String str12;
        boolean z16;
        boolean z17;
        Boolean bool2;
        int i11;
        h1.n nVar;
        Integer num;
        Float f12;
        boolean z18;
        long j15;
        synchronized (this) {
            j10 = this.V;
            this.V = 0L;
        }
        xl.p pVar = this.M;
        String str13 = this.Q;
        Boolean bool3 = this.N;
        if ((322 & j10) != 0) {
            if (pVar != null) {
                f10 = pVar.f36029m;
                str6 = pVar.f36020c;
                str5 = pVar.f36030n;
                f11 = pVar.f36021d;
            } else {
                str6 = null;
                str5 = null;
                f10 = null;
                f11 = null;
            }
            long j16 = j10 & 258;
            if (j16 != 0) {
                if (pVar != null) {
                    Boolean bool4 = pVar.f36024g;
                    Float f13 = pVar.f36032p;
                    String str14 = pVar.f36019b;
                    List<xl.g0> list3 = pVar.f36023f;
                    String str15 = pVar.f36036t;
                    bool = bool4;
                    list2 = pVar.f36025i;
                    Integer num2 = pVar.f36033q;
                    str3 = pVar.f36018a;
                    str = pVar.f36035s;
                    num = num2;
                    str7 = str14;
                    f12 = f13;
                    str4 = str15;
                    list = list3;
                } else {
                    str3 = null;
                    str = null;
                    num = null;
                    str7 = null;
                    list2 = null;
                    str4 = null;
                    list = null;
                    bool = null;
                    f12 = null;
                }
                float g0 = h1.v.g0(f12);
                if (str4 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                int h02 = h1.v.h0(num);
                if (j16 != 0) {
                    if (z10) {
                        j10 |= 65536;
                    } else {
                        j10 |= 32768;
                    }
                }
                if (str != null) {
                    z18 = str.isEmpty();
                } else {
                    z18 = false;
                }
                if ((j10 & 258) != 0) {
                    if (z18) {
                        j15 = 1024;
                    } else {
                        j15 = 512;
                    }
                    j10 |= j15;
                }
                ratingAverage = String.valueOf(g0);
                str2 = String.valueOf(h02);
                if (z18) {
                    i10 = 4;
                } else {
                    i10 = 0;
                }
            } else {
                str = null;
                list = null;
                str4 = null;
                list2 = null;
                bool = null;
                ratingAverage = null;
                i10 = 0;
                str7 = null;
                str2 = null;
                str3 = null;
                z10 = false;
            }
        } else {
            i10 = 0;
            list = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            list2 = null;
            f10 = null;
            bool = null;
            ratingAverage = null;
            str5 = null;
            f11 = null;
            str6 = null;
            z10 = false;
            str7 = null;
        }
        Float f14 = f10;
        Boolean bool5 = bool;
        String str16 = str7;
        String str17 = str6;
        List<String> list4 = list2;
        Float f15 = f11;
        String str18 = str5;
        String str19 = str3;
        long j17 = j10 & 291;
        if (j17 != 0) {
            z11 = h1.v.i0(bool3);
            if (j17 != 0) {
                if (z11) {
                    j10 |= 4096;
                } else {
                    j10 |= 2048;
                }
            }
        } else {
            z11 = false;
        }
        long j18 = 0;
        if ((j10 & 38912) != 0) {
            if ((j10 & 4096) != 0) {
                if (pVar != null) {
                    str9 = str;
                    nVar = pVar.u;
                    if (nVar != null) {
                        i11 = 0;
                    } else {
                        Intrinsics.k("isFavoriteObservable");
                        throw null;
                    }
                } else {
                    str9 = str;
                    i11 = 0;
                    nVar = null;
                }
                str8 = str13;
                k0(i11, nVar);
                if (nVar != null) {
                    z17 = nVar.f15069b;
                    j18 = 0;
                    if ((j10 & 2048) == 0) {
                        if (pVar != null) {
                            bool2 = pVar.h;
                        } else {
                            bool2 = null;
                        }
                        z12 = h1.v.i0(bool2);
                    } else {
                        z12 = false;
                    }
                    if ((j10 & 32768) == 0 && pVar != null) {
                        z14 = z12;
                        j11 = 65536;
                        str10 = pVar.f36035s;
                        z13 = z17;
                        j12 = j10 & j11;
                        if (j12 == j18) {
                            if (str4 != null) {
                                z16 = str4.isEmpty();
                            } else {
                                z16 = false;
                            }
                            z15 = !z16;
                            if (j12 != j18) {
                                if (z15) {
                                    j10 |= 16384;
                                } else {
                                    j10 |= 8192;
                                }
                            }
                        } else {
                            z15 = false;
                        }
                        j13 = j10 & 291;
                        if (j13 == 0) {
                            if (!z11) {
                                z13 = z14;
                            }
                        } else {
                            z13 = false;
                        }
                        if ((j10 & 24576) != 0) {
                            if (pVar != null) {
                                str10 = pVar.f36035s;
                            }
                            if ((j10 & 16384) != 0) {
                                str11 = a0.a.k(", ", str10);
                                if ((j10 & 65536) != 0) {
                                    if (!z15) {
                                        str11 = str10;
                                    }
                                } else {
                                    str11 = null;
                                }
                                j14 = j10 & 258;
                                if (j14 != 0) {
                                    if (z10) {
                                        str10 = str11;
                                    }
                                } else {
                                    str10 = null;
                                }
                                if (j14 != 0) {
                                    ChipImagesView chipImagesView = this.C;
                                    Boolean bool6 = Boolean.TRUE;
                                    str12 = str18;
                                    ChipImagesView.a(chipImagesView, list4, bool6, null);
                                    FlagView.b(this.E, list, bool6);
                                    FlagView.b(this.F, list, Boolean.FALSE);
                                    i1.i.c(this.G, str4);
                                    RatingView.c(this.S, str2);
                                    RatingView view = this.S;
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    Intrinsics.checkNotNullParameter(ratingAverage, "ratingAverage");
                                    ((TextView) view.findViewById(R.id.singleStarReview)).setText(ratingAverage);
                                    ((RatingBar) view.findViewById(R.id.ratingBar)).setVisibility(8);
                                    PriceView.e(this.H, null, list, bool5);
                                    lj.b.l(this.I, str16, true, lj.m0.THUMBNAIL_SMALL, false, false, null);
                                    i1.i.c(this.J, str19);
                                    this.K.setVisibility(i10);
                                    i1.i.c(this.K, str10);
                                } else {
                                    str12 = str18;
                                }
                                if (j13 != 0) {
                                    i1.e.a(this.D, z13);
                                }
                                if ((256 & j10) != 0) {
                                    this.D.setOnClickListener(this.U);
                                    this.R.setOnClickListener(this.T);
                                }
                                if ((320 & j10) != 0) {
                                    FavoriteCheckBox.c(this.D, false);
                                }
                                if ((322 & j10) != 0) {
                                    PriceView.g(this.H, f15, str17, false, Boolean.FALSE, f14, str12, false, false);
                                }
                                if ((j10 & 260) != 0) {
                                    lj.b.j(this.I, str8);
                                    return;
                                }
                                return;
                            }
                        }
                        str11 = null;
                        if ((j10 & 65536) != 0) {
                        }
                        j14 = j10 & 258;
                        if (j14 != 0) {
                        }
                        if (j14 != 0) {
                        }
                        if (j13 != 0) {
                        }
                        if ((256 & j10) != 0) {
                        }
                        if ((320 & j10) != 0) {
                        }
                        if ((322 & j10) != 0) {
                        }
                        if ((j10 & 260) != 0) {
                        }
                    } else {
                        z13 = z17;
                    }
                }
            } else {
                str8 = str13;
                str9 = str;
            }
            z17 = false;
            j18 = 0;
            if ((j10 & 2048) == 0) {
            }
            if ((j10 & 32768) == 0) {
            }
            z13 = z17;
        } else {
            str8 = str13;
            str9 = str;
            z12 = false;
            z13 = false;
        }
        j11 = 65536;
        String str20 = str9;
        z14 = z12;
        str10 = str20;
        j12 = j10 & j11;
        if (j12 == j18) {
        }
        j13 = j10 & 291;
        if (j13 == 0) {
        }
        if ((j10 & 24576) != 0) {
        }
        str11 = null;
        if ((j10 & 65536) != 0) {
        }
        j14 = j10 & 258;
        if (j14 != 0) {
        }
        if (j14 != 0) {
        }
        if (j13 != 0) {
        }
        if ((256 & j10) != 0) {
        }
        if ((320 & j10) != 0) {
        }
        if ((322 & j10) != 0) {
        }
        if ((j10 & 260) != 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.V != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.V = 256L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        String str;
        String str2;
        double d5;
        String str3;
        String str4;
        String str5;
        boolean z11 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                xl.p item = this.M;
                Boolean bool = this.P;
                wl.i1 i1Var = this.L;
                Boolean bool2 = this.O;
                if (!this.N.booleanValue()) {
                    if (i1Var != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        boolean booleanValue = bool2.booleanValue();
                        boolean booleanValue2 = bool.booleanValue();
                        i1Var.getClass();
                        Intrinsics.checkNotNullParameter(item, "item");
                        if (i1Var.B1()) {
                            String str6 = item.f36022e;
                            if (str6 != null) {
                                String str7 = item.f36031o;
                                if (str7 == null) {
                                    str7 = "00";
                                }
                                i1Var.Y3.c(new Pair<>(str6, str7));
                                return;
                            }
                            return;
                        }
                        Boolean bool3 = item.h;
                        if (bool3 != null) {
                            z11 = bool3.booleanValue();
                        }
                        boolean z12 = !z11;
                        if (booleanValue) {
                            ArrayList arrayList = i1Var.f34597p4;
                            int indexOf = arrayList.indexOf(item);
                            if (indexOf >= 0) {
                                xl.p a10 = xl.p.a(item, Boolean.valueOf(z12));
                                arrayList.remove(indexOf);
                                arrayList.add(indexOf, a10);
                            } else {
                                return;
                            }
                        } else {
                            xl.v0 v0Var = i1Var.K3;
                            if (v0Var != null) {
                                int indexOf2 = v0Var.f36155c.indexOf(item);
                                if (indexOf2 >= 0) {
                                    xl.p a11 = xl.p.a(item, Boolean.valueOf(z12));
                                    xl.v0 v0Var2 = i1Var.K3;
                                    if (v0Var2 != null) {
                                        List<xl.p> list = v0Var2.f36155c;
                                        list.remove(indexOf2);
                                        list.add(indexOf2, a11);
                                    } else {
                                        Intrinsics.k("recommendationItem");
                                        throw null;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                Intrinsics.k("recommendationItem");
                                throw null;
                            }
                        }
                        String str8 = item.f36027k;
                        String str9 = item.f36026j;
                        if (z12) {
                            mk.c cVar = i1Var.D;
                            String str10 = item.f36022e;
                            if (str10 == null) {
                                str = "";
                            } else {
                                str = str10;
                            }
                            String str11 = item.f36018a;
                            if (str11 == null) {
                                str2 = "";
                            } else {
                                str2 = str11;
                            }
                            Intrinsics.c(str9);
                            Intrinsics.c(str8);
                            cVar.u1(str, str2, str9, str8, null, null, item.f36028l, true);
                            if (item.f36028l != null) {
                                Float f10 = item.f36021d;
                                if (f10 != null) {
                                    d5 = f10.floatValue();
                                } else {
                                    d5 = 0.0d;
                                }
                                hj.j jVar = i1Var.I;
                                String str12 = item.f36028l;
                                if (str11 == null) {
                                    str3 = "";
                                } else {
                                    str3 = str11;
                                }
                                Double valueOf = Double.valueOf(d5);
                                Double valueOf2 = Double.valueOf(d5);
                                if (booleanValue) {
                                    str4 = "product_detail_setup_products";
                                } else if (booleanValue2) {
                                    str4 = "frequently_bought_together";
                                } else {
                                    str4 = "similar_items";
                                }
                                String str13 = str4;
                                if (str10 == null) {
                                    str5 = "";
                                } else {
                                    str5 = str10;
                                }
                                jVar.n(str12, str3, valueOf, valueOf2, null, str13, str5, item.f36026j);
                                return;
                            }
                            return;
                        }
                        Intrinsics.c(str9);
                        Intrinsics.c(str8);
                        i1Var.D.E2(new gk.k(str9, str8, null, null, item.f36028l));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        xl.p item2 = this.M;
        Boolean bool4 = this.P;
        wl.i1 i1Var2 = this.L;
        Boolean bool5 = this.O;
        if (!this.N.booleanValue()) {
            if (i1Var2 != null) {
                z11 = true;
            }
            if (z11) {
                boolean booleanValue3 = bool5.booleanValue();
                boolean booleanValue4 = bool4.booleanValue();
                i1Var2.getClass();
                Intrinsics.checkNotNullParameter(item2, "item");
                i1Var2.f34602q4 = booleanValue3;
                i1Var2.f34625w0.c(new Pair<>(item2, Boolean.valueOf(booleanValue4)));
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V |= 1;
        }
        return true;
    }

    @Override // ij.tu
    public final void n0(Boolean bool) {
        this.N = bool;
        synchronized (this) {
            this.V |= 32;
        }
        o(47);
        f0();
    }

    @Override // ij.tu
    public final void o0(String str) {
        this.Q = str;
        synchronized (this) {
            this.V |= 4;
        }
        o(67);
        f0();
    }

    @Override // ij.tu
    public final void p0(Boolean bool) {
        this.P = bool;
        synchronized (this) {
            this.V |= 128;
        }
        o(92);
        f0();
    }

    @Override // ij.tu
    public final void q0(Boolean bool) {
        this.O = bool;
        synchronized (this) {
            this.V |= 16;
        }
        o(94);
        f0();
    }

    @Override // ij.tu
    public final void r0(xl.p pVar) {
        this.M = pVar;
        synchronized (this) {
            this.V |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.tu
    public final void s0(wl.i1 i1Var) {
        this.L = i1Var;
        synchronized (this) {
            this.V |= 8;
        }
        o(149);
        f0();
    }
}
