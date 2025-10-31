package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductItemAboutHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class ca extends ba {
    public static final SparseIntArray F;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.headerText, 2);
        sparseIntArray.put(R.id.product_material_id_label, 3);
        sparseIntArray.put(R.id.divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ca(@NonNull View view, h1.f fVar) {
        super(view, r1, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, F);
        TextView textView = (TextView) b02[1];
        this.E = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.o<cm.a> oVar;
        cm.a aVar;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        wl.i1 i1Var = this.D;
        long j11 = j10 & 7;
        String str = null;
        if (j11 != 0) {
            if (i1Var != null) {
                oVar = i1Var.B1;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                aVar = oVar.f15070b;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                str = aVar.f7541b;
            }
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.E = 4L;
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
            this.E |= 1;
        }
        return true;
    }

    @Override // ij.ba
    public final void n0(wl.i1 i1Var) {
        this.D = i1Var;
        synchronized (this) {
            this.E |= 2;
        }
        o(207);
        f0();
    }
}
