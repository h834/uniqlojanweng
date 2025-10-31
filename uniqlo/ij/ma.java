package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductItemColorsBindingImpl.java */
/* loaded from: classes2.dex */
public final class ma extends la {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.colorRecycler, 3);
        sparseIntArray.put(R.id.colorText, 4);
        sparseIntArray.put(R.id.colorColon, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ma(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (TextView) r0[2], (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, H);
        RecyclerView recyclerView = (RecyclerView) b02[3];
        this.G = -1L;
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0075  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        String str2;
        boolean z10;
        boolean z11;
        long j11;
        boolean z12;
        long j12;
        h1.o<String> oVar;
        h1.o<xl.e0> oVar2;
        xl.e0 e0Var;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        wl.i1 i1Var = this.F;
        boolean z13 = false;
        if ((15 & j10) != 0) {
            if ((j10 & 13) != 0) {
                if (i1Var != null) {
                    oVar2 = i1Var.f34565j1;
                } else {
                    oVar2 = null;
                }
                k0(0, oVar2);
                if (oVar2 != null) {
                    e0Var = oVar2.f15070b;
                } else {
                    e0Var = null;
                }
                if (e0Var != null) {
                    str = e0Var.f35864i;
                    j12 = j10 & 14;
                    if (j12 != 0) {
                        if (i1Var != null) {
                            oVar = i1Var.f34647z4;
                        } else {
                            oVar = null;
                        }
                        k0(1, oVar);
                        if (oVar != null) {
                            str2 = oVar.f15070b;
                        } else {
                            str2 = null;
                        }
                        if (str2 != null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (j12 != 0) {
                            j10 = z10 ? j10 | 32 : j10 | 16;
                        }
                        if ((32 & j10) == 0) {
                            if (str2 != null) {
                                z12 = str2.isEmpty();
                            } else {
                                z12 = false;
                            }
                            z11 = !z12;
                        } else {
                            z11 = false;
                        }
                        j11 = 14 & j10;
                        if (j11 != 0 && z10) {
                            z13 = z11;
                        }
                        if (j11 != 0) {
                            i1.i.c(this.D, str2);
                            lj.b.w(this.D, z13, null, null);
                        }
                        if ((j10 & 13) == 0) {
                            i1.i.c(this.E, str);
                            return;
                        }
                        return;
                    }
                }
            }
            str = null;
            j12 = j10 & 14;
            if (j12 != 0) {
            }
        } else {
            str = null;
        }
        str2 = null;
        z10 = false;
        if ((32 & j10) == 0) {
        }
        j11 = 14 & j10;
        if (j11 != 0) {
            z13 = z11;
        }
        if (j11 != 0) {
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

    @Override // ij.la
    public final void n0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.G |= 4;
        }
        o(207);
        f0();
    }
}
