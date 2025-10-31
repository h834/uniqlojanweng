package ij;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStoreListFilterStoreTypeRadioBindingImpl.java */
/* loaded from: classes2.dex */
public final class tg extends sg {
    public long F;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tg(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RadioButton) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.F = -1L;
        ((FrameLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        Integer num;
        String str;
        boolean z11;
        h1.o<gk.b0> oVar;
        gk.b0 b0Var;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        gk.b0 b0Var2 = this.D;
        pm.s sVar = this.E;
        boolean z12 = false;
        String str2 = null;
        if ((j10 & 15) != 0) {
            long j11 = j10 & 10;
            if (j11 != 0) {
                if (b0Var2 != null) {
                    num = b0Var2.getLabel();
                } else {
                    num = null;
                }
                if (num != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (j11 != 0) {
                    j10 = z11 ? j10 | 32 : j10 | 16;
                }
            } else {
                z11 = false;
                num = null;
            }
            if (sVar != null) {
                oVar = sVar.f27721x;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                b0Var = oVar.f15070b;
            } else {
                b0Var = null;
            }
            if (b0Var == b0Var2) {
                z12 = true;
            }
            z10 = z12;
            z12 = z11;
        } else {
            z10 = false;
            num = null;
        }
        if ((32 & j10) != 0) {
            str = this.f15082e.getContext().getString(h1.v.h0(num));
        } else {
            str = null;
        }
        long j12 = j10 & 10;
        if (j12 != 0) {
            if (!z12) {
                str = this.C.getResources().getString(R.string.text_filter_not_spefified);
            }
            str2 = str;
        }
        if ((j10 & 15) != 0) {
            i1.e.a(this.C, z10);
        }
        if (j12 != 0) {
            i1.i.c(this.C, str2);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.F != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.F = 8L;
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
            this.F |= 1;
        }
        return true;
    }

    @Override // ij.sg
    public final void n0(gk.b0 b0Var) {
        this.D = b0Var;
        synchronized (this) {
            this.F |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.sg
    public final void o0(pm.s sVar) {
        this.E = sVar;
        synchronized (this) {
            this.F |= 4;
        }
        o(207);
        f0();
    }
}
