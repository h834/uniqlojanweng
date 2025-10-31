package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutOnboardOldButtonPartBindingImpl.java */
/* loaded from: classes2.dex */
public final class pr extends or implements c.a {
    public static final SparseIntArray J;
    public final mj.c G;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.indicator, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pr(@NonNull View view, h1.f fVar) {
        super(fVar, view, (SmartTabLayout) r0[3], (Button) r0[1], (Button) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, J);
        this.I = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        this.H = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.n nVar;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        ol.s sVar = this.F;
        long j11 = 7 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (sVar != null) {
                nVar = sVar.f26680w;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
        }
        if ((j10 & 4) != 0) {
            this.D.setOnClickListener(this.G);
            this.E.setOnClickListener(this.H);
        }
        if (j11 != 0) {
            lj.b.w(this.E, z10, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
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
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                ol.s sVar = this.F;
                if (sVar != null) {
                    z10 = true;
                }
                if (z10) {
                    sVar.f26676r.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        ol.s sVar2 = this.F;
        if (sVar2 != null) {
            z10 = true;
        }
        if (z10) {
            sVar2.f26677s.c(an.o1.f1589a);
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

    @Override // ij.or
    public final void n0(ol.s sVar) {
        this.F = sVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(207);
        f0();
    }
}
