package ij;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellCategoryLinkListBindingImpl.java */
/* loaded from: classes2.dex */
public final class f1 extends e1 implements c.a {

    @NonNull
    public final ConstraintLayout I;
    public final mj.c J;
    public long K;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f1(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[1], (ImageView) r0[3], (TextView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        Integer num;
        String str;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        String str2;
        ek.a0 a0Var;
        int i10;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        ek.o0 o0Var = this.F;
        long j11 = j10 & 9;
        if (j11 != 0) {
            if (o0Var != null) {
                str = o0Var.f13155a;
                a0Var = o0Var.f13156b;
            } else {
                a0Var = null;
                str = null;
            }
            if (a0Var != null) {
                num = a0Var.getIcon();
            } else {
                num = null;
            }
            if (num != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (j11 != 0) {
                if (z10) {
                    j10 = j10 | 32 | 128 | 512;
                } else {
                    j10 = j10 | 16 | 64 | 256;
                }
            }
            Resources resources = this.E.getResources();
            if (z10) {
                i10 = R.dimen.m_spacing;
            } else {
                i10 = R.dimen.no_spacer;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
            num = null;
            str = null;
            z10 = false;
        }
        if ((j10 & 640) != 0) {
            if (o0Var != null) {
                str2 = o0Var.f13157c;
            } else {
                str2 = null;
            }
            if ((512 & j10) != 0) {
                z12 = "end".equals(str2);
            } else {
                z12 = false;
            }
            if ((128 & j10) != 0) {
                z11 = "start".equals(str2);
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
            z12 = false;
        }
        long j12 = 9 & j10;
        if (j12 != 0) {
            if (!z10) {
                z11 = false;
            }
            if (z10) {
                z14 = z12;
            } else {
                z14 = false;
            }
            z13 = z14;
        } else {
            z11 = false;
            z13 = false;
        }
        if (j12 != 0) {
            lj.b.f(this.C, num);
            lj.b.w(this.C, z11, null, null);
            lj.b.w(this.D, z13, null, null);
            lj.b.q(this.E, f10);
            i1.i.c(this.E, str);
            TextView textView = this.E;
            Intrinsics.checkNotNullParameter(textView, "<this>");
            if (z10) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setMaxLines(2);
            }
        }
        if ((j10 & 8) != 0) {
            this.I.setOnClickListener(this.J);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        ak.d dVar = this.G;
        ek.t tVar = this.H;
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

    @Override // ij.e1
    public final void n0(ek.t tVar) {
        this.H = tVar;
        synchronized (this) {
            this.K |= 4;
        }
        o(36);
        f0();
    }

    @Override // ij.e1
    public final void o0(ek.o0 o0Var) {
        this.F = o0Var;
        synchronized (this) {
            this.K |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.e1
    public final void p0(ak.d dVar) {
        this.G = dVar;
        synchronized (this) {
            this.K |= 2;
        }
        o(211);
        f0();
    }
}
