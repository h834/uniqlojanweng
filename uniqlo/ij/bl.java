package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import mj.c;
import rj.a;

/* compiled from: FragmentAccountLogoutBindingImpl.java */
/* loaded from: classes2.dex */
public final class bl extends al implements c.a {
    public static final v.f J;
    public static final SparseIntArray K;
    public final ow G;
    public final mj.c H;
    public long I;

    static {
        v.f fVar = new v.f(9);
        J = fVar;
        fVar.a(1, new int[]{3}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 4);
        sparseIntArray.put(R.id.toolbar, 5);
        sparseIntArray.put(R.id.user_benefit_image, 6);
        sparseIntArray.put(R.id.logout_confirmation_text, 7);
        sparseIntArray.put(R.id.disconnect_online_member_info_text, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bl(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1, r2);
        Object[] b02 = h1.v.b0(fVar, view, 9, J, K);
        Button button = (Button) b02[2];
        Toolbar toolbar = (Toolbar) b02[5];
        this.I = -1L;
        this.C.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        ((FrameLayout) b02[1]).setTag(null);
        ow owVar = (ow) b02[3];
        this.G = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        a.b bVar;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        sj.f fVar = this.E;
        long j11 = 7 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (fVar != null) {
                bVar = fVar.f29714f;
            } else {
                bVar = null;
            }
            k0(0, bVar);
            if (bVar != null) {
                z10 = bVar.f15069b;
            }
        }
        if ((j10 & 4) != 0) {
            lj.b.a(this.H, this.C);
        }
        if (j11 != 0) {
            this.G.n0(Boolean.valueOf(z10));
        }
        this.G.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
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
            this.I = 4L;
        }
        this.G.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        sj.f fVar = this.E;
        if (fVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            fVar.H = true;
            boolean e12 = fVar.f30849q.e1();
            il.a aVar = fVar.f30848p;
            if (e12) {
                if (fVar.f30851s.f14693a.s()) {
                    fVar.C.c(an.o1.f1589a);
                } else {
                    aVar.U0();
                }
            } else {
                aVar.U0();
            }
            hj.j.t(fVar.f30850r, "membership", "click_button", "logout", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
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
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.al
    public final void n0(sj.f fVar) {
        this.E = fVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(211);
        f0();
    }
}
