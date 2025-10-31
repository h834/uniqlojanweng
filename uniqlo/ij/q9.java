package ij;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import mj.c;

/* compiled from: CellProductEmptyBindingImpl.java */
/* loaded from: classes2.dex */
public final class q9 extends p9 implements c.a {
    public static final v.f J;
    public final cs G;
    public final mj.c H;
    public long I;

    static {
        v.f fVar = new v.f(4);
        J = fVar;
        fVar.a(0, new int[]{3}, new int[]{R.layout.layout_product_list_search_by_other}, new String[]{"layout_product_list_search_by_other"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q9(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[2], (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, J, null);
        this.I = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        cs csVar = (cs) b02[3];
        this.G = csVar;
        if (csVar != null) {
            csVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        boolean z10;
        Resources resources;
        int i11;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        zl.m1 m1Var = this.E;
        boolean z11 = this.F;
        long j13 = j10 & 11;
        String str = null;
        h1.n nVar = null;
        boolean z12 = false;
        if (j13 != 0) {
            if (m1Var != null) {
                nVar = m1Var.L0;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            } else {
                z10 = false;
            }
            if (j13 != 0) {
                if (z10) {
                    j11 = j10 | 32;
                    j12 = 128;
                } else {
                    j11 = j10 | 16;
                    j12 = 64;
                }
                j10 = j11 | j12;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            if (z10) {
                resources = this.D.getResources();
                i11 = R.string.text_search_filter_no_results;
            } else {
                resources = this.D.getResources();
                i11 = R.string.text_search_no_product_search_result;
            }
            str = resources.getString(i11);
        } else {
            i10 = 0;
        }
        long j14 = 12 & j10;
        if (j14 != 0) {
            z12 = !z11;
        }
        if ((8 & j10) != 0) {
            this.C.setOnClickListener(this.H);
        }
        if ((j10 & 11) != 0) {
            this.C.setVisibility(i10);
            i1.i.c(this.D, str);
        }
        if ((j10 & 10) != 0) {
            this.G.n0(m1Var);
        }
        if (j14 != 0) {
            this.G.o0(z12);
        }
        this.G.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            if (this.G.X()) {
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
        this.G.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        zl.m1 m1Var = this.E;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.S();
            an.o1 o1Var = an.o1.f1589a;
            m1Var.J.c(o1Var);
            m1Var.I.c(o1Var);
            m1Var.T0.s(0);
        }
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
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.p9
    public final void n0(zl.m1 m1Var) {
        this.E = m1Var;
        synchronized (this) {
            this.I |= 2;
        }
        o(146);
        f0();
    }

    @Override // ij.p9
    public final void o0(boolean z10) {
        this.F = z10;
        synchronized (this) {
            this.I |= 4;
        }
        o(163);
        f0();
    }
}
