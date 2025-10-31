package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellHomeMediaBannerHorizontalPagerItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class r4 extends q4 {
    public static final SparseIntArray G;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.contentContainer, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r4(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (ImageView) r0[2], (PlayerView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, G);
        View view2 = (View) b02[3];
        this.F = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        long j11 = 320 & j10;
        long j12 = j10 & 384;
        if (j12 != 0) {
            z10 = h1.v.i0(null);
        } else {
            z10 = false;
        }
        if (j12 != 0) {
            lj.b.w(this.C, z10, null, null);
        }
        if (j11 != 0 && h1.v.f15074v >= 4) {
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
            this.F = 256L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
