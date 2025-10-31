package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import rj.a;

/* compiled from: FragmentStoreListBindingImpl.java */
/* loaded from: classes2.dex */
public final class xo extends wo {
    public static final v.f N;
    public static final SparseIntArray O;
    public long M;

    static {
        v.f fVar = new v.f(8);
        N = fVar;
        fVar.a(1, new int[]{2, 3}, new int[]{R.layout.view_progressbar, R.layout.view_store_list_product}, new String[]{"view_progressbar", "view_store_list_product"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(R.id.appBar, 4);
        sparseIntArray.put(R.id.collapsingToolbar, 5);
        sparseIntArray.put(R.id.toolbar, 6);
        sparseIntArray.put(R.id.recycler_view, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xo(@NonNull View view, h1.f fVar) {
        super(fVar, view, r5, (my) r0[3], (ow) r0[2], (RecyclerView) r0[7], (NestedScrollView) r0[0], (Toolbar) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 8, N, O);
        AppBarLayout appBarLayout = (AppBarLayout) b02[4];
        this.M = -1L;
        ((ConstraintLayout) b02[1]).setTag(null);
        my myVar = this.D;
        if (myVar != null) {
            myVar.f15088s = this;
        }
        ow owVar = this.E;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        a.b bVar;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        String str = this.K;
        sm.d dVar = this.I;
        pm.l0 l0Var = this.J;
        long j11 = 136 & j10;
        long j12 = 144 & j10;
        long j13 = j10 & 164;
        if (j13 != 0) {
            if (l0Var != null) {
                bVar = l0Var.f29714f;
            } else {
                bVar = null;
            }
            k0(2, bVar);
            if (bVar != null) {
                z10 = bVar.f15069b;
                if (j12 != 0) {
                    this.D.o0(dVar);
                }
                if (j11 != 0) {
                    this.D.n0(str);
                }
                if (j13 != 0) {
                    this.E.n0(Boolean.valueOf(z10));
                }
                this.E.D();
                this.D.D();
            }
        }
        z10 = false;
        if (j12 != 0) {
        }
        if (j11 != 0) {
        }
        if (j13 != 0) {
        }
        this.E.D();
        this.D.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            if (this.E.X() || this.D.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 128L;
        }
        this.E.Z();
        this.D.Z();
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
                    this.M |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    @Override // ij.wo
    public final void n0(String str) {
        this.K = str;
        synchronized (this) {
            this.M |= 8;
        }
        o(67);
        f0();
    }

    @Override // ij.wo
    public final void o0(sm.d dVar) {
        this.I = dVar;
        synchronized (this) {
            this.M |= 16;
        }
        o(185);
        f0();
    }

    @Override // ij.wo
    public final void p0(pm.l0 l0Var) {
        this.J = l0Var;
        synchronized (this) {
            this.M |= 32;
        }
        o(186);
        f0();
    }

    @Override // ij.wo
    public final void q0(wl.i1 i1Var) {
    }
}
