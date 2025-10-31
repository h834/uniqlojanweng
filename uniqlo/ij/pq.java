package ij;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LayoutCartWithBadgeBindingImpl.java */
/* loaded from: classes2.dex */
public final class pq extends oq {
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pq(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[1], (TextView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.H = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        Drawable drawable;
        String str;
        Drawable drawable2;
        h1.q qVar;
        int i10;
        long j11;
        Context context;
        int i11;
        long j12;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        Boolean bool = this.F;
        jl.h hVar = this.E;
        long j13 = j10 & 10;
        if (j13 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j13 != 0) {
                if (i02) {
                    j12 = 128;
                } else {
                    j12 = 64;
                }
                j10 |= j12;
            }
            if (i02) {
                context = this.D.getContext();
                i11 = R.drawable.icon_cart_white_outline;
            } else {
                context = this.D.getContext();
                i11 = R.drawable.icon_cart_black_outline;
            }
            drawable = j.a.a(context, i11);
        } else {
            drawable = null;
        }
        long j14 = j10 & 13;
        boolean z10 = false;
        if (j14 != 0) {
            if (hVar != null) {
                qVar = hVar.f20419p;
            } else {
                qVar = null;
            }
            k0(0, qVar);
            if (qVar != null) {
                i10 = qVar.f15072b;
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                z10 = true;
            }
            str = String.valueOf(i10);
            if (j14 != 0) {
                if (z10) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            if (z10) {
                drawable2 = j.a.a(this.C.getContext(), R.drawable.bg_cart_badge_number);
            } else {
                drawable2 = null;
            }
        } else {
            str = null;
            drawable2 = null;
        }
        if ((13 & j10) != 0) {
            this.C.setBackground(drawable2);
            i1.i.c(this.C, str);
            lj.b.w(this.C, z10, null, null);
        }
        if ((j10 & 10) != 0) {
            this.D.setImageDrawable(drawable);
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
            this.H = 8L;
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
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.oq
    public final void n0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.H |= 2;
        }
        o(84);
        f0();
    }

    @Override // ij.oq
    public final void o0(jl.h hVar) {
        this.E = hVar;
        synchronized (this) {
            this.H |= 4;
        }
        o(207);
        f0();
    }
}
