package ij;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutNotificationWithBadgeBindingImpl.java */
/* loaded from: classes2.dex */
public final class lr extends kr implements c.a {
    public final mj.c H;
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lr(@NonNull View view, h1.f fVar) {
        super(fVar, view, (View) r0[2], (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.I = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        h1.n nVar;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        Drawable drawable = this.F;
        rk.d dVar = this.E;
        long j11 = 8 & j10;
        if (j11 != 0) {
            str = an.e1.NOTIFICATION.getTag();
        } else {
            str = null;
        }
        long j12 = 10 & j10;
        long j13 = j10 & 13;
        boolean z10 = false;
        if (j13 != 0) {
            if (dVar != null) {
                nVar = dVar.f29746r;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
        }
        if (j13 != 0) {
            lj.b.w(this.C, z10, null, null);
        }
        if (j11 != 0) {
            this.D.setTag(str);
            this.D.setOnClickListener(this.H);
        }
        if (j12 != 0) {
            this.D.setImageDrawable(drawable);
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
            this.I = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        rk.d dVar = this.E;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.u(an.e1.NOTIFICATION, view);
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

    @Override // ij.kr
    public final void n0(Drawable drawable) {
        this.F = drawable;
        synchronized (this) {
            this.I |= 2;
        }
        o(60);
        f0();
    }

    @Override // ij.kr
    public final void o0(rk.d dVar) {
        this.E = dVar;
        synchronized (this) {
            this.I |= 4;
        }
        o(207);
        f0();
    }
}
