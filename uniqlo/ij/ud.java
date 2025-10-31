package ij;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import xl.t;

/* compiled from: CellProductTickerBindingImpl.java */
/* loaded from: classes2.dex */
public final class ud extends td implements c.a {

    @NonNull
    public final RelativeLayout J;
    public final mj.c K;
    public final mj.c L;
    public final mj.c M;
    public long N;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ud(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageButton) r0[3], (ImageButton) r0[1], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.N = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) b02[0];
        this.J = relativeLayout;
        relativeLayout.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 2);
        this.L = new mj.c(this, 3);
        this.M = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        boolean z10;
        float f10;
        float dimension;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        t.e eVar = this.G;
        Boolean bool = this.I;
        Boolean bool2 = this.H;
        if ((j10 & 17) != 0 && eVar != null) {
            str = eVar.f36107i;
        } else {
            str = null;
        }
        long j13 = j10 & 20;
        boolean z11 = false;
        float f11 = 0.0f;
        if (j13 != 0) {
            z10 = h1.v.i0(bool);
            if (j13 != 0) {
                if (z10) {
                    j12 = 64;
                } else {
                    j12 = 32;
                }
                j10 |= j12;
            }
            Resources resources = this.E.getResources();
            if (z10) {
                f10 = resources.getDimension(R.dimen.no_space);
            } else {
                f10 = resources.getDimension(R.dimen.m_spacing);
            }
        } else {
            z10 = false;
            f10 = 0.0f;
        }
        long j14 = j10 & 24;
        if (j14 != 0) {
            z11 = h1.v.i0(bool2);
            if (j14 != 0) {
                if (z11) {
                    j11 = 256;
                } else {
                    j11 = 128;
                }
                j10 |= j11;
            }
            Resources resources2 = this.E.getResources();
            if (z11) {
                dimension = resources2.getDimension(R.dimen.no_space);
            } else {
                dimension = resources2.getDimension(R.dimen.m_spacing);
            }
            f11 = dimension;
        }
        boolean z12 = z11;
        float f12 = f11;
        if ((16 & j10) != 0) {
            this.C.setOnClickListener(this.L);
            this.D.setOnClickListener(this.K);
            this.J.setOnClickListener(this.M);
        }
        if ((j10 & 20) != 0) {
            lj.b.w(this.C, z10, null, null);
            this.J.setEnabled(z10);
            lj.b.o(this.E, f10);
        }
        if ((j10 & 24) != 0) {
            lj.b.w(this.D, z12, null, null);
            lj.b.q(this.E, f12);
        }
        if ((j10 & 17) != 0) {
            i1.i.c(this.E, str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    wl.i1 i1Var = this.F;
                    t.e eVar = this.G;
                    if (i1Var != null) {
                        z10 = true;
                    }
                    if (z10) {
                        i1Var.H1(eVar);
                        return;
                    }
                    return;
                }
                return;
            }
            wl.i1 i1Var2 = this.F;
            t.e item = this.G;
            if (i1Var2 != null) {
                z10 = true;
            }
            if (z10) {
                i1Var2.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                i1Var2.X3.c(item);
                return;
            }
            return;
        }
        wl.i1 i1Var3 = this.F;
        t.e eVar2 = this.G;
        if (i1Var3 != null) {
            z10 = true;
        }
        if (z10) {
            i1Var3.H1(eVar2);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.td
    public final void n0(Boolean bool) {
        this.I = bool;
        synchronized (this) {
            this.N |= 4;
        }
        o(22);
        f0();
    }

    @Override // ij.td
    public final void o0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.N |= 8;
        }
        o(23);
        f0();
    }

    @Override // ij.td
    public final void p0(t.e eVar) {
        this.G = eVar;
        synchronized (this) {
            this.N |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.td
    public final void q0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.N |= 2;
        }
        o(211);
        f0();
    }
}
