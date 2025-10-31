package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellAccountMenuItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class b0 extends a0 implements c.a {
    public final mj.c J;
    public long K;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b0(@NonNull View view, h1.f fVar) {
        super(fVar, view, (View) r0[2], (TextView) r0[1], (View) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.K = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        boolean z10;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        sj.a aVar = this.G;
        Boolean bool = this.H;
        Boolean bool2 = this.I;
        long j11 = 17 & j10;
        boolean z11 = false;
        if (j11 != 0 && aVar != null) {
            i10 = aVar.getLabel();
        } else {
            i10 = 0;
        }
        long j12 = 18 & j10;
        if (j12 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        long j13 = 20 & j10;
        if (j13 != 0) {
            z11 = h1.v.i0(bool2);
        }
        if (j12 != 0) {
            lj.b.w(this.C, z10, null, null);
        }
        if ((j10 & 16) != 0) {
            this.D.setOnClickListener(this.J);
        }
        if (j11 != 0) {
            this.D.setText(i10);
        }
        if (j13 != 0) {
            lj.b.w(this.E, z11, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        sj.a accountMenu = this.G;
        sj.f fVar = this.F;
        if (fVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            fVar.getClass();
            Intrinsics.checkNotNullParameter(accountMenu, "accountMenu");
            fVar.B.c(accountMenu);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.a0
    public final void n0(sj.a aVar) {
        this.G = aVar;
        synchronized (this) {
            this.K |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.a0
    public final void o0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.K |= 2;
        }
        o(167);
        f0();
    }

    @Override // ij.a0
    public final void p0(Boolean bool) {
        this.I = bool;
        synchronized (this) {
            this.K |= 4;
        }
        o(176);
        f0();
    }

    @Override // ij.a0
    public final void q0(sj.f fVar) {
        this.F = fVar;
        synchronized (this) {
            this.K |= 8;
        }
        o(207);
        f0();
    }
}
