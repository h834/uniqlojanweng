package ij;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductItemOtherBindingImpl.java */
/* loaded from: classes2.dex */
public final class kb extends jb implements c.a {
    public final mj.c I;
    public final mj.c J;
    public final mj.c K;
    public final mj.c L;
    public final mj.c M;
    public long N;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kb(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r11[4], (TextView) r11[2], (TextView) r11[3], (TextView) r11[5], (TextView) r11[1]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, null);
        this.N = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ((LinearLayout) b02[0]).setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 5);
        this.J = new mj.c(this, 1);
        this.K = new mj.c(this, 3);
        this.L = new mj.c(this, 2);
        this.M = new mj.c(this, 4);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x004e  */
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
        long j11;
        h1.n nVar;
        long j12;
        h1.n nVar2;
        h1.n nVar3;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        wl.i1 i1Var = this.H;
        if ((55 & j10) != 0) {
            if ((j10 & 49) != 0) {
                if (i1Var != null) {
                    nVar3 = i1Var.T1;
                } else {
                    nVar3 = null;
                }
                k0(0, nVar3);
                if (nVar3 != null) {
                    z10 = nVar3.f15069b;
                    j12 = j10 & 52;
                    if (j12 == 0) {
                        if (i1Var != null) {
                            z12 = i1Var.L.U();
                        } else {
                            z12 = false;
                        }
                        if (j12 != 0) {
                            j10 = z12 ? j10 | 128 : j10 | 64;
                        }
                    } else {
                        z12 = false;
                    }
                    if ((j10 & 50) != 0) {
                        if (i1Var != null) {
                            nVar2 = i1Var.U1;
                        } else {
                            nVar2 = null;
                        }
                        k0(1, nVar2);
                        if (nVar2 != null) {
                            z11 = nVar2.f15069b;
                            if ((j10 & 48) != 0 && i1Var != null) {
                                i1Var.L.N();
                            }
                        }
                    }
                    z11 = false;
                    if ((j10 & 48) != 0) {
                        i1Var.L.N();
                    }
                }
            }
            z10 = false;
            j12 = j10 & 52;
            if (j12 == 0) {
            }
            if ((j10 & 50) != 0) {
            }
            z11 = false;
            if ((j10 & 48) != 0) {
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
        }
        if ((128 & j10) != 0) {
            if (i1Var != null) {
                nVar = i1Var.f34524a2;
            } else {
                nVar = null;
            }
            k0(2, nVar);
            if (nVar != null) {
                z13 = nVar.f15069b;
                j11 = 52 & j10;
                if (j11 != 0 || !z12) {
                    z13 = false;
                }
                if ((32 & j10) != 0) {
                    this.C.setOnClickListener(this.M);
                    this.E.setOnClickListener(this.K);
                    this.F.setOnClickListener(this.I);
                }
                if ((50 & j10) != 0) {
                    i1.j.b(this.D, this.L, z11);
                    i1.j.b(this.G, this.J, z11);
                }
                if ((48 & j10) != 0) {
                    lj.b.w(this.D, false, null, null);
                }
                if (j11 != 0) {
                    lj.b.w(this.F, z13, null, null);
                }
                if ((j10 & 49) == 0) {
                    lj.b.w(this.G, z10, null, null);
                    return;
                }
                return;
            }
        }
        z13 = false;
        j11 = 52 & j10;
        if (j11 != 0) {
        }
        z13 = false;
        if ((32 & j10) != 0) {
        }
        if ((50 & j10) != 0) {
        }
        if ((48 & j10) != 0) {
        }
        if (j11 != 0) {
        }
        if ((j10 & 49) == 0) {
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
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            wl.i1 i1Var = this.H;
                            if (i1Var != null) {
                                z10 = true;
                            }
                            if (z10) {
                                i1Var.getClass();
                                i1Var.V.c(new fo.q());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    wl.i1 i1Var2 = this.H;
                    if (i1Var2 != null) {
                        z10 = true;
                    }
                    if (z10) {
                        i1Var2.getClass();
                        i1Var2.V.c(new fo.a3());
                        return;
                    }
                    return;
                }
                wl.i1 i1Var3 = this.H;
                if (i1Var3 != null) {
                    z10 = true;
                }
                if (z10) {
                    i1Var3.getClass();
                    i1Var3.V.c(new fo.j3());
                    return;
                }
                return;
            }
            wl.i1 i1Var4 = this.H;
            if (i1Var4 != null) {
                z10 = true;
            }
            if (z10) {
                i1Var4.getClass();
                i1Var4.V.c(new fo.o());
                return;
            }
            return;
        }
        wl.i1 i1Var5 = this.H;
        if (i1Var5 != null) {
            z10 = true;
        }
        if (z10) {
            i1Var5.M1(wl.j2.BOTTOM);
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
                    this.N |= 4;
                }
                return true;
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

    @Override // ij.jb
    public final void n0(wl.i1 i1Var) {
        this.H = i1Var;
        synchronized (this) {
            this.N |= 16;
        }
        o(207);
        f0();
    }
}
