package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewProductListFilterBindingImpl.java */
/* loaded from: classes2.dex */
public final class hw extends gw implements c.a {
    public static final SparseIntArray K;
    public final mj.c I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.fm_filter_container, 3);
        sparseIntArray.put(R.id.list, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hw(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, r9, (RecyclerView) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, K);
        TextView textView = (TextView) b02[1];
        TextView textView2 = (TextView) b02[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.J = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ea  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        float f10;
        int i10;
        boolean z10;
        boolean z11;
        float f11;
        boolean z12;
        boolean z13;
        String str2;
        int i11;
        long j11;
        float f12;
        h1.n nVar;
        boolean z14;
        float f13;
        long j12;
        long j13;
        h1.n nVar2;
        boolean z15;
        h1.n nVar3;
        boolean z16;
        h1.q qVar;
        int i12;
        boolean z17;
        long j14;
        h1.n nVar4;
        boolean z18;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        zl.m1 m1Var = this.G;
        if ((127 & j10) != 0) {
            if ((j10 & 97) != 0) {
                if (m1Var != null) {
                    nVar4 = m1Var.D0;
                } else {
                    nVar4 = null;
                }
                k0(0, nVar4);
                if (nVar4 != null) {
                    z18 = nVar4.f15069b;
                } else {
                    z18 = false;
                }
                z13 = !z18;
            } else {
                z13 = false;
            }
            long j15 = j10 & 98;
            if (j15 != 0) {
                if (m1Var != null) {
                    qVar = m1Var.T0;
                } else {
                    qVar = null;
                }
                k0(1, qVar);
                if (qVar != null) {
                    i12 = qVar.f15072b;
                } else {
                    i12 = 0;
                }
                if (i12 > 0) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                str2 = Integer.toString(i12);
                if (j15 != 0) {
                    if (z17) {
                        j14 = 1024;
                    } else {
                        j14 = 512;
                    }
                    j10 |= j14;
                }
                if (!z17) {
                    i11 = 8;
                    if ((j10 & 100) == 0) {
                        if (m1Var != null) {
                            nVar3 = m1Var.K0;
                        } else {
                            nVar3 = null;
                        }
                        k0(2, nVar3);
                        if (nVar3 != null) {
                            z16 = nVar3.f15069b;
                        } else {
                            z16 = false;
                        }
                        z10 = !z16;
                    } else {
                        z10 = false;
                    }
                    if ((j10 & 104) == 0) {
                        if (m1Var != null) {
                            nVar2 = m1Var.f38752b1;
                        } else {
                            nVar2 = null;
                        }
                        k0(3, nVar2);
                        if (nVar2 != null) {
                            z15 = nVar2.f15069b;
                        } else {
                            z15 = false;
                        }
                        z11 = !z15;
                    } else {
                        z11 = false;
                    }
                    j11 = j10 & 112;
                    if (j11 == 0) {
                        if (m1Var != null) {
                            nVar = m1Var.f38752b1;
                        } else {
                            nVar = null;
                        }
                        k0(4, nVar);
                        if (nVar != null) {
                            z14 = nVar.f15069b;
                        } else {
                            z14 = false;
                        }
                        if (j11 != 0) {
                            if (z14) {
                                j13 = 4096;
                            } else {
                                j13 = 2048;
                            }
                            j10 |= j13;
                        }
                        boolean z19 = !z14;
                        if (z14) {
                            f13 = 0.2f;
                        } else {
                            f13 = 1.0f;
                        }
                        if ((j10 & 112) != 0) {
                            if (z19) {
                                j12 = 256;
                            } else {
                                j12 = 128;
                            }
                            j10 |= j12;
                        }
                        if (z19) {
                            f12 = 1.0f;
                            f11 = f13;
                        } else {
                            f11 = f13;
                            f12 = 0.2f;
                        }
                    } else {
                        f11 = 0.0f;
                        f12 = 0.0f;
                    }
                    str = str2;
                    f10 = f12;
                    z12 = z13;
                    i10 = i11;
                }
            } else {
                str2 = null;
            }
            i11 = 0;
            if ((j10 & 100) == 0) {
            }
            if ((j10 & 104) == 0) {
            }
            j11 = j10 & 112;
            if (j11 == 0) {
            }
            str = str2;
            f10 = f12;
            z12 = z13;
            i10 = i11;
        } else {
            str = null;
            f10 = 0.0f;
            i10 = 0;
            z10 = false;
            z11 = false;
            f11 = 0.0f;
            z12 = false;
        }
        if ((97 & j10) != 0) {
            lj.b.m(this.C, z12);
        }
        if ((104 & j10) != 0) {
            this.C.setEnabled(z11);
        }
        if ((j10 & 112) != 0 && h1.v.f15074v >= 11) {
            this.C.setAlpha(f11);
            this.D.setAlpha(f10);
        }
        if ((100 & j10) != 0) {
            i1.j.b(this.C, this.I, z10);
        }
        if ((j10 & 98) != 0) {
            i1.i.c(this.D, str);
            this.D.setVisibility(i10);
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
            this.J = 64L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        zl.m1 m1Var = this.G;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.V0.s(true);
            an.o1 o1Var = an.o1.f1589a;
            m1Var.f38786v0.c(o1Var);
            m1Var.f38772n0.c(o1Var);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            return false;
                        }
                        if (i11 != 0) {
                            return false;
                        }
                        synchronized (this) {
                            this.J |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.J |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.J |= 1;
        }
        return true;
    }

    @Override // ij.gw
    public final void n0(zl.m1 m1Var) {
        this.G = m1Var;
        synchronized (this) {
            this.J |= 32;
        }
        o(111);
        f0();
    }
}
