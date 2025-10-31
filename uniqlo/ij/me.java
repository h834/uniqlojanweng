package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellRecommendStoreDescriptionBindingImpl.java */
/* loaded from: classes2.dex */
public final class me extends le implements c.a {
    public static final SparseIntArray H;
    public final mj.c F;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.description, 2);
        sparseIntArray.put(R.id.description2, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public me(@NonNull View view, h1.f fVar) {
        super(view, (Button) r0[1], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, H);
        this.G = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.n nVar;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        pm.l0 l0Var = this.E;
        long j11 = 7 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (l0Var != null) {
                nVar = l0Var.f27662n0;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
            z10 = !z10;
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.F);
        }
        if (j11 != 0) {
            lj.b.w(this.C, z10, null, null);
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
            this.G = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        pm.l0 l0Var = this.E;
        if (l0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (!l0Var.f27665p0.f15069b) {
                l0Var.f27657i0.c(an.o1.f1589a);
            } else if (!l0Var.f27662n0.f15069b) {
                l0Var.f27658j0.c(an.o1.f1589a);
            }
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
            this.G |= 1;
        }
        return true;
    }

    @Override // ij.le
    public final void n0(pm.l0 l0Var) {
        this.E = l0Var;
        synchronized (this) {
            this.G |= 2;
        }
        o(110);
        f0();
    }
}
