package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import rj.a;

/* compiled from: FragmentWithdrawalFromAppMembershipBindingImpl.java */
/* loaded from: classes2.dex */
public final class tp extends sp {
    public static final v.f I;
    public static final SparseIntArray J;
    public final ow G;
    public long H;

    static {
        v.f fVar = new v.f(6);
        I = fVar;
        fVar.a(0, new int[]{3}, new int[]{R.layout.view_withdrawal_from_app_membership}, new String[]{"view_withdrawal_from_app_membership"});
        fVar.a(1, new int[]{2}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 4);
        sparseIntArray.put(R.id.toolbar, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tp(@NonNull View view, h1.f fVar) {
        super(fVar, view, (Toolbar) r0[5], (dz) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 6, I, J);
        this.H = -1L;
        ((CoordinatorLayout) b02[0]).setTag(null);
        ((FrameLayout) b02[1]).setTag(null);
        ow owVar = (ow) b02[2];
        this.G = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        dz dzVar = this.D;
        if (dzVar != null) {
            dzVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        a.b bVar;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        pj.g gVar = this.E;
        long j11 = 13 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (gVar != null) {
                bVar = gVar.f29714f;
            } else {
                bVar = null;
            }
            k0(0, bVar);
            if (bVar != null) {
                z10 = bVar.f15069b;
            }
        }
        if (j11 != 0) {
            this.G.n0(Boolean.valueOf(z10));
        }
        if ((j10 & 12) != 0) {
            this.D.n0(gVar);
        }
        this.G.D();
        this.D.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            if (this.G.X() || this.D.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 8L;
        }
        this.G.Z();
        this.D.Z();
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
                this.H |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.sp
    public final void n0(pj.g gVar) {
        this.E = gVar;
        synchronized (this) {
            this.H |= 4;
        }
        o(211);
        f0();
    }
}
