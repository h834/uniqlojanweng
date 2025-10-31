package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import mj.g;

/* compiled from: ActivityOnboardingBindingImpl.java */
/* loaded from: classes2.dex */
public final class l extends k implements g.a {
    public static final v.f I;
    public final mj.g G;
    public long H;

    static {
        v.f fVar = new v.f(4);
        I = fVar;
        fVar.a(0, new int[]{2, 3}, new int[]{R.layout.layout_onboard_old_button_part, R.layout.layout_onboard_new_button_part}, new String[]{"layout_onboard_old_button_part", "layout_onboard_new_button_part"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l(@NonNull View view, h1.f fVar) {
        super(fVar, view, (mr) r0[3], (or) r0[2], (ViewPager) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, I, null);
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        mr mrVar = this.C;
        if (mrVar != null) {
            mrVar.f15088s = this;
        }
        or orVar = this.D;
        if (orVar != null) {
            orVar.f15088s = this;
        }
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.g(this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        ol.s sVar = this.F;
        if ((12 & j10) != 0) {
            this.C.n0(sVar);
            this.D.n0(sVar);
        }
        if ((j10 & 8) != 0) {
            lj.b.t(this.E, this.G);
        }
        this.D.D();
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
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
            this.H = 8L;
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

    @Override // ij.k
    public final void n0(ol.s sVar) {
        this.F = sVar;
        synchronized (this) {
            this.H |= 4;
        }
        o(207);
        f0();
    }
}
