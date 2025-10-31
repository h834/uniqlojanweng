package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductCategorySearchPlaceholderBindingImpl.java */
/* loaded from: classes2.dex */
public final class k9 extends m1 {

    @NonNull
    public final ImageView C;
    public long D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.D = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        ImageView imageView = (ImageView) b02[1];
        this.C = imageView;
        imageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.D;
            this.D = 0L;
        }
        if ((j10 & 1) != 0) {
            lj.b.c(this.C);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.D != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.D = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
