package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutMediaBannerErDefaultBindingImpl.java */
/* loaded from: classes2.dex */
public final class vq extends uq implements c.a {
    public static final SparseIntArray U;

    @NonNull
    public final ConstraintLayout R;
    public final mj.c S;
    public long T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(R.id.guidelineBottom, 7);
        sparseIntArray.put(R.id.guidelineStart, 8);
        sparseIntArray.put(R.id.guidelineEnd, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vq(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, (ImageView) r0[1], (ImageView) r0[2], (TextView) r0[6], (TextView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 10, null, U);
        TextView textView = (TextView) b02[5];
        TextView textView2 = (TextView) b02[4];
        this.T = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.R = constraintLayout;
        constraintLayout.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.S = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        int i10;
        String str3;
        String str4;
        boolean z10;
        int i11;
        String str5;
        int i12;
        String str6;
        boolean z11;
        boolean z12;
        int i13;
        long j11;
        boolean z13;
        Integer num;
        Integer num2;
        int i14;
        boolean z14;
        boolean z15;
        String str7;
        String str8;
        Integer num3;
        String str9;
        Integer num4;
        String str10;
        Integer num5;
        boolean z16;
        String str11;
        boolean z17;
        synchronized (this) {
            j10 = this.T;
            this.T = 0L;
        }
        sk.r0 r0Var = this.O;
        String str12 = this.L;
        String str13 = this.J;
        Integer num6 = this.P;
        String str14 = this.M;
        String str15 = this.K;
        long j12 = 513 & j10;
        if (j12 != 0) {
            if (r0Var != null) {
                num4 = r0Var.f31058i;
                str10 = r0Var.f31053c;
                str9 = r0Var.f31059j;
                num5 = r0Var.f31062m;
                str8 = r0Var.f31052b;
                num3 = r0Var.f31060k;
                str7 = r0Var.f31061l;
            } else {
                str7 = null;
                str8 = null;
                num3 = null;
                str9 = null;
                num4 = null;
                str10 = null;
                num5 = null;
            }
            int h02 = h1.v.h0(num4);
            int h03 = h1.v.h0(num5);
            int h04 = h1.v.h0(num3);
            if (str9 != null) {
                z16 = str9.isEmpty();
            } else {
                z16 = false;
            }
            if (str7 != null) {
                z17 = str7.isEmpty();
                str11 = str7;
            } else {
                str11 = str7;
                z17 = false;
            }
            i10 = j0.a.getColor(this.f15082e.getContext(), h02);
            int color = j0.a.getColor(this.f15082e.getContext(), h03);
            boolean z18 = !z16;
            boolean z19 = !z17;
            str = str12;
            z10 = z19;
            str2 = str14;
            z11 = z18;
            str6 = str10;
            i12 = color;
            str5 = str9;
            i11 = j0.a.getColor(this.f15082e.getContext(), h04);
            str4 = str8;
            str3 = str11;
        } else {
            str = str12;
            str2 = str14;
            i10 = 0;
            str3 = null;
            str4 = null;
            z10 = false;
            i11 = 0;
            str5 = null;
            i12 = 0;
            str6 = null;
            z11 = false;
        }
        long j13 = j10 & 520;
        long j14 = j10 & 528;
        if (j14 != 0) {
            if (str13 != null) {
                z15 = str13.isEmpty();
            } else {
                z15 = false;
            }
            z12 = !z15;
        } else {
            z12 = false;
        }
        long j15 = j10 & 576;
        if (j15 != 0) {
            i13 = h1.v.h0(num6);
        } else {
            i13 = 0;
        }
        long j16 = j10 & 640;
        long j17 = j10 & 768;
        if (j17 != 0) {
            if (str15 != null) {
                z14 = str15.isEmpty();
            } else {
                z14 = false;
            }
            j11 = j10;
            z13 = !z14;
        } else {
            j11 = j10;
            z13 = false;
        }
        if (j12 != 0) {
            i1.i.c(this.C, str3);
            this.C.setTextColor(i12);
            num = null;
            lj.b.w(this.C, z10, null, null);
            i1.i.c(this.D, str6);
            this.D.setTextColor(i10);
            i1.i.c(this.G, str5);
            this.G.setTextColor(i11);
            lj.b.w(this.G, z11, null, null);
            i1.i.c(this.H, str4);
            this.H.setTextColor(i10);
        } else {
            num = null;
        }
        if (j13 != 0 && h1.v.f15074v >= 4) {
            this.E.setContentDescription(str);
        }
        if (j14 != 0) {
            i14 = i13;
            num2 = num;
            lj.b.l(this.E, str13, false, null, false, false, null);
            lj.b.w(this.E, z12, num2, num2);
        } else {
            num2 = num;
            i14 = i13;
        }
        if (j16 != 0 && h1.v.f15074v >= 4) {
            this.F.setContentDescription(str2);
        }
        if (j17 != 0) {
            lj.b.l(this.F, str15, false, null, false, false, null);
            lj.b.w(this.F, z13, num2, num2);
        }
        if ((j11 & 512) != 0) {
            this.R.setOnClickListener(this.S);
        }
        if (j15 != 0) {
            lj.b.n(this.G, i14);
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
            this.T = 512L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        rk.u0 u0Var = this.I;
        sk.m mVar = this.N;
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

    @Override // ij.uq
    public final void n0(String str) {
        this.L = str;
        synchronized (this) {
            this.T |= 8;
        }
        o(3);
        f0();
    }

    @Override // ij.uq
    public final void o0(String str) {
        this.M = str;
        synchronized (this) {
            this.T |= 128;
        }
        o(4);
        f0();
    }

    @Override // ij.uq
    public final void p0(sk.m mVar) {
        this.N = mVar;
        synchronized (this) {
            this.T |= 32;
        }
        o(35);
        f0();
    }

    @Override // ij.uq
    public final void q0(sk.r0 r0Var) {
        this.O = r0Var;
        synchronized (this) {
            this.T |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.uq
    public final void r0(String str) {
        this.J = str;
        synchronized (this) {
            this.T |= 16;
        }
        o(114);
        f0();
    }

    @Override // ij.uq
    public final void s0(String str) {
        this.K = str;
        synchronized (this) {
            this.T |= 256;
        }
        o(115);
        f0();
    }

    @Override // ij.uq
    public final void t0(Integer num) {
        this.P = num;
        synchronized (this) {
            this.T |= 64;
        }
        o(126);
        f0();
    }

    @Override // ij.uq
    public final void u0(rk.u0 u0Var) {
        this.I = u0Var;
        synchronized (this) {
            this.T |= 4;
        }
        o(211);
        f0();
    }
}
