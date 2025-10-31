package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: DialogWithdrawPaymentBindingImpl.java */
/* loaded from: classes2.dex */
public final class yk extends xk {
    public static final SparseIntArray G;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.uqpay_logout_title, 1);
        sparseIntArray.put(R.id.uqpay_logout_message, 2);
        sparseIntArray.put(R.id.logout_cancel_button, 3);
        sparseIntArray.put(R.id.logout_button, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yk(@NonNull View view, h1.f fVar) {
        super(view, r1, r3, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, G);
        Button button = (Button) b02[4];
        Button button2 = (Button) b02[3];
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
