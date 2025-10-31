package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.ja.catalogue.view.widget.cmsER.LinkERWidget;
import com.uniqlo.sg.catalogue.R;

/* compiled from: MediaCarouselItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class ts extends ss {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.linkLayoutView, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ts(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[2], (LinkERWidget) r0[3], (PlayerView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, H);
        this.G = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.E.setTag(null);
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
        if ((j10 & 12) != 0 && h1.v.f15074v >= 4) {
            this.C.setContentDescription(null);
            this.E.setContentDescription(null);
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
            this.G = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ss
    public final void n0(ek.t tVar) {
    }

    @Override // ij.ss
    public final void o0(zl.c cVar) {
    }
}
