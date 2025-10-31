package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import rj.a;

/* compiled from: FragmentStyleBookListBindingImpl.java */
/* loaded from: classes2.dex */
public final class dp extends cp {
    public static final v.f J;
    public static final SparseIntArray K;
    public final ow H;
    public long I;

    static {
        v.f fVar = new v.f(6);
        J = fVar;
        fVar.a(1, new int[]{2}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 3);
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.list, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dp(@NonNull View view, h1.f fVar) {
        super(fVar, view, (CollapsingToolbarLayout) r0[1], (RecyclerView) r0[5], (Toolbar) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 6, J, K);
        this.I = -1L;
        this.C.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        ow owVar = (ow) b02[2];
        this.H = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        a.b bVar;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        vm.c cVar = this.F;
        long j11 = j10 & 7;
        boolean z10 = false;
        if (j11 != 0) {
            if (cVar != null) {
                bVar = cVar.f29714f;
            } else {
                bVar = null;
            }
            k0(0, bVar);
            if (bVar != null) {
                z10 = bVar.f15069b;
            }
        }
        if (j11 != 0) {
            this.H.n0(Boolean.valueOf(z10));
        }
        this.H.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            if (this.H.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 4L;
        }
        this.H.Z();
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
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.cp
    public final void n0(vm.c cVar) {
        this.F = cVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(207);
        f0();
    }
}
