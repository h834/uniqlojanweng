package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStyleHintFilterColorBindingImpl.java */
/* loaded from: classes2.dex */
public final class uh extends th {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.check_background, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uh(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[3], (TextView) r0[2], (ConstraintLayout) r0[0], (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, J);
        this.I = -1L;
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        long j11;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        wm.d dVar = this.G;
        Boolean bool = this.H;
        if ((j10 & 9) != 0 && dVar != null) {
            str = dVar.f34810a;
        } else {
            str = null;
        }
        long j12 = j10 & 10;
        int i10 = 0;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j12 != 0) {
                if (i02) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            if (!i02) {
                i10 = 4;
            }
        }
        if ((j10 & 9) != 0) {
            i1.i.c(this.D, str);
            if (h1.v.f15074v >= 4) {
                this.F.setContentDescription(str);
            }
        }
        if ((j10 & 10) != 0) {
            this.F.setVisibility(i10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.th
    public final void n0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.I |= 2;
        }
        o(20);
        f0();
    }

    @Override // ij.th
    public final void o0(wm.d dVar) {
        this.G = dVar;
        synchronized (this) {
            this.I |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.th
    public final void p0(vm.f fVar) {
    }
}
