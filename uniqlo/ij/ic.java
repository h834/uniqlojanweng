package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductItemStoreListBindingImpl.java */
/* loaded from: classes2.dex */
public final class ic extends hc {
    public static final SparseIntArray G;

    @NonNull
    public final TextView E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.quantity_notes, 3);
        sparseIntArray.put(R.id.alteration_notes, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ic(@NonNull View view, h1.f fVar) {
        super(view, (RecyclerView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, G);
        this.F = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        TextView textView = (TextView) b02[2];
        this.E = textView;
        textView.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        String str;
        h1.o<Integer> oVar;
        Integer num;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        wl.i1 i1Var = this.D;
        long j11 = j10 & 7;
        int i10 = 0;
        if (j11 != 0) {
            if (i1Var != null) {
                oVar = i1Var.F2;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                num = oVar.f15070b;
            } else {
                num = null;
            }
            int h02 = h1.v.h0(num);
            if (h02 == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (h02 > 0) {
                i10 = 1;
            }
            if (j11 != 0) {
                if (i10 != 0) {
                    j10 |= 16;
                } else {
                    j10 |= 8;
                }
            }
            int i11 = i10;
            i10 = h02;
            z10 = i11;
        } else {
            z10 = 0;
            z11 = false;
        }
        if ((j10 & 16) != 0) {
            str = this.f15082e.getContext().getString(i10);
        } else {
            str = null;
        }
        long j12 = j10 & 7;
        if (j12 != 0) {
            if (z10 == 0) {
                str = "";
            }
        } else {
            str = null;
        }
        if (j12 != 0) {
            i1.i.c(this.E, str);
            lj.b.w(this.E, z10, null, null);
            lj.b.w(this.C, z11, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.F != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.F = 4L;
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
            this.F |= 1;
        }
        return true;
    }

    @Override // ij.hc
    public final void n0(wl.i1 i1Var) {
        this.D = i1Var;
        synchronized (this) {
            this.F |= 2;
        }
        o(207);
        f0();
    }
}
