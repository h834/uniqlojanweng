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

/* compiled from: CellNewHomeImagePlusTextCollectionHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class o7 extends n7 implements c.a {
    public static final SparseIntArray Q;

    @NonNull
    public final ConstraintLayout M;

    @NonNull
    public final ConstraintLayout N;
    public final mj.c O;
    public long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.text_info_container, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o7(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10, (TextView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, Q);
        TextView textView = (TextView) b02[5];
        ImageView imageView = (ImageView) b02[2];
        TextView textView2 = (TextView) b02[4];
        TextView textView3 = (TextView) b02[7];
        TextView textView4 = (TextView) b02[6];
        this.P = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.M = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[1];
        this.N = constraintLayout2;
        constraintLayout2.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.O = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        int i10;
        int i11;
        String str;
        String str2;
        boolean z10;
        String str3;
        boolean z11;
        String str4;
        boolean z12;
        int i12;
        String str5;
        String str6;
        boolean z13;
        boolean z14;
        boolean z15;
        String str7;
        Integer num;
        String str8;
        String str9;
        Integer num2;
        sk.c0 c0Var;
        boolean z16;
        boolean z17;
        boolean z18;
        long j11;
        boolean z19;
        int i13;
        long j12;
        long j13;
        synchronized (this) {
            j10 = this.P;
            this.P = 0L;
        }
        sk.f1 f1Var = this.J;
        rk.u0 u0Var = this.I;
        Boolean bool = this.L;
        long j14 = j10 & 17;
        if (j14 != 0) {
            if (f1Var != null) {
                str9 = f1Var.f30917g;
                num2 = f1Var.f30927r;
                c0Var = f1Var.f30911a;
                str3 = f1Var.f30920k;
                str8 = f1Var.f30916f;
                num = f1Var.f30925p;
                str = f1Var.f30919j;
                str2 = f1Var.f30926q;
                str7 = f1Var.f30922m;
            } else {
                str7 = null;
                num = null;
                str = null;
                str2 = null;
                str3 = null;
                str8 = null;
                str9 = null;
                num2 = null;
                c0Var = null;
            }
            int h02 = h1.v.h0(num2);
            if (c0Var == sk.c0.SINGLE_MEDIA) {
                z16 = true;
            } else {
                z16 = false;
            }
            int h03 = h1.v.h0(num);
            if (j14 != 0) {
                if (z16) {
                    j13 = 256;
                } else {
                    j13 = 128;
                }
                j10 |= j13;
            }
            if (str3 != null) {
                z17 = str3.isEmpty();
            } else {
                z17 = false;
            }
            if (str2 != null) {
                z18 = str2.isEmpty();
            } else {
                z18 = false;
            }
            if (str7 != null) {
                z19 = str7.isEmpty();
                j11 = 17;
            } else {
                j11 = 17;
                z19 = false;
            }
            if ((j10 & j11) != 0) {
                if (z19) {
                    j12 = 64;
                } else {
                    j12 = 32;
                }
                j10 |= j12;
            }
            String str10 = str7;
            i10 = j0.a.getColor(this.f15082e.getContext(), h02);
            Resources resources = this.M.getResources();
            if (z16) {
                i13 = R.dimen.no_space;
            } else {
                i13 = R.dimen.xs_spacing;
            }
            f10 = resources.getDimension(i13);
            i11 = j0.a.getColor(this.f15082e.getContext(), h03);
            z10 = !z17;
            z12 = !z18;
            if (z19) {
                i12 = 8;
            } else {
                i12 = 0;
            }
            boolean z20 = !z19;
            str6 = str8;
            str5 = str9;
            z11 = z20;
            str4 = str10;
        } else {
            f10 = 0.0f;
            i10 = 0;
            i11 = 0;
            str = null;
            str2 = null;
            z10 = false;
            str3 = null;
            z11 = false;
            str4 = null;
            z12 = false;
            i12 = 0;
            str5 = null;
            str6 = null;
        }
        long j15 = j10 & 18;
        if (j15 != 0 && u0Var != null) {
            z13 = u0Var.f29840l0;
        } else {
            z13 = false;
        }
        long j16 = j10 & 24;
        if (j16 != 0) {
            z14 = h1.v.i0(bool);
        } else {
            z14 = false;
        }
        if ((j10 & 17) != 0) {
            z15 = z14;
            i1.i.c(this.C, str3);
            lj.b.w(this.C, z10, null, null);
            lj.b.l(this.D, str5, false, null, false, false, null);
            i1.i.c(this.E, str);
            i1.i.c(this.F, str2);
            this.F.setTextColor(i10);
            lj.b.w(this.F, z12, null, null);
            i1.j.c(this.M, f10);
            i1.i.c(this.G, str4);
            this.G.setTextColor(i11);
            this.G.setVisibility(i12);
            lj.b.w(this.G, z11, null, null);
            i1.i.c(this.H, str6);
        } else {
            z15 = z14;
        }
        if (j15 != 0) {
            this.F.setIncludeFontPadding(z13);
            this.G.setIncludeFontPadding(z13);
        }
        if ((j10 & 16) != 0) {
            this.N.setOnClickListener(this.O);
        }
        if (j16 != 0) {
            lj.b.w(this.H, z15, null, null);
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
            this.P = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        rk.u0 u0Var = this.I;
        sk.m mVar = this.K;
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

    @Override // ij.n7
    public final void n0(sk.m mVar) {
        this.K = null;
        synchronized (this) {
            this.P |= 4;
        }
        o(36);
        f0();
    }

    @Override // ij.n7
    public final void o0() {
        this.J = null;
        synchronized (this) {
            this.P |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.n7
    public final void p0() {
        this.L = null;
        synchronized (this) {
            this.P |= 8;
        }
        o(206);
        f0();
    }

    @Override // ij.n7
    public final void q0(rk.u0 u0Var) {
        this.I = null;
        synchronized (this) {
            this.P |= 2;
        }
        o(211);
        f0();
    }
}
