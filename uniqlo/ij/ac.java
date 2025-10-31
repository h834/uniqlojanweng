package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import mj.c;

/* compiled from: CellProductItemStoreInventoriesBindingImpl.java */
/* loaded from: classes2.dex */
public final class ac extends zb implements c.a {
    public static final v.f P;
    public static final SparseIntArray Q;

    @NonNull
    public final ConstraintLayout L;

    @NonNull
    public final ConstraintLayout M;
    public final mj.c N;
    public long O;

    static {
        v.f fVar = new v.f(14);
        P = fVar;
        fVar.a(1, new int[]{8}, new int[]{R.layout.cell_product_item_store_inventory_status_placeholder}, new String[]{"cell_product_item_store_inventory_status_placeholder"});
        fVar.a(3, new int[]{9}, new int[]{R.layout.cell_product_item_store_list}, new String[]{"cell_product_item_store_list"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.divider1, 10);
        sparseIntArray.put(R.id.divider2, 11);
        sparseIntArray.put(R.id.store_list_no_location_permission_description, 12);
        sparseIntArray.put(R.id.divider3, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ac(@NonNull View view, h1.f fVar) {
        super(fVar, view, r5, r6, r7, r8, r9, r10, r11);
        Object[] b02 = h1.v.b0(fVar, view, 14, P, Q);
        FrameLayout frameLayout = (FrameLayout) b02[5];
        TextView textView = (TextView) b02[4];
        fc fcVar = (fc) b02[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        hc hcVar = (hc) b02[9];
        FrameLayout frameLayout2 = (FrameLayout) b02[2];
        Button button = (Button) b02[7];
        this.O = -1L;
        this.C.setTag(null);
        ((FrameLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[3];
        this.L = constraintLayout2;
        constraintLayout2.setTag(null);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) b02[6];
        this.M = constraintLayout3;
        constraintLayout3.setTag(null);
        this.D.setTag(null);
        fc fcVar2 = this.E;
        if (fcVar2 != null) {
            fcVar2.f15088s = this;
        }
        this.F.setTag(null);
        hc hcVar2 = this.G;
        if (hcVar2 != null) {
            hcVar2.f15088s = this;
        }
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.N = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014c  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        String str;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        long j11;
        h1.n nVar;
        h1.n nVar2;
        long j12;
        h1.o<gk.l> oVar;
        gk.l lVar;
        int i12;
        long j13;
        long j14;
        long j15;
        synchronized (this) {
            j10 = this.O;
            this.O = 0L;
        }
        Boolean bool = this.K;
        wl.i1 i1Var = this.J;
        long j16 = j10 & 160;
        boolean z16 = false;
        if (j16 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j16 != 0) {
                if (i02) {
                    j14 = j10 | 512;
                    j15 = 2097152;
                } else {
                    j14 = j10 | 256;
                    j15 = 1048576;
                }
                j10 = j14 | j15;
            }
            i10 = 8;
            if (i02) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            if (!i02) {
                i10 = 0;
            }
        } else {
            i10 = 0;
            i11 = 0;
        }
        if ((j10 & 199) != 0) {
            if (i1Var != null) {
                oVar = i1Var.H2;
            } else {
                oVar = null;
            }
            k0(2, oVar);
            if (oVar != null) {
                lVar = oVar.f15070b;
            } else {
                lVar = null;
            }
            gk.l lVar2 = gk.l.RECOMMEND;
            if (lVar == lVar2) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (lVar != lVar2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((j10 & 196) != 0) {
                if (z11) {
                    j13 = 2048;
                } else {
                    j13 = 1024;
                }
                j10 |= j13;
            }
            if ((j10 & 199) != 0) {
                if (z11) {
                    j10 |= 524288;
                } else {
                    j10 |= 262144;
                }
            }
            if ((j10 & 199) != 0) {
                if (z10) {
                    j10 |= 8192;
                } else {
                    j10 |= 4096;
                }
            }
            if ((j10 & 196) != 0) {
                Resources resources = this.D.getResources();
                if (z11) {
                    i12 = R.string.text_store_recommendation_based_on_usage_history;
                } else {
                    i12 = R.string.text_store_displayed_based_on_gps_information;
                }
                str = resources.getString(i12);
                if ((270336 & j10) == 0) {
                    if (i1Var != null) {
                        nVar2 = i1Var.S2;
                    } else {
                        nVar2 = null;
                    }
                    k0(0, nVar2);
                    if (nVar2 != null) {
                        z12 = nVar2.f15069b;
                    } else {
                        z12 = false;
                    }
                    if ((j10 & 262144) != 0) {
                        if (z12) {
                            j12 = 32768;
                        } else {
                            j12 = 16384;
                        }
                        j10 |= j12;
                    }
                    long j17 = j10 & 8192;
                    if (j17 != 0) {
                        z13 = !z12;
                        if (j17 != 0) {
                            if (z13) {
                                j10 |= 131072;
                            } else {
                                j10 |= 65536;
                            }
                        }
                    } else {
                        z13 = false;
                    }
                } else {
                    z12 = false;
                    z13 = false;
                }
                if ((j10 & 98304) == 0) {
                    if (i1Var != null) {
                        nVar = i1Var.R2;
                    } else {
                        nVar = null;
                    }
                    k0(1, nVar);
                    if (nVar != null) {
                        z14 = nVar.f15069b;
                    } else {
                        z14 = false;
                    }
                    if ((j10 & 65536) != 0) {
                        z15 = !z14;
                    } else {
                        z15 = false;
                    }
                } else {
                    z14 = false;
                    z15 = false;
                }
                if ((j10 & 262144) != 0 || !z12) {
                    z14 = false;
                }
                if ((j10 & 8192) == 0) {
                    if (z13) {
                        z15 = true;
                    }
                } else {
                    z15 = false;
                }
                j11 = 199 & j10;
                if (j11 == 0) {
                    if (z10) {
                        z16 = z15;
                    }
                    if (z11) {
                        z14 = true;
                    }
                } else {
                    z14 = false;
                }
                if (j11 != 0) {
                    lj.b.w(this.C, z16, null, null);
                    lj.b.w(this.H, z14, null, null);
                }
                if ((160 & j10) != 0) {
                    this.L.setVisibility(i11);
                    this.M.setVisibility(i11);
                    this.F.setVisibility(i10);
                }
                if ((196 & j10) != 0) {
                    i1.i.c(this.D, str);
                }
                if ((128 & j10) != 0) {
                    this.E.n0(Boolean.FALSE);
                    this.I.setOnClickListener(this.N);
                }
                if ((j10 & 192) != 0) {
                    this.G.n0(i1Var);
                }
                this.E.D();
                this.G.D();
            }
        } else {
            z10 = false;
            z11 = false;
        }
        str = null;
        if ((270336 & j10) == 0) {
        }
        if ((j10 & 98304) == 0) {
        }
        if ((j10 & 262144) != 0) {
        }
        z14 = false;
        if ((j10 & 8192) == 0) {
        }
        j11 = 199 & j10;
        if (j11 == 0) {
        }
        if (j11 != 0) {
        }
        if ((160 & j10) != 0) {
        }
        if ((196 & j10) != 0) {
        }
        if ((128 & j10) != 0) {
        }
        if ((j10 & 192) != 0) {
        }
        this.E.D();
        this.G.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.O != 0) {
                return true;
            }
            if (this.E.X() || this.G.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.O = 128L;
        }
        this.E.Z();
        this.G.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.i1 i1Var = this.J;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (!i1Var.S2.f15069b) {
                i1Var.M0.c(an.o1.f1589a);
            } else if (!i1Var.R2.f15069b) {
                i1Var.L0.c(an.o1.f1589a);
            }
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
                            this.O |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.O |= 8;
                    }
                    return true;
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

    @Override // ij.zb
    public final void n0(Boolean bool) {
        this.K = bool;
        synchronized (this) {
            this.O |= 32;
        }
        o(170);
        f0();
    }

    @Override // ij.zb
    public final void o0(wl.i1 i1Var) {
        this.J = i1Var;
        synchronized (this) {
            this.O |= 64;
        }
        o(207);
        f0();
    }
}
