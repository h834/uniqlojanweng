package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: LayoutPdpTickerBarBindingImpl.java */
/* loaded from: classes2.dex */
public final class tr extends sr implements c.a {
    public static final SparseIntArray J;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final TextView F;
    public final mj.c G;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.right_arrow, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tr(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, J);
        ImageView imageView = (ImageView) b02[1];
        this.I = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) b02[2];
        this.F = textView;
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        this.H = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x004f  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        boolean z10;
        boolean z11;
        h1.o<Boolean> oVar;
        Boolean bool;
        h1.o<Boolean> oVar2;
        Boolean bool2;
        h1.o<String> oVar3;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        wl.i1 i1Var = this.D;
        if ((31 & j10) != 0) {
            if ((j10 & 25) != 0) {
                if (i1Var != null) {
                    oVar3 = i1Var.F4;
                } else {
                    oVar3 = null;
                }
                k0(0, oVar3);
                if (oVar3 != null) {
                    str = oVar3.f15070b;
                    if ((j10 & 26) == 0) {
                        if (i1Var != null) {
                            oVar2 = i1Var.E4;
                        } else {
                            oVar2 = null;
                        }
                        k0(1, oVar2);
                        if (oVar2 != null) {
                            bool2 = oVar2.f15070b;
                        } else {
                            bool2 = null;
                        }
                        z11 = h1.v.i0(bool2);
                    } else {
                        z11 = false;
                    }
                    if ((j10 & 28) == 0) {
                        if (i1Var != null) {
                            oVar = i1Var.D4;
                        } else {
                            oVar = null;
                        }
                        k0(2, oVar);
                        if (oVar != null) {
                            bool = oVar.f15070b;
                        } else {
                            bool = null;
                        }
                        z10 = h1.v.i0(bool);
                    } else {
                        z10 = false;
                    }
                }
            }
            str = null;
            if ((j10 & 26) == 0) {
            }
            if ((j10 & 28) == 0) {
            }
        } else {
            str = null;
            z10 = false;
            z11 = false;
        }
        if ((16 & j10) != 0) {
            this.C.setOnClickListener(this.H);
            this.E.setOnClickListener(this.G);
        }
        if ((26 & j10) != 0) {
            this.E.setEnabled(z11);
        }
        if ((28 & j10) != 0) {
            lj.b.w(this.E, z10, null, null);
        }
        if ((j10 & 25) != 0) {
            i1.i.c(this.F, str);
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
            this.I = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                wl.i1 i1Var = this.D;
                if (i1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    i1Var.D4.s(Boolean.FALSE);
                    return;
                }
                return;
            }
            return;
        }
        wl.i1 i1Var2 = this.D;
        if (i1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            hl.h hVar = i1Var2.I4;
            if (hVar != null) {
                hj.j.t(i1Var2.I, hVar.f15990c, "click_ticker", hVar.f15991d, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                i1Var2.V.c(new fo.r(hVar.f15988a));
                return;
            }
            Intrinsics.k("pdpTickerItem");
            throw null;
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return false;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.sr
    public final void n0(wl.i1 i1Var) {
        this.D = i1Var;
        synchronized (this) {
            this.I |= 8;
        }
        o(211);
        f0();
    }
}
