package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellNextModelProductHeaderItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class k8 extends j8 {
    public static final SparseIntArray G;

    @NonNull
    public final ConstraintLayout E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.textView, 2);
        sparseIntArray.put(R.id.recycler_view, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k8(@NonNull View view, h1.f fVar) {
        super(view, r1, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, G);
        RecyclerView recyclerView = (RecyclerView) b02[3];
        this.F = -1L;
        ((LinearLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        long j11;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        Boolean bool = this.D;
        long j12 = j10 & 20;
        boolean z11 = false;
        if (j12 != 0) {
            if (bool == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (j12 != 0) {
                if (z10) {
                    j11 = 64;
                } else {
                    j11 = 32;
                }
                j10 |= j11;
            }
        } else {
            z10 = false;
        }
        long j13 = j10 & 20;
        if (j13 != 0 && !z10) {
            z11 = bool.booleanValue();
        }
        if (j13 != 0) {
            lj.b.w(this.E, z11, null, null);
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

    @Override // ij.j8
    public final void o0(Boolean bool) {
        this.D = bool;
        synchronized (this) {
            this.F |= 4;
        }
        o(209);
        f0();
    }

    @Override // ij.j8
    public final void n0(wl.i1 i1Var) {
    }
}
