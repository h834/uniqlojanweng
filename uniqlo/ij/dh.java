package ij;

import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.b;

/* compiled from: CellStoreSelectionFilterBindingImpl.java */
/* loaded from: classes2.dex */
public final class dh extends ch implements b.a {
    public final mj.b E;
    public long F;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dh(@NonNull View view, h1.f fVar) {
        super(fVar, view, (AppCompatCheckBox) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.F = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new mj.b(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        Boolean bool = this.D;
        long j11 = 5 & j10;
        if (j11 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        if (j11 != 0) {
            i1.e.a(this.C, z10);
        }
        if ((j10 & 4) != 0) {
            i1.e.b(this.C, this.E, null);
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
            this.F = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ch
    public final void n0(Boolean bool) {
        this.D = bool;
        synchronized (this) {
            this.F |= 1;
        }
        o(70);
        f0();
    }

    @Override // mj.b.a
    public final void g(CompoundButton compoundButton, boolean z10) {
    }
}
