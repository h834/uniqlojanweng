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

/* compiled from: LayoutMediaBannerWithDualPriceOriginalBindingImpl.java */
/* loaded from: classes2.dex */
public final class hr extends gr implements c.a {
    public static final SparseIntArray P;

    @NonNull
    public final ConstraintLayout K;

    @NonNull
    public final TextView L;
    public final mj.c M;
    public final mj.c N;
    public long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.container, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hr(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, (TextView) r14[9], (ImageView) r14[1], (ImageView) r14[2], (TextView) r14[7], (PriceView) r14[6], (TextView) r14[5], (TextView) r14[4]);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, P);
        TextView textView = (TextView) b02[8];
        this.O = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView2 = (TextView) b02[3];
        this.L = textView2;
        textView2.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.M = new mj.c(this, 1);
        this.N = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        boolean z10;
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
            j10 = this.O;
            this.O = 0L;
        }
        long j11 = j10 & 257;
        if (j11 != 0) {
            int h02 = h1.v.h0(null);
            int h03 = h1.v.h0(null);
            int h04 = h1.v.h0(null);
            int h05 = h1.v.h0(null);
            int h06 = h1.v.h0(null);
            if (j11 != 0) {
                j10 |= 512;
            }
            i10 = j0.a.getColor(this.f15082e.getContext(), h02);
            i11 = j0.a.getColor(this.f15082e.getContext(), h03);
            i12 = j0.a.getColor(this.f15082e.getContext(), h04);
            i13 = j0.a.getColor(this.f15082e.getContext(), h05);
            i14 = j0.a.getColor(this.f15082e.getContext(), h06);
            z10 = true;
            z11 = true;
            z12 = true;
        } else {
            i10 = 0;
            z10 = false;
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
        long j17 = 257 & j10;
        if (j13 != 0) {
            this.C.setEnabled(z13);
            i1.j.b(this.C, this.N, z13);
            lj.b.w(this.C, z13, null, null);
        }
        if (j17 != 0) {
            i1.i.c(this.C, null);
            i1.i.c(this.D, null);
            this.D.setTextColor(i12);
            lj.b.w(this.D, z11, null, null);
            i1.i.c(this.L, null);
            this.L.setTextColor(i14);
            lj.b.w(this.L, z10, null, null);
            i1.i.c(this.G, null);
            this.G.setTextColor(i13);
            lj.b.w(this.G, z12, null, null);
            PriceView.a(this.H, Integer.valueOf(i10));
            PriceView.e(this.H, Integer.valueOf(i13), null, null);
            i1.i.c(this.I, null);
            this.I.setTextColor(i11);
            lj.b.w(this.I, false, null, null);
            i1.i.c(this.J, null);
            this.J.setTextColor(i11);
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
            this.K.setOnClickListener(this.M);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.O != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.O = 256L;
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
