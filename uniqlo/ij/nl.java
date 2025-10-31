package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import mj.c;
import rj.a;

/* compiled from: FragmentCartBindingImpl.java */
/* loaded from: classes2.dex */
public final class nl extends ml implements c.a {
    public static final v.f O;
    public static final SparseIntArray P;
    public final mj.c L;
    public final mj.c M;
    public long N;

    static {
        v.f fVar = new v.f(11);
        O = fVar;
        fVar.a(1, new int[]{4}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.coordinatorLayout, 5);
        sparseIntArray.put(R.id.app_bar, 6);
        sparseIntArray.put(R.id.toolbar, 7);
        sparseIntArray.put(R.id.cart_list, 8);
        sparseIntArray.put(R.id.footer, 9);
        sparseIntArray.put(R.id.price, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nl(@NonNull View view, h1.f fVar) {
        super(fVar, view, r5, r6, r7, r8, r9, (TextView) r0[10], (Toolbar) r0[7]);
        Object[] b02 = h1.v.b0(fVar, view, 11, O, P);
        ow owVar = (ow) b02[4];
        RecyclerView recyclerView = (RecyclerView) b02[8];
        Button button = (Button) b02[2];
        Button button2 = (Button) b02[3];
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) b02[1];
        this.N = -1L;
        ow owVar2 = this.C;
        if (owVar2 != null) {
            owVar2.f15088s = this;
        }
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 2);
        this.M = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        a.b bVar;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        yj.k kVar = this.J;
        long j11 = 14 & j10;
        if (j11 != 0) {
            if (kVar != null) {
                bVar = kVar.f29714f;
            } else {
                bVar = null;
            }
            k0(1, bVar);
            if (bVar != null) {
                z10 = bVar.f15069b;
                if (j11 != 0) {
                    this.C.n0(Boolean.valueOf(z10));
                }
                if ((j10 & 8) != 0) {
                    this.E.setOnClickListener(this.M);
                    this.F.setOnClickListener(this.L);
                }
                this.C.D();
            }
        }
        z10 = false;
        if (j11 != 0) {
        }
        if ((j10 & 8) != 0) {
        }
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            if (this.C.X()) {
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
        this.C.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = true;
        if (i10 != 1) {
            if (i10 == 2) {
                yj.k kVar = this.J;
                if (kVar == null) {
                    z10 = false;
                }
                if (z10) {
                    kVar.getClass();
                    vt.a.f33658a.a("on checkout click", new Object[0]);
                    return;
                }
                return;
            }
            return;
        }
        yj.k kVar2 = this.J;
        if (kVar2 == null) {
            z10 = false;
        }
        if (z10) {
            kVar2.getClass();
            vt.a.f33658a.a("on checkout click", new Object[0]);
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
                this.N |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 1;
        }
        return true;
    }

    @Override // ij.ml
    public final void n0(yj.k kVar) {
        this.J = kVar;
        synchronized (this) {
            this.N |= 4;
        }
        o(207);
        f0();
    }
}
