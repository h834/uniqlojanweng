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
import java.util.ArrayList;
import mj.c;

/* compiled from: DialogFilterBindingImpl.java */
/* loaded from: classes2.dex */
public final class mj extends lj implements c.a {
    public static final SparseIntArray Q;
    public final mj.c N;
    public final mj.c O;
    public long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.sections, 5);
        sparseIntArray.put(R.id.headerView, 6);
        sparseIntArray.put(R.id.imgLineBar, 7);
        sparseIntArray.put(R.id.title, 8);
        sparseIntArray.put(R.id.bottomView, 9);
        sparseIntArray.put(R.id.snackbarView, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mj(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r16);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, Q);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[9];
        Button button = (Button) b02[2];
        TextView textView = (TextView) b02[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[0];
        TextView textView2 = (TextView) b02[3];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) b02[6];
        ProgressBar progressBar = (ProgressBar) b02[4];
        RecyclerView recyclerView = (RecyclerView) b02[5];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) b02[10];
        this.P = -1L;
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.N = new mj.c(this, 1);
        this.O = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x006d  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        int i10;
        int i11;
        boolean z11;
        String str;
        long j11;
        h1.q qVar;
        int i12;
        h1.n nVar;
        int i13;
        long j12;
        long j13;
        h1.n nVar2;
        synchronized (this) {
            j10 = this.P;
            this.P = 0L;
        }
        dm.y yVar = this.L;
        boolean z12 = false;
        if ((31 & j10) != 0) {
            if ((j10 & 25) != 0) {
                if (yVar != null) {
                    nVar2 = yVar.f12109c0;
                } else {
                    nVar2 = null;
                }
                k0(0, nVar2);
                if (nVar2 != null) {
                    z11 = nVar2.f15069b;
                    j11 = j10 & 26;
                    if (j11 == 0) {
                        if (yVar != null) {
                            nVar = yVar.f12107a0;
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
                                j12 = j10 | 64;
                                j13 = 256;
                            } else {
                                j12 = j10 | 32;
                                j13 = 128;
                            }
                            j10 = j12 | j13;
                        }
                        TextView textView = this.E;
                        if (z10) {
                            i13 = R.color.secondary_teal;
                        } else {
                            i13 = R.color.tertiary_gray_150;
                        }
                        i10 = h1.v.I(textView, i13);
                        if (z10) {
                            i11 = 0;
                        } else {
                            i11 = 4;
                        }
                    } else {
                        z10 = false;
                        i10 = 0;
                        i11 = 0;
                    }
                    if ((j10 & 28) == 0) {
                        if (yVar != null) {
                            qVar = yVar.f12110d0;
                        } else {
                            qVar = null;
                        }
                        k0(2, qVar);
                        if (qVar != null) {
                            i12 = qVar.f15072b;
                        } else {
                            i12 = 0;
                        }
                        str = this.G.getResources().getString(R.string.text_search_result_num, Integer.valueOf(i12));
                        if ((16 & j10) != 0) {
                            lj.b.b(this.O, this.D);
                        }
                        if ((j10 & 26) != 0) {
                            this.E.setVisibility(i11);
                            this.E.setTextColor(i10);
                            i1.j.b(this.E, this.N, z10);
                        }
                        if ((28 & j10) != 0) {
                            i1.i.c(this.G, str);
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
            i11 = 0;
        }
        z11 = z12;
        str = null;
        if ((16 & j10) != 0) {
        }
        if ((j10 & 26) != 0) {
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
        h1.o<Boolean> oVar;
        h1.o<Boolean> oVar2;
        h1.o<Boolean> oVar3;
        h1.o<Boolean> oVar4;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                dm.y yVar = this.L;
                if (yVar != null) {
                    z10 = true;
                }
                if (z10) {
                    yVar.getClass();
                    an.o1 o1Var = an.o1.f1589a;
                    yVar.f12120w.c(o1Var);
                    yVar.f12121x.c(o1Var);
                    return;
                }
                return;
            }
            return;
        }
        dm.y yVar2 = this.L;
        if (yVar2 != null) {
            z10 = true;
        }
        if (z10) {
            ArrayList arrayList = yVar2.X;
            ArrayList arrayList2 = yVar2.W;
            ArrayList arrayList3 = yVar2.V;
            yVar2.U.clear();
            arrayList3.clear();
            arrayList2.clear();
            arrayList.clear();
            zl.m1 m1Var = yVar2.e0;
            if (m1Var != null && (oVar4 = m1Var.P0) != null) {
                oVar4.s(Boolean.TRUE);
            }
            zl.m1 m1Var2 = yVar2.e0;
            if (m1Var2 != null && (oVar3 = m1Var2.S0) != null) {
                oVar3.s(Boolean.TRUE);
            }
            zl.m1 m1Var3 = yVar2.e0;
            if (m1Var3 != null && (oVar2 = m1Var3.Q0) != null) {
                oVar2.s(Boolean.TRUE);
            }
            zl.m1 m1Var4 = yVar2.e0;
            if (m1Var4 != null && (oVar = m1Var4.R0) != null) {
                oVar.s(Boolean.TRUE);
            }
            yVar2.B(null);
            yVar2.A(null);
            yVar2.f12112h0 = null;
            yVar2.K();
            yVar2.x();
            yVar2.f12120w.c(an.o1.f1589a);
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

    @Override // ij.lj
    public final void n0(dm.y yVar) {
        this.L = yVar;
        synchronized (this) {
            this.P |= 8;
        }
        o(211);
        f0();
    }
}
