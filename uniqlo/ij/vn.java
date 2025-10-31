package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: FragmentProductListTabBindingImpl.java */
/* loaded from: classes2.dex */
public final class vn extends un {
    public static final v.f M;
    public static final SparseIntArray N;
    public long L;

    static {
        v.f fVar = new v.f(10);
        M = fVar;
        fVar.a(0, new int[]{2}, new int[]{R.layout.view_live_station_banner}, new String[]{"view_live_station_banner"});
        fVar.a(1, new int[]{3}, new int[]{R.layout.view_iq_chat_button}, new String[]{"view_iq_chat_button"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.top_app_bar, 4);
        sparseIntArray.put(R.id.toolbar, 5);
        sparseIntArray.put(R.id.app_bar, 6);
        sparseIntArray.put(R.id.collapsing_toolbar, 7);
        sparseIntArray.put(R.id.tab, 8);
        sparseIntArray.put(R.id.view_pager, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vn(@NonNull View view, h1.f fVar) {
        super(fVar, view, r5, r6, r7, r8, (ViewPager) r0[9]);
        Object[] b02 = h1.v.b0(fVar, view, 10, M, N);
        jv jvVar = (jv) b02[3];
        ov ovVar = (ov) b02[2];
        TabLayout tabLayout = (TabLayout) b02[8];
        Toolbar toolbar = (Toolbar) b02[5];
        this.L = -1L;
        jv jvVar2 = this.C;
        if (jvVar2 != null) {
            jvVar2.f15088s = this;
        }
        ov ovVar2 = this.D;
        if (ovVar2 != null) {
            ovVar2.f15088s = this;
        }
        ((RelativeLayout) b02[0]).setTag(null);
        ((CoordinatorLayout) b02[1]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        zl.u uVar = this.I;
        zk.d dVar = this.J;
        zl.k3 k3Var = this.H;
        long j11 = 36 & j10;
        long j12 = 40 & j10;
        if ((j10 & 48) != 0) {
            this.C.n0(k3Var);
        }
        if (j11 != 0) {
            this.D.n0(uVar);
        }
        if (j12 != 0) {
            this.D.p0(dVar);
        }
        this.D.D();
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            if (this.D.X() || this.C.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 32L;
        }
        this.D.Z();
        this.C.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    @Override // ij.un
    public final void n0(zl.u uVar) {
        this.I = uVar;
        synchronized (this) {
            this.L |= 4;
        }
        o(103);
        f0();
    }

    @Override // ij.un
    public final void o0(zk.d dVar) {
        this.J = dVar;
        synchronized (this) {
            this.L |= 8;
        }
        o(112);
        f0();
    }

    @Override // ij.un
    public final void p0(zl.k3 k3Var) {
        this.H = k3Var;
        synchronized (this) {
            this.L |= 16;
        }
        o(207);
        f0();
    }
}
