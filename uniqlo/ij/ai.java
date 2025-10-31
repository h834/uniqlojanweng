package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStyleHintResultEmptyDescriptionBindingImpl.java */
/* loaded from: classes2.dex */
public final class ai extends zh {
    public static final SparseIntArray F;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.empty_headline_text, 1);
        sparseIntArray.put(R.id.empty_description_text, 2);
        sparseIntArray.put(R.id.clear_all_style_filter_text, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ai(@NonNull View view, h1.f fVar) {
        super(view, r1, (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, F);
        TextView textView = (TextView) b02[3];
        this.E = -1L;
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.E = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.E = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
