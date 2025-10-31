package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellMemberItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class r6 extends q6 implements c.a {

    @NonNull
    public final ConstraintLayout H;
    public final mj.c I;
    public long J;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r6(@NonNull View view, h1.f fVar) {
        super(view, (View) r0[2], (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.J = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.H = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        Boolean bool = this.G;
        gl.c cVar = this.E;
        long j11 = 18 & j10;
        int i10 = 0;
        if (j11 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        long j12 = 24 & j10;
        if (j12 != 0 && cVar != null) {
            i10 = cVar.getTitleRes();
        }
        if (j11 != 0) {
            lj.b.w(this.C, z10, null, null);
        }
        if (j12 != 0) {
            this.D.setText(i10);
        }
        if ((j10 & 16) != 0) {
            this.H.setOnClickListener(this.I);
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
            this.J = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        gl.j jVar = this.F;
        gl.c cVar = this.E;
        if (jVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            jVar.y(cVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.q6
    public final void n0(gl.c cVar) {
        this.E = cVar;
        synchronized (this) {
            this.J |= 8;
        }
        o(120);
        f0();
    }

    @Override // ij.q6
    public final void o0(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.J |= 2;
        }
        o(167);
        f0();
    }

    @Override // ij.q6
    public final void q0(gl.j jVar) {
        this.F = jVar;
        synchronized (this) {
            this.J |= 4;
        }
        o(207);
        f0();
    }

    @Override // ij.q6
    public final void p0(Boolean bool) {
    }
}
