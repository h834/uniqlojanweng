package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: FragmentStyleHintSingleFilterBindingImpl.java */
/* loaded from: classes2.dex */
public final class jp extends ip implements c.a {
    public static final SparseIntArray P;
    public final mj.c M;
    public final mj.c N;
    public long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.headerView, 6);
        sparseIntArray.put(R.id.section, 7);
        sparseIntArray.put(R.id.divider, 8);
        sparseIntArray.put(R.id.bottomView, 9);
        sparseIntArray.put(R.id.snackbarView, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jp(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, P);
        Button button = (Button) b02[3];
        TextView textView = (TextView) b02[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        TextView textView2 = (TextView) b02[4];
        ProgressBar progressBar = (ProgressBar) b02[5];
        RecyclerView recyclerView = (RecyclerView) b02[7];
        this.O = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.M = new mj.c(this, 2);
        this.N = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0064  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        int i10;
        String str;
        long j11;
        long j12;
        h1.q qVar;
        int i11;
        h1.n nVar;
        TextView textView;
        int i12;
        long j13;
        h1.n nVar2;
        synchronized (this) {
            j10 = this.O;
            this.O = 0L;
        }
        vm.f fVar = this.J;
        wm.f fVar2 = this.K;
        int i13 = 0;
        if ((47 & j10) != 0) {
            if ((j10 & 41) != 0) {
                if (fVar != null) {
                    nVar2 = fVar.B;
                } else {
                    nVar2 = null;
                }
                k0(0, nVar2);
                if (nVar2 != null) {
                    z10 = nVar2.f15069b;
                    j12 = j10 & 42;
                    if (j12 == 0) {
                        if (fVar != null) {
                            nVar = fVar.A;
                        } else {
                            nVar = null;
                        }
                        k0(1, nVar);
                        if (nVar != null) {
                            z11 = nVar.f15069b;
                        } else {
                            z11 = false;
                        }
                        if (j12 != 0) {
                            if (z11) {
                                j13 = 128;
                            } else {
                                j13 = 64;
                            }
                            j10 |= j13;
                        }
                        if (z11) {
                            textView = this.D;
                            i12 = R.color.noticeable;
                        } else {
                            textView = this.D;
                            i12 = R.color.tertiary_gray_150;
                        }
                        i10 = h1.v.I(textView, i12);
                    } else {
                        z11 = false;
                        i10 = 0;
                    }
                    if ((j10 & 44) != 0) {
                        if (fVar != null) {
                            qVar = fVar.f33519z;
                        } else {
                            qVar = null;
                        }
                        k0(2, qVar);
                        if (qVar != null) {
                            i11 = qVar.f15072b;
                        } else {
                            i11 = 0;
                        }
                        str = this.F.getResources().getString(R.string.text_search_result_num, Integer.valueOf(i11));
                        j11 = 48 & j10;
                        if (j11 != 0 && fVar2 != null) {
                            i13 = fVar2.getTitleResId();
                        }
                        if ((32 & j10) != 0) {
                            lj.b.b(this.M, this.C);
                            this.D.setOnClickListener(this.N);
                        }
                        if ((42 & j10) != 0) {
                            this.D.setEnabled(z11);
                            this.D.setTextColor(i10);
                        }
                        if ((44 & j10) != 0) {
                            i1.i.c(this.F, str);
                        }
                        if ((j10 & 41) != 0) {
                            lj.b.w(this.G, z10, null, null);
                        }
                        if (j11 == 0) {
                            this.I.setText(i13);
                            return;
                        }
                        return;
                    }
                }
            }
            z10 = false;
            j12 = j10 & 42;
            if (j12 == 0) {
            }
            if ((j10 & 44) != 0) {
            }
        } else {
            z10 = false;
            z11 = false;
            i10 = 0;
        }
        str = null;
        j11 = 48 & j10;
        if (j11 != 0) {
            i13 = fVar2.getTitleResId();
        }
        if ((32 & j10) != 0) {
        }
        if ((42 & j10) != 0) {
        }
        if ((44 & j10) != 0) {
        }
        if ((j10 & 41) != 0) {
        }
        if (j11 == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.O != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.O = 32L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        boolean z11 = true;
        if (i10 != 1) {
            if (i10 == 2) {
                vm.f fVar = this.J;
                if (fVar == null) {
                    z11 = false;
                }
                if (z11) {
                    fVar.B(false);
                    return;
                }
                return;
            }
            return;
        }
        vm.f fVar2 = this.J;
        if (fVar2 != null) {
            z10 = true;
        }
        if (z10) {
            fVar2.C();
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
                    this.O |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.O |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.O |= 1;
        }
        return true;
    }

    @Override // ij.ip
    public final void n0(wm.f fVar) {
        this.K = fVar;
        synchronized (this) {
            this.O |= 16;
        }
        o(202);
        f0();
    }

    @Override // ij.ip
    public final void o0(vm.f fVar) {
        this.J = fVar;
        synchronized (this) {
            this.O |= 8;
        }
        o(211);
        f0();
    }
}
