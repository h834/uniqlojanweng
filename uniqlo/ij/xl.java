package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.fastretailing.design.widget.EnhancedViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: FragmentFavoriteBindingImpl.java */
/* loaded from: classes2.dex */
public final class xl extends wl {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 1);
        sparseIntArray.put(R.id.collapsing_toolbar, 2);
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.tab, 4);
        sparseIntArray.put(R.id.view_pager, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xl(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (Toolbar) r0[3], (EnhancedViewPager) r0[5]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, H);
        AppBarLayout appBarLayout = (AppBarLayout) b02[1];
        this.G = -1L;
        ((CoordinatorLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.G = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
