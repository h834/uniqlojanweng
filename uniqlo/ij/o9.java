package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductColorBindingImpl.java */
/* loaded from: classes2.dex */
public final class o9 extends n9 {
    public static final SparseIntArray L;

    @NonNull
    public final ConstraintLayout I;

    @NonNull
    public final CardView J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.productColorImage, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o9(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[3], (ImageView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, L);
        this.K = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        CardView cardView = (CardView) b02[1];
        this.J = cardView;
        cardView.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        float f10;
        xl.e0 e0Var;
        boolean z10;
        boolean z11;
        long j11;
        String str;
        String str2;
        h1.o<xl.e0> oVar;
        float dimension;
        long j12;
        long j13;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        Boolean bool = this.H;
        xl.e0 e0Var2 = this.E;
        Boolean bool2 = this.G;
        wl.i1 i1Var = this.F;
        long j14 = j10 & 34;
        float f11 = 0.0f;
        if (j14 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j14 != 0) {
                if (i02) {
                    j13 = 2048;
                } else {
                    j13 = 1024;
                }
                j10 |= j13;
            }
            if (i02) {
                f10 = this.I.getResources().getDimension(R.dimen.m_spacing);
            } else {
                f10 = this.I.getResources().getDimension(R.dimen.space_between_color_chips);
            }
        } else {
            f10 = 0.0f;
        }
        long j15 = j10 & 40;
        if (j15 != 0) {
            boolean i03 = h1.v.i0(bool2);
            if (j15 != 0) {
                if (i03) {
                    j12 = 128;
                } else {
                    j12 = 64;
                }
                j10 |= j12;
            }
            if (i03) {
                dimension = this.I.getResources().getDimension(R.dimen.m_spacing);
            } else {
                dimension = this.I.getResources().getDimension(R.dimen.space_between_color_chips);
            }
            f11 = dimension;
        }
        long j16 = j10 & 53;
        boolean z12 = false;
        if (j16 != 0) {
            if (i1Var != null) {
                oVar = i1Var.f34565j1;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                e0Var = oVar.f15070b;
            } else {
                e0Var = null;
            }
            if (e0Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (j16 != 0) {
                if (z10) {
                    j10 |= 512;
                } else {
                    j10 |= 256;
                }
            }
        } else {
            e0Var = null;
            z10 = false;
        }
        if ((j10 & 512) != 0) {
            if (e0Var != null) {
                str = e0Var.f35858b;
            } else {
                str = null;
            }
            if (e0Var2 != null) {
                str2 = e0Var2.f35858b;
            } else {
                str2 = null;
            }
            if (str != null) {
                z11 = str.contentEquals(str2);
                j11 = j10 & 53;
                if (j11 != 0 && z10) {
                    z12 = z11;
                }
                if ((j10 & 40) != 0) {
                    lj.b.q(this.I, f11);
                }
                if ((j10 & 34) != 0) {
                    lj.b.o(this.I, f10);
                }
                if (j11 == 0) {
                    lj.b.w(this.J, z12, null, null);
                    lj.b.w(this.D, z12, null, null);
                    return;
                }
                return;
            }
        }
        z11 = false;
        j11 = j10 & 53;
        if (j11 != 0) {
            z12 = z11;
        }
        if ((j10 & 40) != 0) {
        }
        if ((j10 & 34) != 0) {
        }
        if (j11 == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 32L;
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
            this.K |= 1;
        }
        return true;
    }

    @Override // ij.n9
    public final void n0(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.K |= 8;
        }
        o(75);
        f0();
    }

    @Override // ij.n9
    public final void o0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.K |= 2;
        }
        o(86);
        f0();
    }

    @Override // ij.n9
    public final void p0(xl.e0 e0Var) {
        this.E = e0Var;
        synchronized (this) {
            this.K |= 4;
        }
        o(103);
        f0();
    }

    @Override // ij.n9
    public final void q0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.K |= 16;
        }
        o(207);
        f0();
    }
}
