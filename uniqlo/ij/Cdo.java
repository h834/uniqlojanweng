package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import rj.a;

/* compiled from: FragmentRegionSettingBindingImpl.java */
/* renamed from: ij.do, reason: invalid class name */
/* loaded from: classes2.dex */
public final class Cdo extends co {
    public static final v.f I;
    public static final SparseIntArray J;
    public final ow G;
    public long H;

    static {
        v.f fVar = new v.f(7);
        I = fVar;
        fVar.a(1, new int[]{2}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.appBar, 3);
        sparseIntArray.put(R.id.collapsingToolbar, 4);
        sparseIntArray.put(R.id.toolbar, 5);
        sparseIntArray.put(R.id.list, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Cdo(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RecyclerView) r0[6], (Toolbar) r0[5]);
        Object[] b02 = h1.v.b0(fVar, view, 7, I, J);
        this.H = -1L;
        ((CoordinatorLayout) b02[0]).setTag(null);
        ((ConstraintLayout) b02[1]).setTag(null);
        ow owVar = (ow) b02[2];
        this.G = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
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
        fm.d dVar = this.E;
        long j11 = j10 & 7;
        boolean z10 = false;
        if (j11 != 0) {
            if (dVar != null) {
                bVar = dVar.f29714f;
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
        this.G.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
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
            this.H = 4L;
        }
        this.G.Z();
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
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.co
    public final void n0(fm.d dVar) {
        this.E = dVar;
        synchronized (this) {
            this.H |= 2;
        }
        o(207);
        f0();
    }
}
