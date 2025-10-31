package ij;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutButtonErViewBindingImpl.java */
/* loaded from: classes2.dex */
public final class jq extends iq implements c.a {
    public final mj.c J;
    public final mj.c K;
    public long L;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jq(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r2[1], (ConstraintLayout) r2[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        this.K = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        boolean z10;
        int i10;
        float f10;
        float f11;
        float f12;
        boolean z11;
        float f13;
        Resources resources;
        int i11;
        long j11;
        fk.f fVar;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        ek.d dVar = this.E;
        boolean z12 = this.H;
        Drawable drawable = null;
        fk.e eVar = null;
        if ((j10 & 18) != 0) {
            Resources resources2 = this.f15082e.getContext().getResources();
            if (dVar != null) {
                String str2 = dVar.f13034b;
                fk.e eVar2 = dVar.f13044t;
                z11 = dVar.f13043s;
                fVar = dVar.f13042r;
                str = str2;
                eVar = eVar2;
            } else {
                fVar = null;
                str = null;
                z11 = false;
            }
            if (eVar != null) {
                i14 = eVar.getVerticalPadding();
                int horizontalPadding = eVar.getHorizontalPadding();
                i13 = eVar.getTextSize();
                i12 = horizontalPadding;
            } else {
                i12 = 0;
                i13 = 0;
                i14 = 0;
            }
            if (fVar != null) {
                int background = fVar.getBackground();
                int textColor = fVar.getTextColor();
                z10 = fVar.getButtonEnabled();
                i16 = background;
                i15 = textColor;
            } else {
                z10 = false;
                i15 = 0;
                i16 = 0;
            }
            if (resources2 != null) {
                f10 = resources2.getDimension(i14);
                f12 = resources2.getDimension(i12);
                f11 = resources2.getDimension(i13);
            } else {
                f10 = 0.0f;
                f11 = 0.0f;
                f12 = 0.0f;
            }
            drawable = j0.a.getDrawable(this.f15082e.getContext(), i16);
            i10 = j0.a.getColor(this.f15082e.getContext(), i15);
        } else {
            str = null;
            z10 = false;
            i10 = 0;
            f10 = 0.0f;
            f11 = 0.0f;
            f12 = 0.0f;
            z11 = false;
        }
        long j12 = j10 & 20;
        if (j12 != 0) {
            if (j12 != 0) {
                if (z12) {
                    j11 = 64;
                } else {
                    j11 = 32;
                }
                j10 |= j11;
            }
            if (z12) {
                resources = this.C.getResources();
                i11 = R.dimen.no_spacer;
            } else {
                resources = this.C.getResources();
                i11 = R.dimen.m_spacing;
            }
            f13 = resources.getDimension(i11);
        } else {
            f13 = 0.0f;
        }
        if ((j10 & 20) != 0) {
            lj.b.p(this.C, f13);
        }
        if ((16 & j10) != 0) {
            this.C.setOnClickListener(this.J);
            this.D.setOnClickListener(this.K);
        }
        if ((j10 & 18) != 0) {
            this.D.setEnabled(z10);
            this.D.setBackground(drawable);
            TextView textView = this.D;
            textView.setPaddingRelative(i1.j.a(f12), textView.getPaddingTop(), textView.getPaddingEnd(), textView.getPaddingBottom());
            i1.j.e(this.D, f10);
            i1.j.d(this.D, f12);
            i1.j.c(this.D, f10);
            i1.i.c(this.D, str);
            this.D.setTextColor(i10);
            this.D.setTextSize(0, f11);
            if (h1.v.f15074v >= 14) {
                this.D.setAllCaps(z11);
            }
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                ek.t tVar = this.F;
                zl.m1 m1Var = this.G;
                if (m1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    m1Var.N(tVar);
                    return;
                }
                return;
            }
            return;
        }
        ek.t tVar2 = this.F;
        zl.m1 m1Var2 = this.G;
        if (m1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            m1Var2.N(tVar2);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.iq
    public final void n0(ek.d dVar) {
        this.E = dVar;
        synchronized (this) {
            this.L |= 2;
        }
        o(16);
        f0();
    }

    @Override // ij.iq
    public final void o0(ek.t tVar) {
        this.F = tVar;
        synchronized (this) {
            this.L |= 1;
        }
        o(36);
        f0();
    }

    @Override // ij.iq
    public final void p0(boolean z10) {
        this.H = z10;
        synchronized (this) {
            this.L |= 4;
        }
        o(80);
        f0();
    }

    @Override // ij.iq
    public final void q0(zl.m1 m1Var) {
        this.G = m1Var;
        synchronized (this) {
            this.L |= 8;
        }
        o(207);
        f0();
    }
}
