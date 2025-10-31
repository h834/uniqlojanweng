package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewAppToolbarBindingImpl.java */
/* loaded from: classes2.dex */
public final class hu extends gu implements c.a {
    public static final SparseIntArray M;
    public final mj.c K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.search_icon, 4);
        sparseIntArray.put(R.id.search_hint, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hu(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1], (ImageView) r0[3], (TextView) r0[5], (ImageView) r0[4], (LinearLayout) r0[2], (Toolbar) r0[0]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, M);
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055 A[ADDED_TO_REGION] */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        boolean z10;
        boolean z11;
        boolean z12;
        h1.n nVar;
        h1.o<String> oVar;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        View.OnClickListener onClickListener = this.I;
        rk.u0 u0Var = this.J;
        long j11 = 20 & j10;
        if ((27 & j10) != 0) {
            if ((j10 & 25) != 0) {
                if (u0Var != null) {
                    oVar = u0Var.f29847s0;
                } else {
                    oVar = null;
                }
                k0(0, oVar);
                if (oVar != null) {
                    str = oVar.f15070b;
                    if ((j10 & 26) != 0) {
                        if (u0Var != null) {
                            nVar = u0Var.f29838j0;
                        } else {
                            nVar = null;
                        }
                        k0(1, nVar);
                        if (nVar != null) {
                            z12 = nVar.f15069b;
                            if ((j10 & 24) == 0 && u0Var != null) {
                                z10 = u0Var.F.A0();
                                z11 = z12;
                            } else {
                                z11 = z12;
                                z10 = false;
                            }
                        }
                    }
                    z12 = false;
                    if ((j10 & 24) == 0) {
                    }
                    z11 = z12;
                    z10 = false;
                }
            }
            str = null;
            if ((j10 & 26) != 0) {
            }
            z12 = false;
            if ((j10 & 24) == 0) {
            }
            z11 = z12;
            z10 = false;
        } else {
            str = null;
            z10 = false;
            z11 = false;
        }
        if ((25 & j10) != 0) {
            i1.i.c(this.C, str);
        }
        if ((26 & j10) != 0) {
            lj.b.w(this.C, z11, null, null);
        }
        if ((16 & j10) != 0) {
            this.D.setOnClickListener(this.K);
        }
        if ((j10 & 24) != 0) {
            lj.b.w(this.D, z10, null, null);
        }
        if (j11 != 0) {
            this.G.setOnClickListener(onClickListener);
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

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        rk.u0 u0Var = this.J;
        if (u0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            u0Var.R.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    @Override // ij.gu
    public final void n0(mj.c cVar) {
        this.I = cVar;
        synchronized (this) {
            this.L |= 4;
        }
        o(134);
        f0();
    }

    @Override // ij.gu
    public final void o0(rk.u0 u0Var) {
        this.J = u0Var;
        synchronized (this) {
            this.L |= 8;
        }
        o(211);
        f0();
    }
}
