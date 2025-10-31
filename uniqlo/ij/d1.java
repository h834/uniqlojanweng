package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellCategoryImagePlusTextBindingImpl.java */
/* loaded from: classes2.dex */
public final class d1 extends c1 implements c.a {
    public static final SparseIntArray P;
    public final mj.c N;
    public long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.text_info_container, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d1(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, P);
        TextView textView = (TextView) b02[4];
        ImageView imageView = (ImageView) b02[2];
        TextView textView2 = (TextView) b02[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        VideoImageERWidget videoImageERWidget = (VideoImageERWidget) b02[1];
        this.O = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.N = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        float f10;
        int i10;
        long j11;
        long j12;
        Resources resources;
        int i11;
        long j13;
        synchronized (this) {
            j10 = this.O;
            this.O = 0L;
        }
        String str3 = this.I;
        ek.j0 j0Var = this.H;
        Boolean bool = this.L;
        Boolean bool2 = this.M;
        if ((j10 & 66) != 0 && j0Var != null) {
            str = j0Var.f13103a;
            str2 = j0Var.f13104b;
        } else {
            str = null;
            str2 = null;
        }
        long j14 = j10 & 80;
        if (j14 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j14 != 0) {
                if (i02) {
                    j13 = 256;
                } else {
                    j13 = 128;
                }
                j10 |= j13;
            }
            if (i02) {
                resources = this.F.getResources();
                i11 = R.dimen.xm_spacing;
            } else {
                resources = this.F.getResources();
                i11 = R.dimen.no_spacer;
            }
            f10 = resources.getDimension(i11);
        } else {
            f10 = 0.0f;
        }
        float f11 = f10;
        long j15 = j10 & 96;
        int i12 = 0;
        if (j15 != 0) {
            boolean i03 = h1.v.i0(bool2);
            if (j15 != 0) {
                if (i03) {
                    j11 = j10 | 1024;
                    j12 = 4096;
                } else {
                    j11 = j10 | 512;
                    j12 = 2048;
                }
                j10 = j11 | j12;
            }
            if (i03) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            if (!i03) {
                i12 = 4;
            }
        } else {
            i10 = 0;
        }
        if ((j10 & 66) != 0) {
            i1.i.c(this.C, str2);
            i1.i.c(this.E, str);
        }
        if ((j10 & 96) != 0) {
            this.D.setVisibility(i12);
            this.G.setVisibility(i10);
        }
        if ((65 & j10) != 0) {
            lj.b.l(this.D, str3, false, null, false, false, null);
        }
        if ((64 & j10) != 0) {
            this.F.setOnClickListener(this.N);
        }
        if ((j10 & 80) != 0) {
            lj.b.q(this.F, f11);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.O != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.O = 64L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        ak.d dVar = this.J;
        ek.t tVar = this.K;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.x(tVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.c1
    public final void n0(ek.t tVar) {
        this.K = tVar;
        synchronized (this) {
            this.O |= 8;
        }
        o(36);
        f0();
    }

    @Override // ij.c1
    public final void o0(String str) {
        this.I = str;
        synchronized (this) {
            this.O |= 1;
        }
        o(64);
        f0();
    }

    @Override // ij.c1
    public final void p0(Boolean bool) {
        this.M = bool;
        synchronized (this) {
            this.O |= 32;
        }
        o(81);
        f0();
    }

    @Override // ij.c1
    public final void q0(Boolean bool) {
        this.L = bool;
        synchronized (this) {
            this.O |= 16;
        }
        o(90);
        f0();
    }

    @Override // ij.c1
    public final void r0(ek.j0 j0Var) {
        this.H = j0Var;
        synchronized (this) {
            this.O |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.c1
    public final void s0(ak.d dVar) {
        this.J = dVar;
        synchronized (this) {
            this.O |= 4;
        }
        o(211);
        f0();
    }
}
