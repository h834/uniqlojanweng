package i9;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibPaymentActivityDpayRegistrationBindingImpl.java */
/* loaded from: classes.dex */
public final class h extends g {
    public long D;

    public h(@NonNull View view, h1.f fVar) {
        super(fVar, view, (FrameLayout) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.D = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.D = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.D != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.D = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
