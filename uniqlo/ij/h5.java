package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellHomeRecentlyViewedBindingImpl.java */
/* loaded from: classes2.dex */
public final class h5 extends g5 implements c.a {
    public static final SparseIntArray F;
    public final mj.c D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.title, 2);
        sparseIntArray.put(R.id.contentLayout, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h5(@NonNull View view, h1.f fVar) {
        super(view, r3, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, F);
        TextView textView = (TextView) b02[1];
        this.E = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.D = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        long j11 = 24 & j10;
        if (j11 != 0) {
            z10 = h1.v.i0(null);
        } else {
            z10 = false;
        }
        if ((j10 & 16) != 0) {
            this.C.setOnClickListener(this.D);
        }
        if (j11 != 0) {
            lj.b.w(this.C, z10, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.E = 16L;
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
