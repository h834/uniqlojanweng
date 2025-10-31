package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductPldBindingImpl.java */
/* loaded from: classes2.dex */
public final class yc extends xc {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.baseLayout, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yc(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[3], (ImageView) r0[1], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, J);
        this.I = -1L;
        ((FrameLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0078  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        String str;
        long j11;
        boolean z11;
        boolean z12;
        xl.t0 t0Var;
        boolean z13;
        boolean z14;
        long j12;
        int i10;
        long j13;
        int i11;
        long j14;
        String str2;
        String str3;
        h1.o<xl.t0> oVar;
        boolean z15;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        xl.t0 t0Var2 = this.F;
        Boolean bool = this.H;
        wl.i1 i1Var = this.G;
        long j15 = j10 & 22;
        boolean z16 = false;
        if (j15 != 0) {
            if (t0Var2 != null) {
                z15 = t0Var2.f36120e;
            } else {
                z15 = false;
            }
            z10 = !z15;
            if (j15 != 0) {
                if (z10) {
                    j10 |= 1024;
                } else {
                    j10 |= 512;
                }
            }
            if ((j10 & 18) != 0 && t0Var2 != null) {
                str = t0Var2.f36116a;
                j11 = j10 & 27;
                if (j11 == 0) {
                    if ((j10 & 24) != 0 && i1Var != null) {
                        z11 = i1Var.f34561i2;
                    } else {
                        z11 = false;
                    }
                    if (i1Var != null) {
                        oVar = i1Var.f34575l1;
                    } else {
                        oVar = null;
                    }
                    k0(0, oVar);
                    if (oVar != null) {
                        t0Var = oVar.f15070b;
                    } else {
                        t0Var = null;
                    }
                    if (t0Var != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (j11 != 0) {
                        if (z12) {
                            j10 |= 256;
                        } else {
                            j10 |= 128;
                        }
                    }
                } else {
                    z11 = false;
                    z12 = false;
                    t0Var = null;
                }
                if ((j10 & 256) != 0) {
                    if (t0Var != null) {
                        str2 = t0Var.f36117b;
                    } else {
                        str2 = null;
                    }
                    if (t0Var2 != null) {
                        str3 = t0Var2.f36117b;
                    } else {
                        str3 = null;
                    }
                    if (str2 != null) {
                        z13 = str2.contentEquals(str3);
                        if ((1024 & j10) != 0) {
                            z14 = !h1.v.i0(bool);
                        } else {
                            z14 = false;
                        }
                        j12 = j10 & 27;
                        if (j12 != 0) {
                            if (!z12) {
                                z13 = false;
                            }
                            if (j12 != 0) {
                                if (z13) {
                                    j14 = 64;
                                } else {
                                    j14 = 32;
                                }
                                j10 |= j14;
                            }
                            TextView textView = this.E;
                            if (z13) {
                                i11 = R.color.primary_white;
                            } else {
                                i11 = R.color.primary_black;
                            }
                            i10 = h1.v.I(textView, i11);
                        } else {
                            z13 = false;
                            i10 = 0;
                        }
                        j13 = 22 & j10;
                        if (j13 != 0 && z10) {
                            z16 = z14;
                        }
                        if (j13 != 0) {
                            lj.b.w(this.C, z16, null, null);
                        }
                        if ((16 & j10) != 0) {
                            ImageView imageView = this.D;
                            imageView.setBackground(j.a.a(imageView.getContext(), R.drawable.frame_selected_black));
                        }
                        if ((j10 & 27) != 0) {
                            lj.b.w(this.D, z13, null, null);
                            this.E.setTextColor(i10);
                        }
                        if ((j10 & 24) != 0) {
                            this.E.setIncludeFontPadding(z11);
                        }
                        if ((j10 & 18) != 0) {
                            i1.i.c(this.E, str);
                            return;
                        }
                        return;
                    }
                }
                z13 = false;
                if ((1024 & j10) != 0) {
                }
                j12 = j10 & 27;
                if (j12 != 0) {
                }
                j13 = 22 & j10;
                if (j13 != 0) {
                    z16 = z14;
                }
                if (j13 != 0) {
                }
                if ((16 & j10) != 0) {
                }
                if ((j10 & 27) != 0) {
                }
                if ((j10 & 24) != 0) {
                }
                if ((j10 & 18) != 0) {
                }
            }
        } else {
            z10 = false;
        }
        str = null;
        j11 = j10 & 27;
        if (j11 == 0) {
        }
        if ((j10 & 256) != 0) {
        }
        z13 = false;
        if ((1024 & j10) != 0) {
        }
        j12 = j10 & 27;
        if (j12 != 0) {
        }
        j13 = 22 & j10;
        if (j13 != 0) {
        }
        if (j13 != 0) {
        }
        if ((16 & j10) != 0) {
        }
        if ((j10 & 27) != 0) {
        }
        if ((j10 & 24) != 0) {
        }
        if ((j10 & 18) != 0) {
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
            this.I = 16L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.xc
    public final void n0(xl.t0 t0Var) {
        this.F = t0Var;
        synchronized (this) {
            this.I |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.xc
    public final void o0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.I |= 4;
        }
        o(108);
        f0();
    }

    @Override // ij.xc
    public final void p0(wl.i1 i1Var) {
        this.G = i1Var;
        synchronized (this) {
            this.I |= 8;
        }
        o(207);
        f0();
    }
}
