package ij;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStoreChangeSkuLengthBindingImpl.java */
/* loaded from: classes2.dex */
public final class of extends nf {
    public long G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public of(@NonNull View view, h1.f fVar) {
        super(fVar, view, (AppCompatCheckBox) r0[2], (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.G = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        int i11;
        String str;
        h1.o<xl.s0> oVar;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        xl.s0 s0Var = this.F;
        pm.l lVar = this.E;
        long j13 = j10 & 15;
        String str2 = null;
        xl.s0 s0Var2 = null;
        boolean z10 = false;
        if (j13 != 0) {
            if ((j10 & 10) != 0 && s0Var != null) {
                str = s0Var.f36073c;
            } else {
                str = null;
            }
            if (lVar != null) {
                oVar = lVar.f27646q;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                s0Var2 = oVar.f15070b;
            }
            if (s0Var2 == s0Var) {
                z10 = true;
            }
            if (j13 != 0) {
                if (z10) {
                    j11 = j10 | 32;
                    j12 = 128;
                } else {
                    j11 = j10 | 16;
                    j12 = 64;
                }
                j10 = j11 | j12;
            }
            TextView textView = this.D;
            if (z10) {
                i10 = h1.v.I(textView, R.color.primary_white);
            } else {
                i10 = h1.v.I(textView, R.color.primary_black);
            }
            if (z10) {
                i11 = h1.v.I(this.D, R.color.primary_black);
            } else {
                i11 = h1.v.I(this.D, android.R.color.transparent);
            }
            str2 = str;
        } else {
            i10 = 0;
            i11 = 0;
        }
        if ((15 & j10) != 0) {
            i1.e.a(this.C, z10);
            this.D.setBackground(new ColorDrawable(i11));
            this.D.setTextColor(i10);
        }
        if ((j10 & 10) != 0) {
            i1.i.c(this.D, str2);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 8L;
        }
        f0();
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
            this.G |= 1;
        }
        return true;
    }

    @Override // ij.nf
    public final void n0(xl.s0 s0Var) {
        this.F = s0Var;
        synchronized (this) {
            this.G |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.nf
    public final void o0(pm.l lVar) {
        this.E = lVar;
        synchronized (this) {
            this.G |= 4;
        }
        o(207);
        f0();
    }
}
