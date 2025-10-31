package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutMediaBannerSeparateNormalWithPriceBindingImpl.java */
/* loaded from: classes2.dex */
public final class fr extends er implements c.a {
    public static final SparseIntArray N;

    @NonNull
    public final ConstraintLayout J;

    @NonNull
    public final TextView K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.left_edge, 9);
        sparseIntArray.put(R.id.right_edge, 10);
        sparseIntArray.put(R.id.main_container, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fr(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10, r11, r12);
        Object[] b02 = h1.v.b0(fVar, view, 12, null, N);
        TextView textView = (TextView) b02[8];
        TextView textView2 = (TextView) b02[4];
        ImageView imageView = (ImageView) b02[1];
        ImageView imageView2 = (ImageView) b02[2];
        TextView textView3 = (TextView) b02[7];
        PriceView priceView = (PriceView) b02[6];
        TextView textView4 = (TextView) b02[5];
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.J = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView5 = (TextView) b02[3];
        this.K = textView5;
        textView5.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        long j11 = 257 & j10;
        if (j11 != 0) {
            int h02 = h1.v.h0(null);
            int h03 = h1.v.h0(null);
            int h04 = h1.v.h0(null);
            int h05 = h1.v.h0(null);
            int h06 = h1.v.h0(null);
            i10 = j0.a.getColor(this.f15082e.getContext(), h02);
            i11 = j0.a.getColor(this.f15082e.getContext(), h03);
            i12 = j0.a.getColor(this.f15082e.getContext(), h04);
            i13 = j0.a.getColor(this.f15082e.getContext(), h05);
            i14 = j0.a.getColor(this.f15082e.getContext(), h06);
            z10 = true;
            z11 = true;
            z12 = true;
        } else {
            z10 = false;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            z11 = false;
            z12 = false;
        }
        long j12 = j10 & 260;
        long j13 = j10 & 264;
        if (j13 != 0) {
            z13 = h1.v.i0(Boolean.valueOf(!h1.v.i0(null)));
        } else {
            z13 = false;
        }
        long j14 = j10 & 272;
        if (j14 != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        long j15 = j10 & 320;
        long j16 = j10 & 384;
        if (j16 != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        if (j11 != 0) {
            i1.i.c(this.C, null);
            i1.i.c(this.D, null);
            this.D.setTextColor(i12);
            lj.b.w(this.D, z11, null, null);
            i1.i.c(this.K, null);
            this.K.setTextColor(i14);
            lj.b.w(this.K, z12, null, null);
            i1.i.c(this.G, null);
            this.G.setTextColor(i13);
            lj.b.w(this.G, z10, null, null);
            PriceView.a(this.H, Integer.valueOf(i10));
            PriceView.e(this.H, Integer.valueOf(i13), null, null);
            i1.i.c(this.I, null);
            this.I.setTextColor(i11);
        }
        if (j13 != 0) {
            lj.b.w(this.C, z13, null, null);
        }
        if (j12 != 0 && h1.v.f15074v >= 4) {
            this.E.setContentDescription(null);
        }
        if (j14 != 0) {
            lj.b.l(this.E, null, false, null, false, false, null);
            lj.b.w(this.E, z14, null, null);
        }
        if (j15 != 0 && h1.v.f15074v >= 4) {
            this.F.setContentDescription(null);
        }
        if (j16 != 0) {
            lj.b.l(this.F, null, false, null, false, false, null);
            lj.b.w(this.F, z15, null, null);
        }
        if ((j10 & 256) != 0) {
            this.J.setOnClickListener(this.L);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 256L;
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
