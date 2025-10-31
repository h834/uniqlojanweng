package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductItemStylingViewBindingImpl.java */
/* loaded from: classes2.dex */
public final class qc extends pc implements c.a {
    public static final SparseIntArray K;

    @NonNull
    public final TextView H;
    public final mj.c I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.header_layout, 3);
        sparseIntArray.put(R.id.relative_layout, 4);
        sparseIntArray.put(R.id.content_layout, 5);
        sparseIntArray.put(R.id.space, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qc(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, K);
        RecyclerView recyclerView = (RecyclerView) b02[5];
        this.J = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        TextView textView = (TextView) b02[2];
        this.H = textView;
        textView.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        boolean z10;
        String str;
        String str2;
        int i11;
        boolean z11;
        long j11;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        xl.d1 d1Var = this.E;
        long j12 = j10 & 9;
        int i12 = 0;
        if (j12 != 0) {
            if (d1Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (j12 != 0) {
                if (z10) {
                    j10 = j10 | 128 | 512;
                } else {
                    j10 = j10 | 64 | 256;
                }
            }
            if (d1Var != null) {
                z11 = d1Var.f35854e;
            } else {
                z11 = false;
            }
            if ((j10 & 9) != 0) {
                if (z11) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 0;
            z10 = false;
        }
        String str3 = null;
        if ((128 & j10) != 0) {
            if (d1Var != null) {
                i11 = d1Var.f35851b;
            } else {
                i11 = 0;
            }
            str = this.f15082e.getContext().getString(i11);
        } else {
            str = null;
        }
        if ((512 & j10) != 0) {
            if (d1Var != null) {
                i12 = d1Var.f35850a;
            }
            str2 = this.f15082e.getContext().getString(i12);
        } else {
            str2 = null;
        }
        long j13 = 9 & j10;
        if (j13 != 0) {
            if (z10) {
                str3 = str;
            } else {
                str3 = "";
            }
            if (!z10) {
                str2 = "";
            }
        } else {
            str2 = null;
        }
        if ((j10 & 8) != 0) {
            this.H.setOnClickListener(this.I);
        }
        if (j13 != 0) {
            i1.i.c(this.H, str3);
            this.H.setVisibility(i10);
            i1.i.c(this.D, str2);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.J != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.J = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        xl.e1 e1Var = this.F;
        wl.i1 i1Var = this.G;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.P1(e1Var);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.pc
    public final void n0(xl.d1 d1Var) {
        this.E = d1Var;
        synchronized (this) {
            this.J |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.pc
    public final void o0(xl.e1 e1Var) {
        this.F = e1Var;
        synchronized (this) {
            this.J |= 2;
        }
        o(202);
        f0();
    }

    @Override // ij.pc
    public final void p0(wl.i1 i1Var) {
        this.G = i1Var;
        synchronized (this) {
            this.J |= 4;
        }
        o(207);
        f0();
    }
}
