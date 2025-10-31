package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutMediaBannerSeparateNormalBindingImpl.java */
/* loaded from: classes2.dex */
public final class dr extends cr implements c.a {
    public static final SparseIntArray M;

    @NonNull
    public final ConstraintLayout I;

    @NonNull
    public final TextView J;
    public final mj.c K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.left_edge, 8);
        sparseIntArray.put(R.id.right_edge, 9);
        sparseIntArray.put(R.id.main_container, 10);
        sparseIntArray.put(R.id.descriptionContainer, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dr(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10, (TextView) r0[5]);
        Object[] b02 = h1.v.b0(fVar, view, 12, null, M);
        TextView textView = (TextView) b02[7];
        TextView textView2 = (TextView) b02[4];
        TextView textView3 = (TextView) b02[6];
        ImageView imageView = (ImageView) b02[1];
        ImageView imageView2 = (ImageView) b02[2];
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView4 = (TextView) b02[3];
        this.J = textView4;
        textView4.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        long j11 = j10 & 257;
        if (j11 != 0) {
            int h02 = h1.v.h0(null);
            int h03 = h1.v.h0(null);
            int h04 = h1.v.h0(null);
            if (j11 != 0) {
                j10 |= 512;
            }
            i10 = j0.a.getColor(this.f15082e.getContext(), h02);
            i11 = j0.a.getColor(this.f15082e.getContext(), h03);
            i12 = j0.a.getColor(this.f15082e.getContext(), h04);
            z10 = true;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z10 = false;
        }
        long j12 = 260 & j10;
        long j13 = 264 & j10;
        if (j13 != 0) {
            z11 = h1.v.i0(Boolean.valueOf(!h1.v.i0(null)));
        } else {
            z11 = false;
        }
        long j14 = j10 & 272;
        if (j14 != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        long j15 = j10 & 320;
        long j16 = j10 & 384;
        if (j16 != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if ((257 & j10) != 0) {
            i1.i.c(this.C, null);
            i1.i.c(this.D, null);
            this.D.setTextColor(i11);
            lj.b.w(this.D, z10, null, null);
            i1.i.c(this.E, null);
            this.E.setTextColor(i10);
            this.E.setVisibility(0);
            i1.i.c(this.J, null);
            this.J.setTextColor(i12);
            lj.b.w(this.J, z10, null, null);
            i1.i.c(this.H, null);
            this.H.setTextColor(i10);
        }
        if (j13 != 0) {
            lj.b.w(this.C, z11, null, null);
        }
        if (j12 != 0 && h1.v.f15074v >= 4) {
            this.F.setContentDescription(null);
        }
        if (j14 != 0) {
            lj.b.l(this.F, null, false, null, false, false, null);
            lj.b.w(this.F, z12, null, null);
        }
        if (j15 != 0 && h1.v.f15074v >= 4) {
            this.G.setContentDescription(null);
        }
        if (j16 != 0) {
            lj.b.l(this.G, null, false, null, false, false, null);
            lj.b.w(this.G, z13, null, null);
        }
        if ((j10 & 256) != 0) {
            this.I.setOnClickListener(this.K);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 256L;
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
