package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductItemSizesBindingImpl.java */
/* loaded from: classes2.dex */
public final class yb extends xb {
    public static final SparseIntArray K;

    @NonNull
    public final TextView I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.sizeRecycler, 6);
        sparseIntArray.put(R.id.sizeColon, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yb(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, (TextView) r0[1], (RecyclerView) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, K);
        TextView textView = (TextView) b02[5];
        LinearLayout linearLayout = (LinearLayout) b02[3];
        TextView textView2 = (TextView) b02[2];
        this.J = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        TextView textView3 = (TextView) b02[4];
        this.I = textView3;
        textView3.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0164  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        String str;
        boolean z11;
        String str2;
        h1.n nVar;
        boolean z12;
        int i10;
        boolean z13;
        boolean z14;
        String str3;
        boolean z15;
        boolean z16;
        long j11;
        long j12;
        boolean z17;
        Integer num;
        boolean z18;
        h1.n nVar2;
        String str4;
        long j13;
        String str5;
        h1.n nVar3;
        h1.o<xl.x0> oVar;
        xl.x0 x0Var;
        h1.o<String> oVar2;
        h1.o<String> oVar3;
        boolean z19;
        h1.n nVar4;
        h1.o<Integer> oVar4;
        Integer num2;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        wl.i1 i1Var = this.H;
        if ((1023 & j10) != 0) {
            if ((j10 & 768) != 0 && i1Var != null) {
                z11 = i1Var.f34561i2;
            } else {
                z11 = false;
            }
            if ((j10 & 769) != 0) {
                if (i1Var != null) {
                    oVar4 = i1Var.f34586n3;
                } else {
                    oVar4 = null;
                }
                k0(0, oVar4);
                if (oVar4 != null) {
                    num2 = oVar4.f15070b;
                } else {
                    num2 = null;
                }
                i10 = h1.v.h0(num2);
            } else {
                i10 = 0;
            }
            if ((j10 & 770) != 0) {
                if (i1Var != null) {
                    nVar = i1Var.f34536c4;
                } else {
                    nVar = null;
                }
                k0(1, nVar);
                if (nVar != null) {
                    z13 = nVar.f15069b;
                } else {
                    z13 = false;
                }
                z14 = !z13;
            } else {
                nVar = null;
                z13 = false;
                z14 = false;
            }
            long j14 = j10 & 774;
            if (j14 != 0) {
                if (i1Var != null) {
                    nVar4 = i1Var.f34531b4;
                } else {
                    nVar4 = null;
                }
                k0(2, nVar4);
                if (nVar4 != null) {
                    z12 = nVar4.f15069b;
                } else {
                    z12 = false;
                }
                if (j14 != 0) {
                    j10 = z12 ? j10 | 8192 : j10 | 4096;
                }
            } else {
                z12 = false;
            }
            if ((j10 & 776) != 0) {
                if (i1Var != null) {
                    oVar3 = i1Var.A4;
                } else {
                    oVar3 = null;
                }
                k0(3, oVar3);
                if (oVar3 != null) {
                    str3 = oVar3.f15070b;
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    z19 = str3.isEmpty();
                } else {
                    z19 = false;
                }
                z15 = !z19;
            } else {
                str3 = null;
                z15 = false;
            }
            if ((j10 & 784) != 0) {
                if (i1Var != null) {
                    oVar2 = i1Var.f34545e4;
                } else {
                    oVar2 = null;
                }
                k0(4, oVar2);
                if (oVar2 != null) {
                    str2 = oVar2.f15070b;
                    if ((j10 & 800) != 0) {
                        if (i1Var != null) {
                            oVar = i1Var.f34570k1;
                        } else {
                            oVar = null;
                        }
                        k0(5, oVar);
                        if (oVar != null) {
                            x0Var = oVar.f15070b;
                        } else {
                            x0Var = null;
                        }
                        if (x0Var != null) {
                            str4 = x0Var.h;
                            j13 = j10 & 960;
                            if (j13 != 0) {
                                if (i1Var != null) {
                                    nVar3 = i1Var.f34550f4;
                                    str5 = str4;
                                } else {
                                    str5 = str4;
                                    nVar3 = null;
                                }
                                k0(7, nVar3);
                                if (nVar3 != null) {
                                    z10 = nVar3.f15069b;
                                } else {
                                    z10 = false;
                                }
                                if (j13 != 0) {
                                    if (z10) {
                                        j10 |= 2048;
                                    } else {
                                        j10 |= 1024;
                                    }
                                }
                                str = str5;
                            } else {
                                str = str4;
                                z10 = false;
                            }
                        }
                    }
                    str4 = null;
                    j13 = j10 & 960;
                    if (j13 != 0) {
                    }
                }
            }
            str2 = null;
            if ((j10 & 800) != 0) {
            }
            str4 = null;
            j13 = j10 & 960;
            if (j13 != 0) {
            }
        } else {
            z10 = false;
            str = null;
            z11 = false;
            str2 = null;
            nVar = null;
            z12 = false;
            i10 = 0;
            z13 = false;
            z14 = false;
            str3 = null;
            z15 = false;
        }
        if ((j10 & 8192) != 0) {
            if (i1Var != null) {
                nVar = i1Var.f34536c4;
            }
            k0(1, nVar);
            if (nVar != null) {
                z13 = nVar.f15069b;
            }
            z14 = true ^ z13;
        }
        if ((j10 & 2048) != 0) {
            if (i1Var != null) {
                nVar2 = i1Var.f34526a4;
            } else {
                nVar2 = null;
            }
            k0(6, nVar2);
            if (nVar2 != null) {
                z16 = nVar2.f15069b;
                j11 = j10 & 960;
                if (j11 != 0 || !z10) {
                    z16 = false;
                }
                j12 = 774 & j10;
                if (j12 == 0) {
                    if (z12) {
                        z18 = z14;
                    } else {
                        z18 = false;
                    }
                    z17 = z18;
                } else {
                    z17 = false;
                }
                if ((776 & j10) != 0) {
                    i1.i.c(this.C, str3);
                    lj.b.w(this.C, z15, null, null);
                }
                if ((772 & j10) != 0) {
                    this.I.setEnabled(z12);
                    this.D.setEnabled(z12);
                }
                if ((j10 & 768) != 0) {
                    this.I.setIncludeFontPadding(z11);
                }
                if ((784 & j10) != 0) {
                    i1.i.c(this.I, str2);
                }
                if ((770 & j10) == 0) {
                    num = null;
                    lj.b.w(this.I, z14, null, null);
                } else {
                    num = null;
                }
                if (j12 != 0) {
                    this.D.setClickable(z17);
                }
                if (j11 != 0) {
                    lj.b.w(this.D, z16, num, num);
                }
                if ((800 & j10) != 0) {
                    i1.i.c(this.E, str);
                }
                if ((j10 & 769) == 0) {
                    this.F.setText(i10);
                    return;
                }
                return;
            }
        }
        z16 = false;
        j11 = j10 & 960;
        if (j11 != 0) {
        }
        z16 = false;
        j12 = 774 & j10;
        if (j12 == 0) {
        }
        if ((776 & j10) != 0) {
        }
        if ((772 & j10) != 0) {
        }
        if ((j10 & 768) != 0) {
        }
        if ((784 & j10) != 0) {
        }
        if ((770 & j10) == 0) {
        }
        if (j12 != 0) {
        }
        if (j11 != 0) {
        }
        if ((800 & j10) != 0) {
        }
        if ((j10 & 769) == 0) {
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
            this.J = 512L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        switch (i10) {
            case 0:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 64;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 128;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // ij.xb
    public final void n0(wl.i1 i1Var) {
        this.H = i1Var;
        synchronized (this) {
            this.J |= 256;
        }
        o(207);
        f0();
    }
}
