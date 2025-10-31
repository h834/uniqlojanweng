package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: CellQueryRelaxationSearchByOtherBindingImpl.java */
/* loaded from: classes2.dex */
public final class ge extends fe {
    public static final v.f F;
    public final cs D;
    public long E;

    static {
        v.f fVar = new v.f(2);
        F = fVar;
        fVar.a(0, new int[]{1}, new int[]{R.layout.layout_product_list_search_by_other}, new String[]{"layout_product_list_search_by_other"});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 2, F, null);
        this.E = -1L;
        cs csVar = (cs) b02[1];
        this.D = csVar;
        if (csVar != null) {
            csVar.f15088s = this;
        }
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.q qVar;
        int i10;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        zl.m1 m1Var = this.C;
        long j11 = 7 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (m1Var != null) {
                qVar = m1Var.I0;
            } else {
                qVar = null;
            }
            k0(0, qVar);
            if (qVar != null) {
                i10 = qVar.f15072b;
            } else {
                i10 = 0;
            }
            if (i10 == 0) {
                z10 = true;
            }
        }
        if ((j10 & 6) != 0) {
            this.D.n0(m1Var);
        }
        if (j11 != 0) {
            this.D.o0(z10);
        }
        this.D.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
                return true;
            }
            if (this.D.X()) {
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
        this.D.Z();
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

    @Override // ij.fe
    public final void n0(zl.m1 m1Var) {
        this.C = m1Var;
        synchronized (this) {
            this.E |= 2;
        }
        o(146);
        f0();
    }
}
