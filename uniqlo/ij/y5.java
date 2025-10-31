package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellImagePlusTextHorizontalBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class y5 extends x5 implements c.a {
    public static final SparseIntArray N;

    @NonNull
    public final ConstraintLayout K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.image_video_widget, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y5(@NonNull View view, h1.f fVar) {
        super(fVar, view, (AppCompatTextView) r0[3], (AppCompatTextView) r0[2], (VideoImageERWidget) r0[5], (AppCompatTextView) r0[4], (AppCompatTextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, N);
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        String str3;
        float f10;
        int i10;
        long j11;
        ek.o0 o0Var;
        String str4;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        ek.j0 j0Var = this.H;
        boolean z10 = this.I;
        String str5 = null;
        if ((j10 & 9) != 0) {
            if (j0Var != null) {
                str4 = j0Var.f13103a;
                str2 = j0Var.f13105c;
                str3 = j0Var.f13104b;
                o0Var = j0Var.f13111q;
            } else {
                o0Var = null;
                str4 = null;
                str2 = null;
                str3 = null;
            }
            if (o0Var != null) {
                str5 = o0Var.f13162p;
            }
            str = str5;
            str5 = str4;
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        long j12 = j10 & 10;
        if (j12 != 0) {
            if (j12 != 0) {
                if (z10) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            Resources resources = this.K.getResources();
            if (z10) {
                i10 = R.dimen.xs_spacing;
            } else {
                i10 = R.dimen.no_spacer;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
        }
        if ((9 & j10) != 0) {
            i1.i.c(this.C, str2);
            i1.i.c(this.D, str3);
            i1.i.c(this.F, str);
            i1.i.c(this.G, str5);
        }
        if ((8 & j10) != 0) {
            this.F.setOnClickListener(this.L);
        }
        if ((j10 & 10) != 0) {
            lj.b.r(this.K, f10);
            lj.b.n(this.K, f10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        boolean z11;
        zl.m1 m1Var = this.J;
        ek.j0 j0Var = this.H;
        boolean z12 = true;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (j0Var != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                ek.o0 o0Var = j0Var.f13111q;
                if (o0Var == null) {
                    z12 = false;
                }
                if (z12) {
                    m1Var.N(o0Var.f13165s);
                }
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.x5
    public final void n0(ek.j0 j0Var) {
        this.H = j0Var;
        synchronized (this) {
            this.M |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.x5
    public final void o0(boolean z10) {
        this.I = z10;
        synchronized (this) {
            this.M |= 2;
        }
        o(172);
        f0();
    }

    @Override // ij.x5
    public final void p0(zl.m1 m1Var) {
        this.J = m1Var;
        synchronized (this) {
            this.M |= 4;
        }
        o(211);
        f0();
    }
}
