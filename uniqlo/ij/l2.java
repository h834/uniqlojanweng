package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellFavoriteProductPlaceholderBindingImpl.java */
/* loaded from: classes2.dex */
public final class l2 extends k2 {
    public static final SparseIntArray L;

    @NonNull
    public final ImageView J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.guideline, 9);
        sparseIntArray.put(R.id.divider4, 10);
        sparseIntArray.put(R.id.guideline3, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l2(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, (ImageView) r0[2], (ImageView) r0[5], (ImageView) r0[6], (ImageView) r0[3], (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 12, null, L);
        ImageView imageView = (ImageView) b02[7];
        ImageView imageView2 = (ImageView) b02[4];
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        ImageView imageView3 = (ImageView) b02[8];
        this.J = imageView3;
        imageView3.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        if ((j10 & 1) != 0) {
            lj.b.c(this.C);
            lj.b.c(this.D);
            lj.b.c(this.J);
            lj.b.c(this.E);
            lj.b.c(this.F);
            lj.b.c(this.G);
            lj.b.c(this.H);
            lj.b.c(this.I);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
