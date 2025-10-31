package ij;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductItemStoreInventoryStatusBindingImpl.java */
/* loaded from: classes2.dex */
public final class ec extends dc {

    @NonNull
    public final FrameLayout Q;
    public long R;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ec(@NonNull View view, h1.f fVar) {
        super(fVar, view, (Button) r0[7], (ImageView) r0[4], (LinearLayout) r0[3], (TextView) r0[2], (TextView) r0[5], (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, null);
        this.R = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        FrameLayout frameLayout = (FrameLayout) b02[6];
        this.Q = frameLayout;
        frameLayout.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        synchronized (this) {
            j10 = this.R;
            this.R = 0L;
        }
        String str = this.J;
        View.OnClickListener onClickListener = this.N;
        Drawable drawable = this.K;
        View.OnClickListener onClickListener2 = this.M;
        Boolean bool = this.O;
        Boolean bool2 = this.P;
        String str2 = this.I;
        View.OnClickListener onClickListener3 = this.L;
        if ((j10 & 528) != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        if ((j10 & 544) != 0) {
            z11 = h1.v.i0(bool2);
        } else {
            z11 = false;
        }
        long j11 = j10 & 840;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= 2048;
            }
            z12 = true;
        } else {
            z12 = false;
        }
        long j12 = j10 & 640;
        if (j12 != 0) {
            if (str2 != null) {
                z15 = str2.isEmpty();
            } else {
                z15 = false;
            }
            z13 = !z15;
        } else {
            z13 = false;
        }
        long j13 = j10 & 832;
        if ((j10 & 840) != 0) {
            if (z12) {
                z14 = true;
            } else {
                throw null;
            }
        } else {
            z14 = false;
        }
        if ((j10 & 544) != 0) {
            this.C.setEnabled(z11);
            this.Q.setEnabled(z11);
        }
        if ((516 & j10) != 0) {
            this.D.setImageDrawable(drawable);
        }
        if ((584 & j10) != 0) {
            i1.j.b(this.E, onClickListener2, z14);
        }
        if ((514 & j10) != 0) {
            this.Q.setOnClickListener(onClickListener);
        }
        if ((528 & j10) != 0) {
            lj.b.w(this.Q, z10, null, null);
        }
        if ((520 & j10) != 0) {
            this.F.setOnClickListener(onClickListener2);
        }
        if (j12 != 0) {
            boolean z16 = z13;
            lj.b.w(this.F, z16, null, null);
            i1.i.c(this.H, str2);
            lj.b.w(this.H, z16, null, null);
        }
        if ((j10 & 513) != 0) {
            i1.i.c(this.G, str);
        }
        if (j13 != 0) {
            i1.j.b(this.H, onClickListener3, z14);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.R != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.R = 512L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.dc
    public final void n0(String str) {
        this.J = str;
        synchronized (this) {
            this.R |= 1;
        }
        o(14);
        f0();
    }

    @Override // ij.dc
    public final void o0(Boolean bool) {
        this.P = bool;
        synchronized (this) {
            this.R |= 32;
        }
        o(42);
        f0();
    }

    @Override // ij.dc
    public final void p0(Drawable drawable) {
        this.K = drawable;
        synchronized (this) {
            this.R |= 4;
        }
        o(60);
        f0();
    }

    @Override // ij.dc
    public final void q0(mj.c cVar) {
        this.N = cVar;
        synchronized (this) {
            this.R |= 2;
        }
        o(133);
        f0();
    }

    @Override // ij.dc
    public final void r0(mj.c cVar) {
        this.M = cVar;
        synchronized (this) {
            this.R |= 8;
        }
        o(137);
        f0();
    }

    @Override // ij.dc
    public final void s0(mj.c cVar) {
        this.L = cVar;
        synchronized (this) {
            this.R |= 256;
        }
        o(138);
        f0();
    }

    @Override // ij.dc
    public final void t0(Boolean bool) {
        this.O = bool;
        synchronized (this) {
            this.R |= 16;
        }
        o(175);
        f0();
    }

    @Override // ij.dc
    public final void u0(String str) {
        this.I = str;
        synchronized (this) {
            this.R |= 128;
        }
        o(198);
        f0();
    }
}
