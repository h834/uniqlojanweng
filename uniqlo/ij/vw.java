package ij;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.jvm.internal.Intrinsics;
import mj.h;
import mj.i;
import rj.a;

/* compiled from: ViewRankingListContainerBindingImpl.java */
/* loaded from: classes2.dex */
public final class vw extends uw implements h.a, i.a {
    public static final v.f L;
    public final ow H;
    public final mj.h I;
    public final mj.i J;
    public long K;

    static {
        v.f fVar = new v.f(4);
        L = fVar;
        fVar.a(0, new int[]{3}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vw(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RecyclerView) r0[2], (SwipeRefreshLayout) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, L, null);
        this.K = -1L;
        ow owVar = (ow) b02[3];
        this.H = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        ((LinearLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.h(this, 1);
        this.J = new mj.i(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        a.b bVar;
        h1.n nVar;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        zl.m1 m1Var = this.E;
        if ((47 & j10) != 0) {
            h1.n nVar2 = null;
            if ((j10 & 41) != 0) {
                if (m1Var != null) {
                    nVar = m1Var.N0;
                } else {
                    nVar = null;
                }
                k0(0, nVar);
                if (nVar != null) {
                    z11 = nVar.f15069b;
                    if ((j10 & 42) != 0) {
                        if (m1Var != null) {
                            bVar = m1Var.f29714f;
                        } else {
                            bVar = null;
                        }
                        k0(1, bVar);
                        if (bVar != null) {
                            z12 = bVar.f15069b;
                            if ((j10 & 44) != 0) {
                                if (m1Var != null) {
                                    nVar2 = m1Var.O0;
                                }
                                k0(2, nVar2);
                                if (nVar2 != null) {
                                    z10 = nVar2.f15069b;
                                }
                            }
                            z10 = false;
                        }
                    }
                    z12 = false;
                    if ((j10 & 44) != 0) {
                    }
                    z10 = false;
                }
            }
            z11 = false;
            if ((j10 & 42) != 0) {
            }
            z12 = false;
            if ((j10 & 44) != 0) {
            }
            z10 = false;
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
        }
        if ((42 & j10) != 0) {
            this.H.n0(Boolean.valueOf(z12));
        }
        if ((32 & j10) != 0) {
            lj.b.v(this.C, this.J);
            lj.b.u(this.D, this.I);
        }
        if ((41 & j10) != 0) {
            SwipeRefreshLayout swipeRefreshLayout = this.D;
            Intrinsics.checkNotNullParameter(swipeRefreshLayout, "<this>");
            swipeRefreshLayout.setEnabled(z11);
        }
        if ((j10 & 44) != 0) {
            SwipeRefreshLayout swipeRefreshLayout2 = this.D;
            Intrinsics.checkNotNullParameter(swipeRefreshLayout2, "<this>");
            swipeRefreshLayout2.setRefreshing(z10);
        }
        this.H.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            if (this.H.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 32L;
        }
        this.H.Z();
        f0();
    }

    @Override // mj.h.a
    public final void d(int i10) {
        boolean z10;
        zl.m1 m1Var = this.E;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.P();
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
                    this.K |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.K |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    @Override // mj.i.a
    public final void f(int i10, int i11) {
        boolean z10;
        rk.d dVar = this.F;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.t(i11);
        }
    }

    @Override // ij.uw
    public final void n0(rk.d dVar) {
        this.F = dVar;
        synchronized (this) {
            this.K |= 16;
        }
        o(15);
        f0();
    }

    @Override // ij.uw
    public final void o0(zl.m1 m1Var) {
        this.E = m1Var;
        synchronized (this) {
            this.K |= 8;
        }
        o(111);
        f0();
    }
}
