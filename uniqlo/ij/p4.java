package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellHomeMediaBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class p4 extends o4 implements c.a {
    public static final SparseIntArray I;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final TextView E;
    public final mj.c F;
    public final mj.c G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.imagePlaceHolder, 4);
        sparseIntArray.put(R.id.view_pager, 5);
        sparseIntArray.put(R.id.indicator, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p4(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, I);
        ImageView imageView = (ImageView) b02[2];
        this.H = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) b02[3];
        this.E = textView;
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 2);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        long j12 = j10 & 18;
        int i11 = 0;
        if (j12 != 0) {
            z10 = h1.v.i0(null);
            z11 = true;
            if (j12 != 0) {
                j10 |= 64;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        if ((j10 & 29) != 0) {
            boolean i02 = h1.v.i0(null);
            k0(0, null);
            z12 = h1.v.i0(Boolean.valueOf(i02 & false));
        } else {
            z12 = false;
        }
        long j13 = j10 & 18;
        if (j13 != 0) {
            if (j13 != 0) {
                if (z11) {
                    j11 = 256;
                } else {
                    j11 = 128;
                }
                j10 |= j11;
            }
            TextView textView = this.E;
            if (z11) {
                i10 = R.color.text_disabled;
            } else {
                i10 = R.color.noticeable;
            }
            i11 = h1.v.I(textView, i10);
        }
        if ((16 & j10) != 0) {
            this.C.setOnClickListener(this.G);
            this.E.setOnClickListener(this.F);
        }
        if ((18 & j10) != 0) {
            lj.b.w(this.C, z10, null, null);
            i1.i.c(this.E, null);
            this.E.setTextColor(i11);
        }
        if ((j10 & 29) != 0) {
            lj.b.w(this.D, z12, null, null);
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
            this.H = 16L;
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

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
