package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellNewHomeVideoPlusTextContainerBindingImpl.java */
/* loaded from: classes2.dex */
public final class a8 extends z7 implements c.a {
    public static final SparseIntArray N;

    @NonNull
    public final ConstraintLayout J;
    public final mj.c K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.text_guideline, 9);
        sparseIntArray.put(R.id.text_info_container, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a8(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10, (PlayerView) r0[2], (TextView) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, N);
        TextView textView = (TextView) b02[6];
        TextView textView2 = (TextView) b02[5];
        TextView textView3 = (TextView) b02[8];
        ImageView imageView = (ImageView) b02[3];
        TextView textView4 = (TextView) b02[7];
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.J = constraintLayout;
        constraintLayout.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
        this.L = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        long j11 = j10 & 33;
        if (j11 != 0) {
            int h02 = h1.v.h0(null);
            int h03 = h1.v.h0(null);
            if (j11 != 0) {
                j10 |= 64;
            }
            i10 = j0.a.getColor(this.f15082e.getContext(), h02);
            i11 = j0.a.getColor(this.f15082e.getContext(), h03);
            z10 = true;
        } else {
            i10 = 0;
            i11 = 0;
            z10 = false;
        }
        long j12 = 34 & j10;
        long j13 = 36 & j10;
        if (j13 != 0) {
            z11 = h1.v.i0(Boolean.valueOf(true ^ h1.v.i0(null)));
        } else {
            z11 = false;
        }
        long j14 = 48 & j10;
        if (j14 != 0) {
            z12 = h1.v.i0(null);
        } else {
            z12 = false;
        }
        if ((33 & j10) != 0) {
            i1.i.c(this.C, null);
            lj.b.w(this.C, z10, null, null);
            i1.i.c(this.D, null);
            i1.i.c(this.E, null);
            this.E.setTextColor(i10);
            lj.b.w(this.E, z10, null, null);
            z13 = z12;
            lj.b.l(this.F, null, false, null, false, true, null);
            i1.i.c(this.G, null);
            this.G.setTextColor(i11);
            this.G.setVisibility(0);
            lj.b.w(this.G, z10, null, null);
            i1.i.c(this.I, null);
            if (h1.v.f15074v >= 4) {
                this.H.setContentDescription(null);
            }
        } else {
            z13 = z12;
        }
        if (j12 != 0) {
            this.E.setIncludeFontPadding(false);
            this.G.setIncludeFontPadding(false);
        }
        if (j13 != 0) {
            this.F.setEnabled(z11);
            i1.j.b(this.F, this.L, z11);
        }
        if ((j10 & 32) != 0) {
            this.J.setOnClickListener(this.K);
        }
        if (j14 != 0) {
            lj.b.w(this.I, z13, null, null);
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
            this.M = 32L;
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
