package ij;

import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: SortPopupItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class xt extends wt implements c.a {

    @NonNull
    public final ConstraintLayout K;

    @NonNull
    public final View L;
    public final mj.c M;
    public long N;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xt(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[2], (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.N = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) b02[3];
        this.L = view2;
        view2.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.M = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        Typeface typeface;
        long j11;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        String str = this.E;
        Boolean bool = this.F;
        Boolean bool2 = this.G;
        long j12 = j10 & 34;
        boolean z11 = false;
        if (j12 != 0) {
            z10 = h1.v.i0(bool);
            if (j12 != 0) {
                if (z10) {
                    j11 = 128;
                } else {
                    j11 = 64;
                }
                j10 |= j11;
            }
            typeface = Typeface.defaultFromStyle(z10 ? 1 : 0);
        } else {
            z10 = false;
            typeface = null;
        }
        long j13 = 40 & j10;
        if (j13 != 0) {
            z11 = h1.v.i0(Boolean.valueOf(!h1.v.i0(bool2)));
        }
        if ((32 & j10) != 0) {
            this.K.setOnClickListener(this.M);
        }
        if (j13 != 0) {
            lj.b.w(this.L, z11, null, null);
        }
        if ((33 & j10) != 0) {
            i1.i.c(this.C, str);
            if (h1.v.f15074v >= 4) {
                this.D.setContentDescription(str);
            }
        }
        if ((j10 & 34) != 0) {
            this.C.setTypeface(typeface);
            lj.b.w(this.D, z10, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 32L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        gk.w sort = this.I;
        zl.m1 m1Var = this.H;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.getClass();
            Intrinsics.checkNotNullParameter(sort, "sort");
            m1Var.G0.s(sort);
            m1Var.V(sort);
            m1Var.f38784u0.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.wt
    public final void n0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.N |= 2;
        }
        o(20);
        f0();
    }

    @Override // ij.wt
    public final void o0(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.N |= 8;
        }
        o(85);
        f0();
    }

    @Override // ij.wt
    public final void p0(zl.m1 m1Var) {
        this.H = m1Var;
        synchronized (this) {
            this.N |= 4;
        }
        o(111);
        f0();
    }

    @Override // ij.wt
    public final void q0(String str) {
        this.E = str;
        synchronized (this) {
            this.N |= 1;
        }
        o(125);
        f0();
    }

    @Override // ij.wt
    public final void r0(gk.w wVar) {
        this.I = wVar;
        synchronized (this) {
            this.N |= 16;
        }
        o(181);
        f0();
    }
}
