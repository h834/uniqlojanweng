package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: CellStoreSelectionSearchBindingImpl.java */
/* loaded from: classes2.dex */
public final class jh extends ih {
    public static final v.f F;
    public static final SparseIntArray G;
    public long E;

    static {
        v.f fVar = new v.f(3);
        F = fVar;
        fVar.a(0, new int[]{1}, new int[]{R.layout.view_store_selection_search}, new String[]{"view_store_selection_search"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.search_title, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jh(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1);
        Object[] b02 = h1.v.b0(fVar, view, 3, F, G);
        oy oyVar = (oy) b02[1];
        this.E = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        oy oyVar2 = this.C;
        if (oyVar2 != null) {
            oyVar2.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        um.z zVar = this.D;
        if ((j10 & 6) != 0) {
            this.C.n0(zVar);
        }
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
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
            this.E = 4L;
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
            this.E |= 1;
        }
        return true;
    }

    @Override // ij.ih
    public final void n0(um.z zVar) {
        this.D = zVar;
        synchronized (this) {
            this.E |= 2;
        }
        o(207);
        f0();
    }
}
