package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutMediaBannerNormalBindingImpl.java */
/* loaded from: classes2.dex */
public final class zq extends yq implements c.a {

    @NonNull
    public final ConstraintLayout J;

    @NonNull
    public final TextView K;
    public final mj.c L;
    public final mj.c M;
    public long N;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zq(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r13[7], (TextView) r13[4], (TextView) r13[8], (TextView) r13[6], (ImageView) r13[1], (ImageView) r13[2], (TextView) r13[5]);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, null);
        this.N = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.J = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) b02[3];
        this.K = textView;
        textView.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        this.M = new mj.c(this, 2);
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
        int i13;
        boolean z13;
        boolean z14;
        boolean z15;
        CharSequence charSequence;
        int i14;
        long j11;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        if ((j10 & 257) != 0) {
            int h02 = h1.v.h0(null);
            int h03 = h1.v.h0(null);
            int h04 = h1.v.h0(null);
            i10 = j0.a.getColor(this.f15082e.getContext(), h02);
            i11 = j0.a.getColor(this.f15082e.getContext(), h03);
            i12 = j0.a.getColor(this.f15082e.getContext(), h04);
            z10 = true;
            z11 = true;
            z12 = true;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z10 = false;
            z11 = false;
            z12 = false;
        }
        long j12 = j10 & 264;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(null);
            if (j12 != 0) {
                if (i02) {
                    j11 = 1024;
                } else {
                    j11 = 512;
                }
                j10 |= j11;
            }
            boolean z16 = !i02;
            if (i02) {
                i14 = 4;
            } else {
                i14 = 0;
            }
            z13 = h1.v.i0(Boolean.valueOf(z16));
            i13 = i14;
        } else {
            i13 = 0;
            z13 = false;
        }
        long j13 = j10 & 272;
        if (j13 != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        long j14 = j10 & 320;
        long j15 = j10 & 384;
        if (j15 != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        if ((j10 & 264) != 0) {
            this.C.setEnabled(z13);
            this.C.setVisibility(i13);
            i1.j.b(this.C, this.M, z13);
        }
        if ((257 & j10) != 0) {
            i1.i.c(this.C, null);
            i1.i.c(this.D, null);
            this.D.setTextColor(i10);
            lj.b.w(this.D, z10, null, null);
            i1.i.c(this.E, null);
            this.E.setTextColor(i11);
            lj.b.w(this.E, z11, null, null);
            i1.i.c(this.F, null);
            this.F.setTextColor(i10);
            i1.i.c(this.K, null);
            this.K.setTextColor(i12);
            lj.b.w(this.K, z12, null, null);
            i1.i.c(this.I, null);
            this.I.setTextColor(i10);
        }
        if ((260 & j10) != 0 && h1.v.f15074v >= 4) {
            this.G.setContentDescription(null);
        }
        if (j13 != 0) {
            lj.b.l(this.G, null, false, null, false, false, null);
            charSequence = null;
            lj.b.w(this.G, z14, null, null);
        } else {
            charSequence = null;
        }
        if (j14 != 0 && h1.v.f15074v >= 4) {
            this.H.setContentDescription(charSequence);
        }
        if (j15 != 0) {
            lj.b.l(this.H, null, false, null, false, false, null);
            lj.b.w(this.H, z15, null, null);
        }
        if ((j10 & 256) != 0) {
            this.J.setOnClickListener(this.L);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 256L;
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
