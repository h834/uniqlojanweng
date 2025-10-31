package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: FragmentNewOnboardingGenderBindingImpl.java */
/* loaded from: classes2.dex */
public final class zm extends ym {
    public static final v.f J;
    public static final SparseIntArray K;
    public long I;

    static {
        v.f fVar = new v.f(7);
        J = fVar;
        fVar.a(1, new int[]{3}, new int[]{R.layout.layout_new_onboarding_header}, new String[]{"layout_new_onboarding_header"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.layout_callout_background, 2);
        sparseIntArray.put(R.id.root_scrollview, 4);
        sparseIntArray.put(R.id.recyclerView_gender, 5);
        sparseIntArray.put(R.id.iv_new_onboarding_header, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zm(@NonNull View view, h1.f fVar) {
        super(fVar, view, r5, r6, r7);
        Object[] b02 = h1.v.b0(fVar, view, 7, J, K);
        ir irVar = (ir) b02[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        RecyclerView recyclerView = (RecyclerView) b02[5];
        this.I = -1L;
        ir irVar2 = this.C;
        if (irVar2 != null) {
            irVar2.f15088s = this;
        }
        ((ConstraintLayout) b02[1]).setTag(null);
        this.D.setTag(null);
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
            this.C.n0(aVar);
        }
        if (j12 != 0) {
            this.C.o0(eVar);
        }
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            if (this.C.X()) {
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
        this.C.Z();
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

    @Override // ij.ym
    public final void n0(ol.a aVar) {
        this.F = aVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(140);
        f0();
    }

    @Override // ij.ym
    public final void o0(ol.e eVar) {
        this.G = eVar;
        synchronized (this) {
            this.I |= 4;
        }
        o(207);
        f0();
    }
}
