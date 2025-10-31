package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellNewHomeImagePlusText3ColumnSmallItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class m7 extends l7 implements c.a {
    public static final SparseIntArray R;

    @NonNull
    public final ConstraintLayout N;

    @NonNull
    public final ConstraintLayout O;
    public final mj.c P;
    public long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.vertical_guideline, 9);
        sparseIntArray.put(R.id.text_info_container, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m7(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10, r11, r12);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, R);
        TextView textView = (TextView) b02[5];
        ImageView imageView = (ImageView) b02[2];
        TextView textView2 = (TextView) b02[4];
        TextView textView3 = (TextView) b02[8];
        TextView textView4 = (TextView) b02[3];
        TextView textView5 = (TextView) b02[6];
        TextView textView6 = (TextView) b02[7];
        this.Q = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.N = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[1];
        this.O = constraintLayout2;
        constraintLayout2.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.P = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        long j11;
        float f10;
        boolean z10;
        boolean z11;
        String str;
        int i10;
        String str2;
        String str3;
        int i11;
        String str4;
        boolean z12;
        boolean z13;
        String str5;
        boolean z14;
        float f11;
        boolean z15;
        float f12;
        float f13;
        long j12;
        float dimension;
        long j13;
        String str6;
        String str7;
        String str8;
        String str9;
        Integer num;
        Integer num2;
        String str10;
        String str11;
        String str12;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        String str13;
        boolean z20;
        int i12;
        float f14;
        long j14;
        long j15;
        synchronized (this) {
            j10 = this.Q;
            this.Q = 0L;
        }
        sk.f1 f1Var = this.L;
        rk.u0 u0Var = this.J;
        Boolean bool = this.K;
        long j16 = j10 & 17;
        if (j16 != 0) {
            if (f1Var != null) {
                str12 = f1Var.f30917g;
                num2 = f1Var.f30927r;
                str10 = f1Var.f30924o;
                str11 = f1Var.f30920k;
                num = f1Var.f30925p;
                str7 = f1Var.f30919j;
                str8 = f1Var.f30926q;
                str9 = f1Var.f30913c;
                str6 = f1Var.f30922m;
            } else {
                str6 = null;
                str7 = null;
                str8 = null;
                str9 = null;
                num = null;
                num2 = null;
                str10 = null;
                str11 = null;
                str12 = null;
            }
            int h02 = h1.v.h0(num2);
            int h03 = h1.v.h0(num);
            if (str10 != null) {
                z16 = str10.isEmpty();
            } else {
                z16 = false;
            }
            if (str11 != null) {
                z17 = str11.isEmpty();
            } else {
                z17 = false;
            }
            if (str8 != null) {
                z18 = str8.isEmpty();
            } else {
                z18 = false;
            }
            if (str9 != null) {
                z19 = str9.isEmpty();
            } else {
                z19 = false;
            }
            if (str6 != null) {
                z20 = str6.isEmpty();
                str13 = str7;
            } else {
                str13 = str7;
                z20 = false;
            }
            int color = j0.a.getColor(this.f15082e.getContext(), h02);
            int color2 = j0.a.getColor(this.f15082e.getContext(), h03);
            boolean z21 = !z16;
            boolean z22 = !z17;
            boolean z23 = !z18;
            boolean z24 = !z19;
            boolean z25 = !z20;
            if (j16 != 0) {
                if (z21) {
                    j15 = 1024;
                } else {
                    j15 = 512;
                }
                j10 |= j15;
            }
            if ((j10 & 17) != 0) {
                if (z23) {
                    j14 = 256;
                } else {
                    j14 = 128;
                }
                j10 |= j14;
            }
            Resources resources = this.I.getResources();
            if (z21) {
                i12 = R.dimen.xxs_spacing;
            } else {
                i12 = R.dimen.no_spacer;
            }
            float dimension2 = resources.getDimension(i12);
            if (z23) {
                f14 = dimension2;
                f10 = this.G.getResources().getDimension(R.dimen.xxs_spacing);
            } else {
                f14 = dimension2;
                f10 = this.G.getResources().getDimension(R.dimen.no_space);
            }
            str2 = str8;
            z14 = z21;
            f11 = f14;
            str3 = str9;
            str = str13;
            i10 = color;
            j11 = j10;
            z11 = z24;
            z10 = z25;
            str5 = str12;
            z13 = z23;
            str4 = str11;
            z12 = z22;
            i11 = color2;
        } else {
            j11 = j10;
            f10 = 0.0f;
            z10 = false;
            z11 = false;
            str = null;
            i10 = 0;
            str2 = null;
            str3 = null;
            i11 = 0;
            str4 = null;
            z12 = false;
            z13 = false;
            str5 = null;
            z14 = false;
            f11 = 0.0f;
        }
        if ((j11 & 18) != 0 && u0Var != null) {
            z15 = u0Var.f29840l0;
        } else {
            z15 = false;
        }
        long j17 = j11 & 20;
        if (j17 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j17 != 0) {
                if (i02) {
                    j13 = 64;
                } else {
                    j13 = 32;
                }
                j11 |= j13;
            }
            if (i02) {
                j12 = j11;
                dimension = this.N.getResources().getDimension(R.dimen.no_space);
            } else {
                j12 = j11;
                dimension = this.N.getResources().getDimension(R.dimen.m_spacing);
            }
            f12 = dimension;
            j11 = j12;
        } else {
            f12 = 0.0f;
        }
        if ((j11 & 17) != 0) {
            f13 = f12;
            i1.i.c(this.C, str4);
            lj.b.w(this.C, z12, null, null);
            lj.b.l(this.D, str5, false, null, false, false, null);
            i1.i.c(this.E, str);
            i1.i.c(this.F, str2);
            this.F.setTextColor(i10);
            lj.b.w(this.F, z13, null, null);
            lj.b.n(this.G, f10);
            i1.i.c(this.G, str3);
            lj.b.w(this.G, z11, null, null);
            this.H.setTextColor(i11);
            lj.b.w(this.H, z10, null, null);
            lj.b.r(this.I, f11);
            this.I.setTextColor(i11);
            lj.b.w(this.I, z14, null, null);
        } else {
            f13 = f12;
        }
        if ((j11 & 18) != 0) {
            this.F.setIncludeFontPadding(z15);
            this.G.setIncludeFontPadding(z15);
            this.H.setIncludeFontPadding(z15);
            this.I.setIncludeFontPadding(z15);
        }
        if ((j11 & 20) != 0) {
            i1.j.e(this.N, f13);
        }
        if ((16 & j11) != 0) {
            this.O.setOnClickListener(this.P);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.Q != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.Q = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        rk.u0 u0Var = this.J;
        sk.m mVar = this.M;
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

    @Override // ij.l7
    public final void n0(sk.m mVar) {
        this.M = null;
        synchronized (this) {
            this.Q |= 8;
        }
        o(36);
        f0();
    }

    @Override // ij.l7
    public final void o0(Boolean bool) {
        this.K = bool;
        synchronized (this) {
            this.Q |= 4;
        }
        o(75);
        f0();
    }

    @Override // ij.l7
    public final void p0() {
        this.L = null;
        synchronized (this) {
            this.Q |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.l7
    public final void q0(rk.u0 u0Var) {
        this.J = null;
        synchronized (this) {
            this.Q |= 2;
        }
        o(211);
        f0();
    }
}
