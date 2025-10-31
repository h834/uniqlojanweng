package ij;

import android.view.View;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: WebNavigationBindingImpl.java */
/* loaded from: classes2.dex */
public final class gz extends fz implements c.a {
    public final mj.c H;
    public final mj.c I;
    public final mj.c J;
    public long K;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gz(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageButton) r0[1], (ImageButton) r0[3], (ImageButton) r0[2], (ConstraintLayout) r0[0]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        this.I = new mj.c(this, 3);
        this.J = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        h1.n nVar;
        h1.n nVar2;
        h1.n nVar3;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        xm.m mVar = this.G;
        if ((31 & j10) != 0) {
            if ((j10 & 25) != 0) {
                if (mVar != null) {
                    nVar3 = mVar.F;
                } else {
                    nVar3 = null;
                }
                k0(0, nVar3);
                if (nVar3 != null) {
                    z11 = nVar3.f15069b;
                    if ((j10 & 26) != 0) {
                        if (mVar != null) {
                            nVar2 = mVar.D;
                        } else {
                            nVar2 = null;
                        }
                        k0(1, nVar2);
                        if (nVar2 != null) {
                            z12 = nVar2.f15069b;
                            if ((j10 & 28) != 0) {
                                if (mVar != null) {
                                    nVar = mVar.E;
                                } else {
                                    nVar = null;
                                }
                                k0(2, nVar);
                                if (nVar != null) {
                                    z10 = nVar.f15069b;
                                }
                            }
                            z10 = false;
                        }
                    }
                    z12 = false;
                    if ((j10 & 28) != 0) {
                    }
                    z10 = false;
                }
            }
            z11 = false;
            if ((j10 & 26) != 0) {
            }
            z12 = false;
            if ((j10 & 28) != 0) {
            }
            z10 = false;
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
        }
        if ((26 & j10) != 0) {
            this.C.setEnabled(z12);
        }
        if ((16 & j10) != 0) {
            this.C.setOnClickListener(this.H);
            this.D.setOnClickListener(this.I);
            this.E.setOnClickListener(this.J);
        }
        if ((28 & j10) != 0) {
            this.E.setEnabled(z10);
        }
        if ((j10 & 25) != 0) {
            lj.b.w(this.F, z11, null, null);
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
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    xm.m mVar = this.G;
                    if (mVar != null) {
                        z10 = true;
                    }
                    if (z10) {
                        mVar.J.c(an.o1.f1589a);
                        return;
                    }
                    return;
                }
                return;
            }
            xm.m mVar2 = this.G;
            if (mVar2 != null) {
                z10 = true;
            }
            if (z10) {
                mVar2.I.c(an.o1.f1589a);
                return;
            }
            return;
        }
        xm.m mVar3 = this.G;
        if (mVar3 != null) {
            z10 = true;
        }
        if (z10) {
            mVar3.H.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return false;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.K |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    @Override // ij.fz
    public final void n0(xm.m mVar) {
        this.G = mVar;
        synchronized (this) {
            this.K |= 8;
        }
        o(207);
        f0();
    }
}
