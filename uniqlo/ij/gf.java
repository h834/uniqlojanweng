package ij;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStatusBarNotchBindingImpl.java */
/* loaded from: classes2.dex */
public final class gf extends ff {
    public long J;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gf(@NonNull View view, h1.f fVar) {
        super(view, (View) r0[1], (TextView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.J = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
        long j11;
        int i15;
        TextView textView;
        int i16;
        long j12;
        long j13;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        Boolean bool = this.G;
        Integer num = this.F;
        Boolean bool2 = this.H;
        Boolean bool3 = this.E;
        long j14 = j10 & 21;
        if (j14 != 0) {
            z10 = h1.v.i0(bool);
            if (j14 != 0) {
                j10 = z10 ? j10 | 256 : j10 | 128;
            }
        } else {
            z10 = false;
        }
        if ((j10 & 18) != 0) {
            i10 = h1.v.h0(num);
        } else {
            i10 = 0;
        }
        long j15 = j10 & 24;
        if (j15 != 0) {
            boolean i02 = h1.v.i0(bool3);
            if (j15 != 0) {
                if (i02) {
                    j12 = j10 | 64;
                    j13 = 1024;
                } else {
                    j12 = j10 | 32;
                    j13 = 512;
                }
                j10 = j12 | j13;
            }
            View view = this.C;
            if (i02) {
                i15 = R.color.status_bar;
            } else {
                i15 = R.color.status_bar_disabled;
            }
            i12 = h1.v.I(view, i15);
            if (i02) {
                textView = this.D;
                i16 = R.color.primary_black;
            } else {
                textView = this.D;
                i16 = R.color.tertiary_gray_350;
            }
            i11 = h1.v.I(textView, i16);
        } else {
            i11 = 0;
            i12 = 0;
        }
        long j16 = 128 & j10;
        if (j16 != 0) {
            boolean i03 = h1.v.i0(bool2);
            if (j16 != 0) {
                if (i03) {
                    j11 = 4096;
                } else {
                    j11 = 2048;
                }
                j10 |= j11;
            }
            if (i03) {
                i13 = 8388613;
            } else {
                i13 = 17;
            }
        } else {
            i13 = 0;
        }
        long j17 = 21 & j10;
        if (j17 != 0) {
            if (z10) {
                i14 = 8388611;
            } else {
                i14 = i13;
            }
        } else {
            i14 = 0;
        }
        if ((j10 & 24) != 0) {
            this.C.setBackground(new ColorDrawable(i12));
            this.D.setTextColor(i11);
        }
        if ((j10 & 18) != 0) {
            this.D.setText(i10);
        }
        if (j17 != 0) {
            this.D.setGravity(i14);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.J != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.J = 16L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ff
    public final void n0(Boolean bool) {
        this.E = bool;
        synchronized (this) {
            this.J |= 8;
        }
        o(69);
        f0();
    }

    @Override // ij.ff
    public final void o0(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.J |= 1;
        }
        o(74);
        f0();
    }

    @Override // ij.ff
    public final void p0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.J |= 4;
        }
        o(85);
        f0();
    }

    @Override // ij.ff
    public final void q0(Integer num) {
        this.F = num;
        synchronized (this) {
            this.J |= 2;
        }
        o(105);
        f0();
    }
}
