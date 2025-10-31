package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: FragmentSearchBindingImpl.java */
/* loaded from: classes2.dex */
public final class ho extends go {
    public static final v.f H;
    public static final SparseIntArray I;
    public long G;

    static {
        v.f fVar = new v.f(6);
        H = fVar;
        fVar.a(1, new int[]{2}, new int[]{R.layout.layout_bottom_search_bar}, new String[]{"layout_bottom_search_bar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 3);
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.container, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ho(@NonNull View view, h1.f fVar) {
        super(fVar, view, (gq) r0[2], (Toolbar) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 6, H, I);
        this.G = -1L;
        gq gqVar = this.C;
        if (gqVar != null) {
            gqVar.f15088s = this;
        }
        ((CoordinatorLayout) b02[0]).setTag(null);
        ((ConstraintLayout) b02[1]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        rk.d dVar = this.E;
        if ((j10 & 40) != 0) {
            this.C.n0(dVar);
        }
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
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
            this.G = 32L;
        }
        this.C.Z();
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
            this.G |= 1;
        }
        return true;
    }

    @Override // ij.go
    public final void n0(rk.d dVar) {
        this.E = dVar;
        synchronized (this) {
            this.G |= 8;
        }
        o(15);
        f0();
    }

    @Override // ij.go
    public final void q0() {
    }

    @Override // ij.go
    public final void o0(dm.q qVar) {
    }

    @Override // ij.go
    public final void p0(zl.n nVar) {
    }
}
