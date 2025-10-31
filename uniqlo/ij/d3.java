package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellFilterGroupBindingImpl.java */
/* loaded from: classes2.dex */
public final class d3 extends c3 {
    public static final SparseIntArray I;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.header, 3);
        sparseIntArray.put(R.id.accordion_button, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d3(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, I);
        ImageView imageView = (ImageView) b02[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        TextView textView = (TextView) b02[2];
        TextView textView2 = (TextView) b02[1];
        this.H = -1L;
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        boolean z10;
        String str;
        String str2;
        boolean z11;
        h1.o<String> oVar;
        h1.n nVar;
        h1.o<String> oVar2;
        boolean z12;
        int i11;
        long j11;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        dm.w wVar = this.G;
        long j12 = 144;
        boolean z13 = false;
        if ((151 & j10) != 0) {
            long j13 = j10 & 144;
            if (j13 != 0) {
                if (wVar != null) {
                    z12 = wVar.s();
                } else {
                    z12 = false;
                }
                if (j13 != 0) {
                    if (z12) {
                        j11 = 512;
                    } else {
                        j11 = 256;
                    }
                    j10 |= j11;
                }
                TextView textView = this.F;
                if (z12) {
                    i11 = R.color.tertiary_gray_350;
                } else {
                    i11 = R.color.primary_black;
                }
                i10 = h1.v.I(textView, i11);
                z11 = !z12;
            } else {
                i10 = 0;
                z11 = false;
            }
            if ((j10 & 145) != 0) {
                if (wVar != null) {
                    oVar2 = wVar.f12101q;
                } else {
                    oVar2 = null;
                }
                k0(0, oVar2);
                if (oVar2 != null) {
                    str2 = oVar2.f15070b;
                    if ((j10 & 146) != 0) {
                        if (wVar != null) {
                            nVar = wVar.f12104t;
                        } else {
                            nVar = null;
                        }
                        k0(1, nVar);
                        if (nVar != null) {
                            z13 = nVar.f15069b;
                        }
                    }
                    if ((j10 & 148) != 0) {
                        if (wVar != null) {
                            oVar = wVar.f12103s;
                        } else {
                            oVar = null;
                        }
                        k0(2, oVar);
                        if (oVar != null) {
                            str = oVar.f15070b;
                            j12 = 144;
                            boolean z14 = z13;
                            z13 = z11;
                            z10 = z14;
                        }
                    }
                    str = null;
                    j12 = 144;
                    boolean z142 = z13;
                    z13 = z11;
                    z10 = z142;
                }
            }
            str2 = null;
            if ((j10 & 146) != 0) {
            }
            if ((j10 & 148) != 0) {
            }
            str = null;
            j12 = 144;
            boolean z1422 = z13;
            z13 = z11;
            z10 = z1422;
        } else {
            i10 = 0;
            z10 = false;
            str = null;
            str2 = null;
        }
        if ((j12 & j10) != 0) {
            this.D.setClickable(z13);
            this.F.setTextColor(i10);
        }
        if ((148 & j10) != 0) {
            i1.i.c(this.E, str);
        }
        if ((j10 & 146) != 0) {
            lj.b.w(this.E, z10, null, null);
        }
        if ((j10 & 145) != 0) {
            i1.i.c(this.F, str2);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 128L;
        }
        f0();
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
                    this.H |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.c3
    public final void o0(dm.w wVar) {
        this.G = wVar;
        synchronized (this) {
            this.H |= 16;
        }
        o(211);
        f0();
    }

    @Override // ij.c3
    public final void n0(em.b bVar) {
    }
}
