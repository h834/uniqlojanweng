package ij;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStoreListFilterParkingCheckboxBindingImpl.java */
/* loaded from: classes2.dex */
public final class pg extends og {
    public long F;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pg(@NonNull View view, h1.f fVar) {
        super(fVar, view, (AppCompatCheckBox) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.F = -1L;
        this.C.setTag(null);
        ((FrameLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        Integer num;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        gk.a0 a0Var = this.D;
        pm.s sVar = this.E;
        long j11 = 15 & j10;
        boolean z10 = false;
        String str2 = null;
        h1.l lVar = null;
        if (j11 != 0) {
            if ((j10 & 10) != 0) {
                if (a0Var != null) {
                    num = a0Var.getLabel();
                } else {
                    num = null;
                }
                str = this.f15082e.getContext().getString(h1.v.h0(num));
            } else {
                str = null;
            }
            if (sVar != null) {
                lVar = sVar.f27719v;
            }
            l0(0, lVar);
            if (lVar != null) {
                z10 = lVar.contains(a0Var);
            }
            str2 = str;
        }
        if (j11 != 0) {
            i1.e.a(this.C, z10);
        }
        if ((j10 & 10) != 0) {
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

    @Override // ij.og
    public final void n0(gk.a0 a0Var) {
        this.D = a0Var;
        synchronized (this) {
            this.F |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.og
    public final void o0(pm.s sVar) {
        this.E = sVar;
        synchronized (this) {
            this.F |= 4;
        }
        o(207);
        f0();
    }
}
