package i9;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibPaymentCellCardListPlaceholderBindingImpl.java */
/* loaded from: classes.dex */
public final class h0 extends g0 {
    public static final SparseIntArray G;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final View E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.number_placeholder, 2);
        sparseIntArray.put(R.id.card_brand_placeholder, 3);
        sparseIntArray.put(R.id.expiration_warning_placeholder, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(@NonNull View view, h1.f fVar) {
        super(fVar, view);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, G);
        this.F = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) b02[1];
        this.E = view2;
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        long j11;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        boolean z10 = this.C;
        long j12 = j10 & 3;
        float f10 = 0.0f;
        if (j12 != 0) {
            if (j12 != 0) {
                if (z10) {
                    j11 = 8;
                } else {
                    j11 = 4;
                }
                j10 |= j11;
            }
            if (!z10) {
                f10 = this.D.getResources().getDimension(R.dimen.lib_payment_card_list_elevation);
            }
        }
        if ((j10 & 3) != 0) {
            if (h1.v.f15074v >= 21) {
                this.D.setElevation(f10);
            }
            l9.c.a(this.E, z10, null, null);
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
            this.F = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // i9.g0
    public final void n0(boolean z10) {
        this.C = z10;
        synchronized (this) {
            this.F |= 1;
        }
        o(164);
        f0();
    }
}
