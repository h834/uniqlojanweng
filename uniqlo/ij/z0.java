package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellCategoryBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class z0 extends y0 {
    public static final SparseIntArray H;

    @NonNull
    public final ConstraintLayout F;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.recycler_view, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z0(@NonNull View view, h1.f fVar) {
        super(fVar, view, (LinearLayout) r0[0], (RecyclerView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, H);
        this.G = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.F = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        Integer num = this.E;
        long j11 = j10 & 3;
        boolean z10 = false;
        if (j11 != 0 && h1.v.h0(num) > 0) {
            z10 = true;
        }
        if (j11 != 0) {
            lj.b.w(this.F, z10, null, null);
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
            this.G = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.y0
    public final void n0(Integer num) {
        this.E = num;
        synchronized (this) {
            this.G |= 1;
        }
        o(11);
        f0();
    }
}
