package i9;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibPaymentCellCardSettingBindingImpl.java */
/* loaded from: classes.dex */
public final class l0 extends k0 {

    @NonNull
    public final View L;
    public long M;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l0(@NonNull View view, h1.f fVar) {
        super(fVar, view, (SwitchCompat) r0[2], (View) r0[4], (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, null);
        this.M = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        View view2 = (View) b02[3];
        this.L = view2;
        view2.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        Drawable drawable = this.G;
        boolean z12 = this.J;
        boolean z13 = this.H;
        String str = this.F;
        boolean z14 = this.I;
        View.OnClickListener onClickListener = this.K;
        long j11 = 65 & j10;
        long j12 = 66 & j10;
        long j13 = 68 & j10;
        if (j13 != 0) {
            z10 = !z13;
        } else {
            z10 = false;
        }
        long j14 = j10 & 72;
        long j15 = j10 & 80;
        long j16 = j10 & 96;
        if (j16 != 0 && onClickListener != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (j12 != 0) {
            i1.e.a(this.C, z12);
        }
        if (j15 != 0) {
            l9.c.a(this.C, z14, null, null);
        }
        if (j13 != 0) {
            l9.c.a(this.L, z10, null, null);
            l9.c.a(this.D, z13, null, null);
        }
        if (j11 != 0) {
            TextView textView = this.E;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            textView.setCompoundDrawablesRelative(drawable, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
        }
        if (j14 != 0) {
            i1.i.c(this.E, str);
        }
        if (j16 != 0) {
            i1.j.b(this.E, onClickListener, z11);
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
            this.M = 64L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // i9.k0
    public final void n0(Drawable drawable) {
        this.G = drawable;
        synchronized (this) {
            this.M |= 1;
        }
        o(60);
        f0();
    }

    @Override // i9.k0
    public final void o0(m9.b bVar) {
        this.K = bVar;
        synchronized (this) {
            this.M |= 32;
        }
        o(129);
        f0();
    }

    @Override // i9.k0
    public final void p0() {
        this.H = true;
        synchronized (this) {
            this.M |= 4;
        }
        o(176);
        f0();
    }

    @Override // i9.k0
    public final void q0() {
        this.I = true;
        synchronized (this) {
            this.M |= 16;
        }
        o(177);
        f0();
    }

    @Override // i9.k0
    public final void r0(boolean z10) {
        this.J = z10;
        synchronized (this) {
            this.M |= 2;
        }
        o(193);
        f0();
    }

    @Override // i9.k0
    public final void s0(String str) {
        this.F = str;
        synchronized (this) {
            this.M |= 8;
        }
        o(198);
        f0();
    }
}
