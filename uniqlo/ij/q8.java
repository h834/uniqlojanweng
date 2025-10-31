package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellNormalOrderBindingImpl.java */
/* loaded from: classes2.dex */
public final class q8 extends p8 {
    public static final SparseIntArray M;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.order_image, 1);
        sparseIntArray.put(R.id.status_bar, 2);
        sparseIntArray.put(R.id.main_message, 3);
        sparseIntArray.put(R.id.detail_message, 4);
        sparseIntArray.put(R.id.order_divider, 5);
        sparseIntArray.put(R.id.status_message, 6);
        sparseIntArray.put(R.id.order_return_detail_button, 7);
        sparseIntArray.put(R.id.order_open_membership_button, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q8(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[4], (TextView) r0[3], (View) r0[5], (ImageView) r0[1], (TextView) r0[8], (TextView) r0[7], (ConstraintLayout) r0[0], (LinearLayout) r0[2], (TextView) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, M);
        this.L = -1L;
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.L = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
