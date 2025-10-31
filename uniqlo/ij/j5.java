package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellHomeRecommendationBindingImpl.java */
/* loaded from: classes2.dex */
public final class j5 extends i5 implements c.a {
    public static final SparseIntArray G;
    public final mj.c E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.product_border_top, 3);
        sparseIntArray.put(R.id.contentLayout, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j5(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1, r4);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, G);
        TextView textView = (TextView) b02[2];
        TextView textView2 = (TextView) b02[1];
        this.F = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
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
        long j11 = j10 & 24;
        if (j11 != 0) {
            z10 = true;
            if (j11 != 0) {
                j10 |= 64;
            }
        } else {
            z10 = false;
        }
        long j12 = 24 & j10;
        if (j12 != 0 && !z10) {
            throw null;
        }
        if ((16 & j10) != 0) {
            this.C.setOnClickListener(this.E);
        }
        if (j12 != 0) {
            lj.b.w(this.C, false, null, null);
        }
        if ((j10 & 18) != 0) {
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
