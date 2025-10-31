package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.uniqlo.ja.catalogue.util.shiftindicator.HomeDotsIndicator;
import com.uniqlo.sg.catalogue.R;

/* compiled from: HomeMediaBannerVerticalPagerBindingImpl.java */
/* loaded from: classes2.dex */
public final class xp extends wp {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.imagePlaceHolder, 1);
        sparseIntArray.put(R.id.swipe_control, 2);
        sparseIntArray.put(R.id.view_pager, 3);
        sparseIntArray.put(R.id.dots_indicator, 4);
        sparseIntArray.put(R.id.progress_bar, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xp(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (ProgressBar) r0[5], (ImageView) r0[2], (ViewPager2) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, H);
        HomeDotsIndicator homeDotsIndicator = (HomeDotsIndicator) b02[4];
        this.G = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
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

    @Override // ij.wp
    public final void n0(rk.u0 u0Var) {
    }
}
