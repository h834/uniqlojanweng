package ij;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutWishlistMenuBindingImpl.java */
/* loaded from: classes2.dex */
public final class hs extends gs implements c.a {
    public final mj.c G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hs(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        Drawable drawable = this.E;
        long j11 = 5 & j10;
        long j12 = j10 & 4;
        if (j12 != 0) {
            str = an.e1.WISHLIST.getTag();
        } else {
            str = null;
        }
        if (j12 != 0) {
            this.C.setTag(str);
            this.C.setOnClickListener(this.G);
        }
        if (j11 != 0) {
            this.C.setImageDrawable(drawable);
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
            this.H = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        rk.d dVar = this.D;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.u(an.e1.WISHLIST, view);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.gs
    public final void n0(Drawable drawable) {
        this.E = drawable;
        synchronized (this) {
            this.H |= 1;
        }
        o(60);
        f0();
    }

    @Override // ij.gs
    public final void o0(rk.d dVar) {
        this.D = dVar;
        synchronized (this) {
            this.H |= 2;
        }
        o(207);
        f0();
    }
}
