package i9;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibPaymentDialogPaymentCompleteBindingImpl.java */
/* loaded from: classes.dex */
public final class d1 extends c1 {
    public static final SparseIntArray G;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.background, 1);
        sparseIntArray.put(R.id.animation, 2);
        sparseIntArray.put(R.id.headerText, 3);
        sparseIntArray.put(R.id.bodyText, 4);
        sparseIntArray.put(R.id.okButton, 5);
        sparseIntArray.put(R.id.bottomSpace, 6);
        sparseIntArray.put(R.id.topGuideline, 7);
        sparseIntArray.put(R.id.middleGuideline, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d1(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1, r3);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, G);
        TextView textView = (TextView) b02[4];
        Button button = (Button) b02[5];
        this.F = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.F = 0L;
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
            this.F = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
