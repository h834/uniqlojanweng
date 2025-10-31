package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellHomeMediaBannerVerticalPagerItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class t4 extends i9.w2 implements c.a {
    public static final SparseIntArray H;

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final ConstraintLayout D;
    public final mj.c E;
    public final mj.c F;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.imagePlaceHolder, 3);
        sparseIntArray.put(R.id.swipe_control, 4);
        sparseIntArray.put(R.id.view_pager, 5);
        sparseIntArray.put(R.id.indicator, 6);
        sparseIntArray.put(R.id.progress_bar, 7);
        sparseIntArray.put(R.id.indicator_panel, 8);
        sparseIntArray.put(R.id.back_button, 9);
        sparseIntArray.put(R.id.next_button, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t4(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ViewPager2) r0[5]);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, H);
        this.G = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[2];
        this.D = constraintLayout2;
        constraintLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new mj.c(this, 2);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        long j11 = 9 & j10;
        boolean z11 = false;
        if (j11 != 0) {
            z10 = h1.v.i0(null);
        } else {
            z10 = false;
        }
        long j12 = 12 & j10;
        if (j12 != 0) {
            z11 = h1.v.i0(null);
        }
        if ((j10 & 8) != 0) {
            this.C.setOnClickListener(this.F);
            this.D.setOnClickListener(this.E);
        }
        if (j11 != 0) {
            lj.b.w(this.C, z10, null, null);
        }
        if (j12 != 0) {
            lj.b.w(this.D, z11, null, null);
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
            this.G = 8L;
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
