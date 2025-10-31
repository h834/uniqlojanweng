package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellStoreSelectionLocationBindingImpl.java */
/* loaded from: classes2.dex */
public final class fh extends eh implements c.a {
    public static final SparseIntArray G;
    public final mj.c E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.location_description, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fh(@NonNull View view, h1.f fVar) {
        super(view, (Button) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, G);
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
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        if ((j10 & 2) != 0) {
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
            this.F = 2L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        um.z zVar = this.D;
        if (zVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (!zVar.I.f15069b) {
                zVar.f32760x.c(an.o1.f1589a);
            } else if (!zVar.H.f15069b) {
                zVar.f32759w.c(an.o1.f1589a);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.eh
    public final void n0(um.z zVar) {
        this.D = zVar;
        synchronized (this) {
            this.F |= 1;
        }
        o(207);
        f0();
    }
}
