package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import mj.c;
import rj.a;

/* compiled from: ViewProductListSortBindingImpl.java */
/* loaded from: classes2.dex */
public final class jw extends iw implements c.a {
    public static final v.f K;
    public static final SparseIntArray L;
    public final ow H;
    public final mj.c I;
    public long J;

    static {
        v.f fVar = new v.f(9);
        K = fVar;
        fVar.a(0, new int[]{4}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.top_edge, 5);
        sparseIntArray.put(R.id.bottom_edge, 6);
        sparseIntArray.put(R.id.start_edge, 7);
        sparseIntArray.put(R.id.end_edge, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jw(@NonNull View view, h1.f fVar) {
        super(fVar, view, r5, r6, r7, r8);
        Object[] b02 = h1.v.b0(fVar, view, 9, K, L);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        TextView textView = (TextView) b02[1];
        TextView textView2 = (TextView) b02[2];
        View view2 = (View) b02[3];
        this.J = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ow owVar = (ow) b02[4];
        this.H = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015f  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i11;
        int i12;
        String str;
        long j11;
        h1.q qVar;
        h1.q qVar2;
        h1.n nVar;
        long j12;
        long j13;
        a.b bVar;
        h1.n nVar2;
        long j14;
        h1.n nVar3;
        h1.n nVar4;
        boolean z15;
        long j15;
        h1.n nVar5;
        boolean z16;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        zl.m1 m1Var = this.G;
        float f10 = 0.0f;
        if ((1023 & j10) != 0) {
            if ((j10 & 769) != 0) {
                if (m1Var != null) {
                    nVar5 = m1Var.D0;
                } else {
                    nVar5 = null;
                }
                k0(0, nVar5);
                if (nVar5 != null) {
                    z16 = nVar5.f15069b;
                } else {
                    z16 = false;
                }
                z10 = !z16;
            } else {
                z10 = false;
            }
            long j16 = j10 & 776;
            if (j16 != 0) {
                if (m1Var != null) {
                    nVar4 = m1Var.f38764i1;
                } else {
                    nVar4 = null;
                }
                k0(3, nVar4);
                if (nVar4 != null) {
                    z15 = nVar4.f15069b;
                } else {
                    z15 = false;
                }
                if (j16 != 0) {
                    if (z15) {
                        j15 = 32768;
                    } else {
                        j15 = 16384;
                    }
                    j10 |= j15;
                }
                if (!z15) {
                    i10 = 8;
                    j12 = j10 & 854;
                    if (j12 == 0) {
                        if (m1Var != null) {
                            nVar3 = m1Var.K0;
                        } else {
                            nVar3 = null;
                        }
                        k0(4, nVar3);
                        if (nVar3 != null) {
                            z12 = nVar3.f15069b;
                        } else {
                            z12 = false;
                        }
                        if (j12 != 0) {
                            if (z12) {
                                j10 |= 131072;
                            } else {
                                j10 |= 65536;
                            }
                        }
                    } else {
                        z12 = false;
                    }
                    j13 = j10 & 800;
                    if (j13 == 0) {
                        if (m1Var != null) {
                            nVar2 = m1Var.E0;
                        } else {
                            nVar2 = null;
                        }
                        k0(5, nVar2);
                        if (nVar2 != null) {
                            z13 = nVar2.f15069b;
                        } else {
                            z13 = false;
                        }
                        if (j13 != 0) {
                            if (z13) {
                                j14 = 2048;
                            } else {
                                j14 = 1024;
                            }
                            j10 |= j14;
                        }
                        if (z13) {
                            f10 = 2.0f;
                        }
                    } else {
                        z13 = false;
                    }
                    if ((j10 & 896) != 0) {
                        if (m1Var != null) {
                            bVar = m1Var.f29714f;
                        } else {
                            bVar = null;
                        }
                        k0(7, bVar);
                        if (bVar != null) {
                            z11 = bVar.f15069b;
                        }
                    }
                    z11 = false;
                }
            }
            i10 = 0;
            j12 = j10 & 854;
            if (j12 == 0) {
            }
            j13 = j10 & 800;
            if (j13 == 0) {
            }
            if ((j10 & 896) != 0) {
            }
            z11 = false;
        } else {
            z10 = false;
            i10 = 0;
            z11 = false;
            z12 = false;
            z13 = false;
        }
        float f11 = f10;
        long j17 = j10 & 65536;
        if (j17 != 0) {
            if (m1Var != null) {
                nVar = m1Var.f38768k1;
            } else {
                nVar = null;
            }
            k0(2, nVar);
            if (nVar != null) {
                z14 = nVar.f15069b;
            } else {
                z14 = false;
            }
            if (j17 != 0) {
                if (z14) {
                    j10 |= 8192;
                } else {
                    j10 |= 4096;
                }
            }
        } else {
            z14 = false;
        }
        if ((j10 & 4096) != 0) {
            if (m1Var != null) {
                qVar2 = m1Var.I0;
            } else {
                qVar2 = null;
            }
            k0(1, qVar2);
            if (qVar2 != null) {
                i11 = qVar2.f15072b;
                if ((j10 & 8192) != 0) {
                    if (m1Var != null) {
                        qVar = m1Var.J0;
                    } else {
                        qVar = null;
                    }
                    k0(6, qVar);
                    if (qVar != null) {
                        i12 = qVar.f15072b;
                        if ((j10 & 65536) != 0) {
                            if (z14) {
                                i11 = i12;
                            }
                            str = this.D.getResources().getString(R.string.text_search_result_num, String.valueOf(i11));
                        } else {
                            str = null;
                        }
                        j11 = 854 & j10;
                        if (j11 != 0) {
                            if (z12) {
                                str = this.D.getResources().getString(R.string.text_searching);
                            }
                        } else {
                            str = null;
                        }
                        if ((800 & j10) != 0) {
                            if (h1.v.f15074v >= 21) {
                                this.C.setElevation(f11);
                            }
                            lj.b.w(this.F, z13, null, null);
                        }
                        if (j11 != 0) {
                            i1.i.c(this.D, str);
                        }
                        if ((776 & j10) != 0) {
                            this.D.setVisibility(i10);
                        }
                        if ((512 & j10) != 0) {
                            this.E.setOnClickListener(this.I);
                        }
                        if ((769 & j10) != 0) {
                            lj.b.m(this.E, z10);
                        }
                        if ((j10 & 896) != 0) {
                            this.H.n0(Boolean.valueOf(z11));
                        }
                        this.H.D();
                    }
                }
                i12 = 0;
                if ((j10 & 65536) != 0) {
                }
                j11 = 854 & j10;
                if (j11 != 0) {
                }
                if ((800 & j10) != 0) {
                }
                if (j11 != 0) {
                }
                if ((776 & j10) != 0) {
                }
                if ((512 & j10) != 0) {
                }
                if ((769 & j10) != 0) {
                }
                if ((j10 & 896) != 0) {
                }
                this.H.D();
            }
        }
        i11 = 0;
        if ((j10 & 8192) != 0) {
        }
        i12 = 0;
        if ((j10 & 65536) != 0) {
        }
        j11 = 854 & j10;
        if (j11 != 0) {
        }
        if ((800 & j10) != 0) {
        }
        if (j11 != 0) {
        }
        if ((776 & j10) != 0) {
        }
        if ((512 & j10) != 0) {
        }
        if ((769 & j10) != 0) {
        }
        if ((j10 & 896) != 0) {
        }
        this.H.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.J != 0) {
                return true;
            }
            if (this.H.X()) {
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
        this.H.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        TextView textView;
        zl.m1 m1Var = this.G;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.getClass();
            if (view instanceof TextView) {
                textView = (TextView) view;
            } else {
                textView = null;
            }
            if (textView != null) {
                m1Var.f38781s0.c(textView);
                an.o1 o1Var = an.o1.f1589a;
                m1Var.f38786v0.c(o1Var);
                m1Var.f38773o0.c(o1Var);
            }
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

    @Override // ij.iw
    public final void n0(zl.m1 m1Var) {
        this.G = m1Var;
        synchronized (this) {
            this.J |= 256;
        }
        o(111);
        f0();
    }
}
