package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellBottomLinkTextBindingImpl.java */
/* loaded from: classes2.dex */
public final class t0 extends s0 implements c.a {
    public final mj.c J;
    public long K;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t0(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        int i10;
        TextView textView;
        int i11;
        long j11;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        Float f11 = this.F;
        String str = this.E;
        Boolean bool = this.G;
        if ((j10 & 33) != 0) {
            f10 = h1.v.g0(f11);
        } else {
            f10 = 0.0f;
        }
        long j12 = j10 & 40;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j12 != 0) {
                if (i02) {
                    j11 = 128;
                } else {
                    j11 = 64;
                }
                j10 |= j11;
            }
            if (i02) {
                textView = this.D;
                i11 = R.color.noticeable;
            } else {
                textView = this.D;
                i11 = R.color.text_disabled;
            }
            i10 = h1.v.I(textView, i11);
        } else {
            i10 = 0;
        }
        if ((32 & j10) != 0) {
            this.C.setOnClickListener(this.J);
        }
        if ((40 & j10) != 0) {
            this.D.setTextColor(i10);
        }
        if ((34 & j10) != 0) {
            lj.b.i(this.D, str);
        }
        if ((j10 & 33) != 0) {
            lj.b.h(this.D, f10);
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
            this.K = 32L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        ek.t tVar = this.H;
        zl.m1 m1Var = this.I;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.N(tVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.s0
    public final void n0(Float f10) {
        this.F = f10;
        synchronized (this) {
            this.K |= 1;
        }
        o(1);
        f0();
    }

    @Override // ij.s0
    public final void o0(ek.t tVar) {
        this.H = tVar;
        synchronized (this) {
            this.K |= 4;
        }
        o(36);
        f0();
    }

    @Override // ij.s0
    public final void p0(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.K |= 8;
        }
        o(55);
        f0();
    }

    @Override // ij.s0
    public final void q0(String str) {
        this.E = str;
        synchronized (this) {
            this.K |= 2;
        }
        o(198);
        f0();
    }

    @Override // ij.s0
    public final void r0(zl.m1 m1Var) {
        this.I = m1Var;
        synchronized (this) {
            this.K |= 16;
        }
        o(207);
        f0();
    }
}
