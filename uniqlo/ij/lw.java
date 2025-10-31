package ij;

import am.e;
import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewProductListStoreInventoryBindingImpl.java */
/* loaded from: classes2.dex */
public final class lw extends kw implements c.a {
    public static final SparseIntArray J;

    @NonNull
    public final ConstraintLayout G;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lw(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[2], r6, (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, J);
        TextView textView = (TextView) b02[3];
        this.I = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        e.g gVar;
        boolean z12;
        String str;
        boolean z13;
        int i10;
        String str2;
        boolean z14;
        int i11;
        int I;
        h1.o<e.g> oVar;
        an.a0 a0Var;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        zl.m1 m1Var = this.F;
        long j11 = j10 & 7;
        boolean z15 = false;
        if (j11 != 0) {
            if (m1Var != null) {
                oVar = m1Var.Q;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                gVar = oVar.f15070b;
            } else {
                gVar = null;
            }
            if (gVar == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (j11 != 0) {
                if (z11) {
                    j10 |= 16;
                } else {
                    j10 |= 8;
                }
            }
            if ((j10 & 6) != 0) {
                if (m1Var != null) {
                    a0Var = m1Var.f38787w;
                } else {
                    a0Var = null;
                }
                if (a0Var != null) {
                    z10 = a0Var.a1();
                }
            }
            z10 = false;
        } else {
            z10 = false;
            z11 = false;
            gVar = null;
        }
        if ((8 & j10) != 0) {
            if (gVar != null) {
                str = gVar.f1255b;
            } else {
                str = null;
            }
            if (str != null) {
                z12 = str.isEmpty();
            } else {
                z12 = false;
            }
        } else {
            z12 = false;
            str = null;
        }
        long j12 = j10 & 7;
        if (j12 != 0) {
            if (z11) {
                z14 = true;
            } else {
                z14 = z12;
            }
            if (j12 != 0) {
                if (z14) {
                    j10 = j10 | 64 | 256 | 1024;
                } else {
                    j10 = j10 | 32 | 128 | 512;
                }
            }
            boolean z16 = !z14;
            Resources resources = this.C.getResources();
            if (z14) {
                i11 = R.string.text_search_filter_select_store;
            } else {
                i11 = R.string.text_search_filter_change_store;
            }
            str2 = resources.getString(i11);
            if (z14) {
                I = h1.v.I(this.E, R.color.secondary);
            } else {
                I = h1.v.I(this.E, R.color.primary_black);
            }
            i10 = I;
            z13 = z16;
            z15 = z14;
        } else {
            z13 = false;
            i10 = 0;
            str2 = null;
        }
        if ((j10 & 512) != 0 && gVar != null) {
            str = gVar.f1255b;
        }
        long j13 = 7 & j10;
        if (j13 != 0) {
            if (z15) {
                str = this.E.getResources().getString(R.string.text_search_filter_select_store_message_01);
            }
        } else {
            str = null;
        }
        if (j13 != 0) {
            i1.i.c(this.C, str2);
            lj.b.w(this.D, z13, null, null);
            i1.i.c(this.E, str);
            this.E.setTextColor(i10);
        }
        if ((4 & j10) != 0) {
            this.C.setOnClickListener(this.H);
        }
        if ((j10 & 6) != 0) {
            lj.b.w(this.G, z10, null, null);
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
            this.I = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        zl.m1 m1Var = this.F;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.f38788w0.c(an.o1.f1589a);
        }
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

    @Override // ij.kw
    public final void n0(zl.m1 m1Var) {
        this.F = m1Var;
        synchronized (this) {
            this.I |= 2;
        }
        o(111);
        f0();
    }
}
