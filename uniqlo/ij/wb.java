package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.SimilarProductsTableView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductItemSimilarProductsBindingImpl.java */
/* loaded from: classes2.dex */
public final class wb extends vb {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.similarProductsLabel, 2);
        sparseIntArray.put(R.id.similarProductsTable, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wb(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (ConstraintLayout) r0[0], (SimilarProductsTableView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, H);
        TextView textView = (TextView) b02[1];
        this.G = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        h1.o<String> oVar;
        h1.o<Boolean> oVar2;
        Boolean bool;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        wl.i1 i1Var = this.F;
        boolean z10 = false;
        if ((15 & j10) != 0) {
            if ((j10 & 13) != 0) {
                if (i1Var != null) {
                    oVar2 = i1Var.f34552g2;
                } else {
                    oVar2 = null;
                }
                k0(0, oVar2);
                if (oVar2 != null) {
                    bool = oVar2.f15070b;
                } else {
                    bool = null;
                }
                z10 = h1.v.i0(bool);
            }
            if ((j10 & 14) != 0) {
                if (i1Var != null) {
                    oVar = i1Var.f34543e2;
                } else {
                    oVar = null;
                }
                k0(1, oVar);
                if (oVar != null) {
                    str = oVar.f15070b;
                    if ((14 & j10) != 0) {
                        i1.i.c(this.C, str);
                    }
                    if ((j10 & 13) == 0) {
                        lj.b.w(this.C, z10, null, null);
                        return;
                    }
                    return;
                }
            }
        }
        str = null;
        if ((14 & j10) != 0) {
        }
        if ((j10 & 13) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 8L;
        }
        f0();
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
                this.G |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 1;
        }
        return true;
    }

    @Override // ij.vb
    public final void n0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.G |= 4;
        }
        o(207);
        f0();
    }
}
