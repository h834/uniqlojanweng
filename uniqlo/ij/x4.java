package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellHomeNewRecommendationBindingImpl.java */
/* loaded from: classes2.dex */
public final class x4 extends w4 implements c.a {
    public static final SparseIntArray G;
    public final mj.c E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.contentLayout, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x4(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[2], (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, G);
        this.F = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        long j11 = 20 & j10;
        long j12 = 24 & j10;
        if (j12 != 0) {
            z10 = h1.v.i0(null);
        } else {
            z10 = false;
        }
        if ((j10 & 16) != 0) {
            this.C.setOnClickListener(this.E);
        }
        if (j12 != 0) {
            lj.b.w(this.C, z10, null, null);
        }
        if (j11 != 0) {
            i1.i.c(this.D, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.F != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.F = 16L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
