package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: FragmentSingleFilterBindingImpl.java */
/* loaded from: classes2.dex */
public final class po extends oo implements c.a {
    public static final SparseIntArray O;
    public final mj.c M;
    public long N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(R.id.headerView, 5);
        sparseIntArray.put(R.id.section, 6);
        sparseIntArray.put(R.id.snackbarView, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public po(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10, (TextView) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, O);
        ImageView imageView = (ImageView) b02[3];
        LinearLayout linearLayout = (LinearLayout) b02[0];
        TextView textView = (TextView) b02[1];
        ProgressBar progressBar = (ProgressBar) b02[2];
        RecyclerView recyclerView = (RecyclerView) b02[6];
        this.N = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.M = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        String str;
        long j11;
        h1.q qVar;
        int i10;
        h1.n nVar;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        dm.y yVar = this.I;
        em.b bVar = this.K;
        int i11 = 0;
        if ((43 & j10) != 0) {
            if ((j10 & 41) != 0) {
                if (yVar != null) {
                    nVar = yVar.f12109c0;
                } else {
                    nVar = null;
                }
                k0(0, nVar);
                if (nVar != null) {
                    z10 = nVar.f15069b;
                    if ((j10 & 42) != 0) {
                        if (yVar != null) {
                            qVar = yVar.f12110d0;
                        } else {
                            qVar = null;
                        }
                        k0(1, qVar);
                        if (qVar != null) {
                            i10 = qVar.f15072b;
                        } else {
                            i10 = 0;
                        }
                        str = this.E.getResources().getString(R.string.text_search_result_num, Integer.valueOf(i10));
                        j11 = 48 & j10;
                        if (j11 != 0 && bVar != null) {
                            i11 = bVar.getTitle();
                        }
                        if ((32 & j10) != 0) {
                            this.C.setOnClickListener(this.M);
                        }
                        if ((42 & j10) != 0) {
                            i1.i.c(this.E, str);
                        }
                        if ((j10 & 41) != 0) {
                            lj.b.w(this.F, z10, null, null);
                        }
                        if (j11 == 0) {
                            this.H.setText(i11);
                            return;
                        }
                        return;
                    }
                }
            }
            z10 = false;
            if ((j10 & 42) != 0) {
            }
        } else {
            z10 = false;
        }
        str = null;
        j11 = 48 & j10;
        if (j11 != 0) {
            i11 = bVar.getTitle();
        }
        if ((32 & j10) != 0) {
        }
        if ((42 & j10) != 0) {
        }
        if ((j10 & 41) != 0) {
        }
        if (j11 == 0) {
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
            this.N = 32L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        zl.m1 m1Var = this.J;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.Q();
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

    @Override // ij.oo
    public final void n0(zl.m1 m1Var) {
        this.J = m1Var;
        synchronized (this) {
            this.N |= 4;
        }
        o(146);
        f0();
    }

    @Override // ij.oo
    public final void o0(em.b bVar) {
        this.K = bVar;
        synchronized (this) {
            this.N |= 16;
        }
        o(202);
        f0();
    }

    @Override // ij.oo
    public final void p0(dm.y yVar) {
        this.I = yVar;
        synchronized (this) {
            this.N |= 8;
        }
        o(211);
        f0();
    }
}
