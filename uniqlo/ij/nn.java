package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import rj.a;

/* compiled from: FragmentProductBindingImpl.java */
/* loaded from: classes2.dex */
public final class nn extends mn {
    public static final v.f T;
    public static final SparseIntArray U;
    public final sr Q;
    public final ow R;
    public long S;

    static {
        v.f fVar = new v.f(14);
        T = fVar;
        fVar.a(0, new int[]{8}, new int[]{R.layout.view_iq_chat_button}, new String[]{"view_iq_chat_button"});
        fVar.a(1, new int[]{4, 6}, new int[]{R.layout.view_live_station_banner, R.layout.layout_pdp_ticker_bar}, new String[]{"view_live_station_banner", "layout_pdp_ticker_bar"});
        fVar.a(2, new int[]{5}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        fVar.a(3, new int[]{7}, new int[]{R.layout.view_product_top_images}, new String[]{"view_product_top_images"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 9);
        sparseIntArray.put(R.id.root_scroll_view, 10);
        sparseIntArray.put(R.id.top_banner_list, 11);
        sparseIntArray.put(R.id.content_list, 12);
        sparseIntArray.put(R.id.webView, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nn(@NonNull View view, h1.f fVar) {
        super(fVar, view, r4, r5, r6, r7, r8, r9, r10, r11, r15);
        Object[] b02 = h1.v.b0(fVar, view, 14, T, U);
        AppBarLayout appBarLayout = (AppBarLayout) b02[1];
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) b02[2];
        mw mwVar = (mw) b02[7];
        RecyclerView recyclerView = (RecyclerView) b02[12];
        jv jvVar = (jv) b02[8];
        ov ovVar = (ov) b02[4];
        NestedScrollView nestedScrollView = (NestedScrollView) b02[10];
        Toolbar toolbar = (Toolbar) b02[9];
        RecyclerView recyclerView2 = (RecyclerView) b02[11];
        this.S = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        mw mwVar2 = this.E;
        if (mwVar2 != null) {
            mwVar2.f15088s = this;
        }
        jv jvVar2 = this.G;
        if (jvVar2 != null) {
            jvVar2.f15088s = this;
        }
        ov ovVar2 = this.H;
        if (ovVar2 != null) {
            ovVar2.f15088s = this;
        }
        ((CoordinatorLayout) b02[0]).setTag(null);
        sr srVar = (sr) b02[6];
        this.Q = srVar;
        if (srVar != null) {
            srVar.f15088s = this;
        }
        ow owVar = (ow) b02[5];
        this.R = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        ((LinearLayout) b02[3]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        a.b bVar;
        synchronized (this) {
            j10 = this.S;
            this.S = 0L;
        }
        String str = this.M;
        zl.u uVar = this.N;
        zk.d dVar = this.O;
        wl.i1 i1Var = this.L;
        long j11 = 272 & j10;
        long j12 = 288 & j10;
        long j13 = 320 & j10;
        long j14 = 392 & j10;
        if (j14 != 0) {
            if (i1Var != null) {
                bVar = i1Var.f29714f;
            } else {
                bVar = null;
            }
            k0(3, bVar);
            if (bVar != null) {
                z10 = bVar.f15069b;
                if ((j10 & 384) != 0) {
                    this.E.o0(i1Var);
                    this.G.n0(i1Var);
                    this.Q.n0(i1Var);
                }
                if (j11 != 0) {
                    this.E.n0(str);
                }
                if (j12 != 0) {
                    this.H.n0(uVar);
                }
                if (j13 != 0) {
                    this.H.p0(dVar);
                }
                if (j14 != 0) {
                    this.R.n0(Boolean.valueOf(z10));
                }
                this.H.D();
                this.R.D();
                this.Q.D();
                this.E.D();
                this.G.D();
            }
        }
        z10 = false;
        if ((j10 & 384) != 0) {
        }
        if (j11 != 0) {
        }
        if (j12 != 0) {
        }
        if (j13 != 0) {
        }
        if (j14 != 0) {
        }
        this.H.D();
        this.R.D();
        this.Q.D();
        this.E.D();
        this.G.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.S != 0) {
                return true;
            }
            if (this.H.X() || this.R.X() || this.Q.X() || this.E.X() || this.G.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.S = 256L;
        }
        this.H.Z();
        this.R.Z();
        this.Q.Z();
        this.E.Z();
        this.G.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return false;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.S |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.S |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.S |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.S |= 1;
        }
        return true;
    }

    @Override // h1.v
    public final void j0(androidx.fragment.app.a1 a1Var) {
        super.j0(a1Var);
        this.H.j0(a1Var);
        this.R.j0(a1Var);
        this.Q.j0(a1Var);
        this.E.j0(a1Var);
        this.G.j0(a1Var);
    }

    @Override // ij.mn
    public final void n0(String str) {
        this.M = str;
        synchronized (this) {
            this.S |= 16;
        }
        o(67);
        f0();
    }

    @Override // ij.mn
    public final void o0(zl.u uVar) {
        this.N = uVar;
        synchronized (this) {
            this.S |= 32;
        }
        o(103);
        f0();
    }

    @Override // ij.mn
    public final void p0(zk.d dVar) {
        this.O = dVar;
        synchronized (this) {
            this.S |= 64;
        }
        o(112);
        f0();
    }

    @Override // ij.mn
    public final void q0(wl.i1 i1Var) {
        this.L = i1Var;
        synchronized (this) {
            this.S |= 128;
        }
        o(207);
        f0();
    }
}
