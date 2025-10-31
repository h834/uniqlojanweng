package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.jvm.internal.Intrinsics;
import mj.h;
import mj.i;

/* compiled from: FragmentSearchContentsBindingImpl.java */
/* loaded from: classes2.dex */
public final class jo extends io implements h.a, i.a {

    /* renamed from: b0, reason: collision with root package name */
    public static final v.f f17030b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f17031c0;

    @NonNull
    public final CollapsingToolbarLayout X;
    public final mj.h Y;
    public final mj.i Z;

    /* renamed from: a0, reason: collision with root package name */
    public long f17032a0;

    static {
        v.f fVar = new v.f(23);
        f17030b0 = fVar;
        fVar.a(0, new int[]{11}, new int[]{R.layout.view_search_history}, new String[]{"view_search_history"});
        fVar.a(2, new int[]{8}, new int[]{R.layout.view_product_list_store_inventory}, new String[]{"view_product_list_store_inventory"});
        fVar.a(3, new int[]{9, 10}, new int[]{R.layout.view_product_list_filter, R.layout.view_product_list_sort}, new String[]{"view_product_list_filter", "view_product_list_sort"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f17031c0 = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 12);
        sparseIntArray.put(R.id.rootView, 13);
        sparseIntArray.put(R.id.filterPopupBg, 14);
        sparseIntArray.put(R.id.topShadow, 15);
        sparseIntArray.put(R.id.frameLayout, 16);
        sparseIntArray.put(R.id.view1, 17);
        sparseIntArray.put(R.id.tab, 18);
        sparseIntArray.put(R.id.view2, 19);
        sparseIntArray.put(R.id.view_pager, 20);
        sparseIntArray.put(R.id.sortPopupBg, 21);
        sparseIntArray.put(R.id.sortFrameLayout, 22);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jo(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r16, r16, r16, r16, r17, r18, (ViewPager) r20[20]);
        Object[] b02 = h1.v.b0(fVar, view, 23, f17030b0, f17031c0);
        LinearLayout linearLayout = (LinearLayout) b02[2];
        LinearLayout linearLayout2 = (LinearLayout) b02[14];
        FrameLayout frameLayout = (FrameLayout) b02[16];
        mx mxVar = (mx) b02[11];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[6];
        gw gwVar = (gw) b02[9];
        kw kwVar = (kw) b02[8];
        iw iwVar = (iw) b02[10];
        RecyclerView recyclerView = (RecyclerView) b02[5];
        LinearLayout linearLayout3 = (LinearLayout) b02[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[13];
        FrameLayout frameLayout2 = (FrameLayout) b02[22];
        FrameLayout frameLayout3 = (FrameLayout) b02[21];
        RecyclerView recyclerView2 = (RecyclerView) b02[7];
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) b02[4];
        TabLayout tabLayout = (TabLayout) b02[18];
        this.f17032a0 = -1L;
        this.C.setTag(null);
        mx mxVar2 = this.F;
        if (mxVar2 != null) {
            mxVar2.f15088s = this;
        }
        this.G.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) b02[1];
        this.X = collapsingToolbarLayout;
        collapsingToolbarLayout.setTag(null);
        gw gwVar2 = this.H;
        if (gwVar2 != null) {
            gwVar2.f15088s = this;
        }
        kw kwVar2 = this.I;
        if (kwVar2 != null) {
            kwVar2.f15088s = this;
        }
        iw iwVar2 = this.J;
        if (iwVar2 != null) {
            iwVar2.f15088s = this;
        }
        this.K.setTag(null);
        this.L.setTag(null);
        this.P.setTag(null);
        this.Q.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.Y = new mj.h(this, 1);
        this.Z = new mj.i(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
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
        boolean z16;
        Integer num;
        h1.n nVar;
        h1.n nVar2;
        h1.n nVar3;
        h1.n nVar4;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.f17032a0;
            this.f17032a0 = 0L;
        }
        dm.q qVar = this.T;
        zl.n nVar5 = this.U;
        rk.d dVar = this.V;
        long j13 = j10 & 2434;
        boolean z17 = false;
        if (j13 != 0) {
            if (qVar != null) {
                nVar4 = qVar.B;
            } else {
                nVar4 = null;
            }
            k0(7, nVar4);
            if (nVar4 != null) {
                z10 = nVar4.f15069b;
            } else {
                z10 = false;
            }
            if (j13 != 0) {
                if (z10) {
                    j11 = j10 | 8192;
                    j12 = 32768;
                } else {
                    j11 = j10 | 4096;
                    j12 = 16384;
                }
                j10 = j11 | j12;
            }
            if ((j10 & 2432) != 0) {
                z11 = !z10;
            } else {
                z11 = false;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        if ((j10 & 2632) != 0) {
            if ((j10 & 2568) != 0) {
                if (nVar5 != null) {
                    nVar3 = nVar5.O0;
                } else {
                    nVar3 = null;
                }
                k0(3, nVar3);
                if (nVar3 != null) {
                    z12 = nVar3.f15069b;
                    if ((j10 & 2624) != 0) {
                        if (nVar5 != null) {
                            nVar2 = nVar5.N0;
                        } else {
                            nVar2 = null;
                        }
                        k0(6, nVar2);
                        if (nVar2 != null) {
                            z13 = nVar2.f15069b;
                        }
                    }
                    z13 = false;
                }
            }
            z12 = false;
            if ((j10 & 2624) != 0) {
            }
            z13 = false;
        } else {
            z12 = false;
            z13 = false;
        }
        long j14 = 3072 & j10;
        if ((j10 & 40960) != 0) {
            if (qVar != null) {
                nVar = qVar.C;
            } else {
                nVar = null;
            }
            k0(1, nVar);
            if (nVar != null) {
                z14 = nVar.f15069b;
            } else {
                z14 = false;
            }
            if ((8192 & j10) != 0) {
                z15 = !z14;
            } else {
                z15 = false;
            }
        } else {
            z14 = false;
            z15 = false;
        }
        long j15 = 2434 & j10;
        if (j15 != 0) {
            if (!z10) {
                z15 = false;
            }
            if (z10) {
                z17 = z14;
            }
            z16 = z17;
        } else {
            z16 = false;
            z15 = false;
        }
        if (j14 != 0) {
            this.F.n0(dVar);
        }
        if (j15 != 0) {
            num = null;
            lj.b.w(this.G, z16, null, null);
            lj.b.w(this.P, z15, null, null);
        } else {
            num = null;
        }
        if ((2432 & j10) != 0) {
            lj.b.w(this.X, z11, num, num);
        }
        if ((2560 & j10) != 0) {
            this.H.n0(nVar5);
            this.I.n0(nVar5);
            this.J.n0(nVar5);
        }
        if ((2048 & j10) != 0) {
            lj.b.v(this.K, this.Z);
            lj.b.u(this.Q, this.Y);
        }
        if ((j10 & 2624) != 0) {
            SwipeRefreshLayout swipeRefreshLayout = this.Q;
            Intrinsics.checkNotNullParameter(swipeRefreshLayout, "<this>");
            swipeRefreshLayout.setEnabled(z13);
        }
        if ((j10 & 2568) != 0) {
            SwipeRefreshLayout swipeRefreshLayout2 = this.Q;
            Intrinsics.checkNotNullParameter(swipeRefreshLayout2, "<this>");
            swipeRefreshLayout2.setRefreshing(z12);
        }
        this.I.D();
        this.H.D();
        this.J.D();
        this.F.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.f17032a0 != 0) {
                return true;
            }
            if (this.I.X() || this.H.X() || this.J.X() || this.F.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.f17032a0 = 2048L;
        }
        this.I.Z();
        this.H.Z();
        this.J.Z();
        this.F.Z();
        f0();
    }

    @Override // mj.h.a
    public final void d(int i10) {
        boolean z10;
        zl.n nVar = this.U;
        if (nVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            nVar.P();
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        switch (i10) {
            case 0:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17032a0 |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17032a0 |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17032a0 |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17032a0 |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17032a0 |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17032a0 |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17032a0 |= 64;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f17032a0 |= 128;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // mj.i.a
    public final void f(int i10, int i11) {
        boolean z10;
        rk.d dVar = this.V;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.t(i11);
        }
    }

    @Override // ij.io
    public final void n0(rk.d dVar) {
        this.V = dVar;
        synchronized (this) {
            this.f17032a0 |= 1024;
        }
        o(15);
        f0();
    }

    @Override // ij.io
    public final void o0(zl.n nVar) {
        this.U = nVar;
        synchronized (this) {
            this.f17032a0 |= 512;
        }
        o(111);
        f0();
    }

    @Override // ij.io
    public final void p0(dm.q qVar) {
        this.T = qVar;
        synchronized (this) {
            this.f17032a0 |= 256;
        }
        o(211);
        f0();
    }
}
