package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewHomeGenderSpinnerTutorialTextBindingImpl.java */
/* loaded from: classes2.dex */
public final class qu extends pu {
    public long F;

    public qu(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.F = -1L;
        this.C.setTag(null);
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
        String str = this.D;
        if ((j10 & 6) != 0) {
            i1.i.c(this.C, str);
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
            this.F = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.pu
    public final void o0(String str) {
        this.D = str;
        synchronized (this) {
            this.F |= 2;
        }
        o(194);
        f0();
    }

    @Override // ij.pu
    public final void n0(Integer num) {
    }
}
