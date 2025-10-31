package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: DialogPromotionalInfoBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class ck extends bk {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.banner_close_button, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ck(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[2], (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, H);
        this.G = -1L;
        this.D.setTag(null);
        ((FrameLayout) b02[0]).setTag(null);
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
        String str = this.E;
        if ((j10 & 3) != 0) {
            lj.b.l(this.D, str, false, null, false, false, null);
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

    @Override // ij.bk
    public final void n0(String str) {
        this.E = str;
        synchronized (this) {
            this.G |= 1;
        }
        o(68);
        f0();
    }
}
