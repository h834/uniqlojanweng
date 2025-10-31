package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.ja.catalogue.view.widget.RatingView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import mj.c;

/* compiled from: CellRankingProductBindingImpl.java */
/* loaded from: classes2.dex */
public final class ie extends he implements c.a {

    @NonNull
    public final ConstraintLayout R;
    public final mj.c S;
    public final mj.c T;
    public long U;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ie(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ChipImagesView) r16[4], (FavoriteCheckBox) r16[3], (FlagView) r16[10], (FlagView) r16[8], (PriceView) r16[9], (TextView) r16[5], (ImageView) r16[2], (TextView) r16[7], (TextView) r16[6], (TextView) r16[1], (RatingView) r16[11]);
        Object[] b02 = h1.v.b0(fVar, view, 12, null, null);
        this.U = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.R = constraintLayout;
        constraintLayout.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.S = new mj.c(this, 2);
        this.T = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b2  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        boolean z10;
        boolean z11;
        String str2;
        float f10;
        boolean z12;
        List<xl.g0> list;
        String str3;
        boolean z13;
        String str4;
        String str5;
        Float f11;
        List<String> list2;
        String str6;
        String str7;
        int i10;
        String str8;
        boolean z14;
        boolean z15;
        String str9;
        String str10;
        boolean z16;
        String str11;
        String str12;
        long j11;
        long j12;
        boolean z17;
        boolean z18;
        String str13;
        List<String> list3;
        List<xl.g0> list4;
        String str14;
        boolean z19;
        String str15;
        String str16;
        int i11;
        String str17;
        Float f12;
        float f13;
        boolean z20;
        boolean z21;
        long j13;
        long j14;
        long j15;
        synchronized (this) {
            j10 = this.U;
            this.U = 0L;
        }
        zl.g0 g0Var = this.N;
        zl.m1 m1Var = this.O;
        Integer num = this.P;
        String str18 = this.Q;
        long j16 = 17 & j10;
        float f14 = 0.0f;
        if (j16 != 0) {
            if (g0Var != null) {
                String str19 = g0Var.f38621s;
                String str20 = g0Var.f38615e;
                Float f15 = g0Var.B;
                boolean z22 = g0Var.f38614d;
                String str21 = g0Var.f38612b;
                f10 = g0Var.f38622t;
                boolean z23 = g0Var.f38627z;
                List<xl.g0> list5 = g0Var.f38625x;
                String str22 = g0Var.C;
                String str23 = g0Var.u;
                List<String> list6 = g0Var.f38619q;
                i11 = g0Var.f38620r;
                String str24 = g0Var.f38611a;
                String str25 = g0Var.f38626y;
                f13 = g0Var.f38613c;
                str8 = str23;
                list3 = list6;
                list4 = list5;
                str13 = str22;
                str17 = str21;
                f12 = f15;
                str = str19;
                str16 = str24;
                str14 = str25;
                z19 = z23;
                z10 = z22;
                str15 = str20;
            } else {
                str13 = null;
                list3 = null;
                list4 = null;
                str14 = null;
                z19 = false;
                z10 = false;
                str15 = null;
                f10 = 0.0f;
                str16 = null;
                i11 = 0;
                str8 = null;
                str17 = null;
                f12 = null;
                str = null;
                f13 = 0.0f;
            }
            if (str8 != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (i11 == 0) {
                z20 = true;
            } else {
                z20 = false;
            }
            if (j16 != 0) {
                if (z11) {
                    j15 = 1024;
                } else {
                    j15 = 512;
                }
                j10 |= j15;
            }
            if ((j10 & 17) != 0) {
                if (z20) {
                    j14 = 4096;
                } else {
                    j14 = 2048;
                }
                j10 |= j14;
            }
            if (str14 != null) {
                z21 = str14.isEmpty();
            } else {
                z21 = false;
            }
            if ((j10 & 17) != 0) {
                if (z21) {
                    j13 = 64;
                } else {
                    j13 = 32;
                }
                j10 |= j13;
            }
            boolean z24 = !z20;
            if (z21) {
                i10 = 4;
            } else {
                i10 = 0;
            }
            str2 = str18;
            z12 = z24;
            list = list4;
            str3 = str15;
            z13 = z19;
            str4 = str13;
            str5 = str14;
            f11 = f12;
            list2 = list3;
            str6 = str17;
            float f16 = f13;
            str7 = str16;
            f14 = f16;
        } else {
            str = null;
            z10 = false;
            z11 = false;
            str2 = str18;
            f10 = 0.0f;
            z12 = false;
            list = null;
            str3 = null;
            z13 = false;
            str4 = null;
            str5 = null;
            f11 = null;
            list2 = null;
            str6 = null;
            str7 = null;
            i10 = 0;
            str8 = null;
        }
        if ((j10 & 18) != 0 && m1Var != null) {
            z14 = m1Var.I();
            z15 = m1Var.f38756d1;
        } else {
            z14 = false;
            z15 = false;
        }
        boolean z25 = z15;
        boolean z26 = z14;
        if ((j10 & 20) != 0) {
            str9 = String.valueOf(h1.v.h0(num));
        } else {
            str9 = null;
        }
        if ((j10 & 512) != 0 && g0Var != null) {
            str10 = str9;
            str5 = g0Var.f38626y;
        } else {
            str10 = str9;
        }
        long j17 = j10 & 1024;
        if (j17 != 0) {
            if (str8 != null) {
                z18 = str8.isEmpty();
            } else {
                z18 = false;
            }
            z16 = !z18;
            if (j17 != 0) {
                if (z16) {
                    j10 |= 256;
                } else {
                    j10 |= 128;
                }
            }
        } else {
            z16 = false;
        }
        if ((j10 & 384) != 0) {
            if (g0Var != null) {
                str12 = g0Var.f38626y;
            } else {
                str12 = str5;
            }
            if ((j10 & 256) != 0) {
                str11 = a0.a.k(", ", str12);
                if ((j10 & 1024) == 0) {
                    if (!z16) {
                        str11 = str12;
                    }
                } else {
                    str11 = null;
                }
                j11 = j10 & 17;
                if (j11 == 0) {
                    if (z11) {
                        str12 = str11;
                    }
                } else {
                    str12 = null;
                }
                if (j11 == 0) {
                    ChipImagesView chipImagesView = this.C;
                    z17 = z26;
                    Boolean bool = Boolean.TRUE;
                    j12 = j10;
                    ChipImagesView.a(chipImagesView, list2, bool, 5);
                    i1.e.a(this.D, z13);
                    FlagView.b(this.E, list, bool);
                    FlagView.b(this.F, list, Boolean.FALSE);
                    PriceView.g(this.G, Float.valueOf(f14), str6, false, null, f11, str4, false, false);
                    PriceView.e(this.G, null, list, Boolean.valueOf(z10));
                    i1.i.c(this.H, str8);
                    lj.b.l(this.I, str3, true, lj.m0.THUMBNAIL, false, false, null);
                    i1.i.c(this.J, str7);
                    this.K.setVisibility(i10);
                    i1.i.c(this.K, str12);
                    RatingView.a(this.M, f10);
                    RatingView.c(this.M, str);
                    lj.b.w(this.M, z12, null, null);
                } else {
                    j12 = j10;
                    z17 = z26;
                }
                if ((j12 & 16) != 0) {
                    this.D.setOnClickListener(this.S);
                    this.R.setOnClickListener(this.T);
                }
                if ((j12 & 18) != 0) {
                    FavoriteCheckBox.c(this.D, z17);
                    this.L.setIncludeFontPadding(z25);
                }
                if ((j12 & 24) != 0) {
                    lj.b.j(this.I, str2);
                }
                if ((j12 & 20) == 0) {
                    i1.i.c(this.L, str10);
                    return;
                }
                return;
            }
            str5 = str12;
        }
        str11 = null;
        str12 = str5;
        if ((j10 & 1024) == 0) {
        }
        j11 = j10 & 17;
        if (j11 == 0) {
        }
        if (j11 == 0) {
        }
        if ((j12 & 16) != 0) {
        }
        if ((j12 & 18) != 0) {
        }
        if ((j12 & 24) != 0) {
        }
        if ((j12 & 20) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.U != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.U = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                zl.m1 m1Var = this.O;
                zl.g0 g0Var = this.N;
                if (m1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    m1Var.M(g0Var);
                    return;
                }
                return;
            }
            return;
        }
        zl.m1 m1Var2 = this.O;
        zl.g0 g0Var2 = this.N;
        if (m1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            m1Var2.O(g0Var2);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.he
    public final void n0(String str) {
        this.Q = str;
        synchronized (this) {
            this.U |= 8;
        }
        o(67);
        f0();
    }

    @Override // ij.he
    public final void o0(zl.g0 g0Var) {
        this.N = g0Var;
        synchronized (this) {
            this.U |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.he
    public final void p0(Integer num) {
        this.P = num;
        synchronized (this) {
            this.U |= 4;
        }
        o(153);
        f0();
    }

    @Override // ij.he
    public final void q0(zl.m1 m1Var) {
        this.O = m1Var;
        synchronized (this) {
            this.U |= 2;
        }
        o(211);
        f0();
    }
}
