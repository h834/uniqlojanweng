package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellHomeMediaCarouselBindingImpl.java */
/* loaded from: classes2.dex */
public final class v4 extends u4 {
    public static final SparseIntArray F;

    @NonNull
    public final ConstraintLayout D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.imagePlaceHolder, 2);
        sparseIntArray.put(R.id.view_pager, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v4(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, F);
        SmartTabLayout smartTabLayout = (SmartTabLayout) b02[1];
        this.E = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.D = constraintLayout;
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
            j10 = this.E;
            this.E = 0L;
        }
        if ((j10 & 5) != 0) {
            z10 = h1.v.i0(Boolean.valueOf(!h1.v.i0(null)));
        } else {
            z10 = false;
        }
        long j12 = j10 & 6;
        float f10 = 0.0f;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(null);
            if (j12 != 0) {
                if (i02) {
                    j11 = 16;
                } else {
                    j11 = 8;
                }
                j10 |= j11;
            }
            if (i02) {
                f10 = 2.0f;
            }
        }
        if ((5 & j10) != 0) {
            lj.b.w(this.C, z10, null, null);
        }
        if ((j10 & 6) != 0 && h1.v.f15074v >= 21) {
            this.D.setElevation(f10);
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
            this.E = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
