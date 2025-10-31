package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewMemberTickerInformationBarBindingImpl.java */
/* loaded from: classes2.dex */
public final class tv extends sv implements c.a {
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
    public tv(@NonNull View view, h1.f fVar) {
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
        this.G = new mj.c(this, 2);
        this.H = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        h1.o<Boolean> oVar;
        Boolean bool;
        h1.o<String> oVar2;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        gl.j jVar = this.D;
        boolean z10 = false;
        if ((15 & j10) != 0) {
            if ((j10 & 13) != 0) {
                if (jVar != null) {
                    oVar2 = jVar.I;
                } else {
                    oVar2 = null;
                }
                k0(0, oVar2);
                if (oVar2 != null) {
                    str = oVar2.f15070b;
                    if ((j10 & 14) != 0) {
                        if (jVar != null) {
                            oVar = jVar.H;
                        } else {
                            oVar = null;
                        }
                        k0(1, oVar);
                        if (oVar != null) {
                            bool = oVar.f15070b;
                        } else {
                            bool = null;
                        }
                        z10 = h1.v.i0(bool);
                    }
                }
            }
            str = null;
            if ((j10 & 14) != 0) {
            }
        } else {
            str = null;
        }
        if ((8 & j10) != 0) {
            this.C.setOnClickListener(this.G);
            this.E.setOnClickListener(this.H);
        }
        if ((14 & j10) != 0) {
            lj.b.w(this.E, z10, null, null);
        }
        if ((j10 & 13) != 0) {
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
            this.I = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                gl.j jVar = this.D;
                if (jVar != null) {
                    z10 = true;
                }
                if (z10) {
                    jVar.H.s(Boolean.FALSE);
                    jVar.f14886p.n0(lj.g.a(jVar.I) + "-" + lj.g.a(jVar.J));
                    return;
                }
                return;
            }
            return;
        }
        gl.j jVar2 = this.D;
        if (jVar2 != null) {
            z10 = true;
        }
        if (z10) {
            hj.j.t(jVar2.f14889s, "membership", "click_ticker", (String) lj.g.a(jVar2.I), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            jVar2.f14895z.c(gl.c.TICKER);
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

    @Override // ij.sv
    public final void n0(gl.j jVar) {
        this.D = jVar;
        synchronized (this) {
            this.I |= 4;
        }
        o(211);
        f0();
    }
}
