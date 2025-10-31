package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import rj.a;

/* compiled from: FragmentCouponListBindingImpl.java */
/* loaded from: classes2.dex */
public final class vl extends ul {
    public static final v.f I;
    public static final SparseIntArray J;
    public long H;

    static {
        v.f fVar = new v.f(6);
        I = fVar;
        fVar.a(1, new int[]{3}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 4);
        sparseIntArray.put(R.id.coupon_list, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vl(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ow) r0[3], (RecyclerView) r0[5], (Toolbar) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 6, I, J);
        this.H = -1L;
        ow owVar = this.C;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        ((CoordinatorLayout) b02[0]).setTag(null);
        ((FrameLayout) b02[1]).setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        a.b bVar;
        h1.n nVar;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        jk.w wVar = this.F;
        boolean z11 = false;
        if ((45 & j10) != 0) {
            if ((j10 & 41) != 0) {
                if (wVar != null) {
                    nVar = wVar.A;
                } else {
                    nVar = null;
                }
                k0(0, nVar);
                if (nVar != null) {
                    z10 = nVar.f15069b;
                    if ((j10 & 44) != 0) {
                        if (wVar != null) {
                            bVar = wVar.f29714f;
                        } else {
                            bVar = null;
                        }
                        k0(2, bVar);
                        if (bVar != null) {
                            z11 = bVar.f15069b;
                        }
                    }
                }
            }
            z10 = false;
            if ((j10 & 44) != 0) {
            }
        } else {
            z10 = false;
        }
        if ((44 & j10) != 0) {
            this.C.n0(Boolean.valueOf(z11));
        }
        if ((j10 & 41) != 0) {
            lj.b.w(this.E, z10, null, null);
        }
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            if (this.C.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 32L;
        }
        this.C.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return false;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.ul
    public final void o0(jk.w wVar) {
        this.F = wVar;
        synchronized (this) {
            this.H |= 8;
        }
        o(207);
        f0();
    }

    @Override // ij.ul
    public final void n0(rk.d dVar) {
    }
}
