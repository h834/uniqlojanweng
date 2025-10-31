package i9;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibPaymentDialogCardRegisterBindingImpl.java */
/* loaded from: classes.dex */
public final class z0 extends y0 {
    public static final SparseIntArray F;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.dialog_title, 1);
        sparseIntArray.put(R.id.option_list, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z0(@NonNull View view, h1.f fVar) {
        super(view, (RecyclerView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, F);
        this.E = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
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
