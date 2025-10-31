package ij;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductItemStoreInventoryBindingImpl.java */
/* loaded from: classes2.dex */
public final class cc extends bc implements c.a {
    public static final v.f L;
    public final mj.c H;
    public final mj.c I;
    public final mj.c J;
    public long K;

    static {
        v.f fVar = new v.f(4);
        L = fVar;
        fVar.a(0, new int[]{3}, new int[]{R.layout.cell_product_item_store_inventory_status}, new String[]{"cell_product_item_store_inventory_status"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cc(@NonNull View view, h1.f fVar) {
        super(fVar, view, (View) r0[1], (ProgressBar) r0[2], (dc) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 4, L, null);
        this.K = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        dc dcVar = this.E;
        if (dcVar != null) {
            dcVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 2);
        this.I = new mj.c(this, 1);
        this.J = new mj.c(this, 3);
        Z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x016c, code lost:
    
        if (r13 == true) goto L113;
     */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        Integer num;
        String str2;
        Integer num2;
        boolean z13;
        boolean z14;
        boolean z15;
        float f10;
        h1.n nVar;
        Drawable drawable;
        boolean z16;
        boolean z17;
        String str3;
        h1.n nVar2;
        boolean z18;
        Resources resources;
        int i10;
        long j11;
        h1.o<String> oVar;
        String str4;
        Boolean bool;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        xl.m1 m1Var = this.G;
        wl.i1 i1Var = this.F;
        boolean z19 = false;
        if ((j10 & 214) != 0) {
            long j12 = j10 & 144;
            if (j12 != 0) {
                if (m1Var != null) {
                    str2 = m1Var.f36003b;
                    num = m1Var.f36005d;
                    num2 = m1Var.f36004c;
                } else {
                    num = null;
                    str2 = null;
                    num2 = null;
                }
                if (num == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (num2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (j12 != 0) {
                    if (z10) {
                        j10 |= 2048;
                    } else {
                        j10 |= 1024;
                    }
                }
                if ((j10 & 144) != 0) {
                    if (z12) {
                        j10 |= 8192;
                    } else {
                        j10 |= 4096;
                    }
                }
            } else {
                z10 = false;
                z12 = false;
                num = null;
                str2 = null;
                num2 = null;
            }
            long j13 = j10 & 208;
            if (j13 != 0) {
                if (m1Var != null) {
                    bool = m1Var.f36008g;
                } else {
                    bool = null;
                }
                z11 = h1.v.i0(bool);
                if (j13 != 0) {
                    if (z11) {
                        j10 |= 32768;
                    } else {
                        j10 |= 16384;
                    }
                }
            } else {
                z11 = false;
            }
            if (m1Var != null) {
                str = m1Var.h;
            } else {
                str = null;
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
            str = null;
            num = null;
            str2 = null;
            num2 = null;
        }
        if ((j10 & 222) != 0) {
            if ((j10 & 194) != 0) {
                if (i1Var != null) {
                    nVar = i1Var.C2;
                } else {
                    nVar = null;
                }
                k0(1, nVar);
                if (nVar != null) {
                    z14 = nVar.f15069b;
                } else {
                    z14 = false;
                }
                z15 = !z14;
            } else {
                z14 = false;
                z15 = false;
                nVar = null;
            }
            long j14 = j10 & 214;
            if (j14 != 0) {
                if (i1Var != null) {
                    oVar = i1Var.D2;
                } else {
                    oVar = null;
                }
                k0(2, oVar);
                if (oVar != null) {
                    str4 = oVar.f15070b;
                } else {
                    str4 = null;
                }
                if (str4 == str) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (j14 != 0) {
                    if (z13) {
                        j10 |= 512;
                    } else {
                        j10 |= 256;
                    }
                }
            } else {
                z13 = false;
            }
            long j15 = j10 & 200;
            if (j15 != 0) {
                if (i1Var != null) {
                    nVar2 = i1Var.T2;
                } else {
                    nVar2 = null;
                }
                k0(3, nVar2);
                if (nVar2 != null) {
                    z18 = nVar2.f15069b;
                } else {
                    z18 = false;
                }
                if (j15 != 0) {
                    if (z18) {
                        j11 = 131072;
                    } else {
                        j11 = 65536;
                    }
                    j10 |= j11;
                }
                if (z18) {
                    resources = this.C.getResources();
                    i10 = R.dimen.s_spacing;
                } else {
                    resources = this.C.getResources();
                    i10 = R.dimen.no_space;
                }
                f10 = resources.getDimension(i10);
            } else {
                f10 = 0.0f;
            }
        } else {
            z13 = false;
            z14 = false;
            z15 = false;
            f10 = 0.0f;
            nVar = null;
        }
        if ((j10 & 1024) != 0) {
            drawable = this.f15082e.getContext().getDrawable(h1.v.h0(num));
        } else {
            drawable = null;
        }
        if ((32768 & j10) != 0 && i1Var != null) {
            z16 = i1Var.c0();
        } else {
            z16 = false;
        }
        if ((j10 & 512) != 0) {
            if (i1Var != null) {
                nVar = i1Var.C2;
            }
            z17 = true;
            k0(1, nVar);
            if (nVar != null) {
                z14 = nVar.f15069b;
            }
        }
        z17 = false;
        if ((4096 & j10) != 0) {
            str3 = this.f15082e.getContext().getString(h1.v.h0(num2));
        } else {
            str3 = null;
        }
        long j16 = 214 & j10;
        if (j16 == 0 || !z13) {
            z17 = false;
        }
        long j17 = j10 & 144;
        if (j17 != 0) {
            if (z10) {
                drawable = j.a.a(this.f15082e.getContext(), R.drawable.ic_storeinventory_unavailable);
            }
            if (z12) {
                str3 = "";
            }
        } else {
            drawable = null;
            str3 = null;
        }
        long j18 = 208 & j10;
        if (j18 != 0 && z11) {
            z19 = z16;
        }
        if ((j10 & 200) != 0) {
            lj.b.n(this.C, f10);
        }
        if (j16 != 0) {
            lj.b.w(this.D, z17, null, null);
        }
        if (j17 != 0) {
            this.E.n0(str3);
            this.E.p0(drawable);
            this.E.u0(str2);
        }
        if ((j10 & 194) != 0) {
            this.E.o0(Boolean.valueOf(z15));
        }
        if ((j10 & 128) != 0) {
            this.E.q0(this.I);
            this.E.r0(this.H);
            this.E.s0(this.J);
        }
        if (j18 != 0) {
            this.E.t0(Boolean.valueOf(z19));
        }
        this.E.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            if (this.E.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 128L;
        }
        this.E.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            String str = "";
            if (i10 != 2) {
                if (i10 == 3) {
                    xl.m1 item = this.G;
                    wl.i1 i1Var = this.F;
                    if (i1Var != null) {
                        z10 = true;
                    }
                    if (z10) {
                        i1Var.getClass();
                        Intrinsics.checkNotNullParameter(item, "item");
                        gk.x xVar = item.f36007f;
                        if (xVar != gk.x.NG_STORE && xVar != gk.x.NOT_CARRIED && xVar != gk.x.NOT_AVAILABLE) {
                            if (xVar == gk.x.UNKNOWN) {
                                i1Var.O();
                                return;
                            }
                            String str2 = item.f36006e;
                            if (str2 == null) {
                                str2 = "";
                            }
                            String str3 = item.h;
                            if (str3 != null) {
                                str = str3;
                            }
                            i1Var.f34579m0.c(new Pair<>(str2, str));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            xl.m1 item2 = this.G;
            wl.i1 i1Var2 = this.F;
            if (i1Var2 != null) {
                z10 = true;
            }
            if (z10) {
                i1Var2.getClass();
                Intrinsics.checkNotNullParameter(item2, "item");
                gk.x xVar2 = item2.f36007f;
                if (xVar2 != gk.x.NG_STORE && xVar2 != gk.x.NOT_CARRIED && xVar2 != gk.x.NOT_AVAILABLE) {
                    if (xVar2 == gk.x.UNKNOWN) {
                        i1Var2.O();
                        return;
                    }
                    String str4 = item2.f36006e;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = item2.h;
                    if (str5 != null) {
                        str = str5;
                    }
                    i1Var2.f34579m0.c(new Pair<>(str4, str));
                    return;
                }
                return;
            }
            return;
        }
        xl.m1 m1Var = this.G;
        wl.i1 i1Var3 = this.F;
        if (i1Var3 != null) {
            z10 = true;
        }
        if (z10) {
            i1Var3.N1(m1Var);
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
                        this.K |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.K |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    @Override // ij.bc
    public final void n0(xl.m1 m1Var) {
        this.G = m1Var;
        synchronized (this) {
            this.K |= 16;
        }
        o(103);
        f0();
    }

    @Override // ij.bc
    public final void o0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.K |= 64;
        }
        o(207);
        f0();
    }
}
