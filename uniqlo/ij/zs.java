package ij;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: PlpHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class zs extends ys implements c.a {
    public final mj.c J;
    public final mj.c K;
    public long L;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zs(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], (TextView) r0[2], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 2);
        this.K = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        int i10;
        boolean z10;
        String str;
        String str2;
        boolean z11;
        float f11;
        boolean z12;
        Resources resources;
        int i11;
        long j11;
        fk.g gVar;
        ek.r rVar;
        fk.i iVar;
        int i12;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        ek.x xVar = this.F;
        Boolean bool = this.H;
        Boolean bool2 = this.I;
        long j12 = j10 & 17;
        if (j12 != 0) {
            Resources resources2 = this.f15082e.getContext().getResources();
            if (xVar != null) {
                str2 = xVar.f13265b;
                str = xVar.f13264a;
                rVar = xVar.f13269f;
                gVar = xVar.f13267d;
            } else {
                gVar = null;
                rVar = null;
                str = null;
                str2 = null;
            }
            if (str != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (j12 != 0) {
                if (z10) {
                    j10 |= 64;
                } else {
                    j10 |= 32;
                }
            }
            if (rVar != null) {
                iVar = rVar.f13193a;
            } else {
                iVar = null;
            }
            if (gVar != null) {
                i12 = gVar.getTextSize();
            } else {
                i12 = 0;
            }
            if (iVar != null) {
                i10 = iVar.getGravity();
            } else {
                i10 = 0;
            }
            if (resources2 != null) {
                f10 = resources2.getDimension(i12);
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
            i10 = 0;
            z10 = false;
            str = null;
            str2 = null;
        }
        if ((j10 & 18) != 0) {
            z11 = h1.v.i0(bool);
        } else {
            z11 = false;
        }
        long j13 = j10 & 24;
        if (j13 != 0) {
            boolean i02 = h1.v.i0(bool2);
            if (j13 != 0) {
                if (i02) {
                    j11 = 256;
                } else {
                    j11 = 128;
                }
                j10 |= j11;
            }
            if (i02) {
                resources = this.D.getResources();
                i11 = R.dimen.xm_spacing;
            } else {
                resources = this.D.getResources();
                i11 = R.dimen.m_spacing;
            }
            f11 = resources.getDimension(i11);
        } else {
            f11 = 0.0f;
        }
        if ((64 & j10) != 0) {
            z12 = !TextUtils.isEmpty(str);
        } else {
            z12 = false;
        }
        long j14 = 17 & j10;
        if (j14 == 0 || !z10) {
            z12 = false;
        }
        if (j14 != 0) {
            i1.i.c(this.C, str);
            this.C.setGravity(i10);
            this.C.setTextSize(0, f10);
            lj.b.w(this.C, z12, null, null);
            i1.i.c(this.E, str2);
        }
        if ((16 & j10) != 0) {
            this.D.setOnClickListener(this.K);
            this.E.setOnClickListener(this.J);
        }
        if ((j10 & 24) != 0) {
            lj.b.p(this.D, f11);
        }
        if ((j10 & 18) != 0) {
            lj.b.w(this.E, z11, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                ek.x xVar = this.F;
                zl.m1 m1Var = this.G;
                if (m1Var != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    if (xVar != null) {
                        z12 = true;
                    }
                    if (z12) {
                        m1Var.N(xVar.f13270i);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        ek.x xVar2 = this.F;
        zl.m1 m1Var2 = this.G;
        if (m1Var2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (xVar2 != null) {
                z12 = true;
            }
            if (z12) {
                m1Var2.N(xVar2.f13270i);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ys
    public final void n0(Boolean bool) {
        this.I = bool;
        synchronized (this) {
            this.L |= 8;
        }
        o(83);
        f0();
    }

    @Override // ij.ys
    public final void o0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.L |= 2;
        }
        o(101);
        f0();
    }

    @Override // ij.ys
    public final void p0(ek.x xVar) {
        this.F = xVar;
        synchronized (this) {
            this.L |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.ys
    public final void q0(zl.m1 m1Var) {
        this.G = m1Var;
        synchronized (this) {
            this.L |= 4;
        }
        o(207);
        f0();
    }
}
