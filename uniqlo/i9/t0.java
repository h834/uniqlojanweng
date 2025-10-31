package i9;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import m9.b;

/* compiled from: LibPaymentCellUsageLimitBindingImpl.java */
/* loaded from: classes.dex */
public final class t0 extends s0 implements b.a {
    public static final SparseIntArray G;

    @NonNull
    public final ConstraintLayout D;
    public final m9.b E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.usageLimitCellTitle, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(@NonNull View view, h1.f fVar) {
        super(fVar, view);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, G);
        this.F = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new m9.b(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.n nVar;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        p9.t tVar = this.C;
        long j11 = 7 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (tVar != null) {
                nVar = tVar.J;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
        }
        if ((j10 & 4) != 0) {
            this.D.setOnClickListener(this.E);
        }
        if (j11 != 0) {
            this.D.setEnabled(z10);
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

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        p9.t tVar = this.C;
        if (tVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            tVar.getClass();
            if (!aj.t.U()) {
                tVar.f27333z.c(y9.g.f36739a);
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
            this.F |= 1;
        }
        return true;
    }

    @Override // i9.s0
    public final void n0(p9.t tVar) {
        this.C = tVar;
        synchronized (this) {
            this.F |= 2;
        }
        o(211);
        f0();
    }
}
