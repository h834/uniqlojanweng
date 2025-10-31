package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import rj.a;

/* compiled from: FragmentStoreSelectionBindingImpl.java */
/* loaded from: classes2.dex */
public final class zo extends yo {
    public static final v.f J;
    public static final SparseIntArray K;
    public long I;

    static {
        v.f fVar = new v.f(8);
        J = fVar;
        fVar.a(1, new int[]{2, 3}, new int[]{R.layout.view_progressbar, R.layout.cell_store_selection_selected_store}, new String[]{"view_progressbar", "cell_store_selection_selected_store"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.appBar, 4);
        sparseIntArray.put(R.id.collapsingToolbar, 5);
        sparseIntArray.put(R.id.toolbar, 6);
        sparseIntArray.put(R.id.recycler_view, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zo(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ow) r0[2], (RecyclerView) r0[7], (kh) r0[3], (Toolbar) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 8, J, K);
        this.I = -1L;
        ((CoordinatorLayout) b02[0]).setTag(null);
        ((ConstraintLayout) b02[1]).setTag(null);
        ow owVar = this.C;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        kh khVar = this.E;
        if (khVar != null) {
            khVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        a.b bVar;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        um.z zVar = this.G;
        long j11 = 28 & j10;
        if (j11 != 0) {
            if (zVar != null) {
                bVar = zVar.f29714f;
            } else {
                bVar = null;
            }
            k0(2, bVar);
            if (bVar != null) {
                z10 = bVar.f15069b;
                if (j11 != 0) {
                    this.C.n0(Boolean.valueOf(z10));
                }
                if ((j10 & 24) != 0) {
                    this.E.o0(zVar);
                }
                this.C.D();
                this.E.D();
            }
        }
        z10 = false;
        if (j11 != 0) {
        }
        if ((j10 & 24) != 0) {
        }
        this.C.D();
        this.E.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            if (this.C.X() || this.E.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 16L;
        }
        this.C.Z();
        this.E.Z();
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
                    this.I |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.yo
    public final void n0(um.z zVar) {
        this.G = zVar;
        synchronized (this) {
            this.I |= 8;
        }
        o(207);
        f0();
    }
}
