package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: FragmentSearchNavigationDialogBindingImpl.java */
/* loaded from: classes2.dex */
public final class lo extends ko {
    public static final v.f H;
    public static final SparseIntArray I;
    public long G;

    static {
        v.f fVar = new v.f(3);
        H = fVar;
        fVar.a(0, new int[]{1}, new int[]{R.layout.layout_bottom_navigation_with_search_bar}, new String[]{"layout_bottom_navigation_with_search_bar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.flutter_view_container, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lo(@NonNull View view, h1.f fVar) {
        super(fVar, view, (eq) r0[1], (ConstraintLayout) r0[0]);
        Object[] b02 = h1.v.b0(fVar, view, 3, H, I);
        this.G = -1L;
        eq eqVar = this.C;
        if (eqVar != null) {
            eqVar.f15088s = this;
        }
        this.D.setTag(null);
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
        if ((j10 & 6) != 0) {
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
            this.G = 4L;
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

    @Override // ij.ko
    public final void n0(rk.d dVar) {
        this.E = dVar;
        synchronized (this) {
            this.G |= 2;
        }
        o(207);
        f0();
    }
}
