package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.h;
import mj.i;

/* compiled from: ViewProductListContainerBindingImpl.java */
/* loaded from: classes2.dex */
public final class fw extends ew implements h.a, i.a {
    public static final SparseIntArray W;
    public final mj.h R;
    public final mj.h S;
    public final mj.i T;
    public final mj.i U;
    public long V;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.stickyHeaderField, 6);
        sparseIntArray.put(R.id.stickyHeaderFieldFeaturedPLP, 7);
        sparseIntArray.put(R.id.filterPopupBg, 8);
        sparseIntArray.put(R.id.topShadow, 9);
        sparseIntArray.put(R.id.frameLayout, 10);
        sparseIntArray.put(R.id.sortPopupBg, 11);
        sparseIntArray.put(R.id.sortFrameLayout, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fw(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r16, r17, r18, r19);
        Object[] b02 = h1.v.b0(fVar, view, 13, null, W);
        FrameLayout frameLayout = (FrameLayout) b02[8];
        FrameLayout frameLayout2 = (FrameLayout) b02[10];
        RecyclerView recyclerView = (RecyclerView) b02[2];
        RecyclerView recyclerView2 = (RecyclerView) b02[4];
        ProgressBar progressBar = (ProgressBar) b02[5];
        FrameLayout frameLayout3 = (FrameLayout) b02[0];
        FrameLayout frameLayout4 = (FrameLayout) b02[12];
        FrameLayout frameLayout5 = (FrameLayout) b02[11];
        LinearLayout linearLayout = (LinearLayout) b02[6];
        LinearLayout linearLayout2 = (LinearLayout) b02[7];
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) b02[1];
        SwipeRefreshLayout swipeRefreshLayout2 = (SwipeRefreshLayout) b02[3];
        this.V = -1L;
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.R = new mj.h(this, 3);
        this.S = new mj.h(this, 1);
        this.T = new mj.i(this, 2);
        this.U = new mj.i(this, 4);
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
        boolean z13;
        boolean z14;
        boolean z15;
        h1.n nVar;
        h1.n nVar2;
        h1.n nVar3;
        synchronized (this) {
            j10 = this.V;
            this.V = 0L;
        }
        zl.m1 m1Var = this.O;
        if ((47 & j10) != 0) {
            if ((j10 & 41) != 0) {
                if (m1Var != null) {
                    nVar3 = m1Var.K0;
                } else {
                    nVar3 = null;
                }
                k0(0, nVar3);
                if (nVar3 != null) {
                    z13 = nVar3.f15069b;
                    if ((j10 & 42) != 0) {
                        if (m1Var != null) {
                            nVar2 = m1Var.O0;
                        } else {
                            nVar2 = null;
                        }
                        k0(1, nVar2);
                        if (nVar2 != null) {
                            z14 = nVar2.f15069b;
                            if ((j10 & 44) != 0) {
                                if (m1Var != null) {
                                    nVar = m1Var.N0;
                                } else {
                                    nVar = null;
                                }
                                k0(2, nVar);
                                if (nVar != null) {
                                    z15 = nVar.f15069b;
                                    z10 = z15;
                                    boolean z16 = z14;
                                    z12 = z13;
                                    z11 = z16;
                                }
                            }
                            z15 = false;
                            z10 = z15;
                            boolean z162 = z14;
                            z12 = z13;
                            z11 = z162;
                        }
                    }
                    z14 = false;
                    if ((j10 & 44) != 0) {
                    }
                    z15 = false;
                    z10 = z15;
                    boolean z1622 = z14;
                    z12 = z13;
                    z11 = z1622;
                }
            }
            z13 = false;
            if ((j10 & 42) != 0) {
            }
            z14 = false;
            if ((j10 & 44) != 0) {
            }
            z15 = false;
            z10 = z15;
            boolean z16222 = z14;
            z12 = z13;
            z11 = z16222;
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
        }
        if ((32 & j10) != 0) {
            lj.b.v(this.E, this.T);
            lj.b.v(this.F, this.U);
            lj.b.u(this.M, this.S);
            lj.b.u(this.N, this.R);
        }
        if ((j10 & 41) != 0) {
            lj.b.w(this.G, z12, null, null);
        }
        if ((44 & j10) != 0) {
            SwipeRefreshLayout swipeRefreshLayout = this.M;
            Intrinsics.checkNotNullParameter(swipeRefreshLayout, "<this>");
            swipeRefreshLayout.setEnabled(z10);
            SwipeRefreshLayout swipeRefreshLayout2 = this.N;
            Intrinsics.checkNotNullParameter(swipeRefreshLayout2, "<this>");
            swipeRefreshLayout2.setEnabled(z10);
        }
        if ((j10 & 42) != 0) {
            SwipeRefreshLayout swipeRefreshLayout3 = this.M;
            Intrinsics.checkNotNullParameter(swipeRefreshLayout3, "<this>");
            swipeRefreshLayout3.setRefreshing(z11);
            SwipeRefreshLayout swipeRefreshLayout4 = this.N;
            Intrinsics.checkNotNullParameter(swipeRefreshLayout4, "<this>");
            swipeRefreshLayout4.setRefreshing(z11);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.V != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.V = 32L;
        }
        f0();
    }

    @Override // mj.h.a
    public final void d(int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 3) {
                zl.m1 m1Var = this.O;
                if (m1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    m1Var.P();
                    return;
                }
                return;
            }
            return;
        }
        zl.m1 m1Var2 = this.O;
        if (m1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            m1Var2.P();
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
                    this.V |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.V |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V |= 1;
        }
        return true;
    }

    @Override // mj.i.a
    public final void f(int i10, int i11) {
        boolean z10 = true;
        if (i10 != 2) {
            if (i10 == 4) {
                rk.d dVar = this.P;
                if (dVar == null) {
                    z10 = false;
                }
                if (z10) {
                    dVar.t(i11);
                    return;
                }
                return;
            }
            return;
        }
        rk.d dVar2 = this.P;
        if (dVar2 == null) {
            z10 = false;
        }
        if (z10) {
            dVar2.t(i11);
        }
    }

    @Override // ij.ew
    public final void n0(rk.d dVar) {
        this.P = dVar;
        synchronized (this) {
            this.V |= 16;
        }
        o(15);
        f0();
    }

    @Override // ij.ew
    public final void o0(zl.m1 m1Var) {
        this.O = m1Var;
        synchronized (this) {
            this.V |= 8;
        }
        o(111);
        f0();
    }
}
