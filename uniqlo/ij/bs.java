package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.uniqlo.sg.catalogue.R;
import rj.a;

/* compiled from: LayoutProductCollectionLayoutDataBindingImpl.java */
/* loaded from: classes2.dex */
public final class bs extends as {
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bs(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RecyclerView) r0[1], (ShimmerFrameLayout) r0[2], (ShimmerFrameLayout) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.H = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        a.b bVar;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        Boolean bool = this.G;
        zl.m1 m1Var = this.F;
        long j13 = j10 & 15;
        boolean z14 = false;
        if (j13 != 0) {
            if (m1Var != null) {
                bVar = m1Var.f29714f;
            } else {
                bVar = null;
            }
            k0(0, bVar);
            if (bVar != null) {
                z10 = bVar.f15069b;
            } else {
                z10 = false;
            }
            if (j13 != 0) {
                if (z10) {
                    j11 = j10 | 32;
                    j12 = 128;
                } else {
                    j11 = j10 | 16;
                    j12 = 64;
                }
                j10 = j11 | j12;
            }
            if ((j10 & 13) != 0) {
                z11 = !z10;
            } else {
                z11 = false;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        if ((160 & j10) != 0) {
            z12 = h1.v.i0(bool);
            if ((32 & j10) != 0) {
                z13 = !z12;
            } else {
                z13 = false;
            }
        } else {
            z12 = false;
            z13 = false;
        }
        long j14 = 15 & j10;
        if (j14 != 0) {
            if (!z10) {
                z13 = false;
            }
            if (z10) {
                z14 = z12;
            }
        } else {
            z13 = false;
        }
        if ((j10 & 13) != 0) {
            lj.b.x(this.C, z11);
        }
        if (j14 != 0) {
            lj.b.x(this.D, z14);
            lj.b.x(this.E, z13);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 8L;
        }
        f0();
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
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.as
    public final void n0(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.H |= 2;
        }
        o(89);
        f0();
    }

    @Override // ij.as
    public final void o0(zl.m1 m1Var) {
        this.F = m1Var;
        synchronized (this) {
            this.H |= 4;
        }
        o(211);
        f0();
    }
}
