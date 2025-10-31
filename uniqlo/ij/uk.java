package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: DialogStoreListFilterBindingImpl.java */
/* loaded from: classes2.dex */
public final class uk extends tk implements c.a {
    public static final SparseIntArray Q;
    public final mj.c N;
    public final mj.c O;
    public long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.headerView, 5);
        sparseIntArray.put(R.id.title, 6);
        sparseIntArray.put(R.id.filterSections, 7);
        sparseIntArray.put(R.id.footerView, 8);
        sparseIntArray.put(R.id.snackbarView, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uk(@NonNull View view, h1.f fVar) {
        super(view, r2, r3, r4, r5, r6, r7, r8, r9, r16, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 10, null, Q);
        Button button = (Button) b02[2];
        TextView textView = (TextView) b02[1];
        RecyclerView recyclerView = (RecyclerView) b02[7];
        TextView textView2 = (TextView) b02[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[8];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[5];
        ProgressBar progressBar = (ProgressBar) b02[4];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) b02[9];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) b02[0];
        this.P = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.F.setTag(null);
        this.I.setTag(null);
        this.K.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.N = new mj.c(this, 2);
        this.O = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0060  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        int i10;
        boolean z11;
        String str;
        long j11;
        h1.q qVar;
        int i11;
        h1.n nVar;
        int i12;
        long j12;
        h1.n nVar2;
        synchronized (this) {
            j10 = this.P;
            this.P = 0L;
        }
        pm.s sVar = this.L;
        boolean z12 = false;
        if ((31 & j10) != 0) {
            if ((j10 & 25) != 0) {
                if (sVar != null) {
                    nVar2 = sVar.H;
                } else {
                    nVar2 = null;
                }
                k0(0, nVar2);
                if (nVar2 != null) {
                    z11 = nVar2.f15069b;
                    j11 = j10 & 26;
                    if (j11 == 0) {
                        if (sVar != null) {
                            nVar = sVar.G;
                        } else {
                            nVar = null;
                        }
                        k0(1, nVar);
                        if (nVar != null) {
                            z10 = nVar.f15069b;
                        } else {
                            z10 = false;
                        }
                        if (j11 != 0) {
                            if (z10) {
                                j12 = 64;
                            } else {
                                j12 = 32;
                            }
                            j10 |= j12;
                        }
                        TextView textView = this.D;
                        if (z10) {
                            i12 = R.color.secondary_teal;
                        } else {
                            i12 = R.color.tertiary_gray_150;
                        }
                        i10 = h1.v.I(textView, i12);
                    } else {
                        z10 = false;
                        i10 = 0;
                    }
                    if ((j10 & 28) == 0) {
                        if (sVar != null) {
                            qVar = sVar.I;
                        } else {
                            qVar = null;
                        }
                        k0(2, qVar);
                        if (qVar != null) {
                            i11 = qVar.f15072b;
                        } else {
                            i11 = 0;
                        }
                        str = this.F.getResources().getString(R.string.text_search_result_store, Integer.valueOf(i11));
                        if ((16 & j10) != 0) {
                            this.C.setOnClickListener(this.N);
                        }
                        if ((26 & j10) != 0) {
                            this.D.setTextColor(i10);
                            i1.j.b(this.D, this.O, z10);
                        }
                        if ((28 & j10) != 0) {
                            i1.i.c(this.F, str);
                        }
                        if ((j10 & 25) == 0) {
                            lj.b.w(this.I, z11, null, null);
                            return;
                        }
                        return;
                    }
                    z12 = z11;
                }
            }
            z11 = false;
            j11 = j10 & 26;
            if (j11 == 0) {
            }
            if ((j10 & 28) == 0) {
            }
        } else {
            z10 = false;
            i10 = 0;
        }
        z11 = z12;
        str = null;
        if ((16 & j10) != 0) {
        }
        if ((26 & j10) != 0) {
        }
        if ((28 & j10) != 0) {
        }
        if ((j10 & 25) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.P != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.P = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        int i11 = 0;
        boolean z10 = true;
        if (i10 != 1) {
            if (i10 == 2) {
                pm.s sVar = this.L;
                if (sVar != null) {
                    i11 = 1;
                }
                if (i11 != 0) {
                    sVar.B.c(new pm.q(sVar.N, kotlin.text.r.S(sVar.M).toString(), sVar.f27720w.f15070b, sVar.f27721x.f15070b, sVar.u, sVar.f27719v));
                    return;
                }
                return;
            }
            return;
        }
        pm.s sVar2 = this.L;
        if (sVar2 == null) {
            z10 = false;
        }
        if (z10) {
            sVar2.u.clear();
            sVar2.f27719v.clear();
            sVar2.f27721x.s(gk.b0.NORMAL);
            sVar2.f27720w.s(gk.y.f14869d);
            sVar2.M = "";
            sVar2.J.s("");
            pm.r[] values = pm.r.values();
            int length = values.length;
            while (i11 < length) {
                sVar2.A.c(values[i11]);
                i11++;
            }
            sVar2.y();
            sVar2.x();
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
                    this.P |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.P |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 1;
        }
        return true;
    }

    @Override // ij.tk
    public final void n0(pm.s sVar) {
        this.L = sVar;
        synchronized (this) {
            this.P |= 8;
        }
        o(207);
        f0();
    }
}
