package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.gridlayout.widget.GridLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewStoreDetailTimeBindingImpl.java */
/* loaded from: classes2.dex */
public final class dy extends cy {
    public long E;

    public dy(@NonNull View view, h1.f fVar) {
        super(fVar, view, (GridLayout) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.E = -1L;
        this.C.setTag(null);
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
