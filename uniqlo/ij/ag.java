package ij;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStoreDetailTextIconPlaceholderBindingImpl.java */
/* loaded from: classes2.dex */
public final class ag extends zf {
    public static final SparseIntArray G;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.border, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ag(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[1], (ImageView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, G);
        this.F = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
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
        Drawable drawable = this.E;
        long j11 = 3 & j10;
        if (j11 != 0 && drawable != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (j11 != 0) {
            this.C.setImageDrawable(drawable);
            lj.b.w(this.C, z10, null, null);
        }
        if ((j10 & 2) != 0) {
            lj.b.c(this.D);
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
            this.F = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.zf
    public final void n0(Drawable drawable) {
        this.E = drawable;
        synchronized (this) {
            this.F |= 1;
        }
        o(60);
        f0();
    }
}
