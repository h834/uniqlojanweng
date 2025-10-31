package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellCartFooterBindingImpl.java */
/* loaded from: classes2.dex */
public final class x0 extends w0 {
    public static final SparseIntArray I;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.apply_coupon, 1);
        sparseIntArray.put(R.id.order_details, 2);
        sparseIntArray.put(R.id.total_price, 3);
        sparseIntArray.put(R.id.product_total_label, 4);
        sparseIntArray.put(R.id.product_total, 5);
        sparseIntArray.put(R.id.shipping_cost, 6);
        sparseIntArray.put(R.id.shipping_cost_label, 7);
        sparseIntArray.put(R.id.consumption_tax, 8);
        sparseIntArray.put(R.id.consumption_tax_label, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x0(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, (ConstraintLayout) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 10, null, I);
        TextView textView = (TextView) b02[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[8];
        TextView textView2 = (TextView) b02[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[6];
        this.H = -1L;
        ((LinearLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.H = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.w0
    public final void n0(yj.k kVar) {
    }
}
