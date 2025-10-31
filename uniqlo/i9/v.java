package i9;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibPaymentCellBankSelectionNoHitBindingImpl.java */
/* loaded from: classes.dex */
public final class v extends u {
    public long C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 1, null, null);
        this.C = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.C = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.C != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.C = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
