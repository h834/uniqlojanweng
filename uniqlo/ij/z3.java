package ij;

import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellHomeEmergencyBindingImpl.java */
/* loaded from: classes2.dex */
public final class z3 extends y3 implements c.a {

    @NonNull
    public final TextView G;
    public final mj.c H;
    public final mj.c I;
    public long J;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z3(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ConstraintLayout) r0[0], (ImageButton) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.J = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        TextView textView = (TextView) b02[1];
        this.G = textView;
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 2);
        this.I = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        long j11 = 10 & j10;
        if ((j10 & 8) != 0) {
            this.C.setOnClickListener(this.I);
            this.D.setOnClickListener(this.H);
        }
        if (j11 != 0) {
            this.C.setBackgroundColor(0);
            i1.i.c(this.G, null);
            this.G.setTextColor(0);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.J != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.J = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                rk.u0 u0Var = this.E;
                if (u0Var != null) {
                    z10 = true;
                }
                if (z10) {
                    u0Var.V.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        rk.u0 u0Var2 = this.E;
        sk.m mVar = this.F;
        if (u0Var2 != null) {
            z10 = true;
        }
        if (z10) {
            u0Var2.K(mVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.y3
    public final void n0(sk.m mVar) {
        this.F = mVar;
        synchronized (this) {
            this.J |= 4;
        }
        o(36);
        f0();
    }

    @Override // ij.y3
    public final void o0(sk.p pVar) {
        synchronized (this) {
            this.J |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.y3
    public final void p0(rk.u0 u0Var) {
        this.E = u0Var;
        synchronized (this) {
            this.J |= 1;
        }
        o(211);
        f0();
    }
}
