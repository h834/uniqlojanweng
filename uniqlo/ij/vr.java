package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LayoutPlpMediaBannerErDefaultBindingImpl.java */
/* loaded from: classes2.dex */
public final class vr extends ur {
    public static final SparseIntArray Q;
    public long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.guidelineBottom, 7);
        sparseIntArray.put(R.id.guidelineStart, 8);
        sparseIntArray.put(R.id.guidelineEnd, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vr(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, (ImageView) r0[1], (ImageView) r0[2], (TextView) r0[6], (TextView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 10, null, Q);
        TextView textView = (TextView) b02[5];
        TextView textView2 = (TextView) b02[4];
        this.P = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        int i10;
        String str3;
        int i11;
        boolean z10;
        String str4;
        int i12;
        boolean z11;
        String str5;
        String str6;
        boolean z12;
        int i13;
        boolean z13;
        Integer num;
        int i14;
        boolean z14;
        boolean z15;
        Integer num2;
        String str7;
        String str8;
        Integer num3;
        Integer num4;
        String str9;
        String str10;
        boolean z16;
        boolean z17;
        synchronized (this) {
            j10 = this.P;
            this.P = 0L;
        }
        ek.t0 t0Var = this.M;
        String str11 = this.K;
        String str12 = this.I;
        Integer num5 = this.N;
        String str13 = this.L;
        String str14 = this.J;
        long j11 = 65 & j10;
        if (j11 != 0) {
            if (t0Var != null) {
                num4 = t0Var.f13224r;
                str9 = t0Var.f13226t;
                num3 = t0Var.f13221i;
                str10 = t0Var.f13219e;
                str7 = t0Var.f13217c;
                str8 = t0Var.f13220f;
                num2 = t0Var.f13218d;
            } else {
                num2 = null;
                str7 = null;
                str8 = null;
                num3 = null;
                num4 = null;
                str9 = null;
                str10 = null;
            }
            int h02 = h1.v.h0(num4);
            int h03 = h1.v.h0(num3);
            int h04 = h1.v.h0(num2);
            if (str7 != null) {
                z16 = str7.isEmpty();
            } else {
                z16 = false;
            }
            if (str8 != null) {
                z17 = str8.isEmpty();
            } else {
                z17 = false;
            }
            String str15 = str7;
            int color = j0.a.getColor(this.f15082e.getContext(), h02);
            int color2 = j0.a.getColor(this.f15082e.getContext(), h03);
            i10 = j0.a.getColor(this.f15082e.getContext(), h04);
            boolean z18 = !z16;
            boolean z19 = !z17;
            str = str11;
            z10 = z19;
            str2 = str13;
            str6 = str10;
            str5 = str9;
            z11 = z18;
            i12 = color2;
            str4 = str8;
            i11 = color;
            str3 = str15;
        } else {
            str = str11;
            str2 = str13;
            i10 = 0;
            str3 = null;
            i11 = 0;
            z10 = false;
            str4 = null;
            i12 = 0;
            z11 = false;
            str5 = null;
            str6 = null;
        }
        long j12 = j10 & 66;
        long j13 = j10 & 68;
        if (j13 != 0) {
            if (str12 != null) {
                z15 = str12.isEmpty();
            } else {
                z15 = false;
            }
            z12 = !z15;
        } else {
            z12 = false;
        }
        long j14 = j10 & 72;
        if (j14 != 0) {
            i13 = h1.v.h0(num5);
        } else {
            i13 = 0;
        }
        long j15 = j10 & 80;
        long j16 = j10 & 96;
        if (j16 != 0) {
            if (str14 != null) {
                z14 = str14.isEmpty();
            } else {
                z14 = false;
            }
            z13 = !z14;
        } else {
            z13 = false;
        }
        if (j11 != 0) {
            i1.i.c(this.C, str3);
            this.C.setTextColor(i10);
            num = null;
            lj.b.w(this.C, z11, null, null);
            i1.i.c(this.D, str6);
            this.D.setTextColor(i11);
            i1.i.c(this.G, str4);
            this.G.setTextColor(i12);
            lj.b.w(this.G, z10, null, null);
            i1.i.c(this.H, str5);
            this.H.setTextColor(i11);
        } else {
            num = null;
        }
        if (j12 != 0 && h1.v.f15074v >= 4) {
            this.E.setContentDescription(str);
        }
        if (j13 != 0) {
            i14 = i13;
            lj.b.l(this.E, str12, false, null, false, false, null);
            lj.b.w(this.E, z12, num, num);
        } else {
            i14 = i13;
        }
        if (j15 != 0 && h1.v.f15074v >= 4) {
            this.F.setContentDescription(str2);
        }
        if (j16 != 0) {
            lj.b.l(this.F, str14, false, null, false, false, null);
            lj.b.w(this.F, z13, num, num);
        }
        if (j14 != 0) {
            lj.b.n(this.G, i14);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.P != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.P = 64L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ur
    public final void n0(String str) {
        this.K = str;
        synchronized (this) {
            this.P |= 2;
        }
        o(3);
        f0();
    }

    @Override // ij.ur
    public final void o0(String str) {
        this.L = str;
        synchronized (this) {
            this.P |= 16;
        }
        o(4);
        f0();
    }

    @Override // ij.ur
    public final void p0(ek.t0 t0Var) {
        this.M = t0Var;
        synchronized (this) {
            this.P |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.ur
    public final void q0(String str) {
        this.I = str;
        synchronized (this) {
            this.P |= 4;
        }
        o(114);
        f0();
    }

    @Override // ij.ur
    public final void r0(String str) {
        this.J = str;
        synchronized (this) {
            this.P |= 32;
        }
        o(115);
        f0();
    }

    @Override // ij.ur
    public final void s0(Integer num) {
        this.N = num;
        synchronized (this) {
            this.P |= 8;
        }
        o(126);
        f0();
    }
}
