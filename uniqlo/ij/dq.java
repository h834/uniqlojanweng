package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutBottomNavigationBindingImpl.java */
/* loaded from: classes2.dex */
public final class dq extends cq implements c.a {
    public final mj.c H;
    public final mj.c I;
    public final mj.c J;
    public long K;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dq(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ConstraintLayout) r0[0], (AppCompatCheckBox) r0[1], (AppCompatCheckBox) r0[3], (AppCompatCheckBox) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 3);
        this.I = new mj.c(this, 1);
        this.J = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        String str3;
        boolean z10;
        boolean z11;
        h1.o<an.e1> oVar;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        rk.d dVar = this.G;
        long j11 = 4 & j10;
        an.e1 e1Var = null;
        if (j11 != 0) {
            str = an.e1.NAVIGATION.getTag();
            str2 = an.e1.MEMBERSHIP.getTag();
            str3 = an.e1.HOME.getTag();
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        long j12 = j10 & 7;
        boolean z12 = false;
        if (j12 != 0) {
            if (dVar != null) {
                oVar = dVar.f29747s;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                e1Var = oVar.f15070b;
            }
            if (e1Var == an.e1.MEMBERSHIP) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (e1Var == an.e1.NAVIGATION) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (e1Var == an.e1.HOME) {
                z12 = true;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        if (j12 != 0) {
            i1.e.a(this.D, z12);
            i1.e.a(this.E, z10);
            i1.e.a(this.F, z11);
        }
        if (j11 != 0) {
            this.D.setOnClickListener(this.I);
            this.D.setTag(str3);
            this.E.setOnClickListener(this.H);
            this.E.setTag(str2);
            this.F.setOnClickListener(this.J);
            this.F.setTag(str);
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
            this.K = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    rk.d dVar = this.G;
                    if (dVar != null) {
                        z10 = true;
                    }
                    if (z10) {
                        dVar.u(an.e1.MEMBERSHIP, view);
                        return;
                    }
                    return;
                }
                return;
            }
            rk.d dVar2 = this.G;
            if (dVar2 != null) {
                z10 = true;
            }
            if (z10) {
                dVar2.u(an.e1.NAVIGATION, view);
                return;
            }
            return;
        }
        rk.d dVar3 = this.G;
        if (dVar3 != null) {
            z10 = true;
        }
        if (z10) {
            dVar3.u(an.e1.HOME, view);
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
            this.K |= 1;
        }
        return true;
    }

    @Override // ij.cq
    public final void n0(rk.d dVar) {
        this.G = dVar;
        synchronized (this) {
            this.K |= 2;
        }
        o(207);
        f0();
    }
}
