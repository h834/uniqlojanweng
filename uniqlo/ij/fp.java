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

/* compiled from: FragmentStyleHintAllFilterBindingImpl.java */
/* loaded from: classes2.dex */
public final class fp extends ep implements c.a {
    public static final SparseIntArray N;
    public final mj.c K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.headerView, 5);
        sparseIntArray.put(R.id.title, 6);
        sparseIntArray.put(R.id.sections, 7);
        sparseIntArray.put(R.id.bottomView, 8);
        sparseIntArray.put(R.id.snackbarView, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fp(@NonNull View view, h1.f fVar) {
        super(view, r6, r7, r8, r9, r10, r11, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 10, null, N);
        Button button = (Button) b02[2];
        TextView textView = (TextView) b02[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        TextView textView2 = (TextView) b02[3];
        ProgressBar progressBar = (ProgressBar) b02[4];
        RecyclerView recyclerView = (RecyclerView) b02[7];
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 2);
        this.L = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ca  */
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
            j10 = this.M;
            this.M = 0L;
        }
        vm.f fVar = this.I;
        boolean z12 = false;
        if ((31 & j10) != 0) {
            if ((j10 & 25) != 0) {
                if (fVar != null) {
                    nVar2 = fVar.B;
                } else {
                    nVar2 = null;
                }
                k0(0, nVar2);
                if (nVar2 != null) {
                    z11 = nVar2.f15069b;
                    j11 = j10 & 26;
                    if (j11 == 0) {
                        if (fVar != null) {
                            nVar = fVar.A;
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
                            i12 = R.color.noticeable;
                        } else {
                            i12 = R.color.tertiary_gray_150;
                        }
                        i10 = h1.v.I(textView, i12);
                    } else {
                        z10 = false;
                        i10 = 0;
                    }
                    if ((j10 & 28) == 0) {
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
                        if ((16 & j10) != 0) {
                            this.C.setOnClickListener(this.K);
                            this.D.setOnClickListener(this.L);
                        }
                        if ((26 & j10) != 0) {
                            this.D.setEnabled(z10);
                            this.D.setTextColor(i10);
                        }
                        if ((28 & j10) != 0) {
                            i1.i.c(this.F, str);
                        }
                        if ((j10 & 25) == 0) {
                            lj.b.w(this.G, z11, null, null);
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
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                vm.f fVar = this.I;
                if (fVar != null) {
                    z10 = true;
                }
                if (z10) {
                    fVar.B(true);
                    return;
                }
                return;
            }
            return;
        }
        vm.f fVar2 = this.I;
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
                    this.M |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    @Override // ij.ep
    public final void n0(vm.f fVar) {
        this.I = fVar;
        synchronized (this) {
            this.M |= 8;
        }
        o(211);
        f0();
    }
}
