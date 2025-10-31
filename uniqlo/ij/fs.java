package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutSizeSolutionBindingImpl.java */
/* loaded from: classes2.dex */
public final class fs extends es implements c.a {
    public static final SparseIntArray R;
    public final mj.c M;
    public final mj.c N;
    public final mj.c O;
    public final mj.c P;
    public long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.img_bar, 9);
        sparseIntArray.put(R.id.tv_label_size_chart, 10);
        sparseIntArray.put(R.id.img_size_chart, 11);
        sparseIntArray.put(R.id.cl_size_chart_details, 12);
        sparseIntArray.put(R.id.tv_title, 13);
        sparseIntArray.put(R.id.tv_description, 14);
        sparseIntArray.put(R.id.img_next, 15);
        sparseIntArray.put(R.id.img_length_height_by_guide, 16);
        sparseIntArray.put(R.id.cl_length_height_by_guide_details, 17);
        sparseIntArray.put(R.id.tv_title_length_height_by_guide, 18);
        sparseIntArray.put(R.id.tv_description_length_height_by_guide, 19);
        sparseIntArray.put(R.id.img_navigate_length_height_by_guide, 20);
        sparseIntArray.put(R.id.cl_size_assist_details, 21);
        sparseIntArray.put(R.id.img_styling_by_height, 22);
        sparseIntArray.put(R.id.cl_styling_by_height_details, 23);
        sparseIntArray.put(R.id.tv_title_styling_by_height, 24);
        sparseIntArray.put(R.id.tv_description_styling_by_height, 25);
        sparseIntArray.put(R.id.img_navigation_styling_by_height, 26);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fs(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r16, r17, r18);
        Object[] b02 = h1.v.b0(fVar, view, 27, null, R);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[3];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) b02[1];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) b02[8];
        ImageView imageView = (ImageView) b02[7];
        ImageView imageView2 = (ImageView) b02[4];
        TextView textView = (TextView) b02[6];
        TextView textView2 = (TextView) b02[5];
        this.Q = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.M = new mj.c(this, 1);
        this.N = new mj.c(this, 2);
        this.O = new mj.c(this, 4);
        this.P = new mj.c(this, 3);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014f  */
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
        boolean z14;
        boolean z15;
        boolean z16;
        long j11;
        long j12;
        Integer num;
        h1.n nVar;
        h1.n nVar2;
        boolean z17;
        long j13;
        long j14;
        h1.n nVar3;
        h1.n nVar4;
        h1.n nVar5;
        h1.n nVar6;
        h1.n nVar7;
        synchronized (this) {
            j10 = this.Q;
            this.Q = 0L;
        }
        wl.i1 i1Var = this.K;
        boolean z18 = false;
        if ((895 & j10) != 0) {
            if ((j10 & 770) != 0) {
                if (i1Var != null) {
                    nVar7 = i1Var.P4;
                } else {
                    nVar7 = null;
                }
                k0(1, nVar7);
                if (nVar7 != null) {
                    z10 = nVar7.f15069b;
                    if ((j10 & 772) != 0) {
                        if (i1Var != null) {
                            nVar6 = i1Var.T1;
                        } else {
                            nVar6 = null;
                        }
                        k0(2, nVar6);
                        if (nVar6 != null) {
                            z11 = nVar6.f15069b;
                            j13 = j10 & 777;
                            if (j13 != 0) {
                                if (i1Var != null) {
                                    nVar5 = i1Var.f34531b4;
                                } else {
                                    nVar5 = null;
                                }
                                k0(3, nVar5);
                                if (nVar5 != null) {
                                    z13 = nVar5.f15069b;
                                } else {
                                    z13 = false;
                                }
                                if (j13 != 0) {
                                    j10 = z13 ? j10 | 2048 : j10 | 1024;
                                }
                            } else {
                                z13 = false;
                            }
                            if ((j10 & 784) != 0) {
                                if (i1Var != null) {
                                    nVar4 = i1Var.g4;
                                } else {
                                    nVar4 = null;
                                }
                                k0(4, nVar4);
                                if (nVar4 != null) {
                                    z12 = nVar4.f15069b;
                                    j14 = j10 & 864;
                                    if (j14 == 0) {
                                        if (i1Var != null) {
                                            nVar3 = i1Var.f34550f4;
                                        } else {
                                            nVar3 = null;
                                        }
                                        k0(6, nVar3);
                                        if (nVar3 != null) {
                                            z14 = nVar3.f15069b;
                                        } else {
                                            z14 = false;
                                        }
                                        if (j14 != 0) {
                                            if (z14) {
                                                j10 |= 8192;
                                            } else {
                                                j10 |= 4096;
                                            }
                                        }
                                    } else {
                                        z14 = false;
                                    }
                                }
                            }
                            z12 = false;
                            j14 = j10 & 864;
                            if (j14 == 0) {
                            }
                        }
                    }
                    z11 = false;
                    j13 = j10 & 777;
                    if (j13 != 0) {
                    }
                    if ((j10 & 784) != 0) {
                    }
                    z12 = false;
                    j14 = j10 & 864;
                    if (j14 == 0) {
                    }
                }
            }
            z10 = false;
            if ((j10 & 772) != 0) {
            }
            z11 = false;
            j13 = j10 & 777;
            if (j13 != 0) {
            }
            if ((j10 & 784) != 0) {
            }
            z12 = false;
            j14 = j10 & 864;
            if (j14 == 0) {
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        if ((j10 & 2048) != 0) {
            if (i1Var != null) {
                nVar2 = i1Var.f34536c4;
            } else {
                nVar2 = null;
            }
            k0(0, nVar2);
            if (nVar2 != null) {
                z17 = nVar2.f15069b;
            } else {
                z17 = false;
            }
            z15 = !z17;
        } else {
            z15 = false;
        }
        if ((j10 & 8192) != 0) {
            if (i1Var != null) {
                nVar = i1Var.f34526a4;
            } else {
                nVar = null;
            }
            k0(5, nVar);
            if (nVar != null) {
                z16 = nVar.f15069b;
                j11 = 777 & j10;
                if (j11 != 0 || !z13) {
                    z15 = false;
                }
                j12 = 864 & j10;
                if (j12 != 0 && z14) {
                    z18 = z16;
                }
                if ((j10 & 512) != 0) {
                    this.C.setOnClickListener(this.N);
                    this.E.setOnClickListener(this.M);
                    this.F.setOnClickListener(this.O);
                }
                if ((j10 & 784) != 0) {
                    lj.b.w(this.C, z12, null, null);
                }
                if ((j10 & 776) != 0) {
                    this.D.setEnabled(z13);
                    this.G.setEnabled(z13);
                    this.H.setEnabled(z13);
                    this.I.setEnabled(z13);
                    this.J.setEnabled(z13);
                }
                if (j11 != 0) {
                    i1.j.b(this.D, this.P, z15);
                }
                if (j12 == 0) {
                    num = null;
                    lj.b.w(this.D, z18, null, null);
                } else {
                    num = null;
                }
                if ((772 & j10) != 0) {
                    lj.b.w(this.E, z11, num, num);
                }
                if ((j10 & 770) == 0) {
                    lj.b.w(this.F, z10, num, num);
                    return;
                }
                return;
            }
        }
        z16 = false;
        j11 = 777 & j10;
        if (j11 != 0) {
        }
        z15 = false;
        j12 = 864 & j10;
        if (j12 != 0) {
            z18 = z16;
        }
        if ((j10 & 512) != 0) {
        }
        if ((j10 & 784) != 0) {
        }
        if ((j10 & 776) != 0) {
        }
        if (j11 != 0) {
        }
        if (j12 == 0) {
        }
        if ((772 & j10) != 0) {
        }
        if ((j10 & 770) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.Q != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.Q = 512L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        String str;
        boolean z10 = false;
        boolean z11 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        wl.i1 i1Var = this.K;
                        if (i1Var != null) {
                            z10 = true;
                        }
                        if (z10) {
                            i1Var.P1(xl.e1.HINT);
                            return;
                        }
                        return;
                    }
                    return;
                }
                wl.i1 i1Var2 = this.K;
                if (i1Var2 == null) {
                    z11 = false;
                }
                if (z11) {
                    hj.a.b(i1Var2.H, "Products", "click_my_size_assist", null, 0L, i1Var2.D3, null, null, null, null, null, null, null, null, null, 131004);
                    hj.j.t(i1Var2.I, "product_detail", "click_my_size_assist", i1Var2.R1.f15070b, null, null, null, null, null, null, null, Integer.valueOf(i1Var2.f34541d4.f15069b ? 1 : 0), null, null, null, null, null, null, null, null, 1046520);
                    i1Var2.f34568j4.s(false);
                    i1Var2.f34636y.O();
                    i1Var2.V.c(new fo.c());
                    ho.h.f16129y0.getClass();
                    ho.h hVar = ho.h.A0;
                    if (hVar != null) {
                        hVar.s0();
                        return;
                    }
                    return;
                }
                return;
            }
            wl.i1 i1Var3 = this.K;
            if (i1Var3 != null) {
                z10 = true;
            }
            if (z10) {
                hj.j jVar = i1Var3.I;
                xl.y yVar = i1Var3.f34605r3;
                if (yVar != null) {
                    str = yVar.f36174b;
                } else {
                    str = null;
                }
                hj.j.t(jVar, "l4", "click_length_guide", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                i1Var3.V.c(new fo.m());
                ho.h.f16129y0.getClass();
                ho.h hVar2 = ho.h.A0;
                if (hVar2 != null) {
                    hVar2.s0();
                    return;
                }
                return;
            }
            return;
        }
        wl.i1 i1Var4 = this.K;
        if (i1Var4 != null) {
            z10 = true;
        }
        if (z10) {
            i1Var4.M1(wl.j2.TOP);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        switch (i10) {
            case 0:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 64;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // ij.es
    public final void n0(wl.i1 i1Var) {
        this.K = i1Var;
        synchronized (this) {
            this.Q |= 256;
        }
        o(207);
        f0();
    }
}
