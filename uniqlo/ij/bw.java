package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewPriceBindingImpl.java */
/* loaded from: classes2.dex */
public final class bw extends aw {
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bw(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], (TextView) r0[3], (TextView) r0[2], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.I = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        String str;
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        int i11;
        String str2;
        boolean z13;
        boolean z14;
        boolean z15;
        int i12;
        int i13;
        long j11;
        long j12;
        long j13;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        an.k1 k1Var = this.G;
        long j14 = j10 & 3;
        if (j14 != 0) {
            if (k1Var != null) {
                z12 = k1Var.f1574d;
                i11 = k1Var.h;
                str2 = k1Var.f1571a;
                z13 = k1Var.f1576f;
                z14 = k1Var.f1573c;
                z11 = k1Var.f1572b;
                i10 = k1Var.f1577g;
                str = k1Var.f1575e;
            } else {
                str = null;
                i10 = 0;
                z11 = false;
                z12 = false;
                i11 = 0;
                str2 = null;
                z13 = false;
                z14 = false;
            }
            if (j14 != 0) {
                if (z13) {
                    j13 = 32;
                } else {
                    j13 = 16;
                }
                j10 |= j13;
            }
            if (i11 == 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (z13) {
                f10 = this.F.getResources().getDimension(R.dimen.price_top_margin_when_dual_price_visible);
            } else {
                f10 = this.F.getResources().getDimension(R.dimen.price_top_margin_when_dual_price_invisible);
            }
            if (i10 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((j10 & 3) != 0) {
                if (z15) {
                    j12 = 8;
                } else {
                    j12 = 4;
                }
                j10 |= j12;
            }
            if ((j10 & 3) != 0) {
                if (z10) {
                    j11 = 128;
                } else {
                    j11 = 64;
                }
                j10 |= j11;
            }
        } else {
            f10 = 0.0f;
            str = null;
            z10 = false;
            i10 = 0;
            z11 = false;
            z12 = false;
            i11 = 0;
            str2 = null;
            z13 = false;
            z14 = false;
            z15 = false;
        }
        long j15 = j10 & 3;
        if (j15 != 0) {
            if (z15) {
                i12 = h1.v.I(this.C, R.color.primary_black);
            } else {
                i12 = i11;
            }
            if (z10) {
                i13 = h1.v.I(this.F, R.color.primary_white);
            } else {
                i13 = i10;
            }
        } else {
            i12 = 0;
            i13 = 0;
        }
        if (j15 != 0) {
            this.C.setTextColor(i12);
            lj.b.i(this.C, str);
            lj.b.w(this.C, z13, null, null);
            lj.b.w(this.E, z14, null, null);
            lj.b.r(this.F, f10);
            i1.i.c(this.F, str2);
            this.F.setIncludeFontPadding(z12);
            this.F.setTextColor(i13);
            lj.b.w(this.F, z11, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.aw
    public final void n0(an.k1 k1Var) {
        this.G = k1Var;
        synchronized (this) {
            this.I |= 1;
        }
        o(56);
        f0();
    }
}
