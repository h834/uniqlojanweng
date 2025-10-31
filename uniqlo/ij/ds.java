package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutProductListSearchByOtherBindingImpl.java */
/* loaded from: classes2.dex */
public final class ds extends cs implements c.a {
    public static final SparseIntArray O;

    @NonNull
    public final ConstraintLayout J;
    public final mj.c K;
    public final mj.c L;
    public final mj.c M;
    public long N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(R.id.search_by_other_methods, 6);
        sparseIntArray.put(R.id.border_1, 7);
        sparseIntArray.put(R.id.product_search_icon, 8);
        sparseIntArray.put(R.id.border_2, 9);
        sparseIntArray.put(R.id.store_icon, 10);
        sparseIntArray.put(R.id.border_4, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ds(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, r9, r10, r11);
        Object[] b02 = h1.v.b0(fVar, view, 12, null, O);
        View view2 = (View) b02[3];
        ImageView imageView = (ImageView) b02[4];
        TextView textView = (TextView) b02[1];
        TextView textView2 = (TextView) b02[5];
        TextView textView3 = (TextView) b02[2];
        this.N = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.J = constraintLayout;
        constraintLayout.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 3);
        this.L = new mj.c(this, 1);
        this.M = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.n nVar;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        zl.m1 m1Var = this.H;
        boolean z10 = this.I;
        long j11 = 11 & j10;
        boolean z11 = false;
        if (j11 != 0) {
            if (m1Var != null) {
                nVar = m1Var.f38750a1;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z11 = nVar.f15069b;
            }
        }
        long j12 = 12 & j10;
        if (j11 != 0) {
            lj.b.w(this.C, z11, null, null);
            lj.b.w(this.D, z11, null, null);
            lj.b.w(this.F, z11, null, null);
        }
        if (j12 != 0) {
            lj.b.w(this.J, z10, null, null);
        }
        if ((j10 & 8) != 0) {
            this.E.setOnClickListener(this.L);
            this.F.setOnClickListener(this.K);
            this.G.setOnClickListener(this.M);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    zl.m1 m1Var = this.H;
                    if (m1Var != null) {
                        z10 = true;
                    }
                    if (z10) {
                        m1Var.f38794z0.c(an.o1.f1589a);
                        m1Var.U("click_searchnotfound_purchasehistory", "purchasehistory");
                        return;
                    }
                    return;
                }
                return;
            }
            zl.m1 m1Var2 = this.H;
            if (m1Var2 != null) {
                z10 = true;
            }
            if (z10) {
                m1Var2.f38790x0.c(an.o1.f1589a);
                m1Var2.U("click_searchnotfound_seachstore", "seachstore");
                return;
            }
            return;
        }
        zl.m1 m1Var3 = this.H;
        if (m1Var3 != null) {
            z10 = true;
        }
        if (z10) {
            m1Var3.f38792y0.c(an.o1.f1589a);
            m1Var3.U("click_searchnotfound_category", "category");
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
            this.N |= 1;
        }
        return true;
    }

    @Override // ij.cs
    public final void n0(zl.m1 m1Var) {
        this.H = m1Var;
        synchronized (this) {
            this.N |= 2;
        }
        o(146);
        f0();
    }

    @Override // ij.cs
    public final void o0(boolean z10) {
        this.I = z10;
        synchronized (this) {
            this.N |= 4;
        }
        o(163);
        f0();
    }
}
