package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStoreDetailSubtitleBindingImpl.java */
/* loaded from: classes2.dex */
public final class uf extends tf {
    public long E;

    public uf(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.E = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        String str = this.D;
        if ((j10 & 3) != 0) {
            i1.i.c(this.C, str);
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
            this.E = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.tf
    public final void n0(String str) {
        this.D = str;
        synchronized (this) {
            this.E |= 1;
        }
        o(26);
        f0();
    }
}
