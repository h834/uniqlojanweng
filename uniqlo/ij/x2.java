package ij;

import am.e;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellFilterColorCheckboxBindingImpl.java */
/* loaded from: classes2.dex */
public final class x2 extends w2 {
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
    public x2(@NonNull View view, h1.f fVar) {
        super(fVar, view, (View) r0[3], (TextView) r0[2], (ConstraintLayout) r0[0], (ImageView) r0[1]);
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
        String str2;
        boolean z10;
        long j11;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        e.a aVar = this.G;
        h1.n nVar = this.H;
        if ((j10 & 6) != 0 && aVar != null) {
            str = aVar.f1241a;
            str2 = aVar.f1244d;
        } else {
            str = null;
            str2 = null;
        }
        long j12 = j10 & 5;
        int i10 = 0;
        if (j12 != 0) {
            if (nVar != null) {
                z10 = nVar.f15069b;
            } else {
                z10 = false;
            }
            if (j12 != 0) {
                if (z10) {
                    j11 = 16;
                } else {
                    j11 = 8;
                }
                j10 |= j11;
            }
            if (!z10) {
                i10 = 4;
            }
        }
        if ((j10 & 6) != 0) {
            i1.i.c(this.D, str2);
            if (h1.v.f15074v >= 4) {
                this.F.setContentDescription(str);
            }
        }
        if ((j10 & 5) != 0) {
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
            this.I = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.w2
    public final void n0(h1.n nVar) {
        k0(0, nVar);
        this.H = nVar;
        synchronized (this) {
            this.I |= 1;
        }
        o(20);
        f0();
    }

    @Override // ij.w2
    public final void o0(e.a aVar) {
        this.G = aVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(103);
        f0();
    }
}
