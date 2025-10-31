package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LayoutNewOnboardingHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class jr extends ir {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.iv_new_onboarding_header, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jr(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], (TextView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, H);
        this.G = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        int i11;
        h1.n nVar;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        ol.a aVar = this.E;
        ol.e eVar = this.F;
        long j11 = 10 & j10;
        boolean z10 = false;
        if (j11 != 0 && aVar != null) {
            i11 = aVar.getOption();
            i10 = aVar.getMessage();
        } else {
            i10 = 0;
            i11 = 0;
        }
        long j12 = j10 & 13;
        if (j12 != 0) {
            if (eVar != null) {
                nVar = eVar.A;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
            z10 = !z10;
        }
        if (j11 != 0) {
            this.C.setText(i10);
            this.D.setText(i11);
        }
        if (j12 != 0) {
            lj.b.w(this.D, z10, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 8L;
        }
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
            this.G |= 1;
        }
        return true;
    }

    @Override // ij.ir
    public final void n0(ol.a aVar) {
        this.E = aVar;
        synchronized (this) {
            this.G |= 2;
        }
        o(140);
        f0();
    }

    @Override // ij.ir
    public final void o0(ol.e eVar) {
        this.F = eVar;
        synchronized (this) {
            this.G |= 4;
        }
        o(207);
        f0();
    }
}
