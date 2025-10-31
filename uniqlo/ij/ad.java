package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductRecommendationBindingImpl.java */
/* loaded from: classes2.dex */
public final class ad extends zc implements c.a {
    public static final SparseIntArray N;

    @NonNull
    public final ConstraintLayout K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.recycler_view, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ad(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[3], (TextView) r0[2], (RecyclerView) r0[4], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, N);
        this.M = -1L;
        ((LinearLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        this.C.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        long j11;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        String str = this.G;
        Boolean bool = this.I;
        Boolean bool2 = this.H;
        long j12 = j10 & 40;
        boolean z12 = false;
        if (j12 != 0) {
            if (bool == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (j12 != 0) {
                if (z10) {
                    j11 = 128;
                } else {
                    j11 = 64;
                }
                j10 |= j11;
            }
        } else {
            z10 = false;
        }
        long j13 = 48 & j10;
        if (j13 != 0) {
            z11 = h1.v.i0(bool2);
        } else {
            z11 = false;
        }
        long j14 = 40 & j10;
        if (j14 != 0 && !z10) {
            z12 = bool.booleanValue();
        }
        if (j14 != 0) {
            lj.b.w(this.K, z12, null, null);
        }
        if ((32 & j10) != 0) {
            this.C.setOnClickListener(this.L);
        }
        if (j13 != 0) {
            lj.b.w(this.C, z11, null, null);
        }
        if ((j10 & 36) != 0) {
            i1.i.c(this.E, str);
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
            this.M = 32L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.i1 i1Var = this.F;
        Boolean bool = this.J;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.f34621v0.c(Boolean.valueOf(bool.booleanValue()));
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.zc
    public final void n0(Boolean bool) {
        this.J = bool;
        synchronized (this) {
            this.M |= 1;
        }
        o(92);
        f0();
    }

    @Override // ij.zc
    public final void o0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.M |= 2;
        }
        o(149);
        f0();
    }

    @Override // ij.zc
    public final void p0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.M |= 16;
        }
        o(173);
        f0();
    }

    @Override // ij.zc
    public final void q0(String str) {
        this.G = str;
        synchronized (this) {
            this.M |= 4;
        }
        o(198);
        f0();
    }

    @Override // ij.zc
    public final void r0(Boolean bool) {
        this.I = bool;
        synchronized (this) {
            this.M |= 8;
        }
        o(209);
        f0();
    }
}
