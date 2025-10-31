package ij;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellIqChatSettingMenuItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class c6 extends b6 implements c.a {

    @NonNull
    public final ConstraintLayout K;
    public final mj.c L;
    public long M;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c6(@NonNull View view, h1.f fVar) {
        super(view, (View) r0[3], (View) r0[4], (RadioButton) r0[2], (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, null);
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        uj.d dVar = this.H;
        Boolean bool = this.I;
        Boolean bool2 = this.J;
        long j11 = 17 & j10;
        boolean z13 = false;
        if (j11 != 0) {
            if (dVar != null) {
                i10 = dVar.getLabel();
                z10 = dVar.getSelected();
            } else {
                z10 = false;
                i10 = 0;
            }
            z11 = !z10;
        } else {
            z10 = false;
            i10 = 0;
            z11 = false;
        }
        long j12 = 18 & j10;
        if (j12 != 0) {
            z12 = h1.v.i0(bool);
        } else {
            z12 = false;
        }
        long j13 = j10 & 20;
        if (j13 != 0) {
            z13 = h1.v.i0(bool2);
        }
        if (j12 != 0) {
            lj.b.w(this.C, z12, null, null);
        }
        if (j11 != 0) {
            i1.e.a(this.D, z10);
            this.K.setFocusable(z11);
            i1.j.b(this.K, this.L, z11);
            this.E.setText(i10);
        }
        if (j13 != 0) {
            lj.b.w(this.F, z13, null, null);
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
            this.M = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        uj.d menu = this.H;
        uj.e eVar = this.G;
        if (eVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            eVar.getClass();
            Intrinsics.checkNotNullParameter(menu, "menu");
            eVar.f32644e.c(menu);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.b6
    public final void n0(uj.d dVar) {
        this.H = dVar;
        synchronized (this) {
            this.M |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.b6
    public final void o0(Boolean bool) {
        this.I = bool;
        synchronized (this) {
            this.M |= 2;
        }
        o(167);
        f0();
    }

    @Override // ij.b6
    public final void p0(Boolean bool) {
        this.J = bool;
        synchronized (this) {
            this.M |= 4;
        }
        o(176);
        f0();
    }

    @Override // ij.b6
    public final void q0(uj.e eVar) {
        this.G = eVar;
        synchronized (this) {
            this.M |= 8;
        }
        o(207);
        f0();
    }
}
