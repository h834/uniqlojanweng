package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewSearchHistoryHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class px extends ox implements c.a {
    public static final SparseIntArray G;
    public final mj.c E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.history_header, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public px(@NonNull View view, h1.f fVar) {
        super(view, r3, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, G);
        ImageView imageView = (ImageView) b02[1];
        this.F = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.q qVar;
        int i10;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        dm.q qVar2 = this.D;
        long j11 = 7 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (qVar2 != null) {
                qVar = qVar2.D;
            } else {
                qVar = null;
            }
            k0(0, qVar);
            if (qVar != null) {
                i10 = qVar.f15072b;
            } else {
                i10 = 0;
            }
            if (i10 != 0) {
                z10 = true;
            }
        }
        if (j11 != 0) {
            this.C.setEnabled(z10);
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.E);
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
            this.F = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        dm.q qVar = this.D;
        if (qVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            qVar.f12073p.u0();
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
            this.F |= 1;
        }
        return true;
    }

    @Override // ij.ox
    public final void n0(dm.q qVar) {
        this.D = qVar;
        synchronized (this) {
            this.F |= 2;
        }
        o(211);
        f0();
    }
}
