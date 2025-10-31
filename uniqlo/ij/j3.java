package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellFloatingTickerBindingImpl.java */
/* loaded from: classes2.dex */
public final class j3 extends i3 implements c.a {
    public final mj.c H;
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j3(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[1], (TextView) r0[2], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.I = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        long j11;
        Boolean bool;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        sk.s0 s0Var = this.F;
        long j12 = j10 & 5;
        boolean z13 = true;
        int i11 = 0;
        if (j12 != 0) {
            if (s0Var != null) {
                bool = s0Var.f31075a;
                str = s0Var.f31077c;
            } else {
                str = null;
                bool = null;
            }
            z10 = h1.v.i0(bool);
            if (str == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (j12 != 0) {
                j10 = z11 ? j10 | 16 : j10 | 8;
            }
        } else {
            str = null;
            z10 = false;
            z11 = false;
        }
        if ((8 & j10) != 0 && str != null) {
            z12 = str.isEmpty();
        } else {
            z12 = false;
        }
        long j13 = j10 & 5;
        if (j13 != 0) {
            if (!z11) {
                z13 = z12;
            }
            if (j13 != 0) {
                if (z13) {
                    j11 = 64;
                } else {
                    j11 = 32;
                }
                j10 |= j11;
            }
            TextView textView = this.E;
            if (z13) {
                i10 = R.color.primary_black;
            } else {
                i10 = R.color.noticeable;
            }
            i11 = h1.v.I(textView, i10);
        }
        if ((5 & j10) != 0) {
            lj.b.w(this.C, z10, null, null);
            this.E.setTextColor(i11);
        }
        if ((j10 & 4) != 0) {
            this.E.setOnClickListener(this.H);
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
        rk.u0 u0Var = this.G;
        sk.s0 link = this.F;
        if (u0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            u0Var.getClass();
            Intrinsics.checkNotNullParameter(link, "link");
            String str = link.f31078d;
            if (str == null) {
                str = "";
            }
            StringBuilder m4 = a2.p.m(str, "_");
            m4.append(link.f31079e);
            String sb2 = m4.toString();
            hj.a.b(u0Var.E, "CMS", "Click", sb2, 0L, null, null, null, null, null, "TOP", null, null, null, null, 129016);
            hj.j.t(u0Var.G, "cms", "click_cms_content", sb2, null, "uniqlo_top", null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048552);
            u0Var.S.c(link);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.i3
    public final void n0(sk.s0 s0Var) {
        this.F = s0Var;
        synchronized (this) {
            this.I |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.i3
    public final void o0(rk.u0 u0Var) {
        this.G = u0Var;
        synchronized (this) {
            this.I |= 2;
        }
        o(211);
        f0();
    }
}
