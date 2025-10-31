package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellNewHomeSubtitleModuleBindingImpl.java */
/* loaded from: classes2.dex */
public final class y7 extends x7 {
    public long D;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y7(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.D = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        boolean z10;
        synchronized (this) {
            j10 = this.D;
            this.D = 0L;
        }
        long j11 = j10 & 3;
        if (j11 != 0) {
            i10 = j0.a.getColor(this.f15082e.getContext(), h1.v.h0(null));
            z10 = true;
        } else {
            i10 = 0;
            z10 = false;
        }
        if (j11 != 0) {
            i1.i.c(this.C, null);
            this.C.setTextColor(i10);
            lj.b.w(this.C, z10, null, null);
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
