package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.SimilarProductHorizontalScrollView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewSimilarProductsBindingImpl.java */
/* loaded from: classes2.dex */
public final class tx extends sx {
    public long G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tx(h1.f fVar, @NonNull View[] viewArr) {
        super(fVar, viewArr[0], (TextView) r0[1], (SimilarProductHorizontalScrollView) r0[2], (TextView) r0[0]);
        Object[] c02 = h1.v.c0(fVar, viewArr, 3, null);
        this.G = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        for (View view : viewArr) {
            view.setTag(R.id.dataBinding, this);
        }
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
