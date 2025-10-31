package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: FragmentNewOnboardingFashionTasteBindingImpl.java */
/* loaded from: classes2.dex */
public final class xm extends wm {
    public static final v.f J;
    public static final SparseIntArray K;
    public long I;

    static {
        v.f fVar = new v.f(4);
        J = fVar;
        fVar.a(1, new int[]{2}, new int[]{R.layout.layout_new_onboarding_header}, new String[]{"layout_new_onboarding_header"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.fashionTasteRecyclerView, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xm(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RecyclerView) r0[3], (ir) r0[2], (NestedScrollView) r0[0]);
        Object[] b02 = h1.v.b0(fVar, view, 4, J, K);
        this.I = -1L;
        ir irVar = this.D;
        if (irVar != null) {
            irVar.f15088s = this;
        }
        ((ConstraintLayout) b02[1]).setTag(null);
        this.E.setTag(null);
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
        ol.a aVar = this.F;
        ol.e eVar = this.G;
        long j11 = 10 & j10;
        long j12 = j10 & 12;
        if (j11 != 0) {
            this.D.n0(aVar);
        }
        if (j12 != 0) {
            this.D.o0(eVar);
        }
        this.D.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            if (this.D.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 8L;
        }
        this.D.Z();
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

    @Override // ij.wm
    public final void n0(ol.a aVar) {
        this.F = aVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(140);
        f0();
    }

    @Override // ij.wm
    public final void o0(ol.e eVar) {
        this.G = eVar;
        synchronized (this) {
            this.I |= 4;
        }
        o(207);
        f0();
    }
}
