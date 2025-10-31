package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LayoutPlpMediaBannerErWithPriceBindingImpl.java */
/* loaded from: classes2.dex */
public final class zr extends yr {
    public static final SparseIntArray U;
    public long T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(R.id.guidelineBottom, 10);
        sparseIntArray.put(R.id.guidelineStart, 11);
        sparseIntArray.put(R.id.guidelineEnd, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zr(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, (ImageView) r15[1], (ImageView) r15[2], (TextView) r15[9], (TextView) r15[7], (PriceView) r15[6], (TextView) r15[4], (TextView) r15[3]);
        Object[] b02 = h1.v.b0(fVar, view, 13, null, U);
        TextView textView = (TextView) b02[8];
        TextView textView2 = (TextView) b02[5];
        this.T = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        int i10;
        int i11;
        int i12;
        boolean z10;
        int i13;
        int i14;
        boolean z11;
        boolean z12;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z13;
        boolean z14;
        int i15;
        boolean z15;
        String str9;
        boolean z16;
        boolean z17;
        boolean z18;
        String str10;
        Integer num;
        Integer num2;
        int i16;
        String str11;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        String str12;
        Integer num3;
        Integer num4;
        String str13;
        Integer num5;
        String str14;
        String str15;
        String str16;
        Integer num6;
        String str17;
        Integer num7;
        boolean z23;
        boolean z24;
        synchronized (this) {
            j10 = this.T;
            this.T = 0L;
        }
        ek.t0 t0Var = this.Q;
        Boolean bool = this.L;
        String str18 = this.O;
        String str19 = this.M;
        Integer num8 = this.R;
        String str20 = this.P;
        String str21 = this.N;
        long j11 = j10 & 129;
        boolean z25 = false;
        if (j11 != 0) {
            if (t0Var != null) {
                Integer num9 = t0Var.f13224r;
                String str22 = t0Var.f13219e;
                String str23 = t0Var.f13220f;
                Integer num10 = t0Var.f13218d;
                String str24 = t0Var.f13222p;
                str14 = str23;
                str15 = t0Var.f13226t;
                String str25 = t0Var.f13231z;
                num6 = t0Var.f13221i;
                str17 = t0Var.f13217c;
                num7 = t0Var.f13223q;
                num3 = t0Var.f13228w;
                str12 = str25;
                str16 = str24;
                num5 = num9;
                str13 = str22;
                num4 = num10;
            } else {
                str12 = null;
                num3 = null;
                num4 = null;
                str13 = null;
                num5 = null;
                str14 = null;
                str15 = null;
                str16 = null;
                num6 = null;
                str17 = null;
                num7 = null;
            }
            int h02 = h1.v.h0(num5);
            int h03 = h1.v.h0(num4);
            String str26 = str12;
            if (str12 != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            int h04 = h1.v.h0(num6);
            String str27 = str13;
            int h05 = h1.v.h0(num7);
            int h06 = h1.v.h0(num3);
            if (j11 != 0) {
                if (z12) {
                    j10 |= 2048;
                } else {
                    j10 |= 1024;
                }
            }
            if (str14 != null) {
                z23 = str14.isEmpty();
            } else {
                z23 = false;
            }
            if (str17 != null) {
                z24 = str17.isEmpty();
            } else {
                z24 = false;
            }
            long j12 = j10;
            int color = j0.a.getColor(this.f15082e.getContext(), h02);
            int color2 = j0.a.getColor(this.f15082e.getContext(), h03);
            int color3 = j0.a.getColor(this.f15082e.getContext(), h04);
            int color4 = j0.a.getColor(this.f15082e.getContext(), h05);
            boolean z26 = !z24;
            i12 = color3;
            z11 = !z23;
            z10 = z26;
            str5 = str14;
            str8 = str15;
            i10 = color;
            str = str18;
            str2 = str20;
            str6 = str27;
            str3 = str17;
            i14 = color4;
            str7 = str16;
            str4 = str26;
            i13 = j0.a.getColor(this.f15082e.getContext(), h06);
            i11 = color2;
            j10 = j12;
        } else {
            str = str18;
            str2 = str20;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z10 = false;
            i13 = 0;
            i14 = 0;
            z11 = false;
            z12 = false;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
        }
        long j13 = j10 & 131;
        if (j13 != 0) {
            z13 = h1.v.i0(bool);
            if (j13 != 0) {
                if (z13) {
                    j10 |= 512;
                } else {
                    j10 |= 256;
                }
            }
        } else {
            z13 = false;
        }
        long j14 = j10 & 132;
        long j15 = j10 & 136;
        if (j15 != 0) {
            if (str19 != null) {
                z22 = str19.isEmpty();
            } else {
                z22 = false;
            }
            z14 = !z22;
        } else {
            z14 = false;
        }
        long j16 = j10 & 144;
        if (j16 != 0) {
            i15 = h1.v.h0(num8);
        } else {
            i15 = 0;
        }
        long j17 = j10 & 160;
        long j18 = j10 & 192;
        if (j18 != 0) {
            if (str21 != null) {
                z21 = str21.isEmpty();
            } else {
                z21 = false;
            }
            z15 = !z21;
        } else {
            z15 = false;
        }
        if ((j10 & 512) != 0) {
            if (t0Var != null) {
                str7 = t0Var.f13222p;
            }
            if (str7 != null) {
                z20 = str7.isEmpty();
            } else {
                z20 = false;
            }
            String str28 = str7;
            z16 = !z20;
            str9 = str28;
        } else {
            str9 = str7;
            z16 = false;
        }
        if ((j10 & 2048) != 0) {
            if (str4 != null) {
                z19 = str4.isEmpty();
            } else {
                z19 = false;
            }
            z17 = !z19;
        } else {
            z17 = false;
        }
        long j19 = j10 & 131;
        if (j19 != 0) {
            if (!z13) {
                z16 = false;
            }
            z18 = z16;
        } else {
            z18 = false;
        }
        long j20 = j10 & 129;
        if (j20 != 0 && z12) {
            z25 = z17;
        }
        int i17 = i15;
        boolean z27 = z25;
        if (j20 != 0) {
            str10 = str21;
            i1.i.c(this.C, str3);
            this.C.setTextColor(i11);
            num = null;
            lj.b.w(this.C, z10, null, null);
            i1.i.c(this.D, str6);
            this.D.setTextColor(i10);
            i1.i.c(this.G, str5);
            this.G.setTextColor(i12);
            lj.b.w(this.G, z11, null, null);
            i1.i.c(this.H, str9);
            int i18 = i14;
            this.H.setTextColor(i18);
            PriceView.a(this.I, Integer.valueOf(i13));
            PriceView.e(this.I, Integer.valueOf(i18), null, null);
            i1.i.c(this.J, str4);
            this.J.setTextColor(i10);
            lj.b.w(this.J, z27, null, null);
            i1.i.c(this.K, str8);
            this.K.setTextColor(i10);
        } else {
            str10 = str21;
            num = null;
        }
        if (j14 != 0 && h1.v.f15074v >= 4) {
            this.E.setContentDescription(str);
        }
        if (j15 != 0) {
            i16 = i17;
            num2 = num;
            str11 = str10;
            lj.b.l(this.E, str19, false, null, false, false, null);
            lj.b.w(this.E, z14, num2, num2);
        } else {
            num2 = num;
            i16 = i17;
            str11 = str10;
        }
        if (j17 != 0 && h1.v.f15074v >= 4) {
            this.F.setContentDescription(str2);
        }
        if (j18 != 0) {
            lj.b.l(this.F, str11, false, null, false, false, null);
            lj.b.w(this.F, z15, num2, num2);
        }
        if (j16 != 0) {
            lj.b.n(this.G, i16);
        }
        if (j19 != 0) {
            lj.b.w(this.H, z18, num2, num2);
        }
        if ((j10 & 130) != 0) {
            lj.b.w(this.I, z13, num2, num2);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.T != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.T = 128L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.yr
    public final void n0(String str) {
        this.O = str;
        synchronized (this) {
            this.T |= 4;
        }
        o(3);
        f0();
    }

    @Override // ij.yr
    public final void o0(String str) {
        this.P = str;
        synchronized (this) {
            this.T |= 32;
        }
        o(4);
        f0();
    }

    @Override // ij.yr
    public final void p0(Boolean bool) {
        this.L = bool;
        synchronized (this) {
            this.T |= 2;
        }
        o(102);
        f0();
    }

    @Override // ij.yr
    public final void q0(ek.t0 t0Var) {
        this.Q = t0Var;
        synchronized (this) {
            this.T |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.yr
    public final void r0(String str) {
        this.M = str;
        synchronized (this) {
            this.T |= 8;
        }
        o(114);
        f0();
    }

    @Override // ij.yr
    public final void s0(String str) {
        this.N = str;
        synchronized (this) {
            this.T |= 64;
        }
        o(115);
        f0();
    }

    @Override // ij.yr
    public final void t0(Integer num) {
        this.R = num;
        synchronized (this) {
            this.T |= 16;
        }
        o(126);
        f0();
    }
}
