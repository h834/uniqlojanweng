package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import mj.c;
import rj.a;

/* compiled from: FragmentHomeBindingImpl.java */
/* loaded from: classes2.dex */
public final class dm extends cm implements c.a {
    public static final v.f T;
    public static final SparseIntArray U;
    public final ow Q;
    public final mj.c R;
    public long S;

    static {
        v.f fVar = new v.f(13);
        T = fVar;
        fVar.a(0, new int[]{9, 10}, new int[]{R.layout.layout_home_spinner_gender_tutorial, R.layout.view_iq_chat_button}, new String[]{"layout_home_spinner_gender_tutorial", "view_iq_chat_button"});
        fVar.a(1, new int[]{6}, new int[]{R.layout.view_live_station_banner}, new String[]{"view_live_station_banner"});
        fVar.a(2, new int[]{8}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        fVar.a(3, new int[]{7}, new int[]{R.layout.view_app_toolbar}, new String[]{"view_app_toolbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(R.id.home_view_pager, 11);
        sparseIntArray.put(R.id.gender_tab, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dm(@NonNull View view, h1.f fVar) {
        super(fVar, view, (gu) r15[7], (FrameLayout) r15[2], (CoordinatorLayout) r15[0], (TabLayout) r15[12], (FrameLayout) r15[5], (qq) r15[9], (ViewPager2) r15[11], (jv) r15[10], (ov) r15[6], (RecyclerView) r15[4]);
        Object[] b02 = h1.v.b0(fVar, view, 13, T, U);
        this.S = -1L;
        gu guVar = this.C;
        if (guVar != null) {
            guVar.f15088s = this;
        }
        this.D.setTag(null);
        this.E.setTag(null);
        this.G.setTag(null);
        qq qqVar = this.H;
        if (qqVar != null) {
            qqVar.f15088s = this;
        }
        jv jvVar = this.J;
        if (jvVar != null) {
            jvVar.f15088s = this;
        }
        ov ovVar = this.K;
        if (ovVar != null) {
            ovVar.f15088s = this;
        }
        ((RelativeLayout) b02[1]).setTag(null);
        ow owVar = (ow) b02[8];
        this.Q = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        ((LinearLayout) b02[3]).setTag(null);
        this.L.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.R = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        h1.n nVar;
        a.b bVar;
        synchronized (this) {
            j10 = this.S;
            this.S = 0L;
        }
        zl.u uVar = this.N;
        zk.d dVar = this.O;
        rk.u0 u0Var = this.M;
        long j11 = 576 & j10;
        long j12 = 640 & j10;
        if ((773 & j10) != 0) {
            if ((j10 & 769) != 0) {
                if (u0Var != null) {
                    bVar = u0Var.f29714f;
                } else {
                    bVar = null;
                }
                k0(0, bVar);
                if (bVar != null) {
                    z10 = bVar.f15069b;
                    if ((j10 & 772) != 0) {
                        if (u0Var != null) {
                            nVar = u0Var.f29841m0;
                        } else {
                            nVar = null;
                        }
                        k0(2, nVar);
                        if (nVar != null) {
                            z11 = nVar.f15069b;
                        }
                    }
                    z11 = false;
                }
            }
            z10 = false;
            if ((j10 & 772) != 0) {
            }
            z11 = false;
        } else {
            z10 = false;
            z11 = false;
        }
        if ((512 & j10) != 0) {
            this.C.n0(this.R);
            lj.b.w(this.G, false, null, null);
        }
        if ((768 & j10) != 0) {
            this.C.o0(u0Var);
            this.J.n0(u0Var);
        }
        if (j12 != 0) {
            this.K.p0(dVar);
        }
        if (j11 != 0) {
            this.K.n0(uVar);
        }
        if ((769 & j10) != 0) {
            this.Q.n0(Boolean.valueOf(z10));
        }
        if ((j10 & 772) != 0) {
            lj.b.w(this.L, z11, null, null);
        }
        this.K.D();
        this.C.D();
        this.Q.D();
        this.H.D();
        this.J.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.S != 0) {
                return true;
            }
            if (this.K.X() || this.C.X() || this.Q.X() || this.H.X() || this.J.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.S = 512L;
        }
        this.K.Z();
        this.C.Z();
        this.Q.Z();
        this.H.Z();
        this.J.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        rk.u0 u0Var = this.M;
        if (u0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            u0Var.Q.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return false;
                            }
                            if (i11 != 0) {
                                return false;
                            }
                            synchronized (this) {
                                this.S |= 32;
                            }
                            return true;
                        }
                        if (i11 != 0) {
                            return false;
                        }
                        synchronized (this) {
                            this.S |= 16;
                        }
                        return true;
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

    @Override // ij.cm
    public final void n0(zl.u uVar) {
        this.N = uVar;
        synchronized (this) {
            this.S |= 64;
        }
        o(103);
        f0();
    }

    @Override // ij.cm
    public final void o0(zk.d dVar) {
        this.O = dVar;
        synchronized (this) {
            this.S |= 128;
        }
        o(112);
        f0();
    }

    @Override // ij.cm
    public final void p0(rk.u0 u0Var) {
        this.M = u0Var;
        synchronized (this) {
            this.S |= 256;
        }
        o(211);
        f0();
    }
}
