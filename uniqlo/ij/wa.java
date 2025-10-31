package ij;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductItemDefaultStylingsBindingImpl.java */
/* loaded from: classes2.dex */
public final class wa extends va implements c.a {
    public final mj.c G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wa(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.H = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        long j11;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        xl.c1 c1Var = this.D;
        long j12 = j10 & 9;
        int i10 = 0;
        String str = null;
        if (j12 != 0) {
            if (c1Var != null) {
                str = c1Var.a();
            }
            boolean isEmpty = TextUtils.isEmpty(str);
            if (j12 != 0) {
                if (isEmpty) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            if (isEmpty) {
                i10 = 4;
            }
            z10 = !isEmpty;
        } else {
            z10 = false;
        }
        String str2 = str;
        if ((j10 & 9) != 0) {
            this.C.setVisibility(i10);
            lj.b.l(this.C, str2, false, lj.m0.THUMBNAIL, false, false, null);
            i1.j.b(this.C, this.G, z10);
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

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        xl.c1 c1Var = this.D;
        xl.e1 e1Var = this.E;
        wl.i1 i1Var = this.F;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.O1(c1Var, e1Var);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.va
    public final void n0(xl.c1 c1Var) {
        this.D = c1Var;
        synchronized (this) {
            this.H |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.va
    public final void o0(xl.e1 e1Var) {
        this.E = e1Var;
        synchronized (this) {
            this.H |= 2;
        }
        o(202);
        f0();
    }

    @Override // ij.va
    public final void p0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.H |= 4;
        }
        o(207);
        f0();
    }
}
