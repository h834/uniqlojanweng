package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import mj.c;
import rj.a;

/* compiled from: FragmentBarcodereaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class ll extends kl implements c.a {
    public static final v.f O;
    public static final SparseIntArray P;
    public final mj.c L;
    public final mj.c M;
    public long N;

    static {
        v.f fVar = new v.f(12);
        O = fVar;
        fVar.a(1, new int[]{4}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 5);
        sparseIntArray.put(R.id.collapsing_toolbar, 6);
        sparseIntArray.put(R.id.app_toolbar, 7);
        sparseIntArray.put(R.id.barcodeView, 8);
        sparseIntArray.put(R.id.scan_grid, 9);
        sparseIntArray.put(R.id.title, 10);
        sparseIntArray.put(R.id.barcodeHistoryRecyclerView, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ll(@NonNull View view, h1.f fVar) {
        super(fVar, view, r5, r6, r7, r8, r9, r10, r11);
        Object[] b02 = h1.v.b0(fVar, view, 12, O, P);
        Toolbar toolbar = (Toolbar) b02[7];
        RecyclerView recyclerView = (RecyclerView) b02[11];
        DecoratedBarcodeView decoratedBarcodeView = (DecoratedBarcodeView) b02[8];
        ImageView imageView = (ImageView) b02[3];
        ow owVar = (ow) b02[4];
        ImageView imageView2 = (ImageView) b02[9];
        TextView textView = (TextView) b02[2];
        this.N = -1L;
        this.F.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        ((ConstraintLayout) b02[1]).setTag(null);
        ow owVar2 = this.G;
        if (owVar2 != null) {
            owVar2.f15088s = this;
        }
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        this.M = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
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
        wj.y yVar = this.J;
        boolean z11 = false;
        if ((27 & j10) != 0) {
            h1.n nVar = null;
            if ((j10 & 25) != 0) {
                if (yVar != null) {
                    bVar = yVar.f29714f;
                } else {
                    bVar = null;
                }
                k0(0, bVar);
                if (bVar != null) {
                    z10 = bVar.f15069b;
                    if ((j10 & 26) != 0) {
                        if (yVar != null) {
                            nVar = yVar.P;
                        }
                        k0(1, nVar);
                        if (nVar != null) {
                            z11 = nVar.f15069b;
                        }
                        z11 = !z11;
                    }
                }
            }
            z10 = false;
            if ((j10 & 26) != 0) {
            }
        } else {
            z10 = false;
        }
        if ((26 & j10) != 0) {
            this.F.setEnabled(z11);
        }
        if ((16 & j10) != 0) {
            this.F.setOnClickListener(this.M);
            this.I.setOnClickListener(this.L);
        }
        if ((j10 & 25) != 0) {
            this.G.n0(Boolean.valueOf(z10));
        }
        this.G.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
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
            this.N = 16L;
        }
        this.G.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                wj.y yVar = this.J;
                if (yVar != null) {
                    z10 = true;
                }
                if (z10) {
                    yVar.F.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        wj.y yVar2 = this.J;
        if (yVar2 != null) {
            z10 = true;
        }
        if (z10) {
            yVar2.E.c(an.o1.f1589a);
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
                    this.N |= 4;
                }
                return true;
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

    @Override // ij.kl
    public final void n0(wj.y yVar) {
        this.J = yVar;
        synchronized (this) {
            this.N |= 8;
        }
        o(208);
        f0();
    }
}
