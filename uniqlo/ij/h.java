package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fastretailing.design.widget.HideViewLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: ActivityHomeBindingImpl.java */
/* loaded from: classes2.dex */
public final class h extends g {
    public static final v.f J;
    public static final SparseIntArray K;
    public long I;

    static {
        v.f fVar = new v.f(5);
        J = fVar;
        fVar.a(1, new int[]{2}, new int[]{R.layout.layout_bottom_navigation}, new String[]{"layout_bottom_navigation"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.main_container, 3);
        sparseIntArray.put(R.id.content, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h(@NonNull View view, h1.f fVar) {
        super(fVar, view, (FrameLayout) r0[4], (HideViewLayout) r0[0], (LinearLayout) r0[1], (cq) r0[2], (ConstraintLayout) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 5, J, K);
        this.I = -1L;
        this.D.setTag(null);
        this.E.setTag(null);
        cq cqVar = this.F;
        if (cqVar != null) {
            cqVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        rk.d dVar = this.H;
        if ((j10 & 6) != 0) {
            this.F.n0(dVar);
        }
        this.F.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            if (this.F.X()) {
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
        this.F.Z();
        f0();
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

    @Override // ij.g
    public final void n0(rk.d dVar) {
        this.H = dVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(207);
        f0();
    }
}
