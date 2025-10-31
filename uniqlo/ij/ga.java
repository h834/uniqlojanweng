package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductItemAddToCartBindingImpl.java */
/* loaded from: classes2.dex */
public final class ga extends fa implements c.a {
    public static final SparseIntArray J;
    public final mj.c G;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.cartButtonLayout, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ga(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, (TextView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, J);
        Button button = (Button) b02[1];
        Button button2 = (Button) b02[2];
        this.I = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 2);
        this.H = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a8  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        h1.n nVar;
        boolean z14;
        long j11;
        boolean z15;
        long j12;
        boolean z16;
        Integer num;
        h1.n nVar2;
        boolean z17;
        h1.n nVar3;
        h1.n nVar4;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        wl.i1 i1Var = this.F;
        if ((63 & j10) != 0) {
            if ((j10 & 49) != 0) {
                if (i1Var != null) {
                    nVar4 = i1Var.Y2;
                } else {
                    nVar4 = null;
                }
                k0(0, nVar4);
                if (nVar4 != null) {
                    z10 = nVar4.f15069b;
                } else {
                    z10 = false;
                }
                z17 = !z10;
            } else {
                z10 = false;
                z17 = false;
            }
            if ((j10 & 52) != 0) {
                if (i1Var != null) {
                    nVar = i1Var.W2;
                } else {
                    nVar = null;
                }
                k0(2, nVar);
                if (nVar != null) {
                    z13 = nVar.f15069b;
                } else {
                    z13 = false;
                }
            } else {
                z13 = false;
                nVar = null;
            }
            long j13 = j10 & 62;
            if (j13 != 0) {
                if (i1Var != null) {
                    nVar3 = i1Var.f34627w2;
                } else {
                    nVar3 = null;
                }
                k0(3, nVar3);
                if (nVar3 != null) {
                    z11 = nVar3.f15069b;
                } else {
                    z11 = false;
                }
                if (j13 != 0) {
                    if (z11) {
                        j10 |= 128;
                    } else {
                        j10 |= 64;
                    }
                }
                z12 = z17;
            } else {
                z12 = z17;
                z11 = false;
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            nVar = null;
        }
        if ((128 & j10) != 0) {
            if (i1Var != null) {
                nVar2 = i1Var.T0;
            } else {
                nVar2 = null;
            }
            k0(1, nVar2);
            if (nVar2 != null) {
                z14 = nVar2.f15069b;
                j11 = j10 & 62;
                if (j11 == 0) {
                    if (!z11) {
                        z14 = false;
                    }
                    if (j11 != 0) {
                        if (z14) {
                            j10 |= 512;
                        } else {
                            j10 |= 256;
                        }
                    }
                } else {
                    z14 = false;
                }
                if ((j10 & 512) == 0) {
                    if (i1Var != null) {
                        nVar = i1Var.W2;
                    }
                    k0(2, nVar);
                    if (nVar != null) {
                        z13 = nVar.f15069b;
                    }
                    z15 = !z13;
                } else {
                    z15 = false;
                }
                j12 = j10 & 62;
                if (j12 == 0 && z14) {
                    z16 = z15;
                } else {
                    z16 = false;
                }
                if ((52 & j10) != 0) {
                    this.C.setEnabled(z13);
                }
                if ((32 & j10) != 0) {
                    lj.b.a(this.H, this.C);
                    lj.b.a(this.G, this.D);
                }
                if ((j10 & 49) == 0) {
                    num = null;
                    lj.b.w(this.C, z12, null, null);
                    lj.b.w(this.D, z10, null, null);
                } else {
                    num = null;
                }
                if (j12 == 0) {
                    lj.b.w(this.E, z16, num, num);
                    return;
                }
                return;
            }
        }
        z14 = false;
        j11 = j10 & 62;
        if (j11 == 0) {
        }
        if ((j10 & 512) == 0) {
        }
        j12 = j10 & 62;
        if (j12 == 0) {
        }
        z16 = false;
        if ((52 & j10) != 0) {
        }
        if ((32 & j10) != 0) {
        }
        if ((j10 & 49) == 0) {
        }
        if (j12 == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 32L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                wl.i1 i1Var = this.F;
                if (i1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    i1Var.G1();
                    return;
                }
                return;
            }
            return;
        }
        wl.i1 i1Var2 = this.F;
        if (i1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            i1Var2.H0.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return false;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.I |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.fa
    public final void n0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.I |= 16;
        }
        o(207);
        f0();
    }
}
