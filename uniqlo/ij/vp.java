package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: HomeMediaBannerPagerItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class vp extends up {
    public static final SparseIntArray G;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.contentContainer, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vp(@NonNull View view, h1.f fVar) {
        super(fVar, view, (FrameLayout) r0[3], (ImageView) r0[2], (PlayerView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, G);
        this.F = -1L;
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        if ((j10 & 96) != 0 && h1.v.f15074v >= 4) {
            this.D.setContentDescription(null);
            this.E.setContentDescription(null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.F != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.F = 64L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.up
    public final void n0(sk.r0 r0Var) {
    }

    @Override // ij.up
    public final void o0(rk.u0 u0Var) {
    }
}
