package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewProductCategorySearchBindingImpl.java */
/* loaded from: classes2.dex */
public final class dw extends cw {
    public long D;

    public dw(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RecyclerView) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.D = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.D;
            this.D = 0L;
        }
        if ((j10 & 2) != 0) {
            this.C.setHasFixedSize(true);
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
            this.D = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
