package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import mj.c;
import mj.i;

/* compiled from: ViewSearchHistoryBindingImpl.java */
/* loaded from: classes2.dex */
public final class nx extends mx implements c.a, i.a {
    public static final v.f Q;
    public static final SparseIntArray R;
    public final mj.c M;
    public final mj.i N;
    public final mj.c O;
    public long P;

    static {
        v.f fVar = new v.f(8);
        Q = fVar;
        fVar.a(0, new int[]{6}, new int[]{R.layout.view_search_history_header}, new String[]{"view_search_history_header"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.trending_words_list, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nx(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[2], (RecyclerView) r0[5], (ConstraintLayout) r0[0], (ProgressBar) r0[1], (ox) r0[6], (TextView) r0[3], (TextView) r0[4], (RecyclerView) r0[7]);
        Object[] b02 = h1.v.b0(fVar, view, 8, Q, R);
        this.P = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ox oxVar = this.G;
        if (oxVar != null) {
            oxVar.f15088s = this;
        }
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.M = new mj.c(this, 2);
        this.N = new mj.i(this, 3);
        this.O = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        h1.n nVar;
        h1.n nVar2;
        synchronized (this) {
            j10 = this.P;
            this.P = 0L;
        }
        dm.q qVar = this.L;
        boolean z11 = false;
        if ((86 & j10) != 0) {
            if ((j10 & 82) != 0) {
                if (qVar != null) {
                    nVar2 = qVar.E;
                } else {
                    nVar2 = null;
                }
                k0(1, nVar2);
                if (nVar2 != null) {
                    z10 = nVar2.f15069b;
                    if ((j10 & 84) != 0) {
                        if (qVar != null) {
                            nVar = qVar.F;
                        } else {
                            nVar = null;
                        }
                        k0(2, nVar);
                        if (nVar != null) {
                            z11 = nVar.f15069b;
                        }
                    }
                }
            }
            z10 = false;
            if ((j10 & 84) != 0) {
            }
        } else {
            z10 = false;
        }
        if ((64 & j10) != 0) {
            this.C.setOnClickListener(this.O);
            lj.b.v(this.D, this.N);
            this.H.setOnClickListener(this.M);
        }
        if ((84 & j10) != 0) {
            lj.b.w(this.F, z11, null, null);
        }
        if ((j10 & 82) != 0) {
            lj.b.w(this.I, z10, null, null);
        }
        this.G.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.P != 0) {
                return true;
            }
            if (this.G.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.P = 64L;
        }
        this.G.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                dm.q qVar = this.L;
                if (qVar != null) {
                    z10 = true;
                }
                if (z10) {
                    qVar.H.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        dm.q qVar2 = this.L;
        if (qVar2 != null) {
            z10 = true;
        }
        if (z10) {
            qVar2.G.c(an.o1.f1589a);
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
                    this.P |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.P |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 1;
        }
        return true;
    }

    @Override // mj.i.a
    public final void f(int i10, int i11) {
        boolean z10;
        rk.d dVar = this.K;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.t(i11);
        }
    }

    @Override // ij.mx
    public final void n0(rk.d dVar) {
        this.K = dVar;
        synchronized (this) {
            this.P |= 32;
        }
        o(15);
        f0();
    }

    @Override // ij.mx
    public final void o0(dm.q qVar) {
        this.L = qVar;
        synchronized (this) {
            this.P |= 16;
        }
        o(161);
        f0();
    }
}
