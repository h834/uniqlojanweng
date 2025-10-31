package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.tabs.TabLayout;
import com.uniqlo.sg.catalogue.R;
import rj.a;

/* compiled from: FragmentChildCategoryBindingImpl.java */
/* loaded from: classes2.dex */
public final class rl extends ql {
    public static final SparseIntArray I;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.gender_tab, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rl(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TabLayout) r0[3], (ShimmerFrameLayout) r0[2], (ViewPager2) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, I);
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        a.b bVar;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        ak.d dVar = this.F;
        long j11 = j10 & 7;
        boolean z11 = false;
        if (j11 != 0) {
            if (dVar != null) {
                bVar = dVar.f29714f;
            } else {
                bVar = null;
            }
            k0(0, bVar);
            if (bVar != null) {
                z11 = bVar.f15069b;
            }
            z10 = !z11;
        } else {
            z10 = false;
        }
        if (j11 != 0) {
            lj.b.x(this.D, z11);
            lj.b.x(this.E, z10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 4L;
        }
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
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.ql
    public final void n0(ak.d dVar) {
        this.F = dVar;
        synchronized (this) {
            this.H |= 2;
        }
        o(211);
        f0();
    }
}
