package i9;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibPaymentBarcodeViewBindingImpl.java */
/* loaded from: classes.dex */
public final class n extends m {
    public static final SparseIntArray G;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.lib_payment_guideline2, 3);
        sparseIntArray.put(R.id.card_bottom_layout, 4);
        sparseIntArray.put(R.id.member_card_option, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, G);
        ImageView imageView = (ImageView) b02[1];
        TextView textView = (TextView) b02[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.F = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        long j11 = 31 & j10;
        if (j11 != 0) {
            k0(0, null);
        }
        if (j11 == 0) {
            if ((25 & j10) != 0) {
                PaymentCardFragment.w0(this.D, null);
            }
            if ((j10 & 16) != 0) {
                l9.c.a(this.E, false, null, null);
                return;
            }
            return;
        }
        PaymentCardFragment.x0(this.C);
        throw null;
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
            this.F = 16L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 1;
        }
        return true;
    }
}
