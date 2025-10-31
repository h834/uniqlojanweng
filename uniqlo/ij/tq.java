package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutMediaBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class tq extends sq implements c.a {
    public static final SparseIntArray Y;

    @NonNull
    public final ConstraintLayout V;
    public final mj.c W;
    public long X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Y = sparseIntArray;
        sparseIntArray.put(R.id.guidelineBottom, 10);
        sparseIntArray.put(R.id.guidelineStart, 11);
        sparseIntArray.put(R.id.guidelineEnd, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tq(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, (ImageView) r15[1], (ImageView) r15[2], (TextView) r15[9], (TextView) r15[7], (PriceView) r15[6], (TextView) r15[4], (TextView) r15[3]);
        Object[] b02 = h1.v.b0(fVar, view, 13, null, Y);
        TextView textView = (TextView) b02[8];
        TextView textView2 = (TextView) b02[5];
        this.X = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.V = constraintLayout;
        constraintLayout.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.W = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        long j11;
        String str2;
        int i10;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        int i13;
        int i14;
        boolean z13;
        boolean z14;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z15;
        boolean z16;
        boolean z17;
        int i15;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        long j12;
        int i16;
        String str9;
        boolean z22;
        boolean z23;
        boolean z24;
        Integer num;
        Integer num2;
        int i17;
        String str10;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        String str11;
        Integer num3;
        Integer num4;
        String str12;
        String str13;
        Integer num5;
        Integer num6;
        Integer num7;
        String str14;
        String str15;
        String str16;
        boolean z30;
        boolean z31;
        boolean z32;
        String str17;
        boolean z33;
        synchronized (this) {
            j10 = this.X;
            this.X = 0L;
        }
        sk.r0 r0Var = this.S;
        Boolean bool = this.M;
        String str18 = this.P;
        String str19 = this.N;
        Integer num8 = this.T;
        String str20 = this.Q;
        String str21 = this.O;
        long j13 = j10 & 513;
        boolean z34 = false;
        if (j13 != 0) {
            if (r0Var != null) {
                Integer num9 = r0Var.h;
                Integer num10 = r0Var.f31058i;
                String str22 = r0Var.f31053c;
                String str23 = r0Var.f31059j;
                Integer num11 = r0Var.f31062m;
                num7 = r0Var.f31056f;
                str14 = r0Var.f31055e;
                str15 = r0Var.f31052b;
                str16 = r0Var.f31066q;
                Integer num12 = r0Var.f31060k;
                str11 = r0Var.f31061l;
                str = str20;
                num4 = num12;
                num3 = num10;
                num6 = num9;
                num5 = num11;
                str13 = str23;
                str12 = str22;
            } else {
                str = str20;
                str11 = null;
                num3 = null;
                num4 = null;
                str12 = null;
                str13 = null;
                num5 = null;
                num6 = null;
                num7 = null;
                str14 = null;
                str15 = null;
                str16 = null;
            }
            int h02 = h1.v.h0(num6);
            int h03 = h1.v.h0(num3);
            if (str12 != null) {
                z30 = true;
            } else {
                z30 = false;
            }
            int h04 = h1.v.h0(num5);
            String str24 = str12;
            int h05 = h1.v.h0(num7);
            if (str14 != null) {
                z31 = true;
            } else {
                z31 = false;
            }
            if (str16 != null) {
                z14 = true;
            } else {
                z14 = false;
            }
            int h06 = h1.v.h0(num4);
            if (j13 != 0) {
                if (z30) {
                    j10 |= 2048;
                } else {
                    j10 |= 1024;
                }
            }
            if ((j10 & 513) != 0) {
                if (z31) {
                    j10 |= 32768;
                } else {
                    j10 |= 16384;
                }
            }
            if ((j10 & 513) != 0) {
                if (z14) {
                    j10 |= 8192;
                } else {
                    j10 |= 4096;
                }
            }
            if (str13 != null) {
                z32 = str13.isEmpty();
            } else {
                z32 = false;
            }
            if (str11 != null) {
                z33 = str11.isEmpty();
                str17 = str11;
            } else {
                str17 = str11;
                z33 = false;
            }
            int color = j0.a.getColor(this.f15082e.getContext(), h02);
            int color2 = j0.a.getColor(this.f15082e.getContext(), h03);
            int color3 = j0.a.getColor(this.f15082e.getContext(), h04);
            int color4 = j0.a.getColor(this.f15082e.getContext(), h05);
            int color5 = j0.a.getColor(this.f15082e.getContext(), h06);
            str8 = str15;
            z10 = !z33;
            i13 = color;
            str3 = str17;
            i10 = color2;
            j11 = j10;
            str4 = str14;
            z12 = z31;
            z11 = z30;
            str2 = str18;
            i11 = color3;
            str7 = str13;
            str5 = str24;
            z13 = !z32;
            str6 = str16;
            i14 = color4;
            i12 = color5;
        } else {
            str = str20;
            j11 = j10;
            str2 = str18;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z10 = false;
            z11 = false;
            z12 = false;
            i13 = 0;
            i14 = 0;
            z13 = false;
            z14 = false;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
        }
        long j14 = j11 & 514;
        if (j14 != 0) {
            z15 = h1.v.i0(bool);
        } else {
            z15 = false;
        }
        long j15 = j11 & 520;
        long j16 = j11 & 528;
        if (j16 != 0) {
            if (str19 != null) {
                z29 = str19.isEmpty();
            } else {
                z29 = false;
            }
            boolean z35 = !z29;
            z16 = z15;
            z17 = z35;
        } else {
            z16 = z15;
            z17 = false;
        }
        long j17 = j11 & 576;
        if (j17 != 0) {
            i15 = h1.v.h0(num8);
        } else {
            i15 = 0;
        }
        long j18 = j11 & 640;
        long j19 = j11 & 768;
        if (j19 != 0) {
            if (str21 != null) {
                z28 = str21.isEmpty();
            } else {
                z28 = false;
            }
            z18 = !z28;
        } else {
            z18 = false;
        }
        if ((j11 & 8192) != 0) {
            if (str6 != null) {
                z27 = str6.isEmpty();
            } else {
                z27 = false;
            }
            z19 = !z27;
        } else {
            z19 = false;
        }
        if ((j11 & 32768) != 0) {
            if (str4 != null) {
                z26 = str4.isEmpty();
            } else {
                z26 = false;
            }
            z20 = !z26;
        } else {
            z20 = false;
        }
        if ((j11 & 2048) != 0) {
            if (str5 != null) {
                z25 = str5.isEmpty();
            } else {
                z25 = false;
            }
            z21 = !z25;
        } else {
            z21 = false;
        }
        long j20 = j11 & 513;
        if (j20 != 0) {
            if (!z11) {
                z21 = false;
            }
            if (!z14) {
                z19 = false;
            }
            if (z12) {
                z34 = z20;
            }
            j12 = j11;
            str9 = str21;
            z22 = z19;
            z24 = z34;
            boolean z36 = z21;
            i16 = i15;
            z23 = z36;
        } else {
            j12 = j11;
            i16 = i15;
            str9 = str21;
            z22 = false;
            z23 = false;
            z24 = false;
        }
        if (j20 != 0) {
            i1.i.c(this.C, str3);
            this.C.setTextColor(i11);
            num = null;
            lj.b.w(this.C, z10, null, null);
            i1.i.c(this.D, str5);
            this.D.setTextColor(i10);
            lj.b.w(this.D, z23, null, null);
            i1.i.c(this.G, str7);
            this.G.setTextColor(i12);
            lj.b.w(this.G, z13, null, null);
            i1.i.c(this.H, str4);
            int i18 = i14;
            this.H.setTextColor(i18);
            lj.b.w(this.H, z24, null, null);
            PriceView.a(this.I, Integer.valueOf(i13));
            PriceView.e(this.I, Integer.valueOf(i18), null, null);
            i1.i.c(this.J, str6);
            this.J.setTextColor(i10);
            lj.b.w(this.J, z22, null, null);
            i1.i.c(this.K, str8);
            this.K.setTextColor(i10);
        } else {
            num = null;
        }
        if (j15 != 0 && h1.v.f15074v >= 4) {
            this.E.setContentDescription(str2);
        }
        if (j16 != 0) {
            i17 = i16;
            num2 = num;
            str10 = str9;
            lj.b.l(this.E, str19, false, null, false, false, null);
            lj.b.w(this.E, z17, num2, num2);
        } else {
            num2 = num;
            i17 = i16;
            str10 = str9;
        }
        if (j18 != 0 && h1.v.f15074v >= 4) {
            this.F.setContentDescription(str);
        }
        if (j19 != 0) {
            lj.b.l(this.F, str10, false, null, false, false, null);
            lj.b.w(this.F, z18, num2, num2);
        }
        if ((j12 & 512) != 0) {
            this.V.setOnClickListener(this.W);
        }
        if (j17 != 0) {
            lj.b.n(this.G, i17);
        }
        if (j14 != 0) {
            lj.b.w(this.I, z16, num2, num2);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.X != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.X = 512L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        rk.u0 u0Var = this.L;
        sk.m mVar = this.R;
        if (u0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            u0Var.K(mVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.sq
    public final void n0(String str) {
        this.P = str;
        synchronized (this) {
            this.X |= 8;
        }
        o(3);
        f0();
    }

    @Override // ij.sq
    public final void o0(String str) {
        this.Q = str;
        synchronized (this) {
            this.X |= 128;
        }
        o(4);
        f0();
    }

    @Override // ij.sq
    public final void p0(sk.m mVar) {
        this.R = mVar;
        synchronized (this) {
            this.X |= 32;
        }
        o(35);
        f0();
    }

    @Override // ij.sq
    public final void q0(Boolean bool) {
        this.M = bool;
        synchronized (this) {
            this.X |= 2;
        }
        o(102);
        f0();
    }

    @Override // ij.sq
    public final void r0(sk.r0 r0Var) {
        this.S = r0Var;
        synchronized (this) {
            this.X |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.sq
    public final void s0(String str) {
        this.N = str;
        synchronized (this) {
            this.X |= 16;
        }
        o(114);
        f0();
    }

    @Override // ij.sq
    public final void t0(String str) {
        this.O = str;
        synchronized (this) {
            this.X |= 256;
        }
        o(115);
        f0();
    }

    @Override // ij.sq
    public final void u0(Integer num) {
        this.T = num;
        synchronized (this) {
            this.X |= 64;
        }
        o(126);
        f0();
    }

    @Override // ij.sq
    public final void v0(rk.u0 u0Var) {
        this.L = u0Var;
        synchronized (this) {
            this.X |= 4;
        }
        o(211);
        f0();
    }
}
