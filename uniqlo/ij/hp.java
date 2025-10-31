package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import rj.a;

/* compiled from: FragmentStyleHintListBindingImpl.java */
/* loaded from: classes2.dex */
public final class hp extends gp {
    public static final v.f K;
    public static final SparseIntArray L;
    public final ow I;
    public long J;

    static {
        v.f fVar = new v.f(7);
        K = fVar;
        fVar.a(1, new int[]{2}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 3);
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.list, 5);
        sparseIntArray.put(R.id.stickyHeaderField, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hp(@NonNull View view, h1.f fVar) {
        super(fVar, view, (CollapsingToolbarLayout) r0[1], (RecyclerView) r0[5], (LinearLayout) r0[6], (Toolbar) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 7, K, L);
        this.J = -1L;
        this.C.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        ow owVar = (ow) b02[2];
        this.I = owVar;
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
            j10 = this.J;
            this.J = 0L;
        }
        vm.i iVar = this.G;
        long j11 = j10 & 7;
        boolean z10 = false;
        if (j11 != 0) {
            if (iVar != null) {
                bVar = iVar.f29714f;
            } else {
                bVar = null;
            }
            k0(0, bVar);
            if (bVar != null) {
                z10 = bVar.f15069b;
            }
        }
        if (j11 != 0) {
            this.I.n0(Boolean.valueOf(z10));
        }
        this.I.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.J != 0) {
                return true;
            }
            if (this.I.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.J = 4L;
        }
        this.I.Z();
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
            this.J |= 1;
        }
        return true;
    }

    @Override // ij.gp
    public final void n0(vm.i iVar) {
        this.G = iVar;
        synchronized (this) {
            this.J |= 2;
        }
        o(207);
        f0();
    }
}
