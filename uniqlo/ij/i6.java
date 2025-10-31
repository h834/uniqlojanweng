package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellListEmptyBindingImpl.java */
/* loaded from: classes2.dex */
public final class i6 extends h6 {
    public long F;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i6(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.F = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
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
        int i10 = this.E;
        if ((j10 & 3) != 0) {
            this.C.setText(i10);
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

    @Override // ij.h6
    public final void n0(int i10) {
        this.E = i10;
        synchronized (this) {
            this.F |= 1;
        }
        o(121);
        f0();
    }
}
