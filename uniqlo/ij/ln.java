package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: FragmentPersonalizedStoreBindingImpl.java */
/* loaded from: classes2.dex */
public final class ln extends kn {
    public static final SparseIntArray F;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 1);
        sparseIntArray.put(R.id.app_toolbar, 2);
        sparseIntArray.put(R.id.flutter_view_container, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ln(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, F);
        Toolbar toolbar = (Toolbar) b02[2];
        this.E = -1L;
        ((CoordinatorLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.E = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.E = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
