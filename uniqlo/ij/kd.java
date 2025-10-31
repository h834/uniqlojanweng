package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductSizeBindingImpl.java */
/* loaded from: classes2.dex */
public final class kd extends jd {
    public static final SparseIntArray K;

    @NonNull
    public final FrameLayout I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.baseLayout, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kd(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[1], (ImageView) r0[2], (ImageView) r0[4], (TextView) r0[3], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, K);
        this.J = -1L;
        FrameLayout frameLayout = (FrameLayout) b02[0];
        this.I = frameLayout;
        frameLayout.setTag(null);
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
        String str;
        boolean z10;
        boolean z11;
        boolean z12;
        xl.x0 x0Var;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        int i10;
        int i11;
        long j11;
        String str2;
        String str3;
        h1.o<xl.x0> oVar;
        long j12;
        boolean z18;
        boolean z19;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        xl.x0 x0Var2 = this.G;
        wl.i1 i1Var = this.H;
        boolean z20 = false;
        if ((j10 & 18) != 0) {
            if (x0Var2 != null) {
                z18 = x0Var2.f36170e;
                z19 = x0Var2.f36171f;
                str = x0Var2.f36167b;
                z12 = x0Var2.f36172g;
            } else {
                str = null;
                z18 = false;
                z19 = false;
                z12 = false;
            }
            z10 = !z18;
            z11 = !z19;
        } else {
            str = null;
            z10 = false;
            z11 = false;
            z12 = false;
        }
        long j13 = j10 & 27;
        if (j13 != 0) {
            if ((j10 & 24) != 0 && i1Var != null) {
                z13 = i1Var.f34561i2;
            } else {
                z13 = false;
            }
            if (i1Var != null) {
                oVar = i1Var.f34570k1;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                x0Var = oVar.f15070b;
            } else {
                x0Var = null;
            }
            if (x0Var == null) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (x0Var != null) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (j13 != 0) {
                if (z14) {
                    j10 |= 64;
                } else {
                    j10 |= 32;
                }
            }
            if ((j10 & 27) != 0) {
                if (z15) {
                    j12 = 256;
                } else {
                    j12 = 128;
                }
                j10 |= j12;
            }
        } else {
            x0Var = null;
            z13 = false;
            z14 = false;
            z15 = false;
        }
        if ((j10 & 288) != 0) {
            if (x0Var != null) {
                str2 = x0Var.f36168c;
            } else {
                str2 = null;
            }
            if (x0Var2 != null) {
                str3 = x0Var2.f36168c;
            } else {
                str3 = null;
            }
            if (str2 != null) {
                z16 = str2.contentEquals(str3);
            } else {
                z16 = false;
            }
            if ((j10 & 32) != 0) {
                z17 = !z16;
            } else {
                z17 = false;
            }
        } else {
            z16 = false;
            z17 = false;
        }
        long j14 = j10 & 27;
        if (j14 != 0) {
            if (z14) {
                z17 = true;
            }
            if (z15) {
                z20 = z16;
            }
            if (j14 != 0) {
                if (z20) {
                    j11 = 1024;
                } else {
                    j11 = 512;
                }
                j10 |= j11;
            }
            TextView textView = this.F;
            if (z20) {
                i11 = R.color.primary_white;
            } else {
                i11 = R.color.primary_black;
            }
            i10 = h1.v.I(textView, i11);
            z20 = z17;
        } else {
            i10 = 0;
        }
        if ((j10 & 18) != 0) {
            lj.b.w(this.I, z10, null, null);
            lj.b.w(this.C, z12, null, null);
            lj.b.w(this.E, z11, null, null);
            i1.i.c(this.F, str);
        }
        if ((16 & j10) != 0) {
            ImageView imageView = this.D;
            imageView.setBackground(j.a.a(imageView.getContext(), R.drawable.frame_selected_black));
        }
        if ((j10 & 27) != 0) {
            lj.b.m(this.D, z20);
            this.F.setTextColor(i10);
        }
        if ((j10 & 24) != 0) {
            this.F.setIncludeFontPadding(z13);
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
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.J |= 1;
        }
        return true;
    }

    @Override // ij.jd
    public final void n0(xl.x0 x0Var) {
        this.G = x0Var;
        synchronized (this) {
            this.J |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.jd
    public final void p0(wl.i1 i1Var) {
        this.H = i1Var;
        synchronized (this) {
            this.J |= 8;
        }
        o(207);
        f0();
    }

    @Override // ij.jd
    public final void o0() {
    }
}
