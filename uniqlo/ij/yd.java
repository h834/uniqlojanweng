package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.github.chrisbanes.photoview.PhotoView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductZoomImageBindingImpl.java */
/* loaded from: classes2.dex */
public final class yd extends xd {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.product_image, 1);
        sparseIntArray.put(R.id.product_video, 2);
        sparseIntArray.put(R.id.video_load_failed, 3);
        sparseIntArray.put(R.id.video_load_failed_image, 4);
        sparseIntArray.put(R.id.video_load_failed_text_00, 5);
        sparseIntArray.put(R.id.video_load_failed_text_01, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yd(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, H);
        PhotoView photoView = (PhotoView) b02[1];
        PlayerView playerView = (PlayerView) b02[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[3];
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
            this.G = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
