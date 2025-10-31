package ij;

import android.view.View;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellQuantityItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class ce extends be {

    @NonNull
    public final View G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ce(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RadioButton) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.H = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        View view2 = (View) b02[2];
        this.G = view2;
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        Boolean bool = this.E;
        Boolean bool2 = this.F;
        String str = this.D;
        long j11 = 9 & j10;
        boolean z11 = false;
        if (j11 != 0) {
            z10 = h1.v.i0(Boolean.valueOf(!h1.v.i0(bool)));
        } else {
            z10 = false;
        }
        long j12 = 10 & j10;
        if (j12 != 0) {
            z11 = h1.v.i0(bool2);
        }
        long j13 = j10 & 12;
        if (j12 != 0) {
            i1.e.a(this.C, z11);
        }
        if (j13 != 0) {
            i1.i.c(this.C, str);
        }
        if (j11 != 0) {
            lj.b.w(this.G, z10, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.be
    public final void n0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.H |= 2;
        }
        o(70);
        f0();
    }

    @Override // ij.be
    public final void o0(Boolean bool) {
        this.E = bool;
        synchronized (this) {
            this.H |= 1;
        }
        o(85);
        f0();
    }

    @Override // ij.be
    public final void p0(String str) {
        this.D = str;
        synchronized (this) {
            this.H |= 4;
        }
        o(194);
        f0();
    }
}
