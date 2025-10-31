package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: PlpMediaBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class bt extends at {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.innerLayout, 3);
        sparseIntArray.put(R.id.contentContainer, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bt(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, (ConstraintLayout) r0[0], (PlayerView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, J);
        FrameLayout frameLayout = (FrameLayout) b02[4];
        ImageView imageView = (ImageView) b02[2];
        this.I = -1L;
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        String str = this.G;
        if ((j10 & 12) != 0 && h1.v.f15074v >= 4) {
            this.D.setContentDescription(str);
            this.F.setContentDescription(str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.at
    public final void o0(String str) {
        this.G = str;
        synchronized (this) {
            this.I |= 4;
        }
        o(27);
        f0();
    }

    @Override // ij.at
    public final void n0() {
    }

    @Override // ij.at
    public final void p0(ek.t0 t0Var) {
    }
}
