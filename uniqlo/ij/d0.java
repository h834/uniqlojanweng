package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellAccountMenuItemWithSubTitleBindingImpl.java */
/* loaded from: classes2.dex */
public final class d0 extends c0 implements c.a {
    public final mj.c L;
    public long M;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d0(@NonNull View view, h1.f fVar) {
        super(view, (View) r0[3], (View) r0[4], (TextView) r0[2], (TextView) r0[1], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, null);
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        boolean z10;
        boolean z11;
        String str;
        h1.o<String> oVar;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        sj.a aVar = this.I;
        Boolean bool = this.J;
        Boolean bool2 = this.K;
        sj.f fVar = this.H;
        long j11 = 34 & j10;
        boolean z12 = false;
        if (j11 != 0 && aVar != null) {
            i10 = aVar.getLabel();
        } else {
            i10 = 0;
        }
        long j12 = 36 & j10;
        if (j12 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        long j13 = 40 & j10;
        if (j13 != 0) {
            z11 = h1.v.i0(bool2);
        } else {
            z11 = false;
        }
        long j14 = 49 & j10;
        if (j14 != 0) {
            if (fVar != null) {
                oVar = fVar.f30854w;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                str = oVar.f15070b;
            } else {
                str = null;
            }
            if (str != null) {
                z12 = str.isEmpty();
            }
            z12 = !z12;
        } else {
            str = null;
        }
        if (j12 != 0) {
            lj.b.w(this.C, z10, null, null);
        }
        if (j14 != 0) {
            i1.i.c(this.D, str);
            lj.b.w(this.D, z12, null, null);
        }
        if (j11 != 0) {
            this.E.setText(i10);
        }
        if ((j10 & 32) != 0) {
            this.F.setOnClickListener(this.L);
        }
        if (j13 != 0) {
            lj.b.w(this.G, z11, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 32L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        sj.a accountMenu = this.I;
        sj.f fVar = this.H;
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
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    @Override // ij.c0
    public final void n0(sj.a aVar) {
        this.I = aVar;
        synchronized (this) {
            this.M |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.c0
    public final void o0(Boolean bool) {
        this.J = bool;
        synchronized (this) {
            this.M |= 4;
        }
        o(167);
        f0();
    }

    @Override // ij.c0
    public final void p0(Boolean bool) {
        this.K = bool;
        synchronized (this) {
            this.M |= 8;
        }
        o(176);
        f0();
    }

    @Override // ij.c0
    public final void q0(sj.f fVar) {
        this.H = fVar;
        synchronized (this) {
            this.M |= 16;
        }
        o(207);
        f0();
    }
}
