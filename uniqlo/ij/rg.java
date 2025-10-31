package ij;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStoreListFilterStorePrefectureRadioBindingImpl.java */
/* loaded from: classes2.dex */
public final class rg extends qg {

    @NonNull
    public final ConstraintLayout K;
    public long L;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rg(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[4], (ImageView) r0[6], (ImageView) r0[3], (ImageView) r0[5], (RadioButton) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, null);
        this.L = -1L;
        ((FrameLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[2];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0085  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        Integer num;
        boolean z12;
        String str;
        String str2;
        long j11;
        int i10;
        h1.o<gk.y> oVar;
        gk.y yVar;
        int i11;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        boolean z13 = this.J;
        gk.y yVar2 = this.H;
        pm.s sVar = this.I;
        if ((j10 & 18) != 0) {
            z10 = !z13;
        } else {
            z10 = false;
        }
        if ((j10 & 29) != 0) {
            if (yVar2 != null) {
                i10 = yVar2.f14871a;
            } else {
                i10 = 0;
            }
            if (sVar != null) {
                oVar = sVar.f27720w;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                yVar = oVar.f15070b;
            } else {
                yVar = null;
            }
            if (yVar != null) {
                i11 = yVar.f14871a;
            } else {
                i11 = 0;
            }
            if (i11 == i10) {
                z11 = true;
            } else {
                z11 = false;
            }
            long j12 = j10 & 20;
            if (j12 != 0) {
                if (yVar2 != null) {
                    num = yVar2.f14873c;
                } else {
                    num = null;
                }
                if (num != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (j12 != 0) {
                    j10 = z12 ? j10 | 64 : j10 | 32;
                }
                if ((j10 & 64) == 0) {
                    str = this.f15082e.getContext().getString(h1.v.h0(num));
                } else {
                    str = null;
                }
                if ((j10 & 32) == 0 && yVar2 != null) {
                    str2 = yVar2.f14872b;
                } else {
                    str2 = null;
                }
                j11 = j10 & 20;
                if (j11 == 0) {
                    if (!z12) {
                        str = str2;
                    }
                } else {
                    str = null;
                }
                if ((18 & j10) != 0) {
                    lj.b.w(this.K, z13, null, null);
                    lj.b.w(this.G, z10, null, null);
                }
                if ((16 & j10) != 0) {
                    lj.b.c(this.C);
                    lj.b.c(this.D);
                    lj.b.c(this.E);
                    lj.b.c(this.F);
                }
                if ((j10 & 29) != 0) {
                    i1.e.a(this.G, z11);
                }
                if (j11 == 0) {
                    i1.i.c(this.G, str);
                    return;
                }
                return;
            }
        } else {
            z11 = false;
        }
        num = null;
        z12 = false;
        if ((j10 & 64) == 0) {
        }
        if ((j10 & 32) == 0) {
        }
        str2 = null;
        j11 = j10 & 20;
        if (j11 == 0) {
        }
        if ((18 & j10) != 0) {
        }
        if ((16 & j10) != 0) {
        }
        if ((j10 & 29) != 0) {
        }
        if (j11 == 0) {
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
            this.L = 16L;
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
            this.L |= 1;
        }
        return true;
    }

    @Override // ij.qg
    public final void n0(gk.y yVar) {
        this.H = yVar;
        synchronized (this) {
            this.L |= 4;
        }
        o(103);
        f0();
    }

    @Override // ij.qg
    public final void o0(boolean z10) {
        this.J = z10;
        synchronized (this) {
            this.L |= 2;
        }
        o(171);
        f0();
    }

    @Override // ij.qg
    public final void p0(pm.s sVar) {
        this.I = sVar;
        synchronized (this) {
            this.L |= 8;
        }
        o(207);
        f0();
    }
}
