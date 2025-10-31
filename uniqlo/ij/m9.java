package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductCollectionItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class m9 extends l9 {
    public static final SparseIntArray G;

    @NonNull
    public final ConstraintLayout E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.recycler_view, 1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m9(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RecyclerView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, G);
        this.F = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        boolean z10;
        long j11;
        int i10;
        long j12;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        Boolean bool = this.D;
        long j13 = j10 & 18;
        if (j13 != 0) {
            boolean i02 = h1.v.i0(null);
            if (j13 != 0) {
                if (i02) {
                    j12 = 64;
                } else {
                    j12 = 32;
                }
                j10 |= j12;
            }
            Resources resources = this.E.getResources();
            if (i02) {
                i10 = R.dimen.no_space;
            } else {
                i10 = R.dimen.l_spacing;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
        }
        long j14 = j10 & 24;
        boolean z11 = false;
        if (j14 != 0) {
            if (bool == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (j14 != 0) {
                if (z10) {
                    j11 = 256;
                } else {
                    j11 = 128;
                }
                j10 |= j11;
            }
        } else {
            z10 = false;
        }
        long j15 = 24 & j10;
        if (j15 != 0 && !z10) {
            z11 = bool.booleanValue();
        }
        if ((j10 & 18) != 0) {
            i1.j.e(this.E, f10);
        }
        if (j15 != 0) {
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

    @Override // ij.l9
    public final void o0(Boolean bool) {
        this.D = bool;
        synchronized (this) {
            this.F |= 8;
        }
        o(209);
        f0();
    }

    @Override // ij.l9
    public final void n0() {
    }

    @Override // ij.l9
    public final void p0(wl.i1 i1Var) {
    }
}
