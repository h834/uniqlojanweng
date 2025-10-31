package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellHomeCategoryItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class u3 extends t3 {

    @NonNull
    public final View E;
    public long F;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u3(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.F = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        View view2 = (View) b02[2];
        this.E = view2;
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        long j11 = 5 & j10;
        long j12 = j10 & 6;
        if (j12 != 0) {
            z10 = h1.v.i0(Boolean.valueOf(!h1.v.i0(null)));
        } else {
            z10 = false;
        }
        if (j11 != 0) {
            i1.i.c(this.C, null);
        }
        if (j12 != 0) {
            lj.b.w(this.E, z10, null, null);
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
}
