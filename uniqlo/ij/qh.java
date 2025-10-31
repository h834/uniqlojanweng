package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStyleHintAllFilterHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class qh extends ph {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.header, 2);
        sparseIntArray.put(R.id.accordion_button, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qh(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, H);
        ImageView imageView = (ImageView) b02[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        TextView textView = (TextView) b02[1];
        this.G = -1L;
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        wm.f fVar = this.F;
        long j11 = j10 & 3;
        if (j11 != 0 && fVar != null) {
            i10 = fVar.getTitleResId();
        } else {
            i10 = 0;
        }
        if (j11 != 0) {
            this.E.setText(i10);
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

    @Override // ij.ph
    public final void n0(wm.f fVar) {
        this.F = fVar;
        synchronized (this) {
            this.G |= 1;
        }
        o(202);
        f0();
    }
}
