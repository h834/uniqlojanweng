package i9;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibPaymentLoadingBindingImpl.java */
/* loaded from: classes.dex */
public final class n2 extends m2 {
    public static final SparseIntArray F;

    @NonNull
    public final ConstraintLayout D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.payment_card_loading, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(@NonNull View view, h1.f fVar) {
        super(fVar, view);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, F);
        this.E = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.n nVar;
        boolean z10;
        long j11;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        s9.k kVar = this.C;
        long j12 = j10 & 7;
        int i10 = 0;
        if (j12 != 0) {
            if (kVar != null) {
                nVar = kVar.P;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            } else {
                z10 = false;
            }
            if (j12 != 0) {
                if (z10) {
                    j11 = 16;
                } else {
                    j11 = 8;
                }
                j10 |= j11;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        if ((j10 & 7) != 0) {
            this.D.setVisibility(i10);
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
            this.E = 4L;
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
            this.E |= 1;
        }
        return true;
    }

    @Override // i9.m2
    public final void n0(s9.k kVar) {
        this.C = kVar;
        synchronized (this) {
            this.E |= 2;
        }
        o(211);
        f0();
    }
}
