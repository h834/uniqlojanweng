package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductPlaceholderBindingImpl.java */
/* loaded from: classes2.dex */
public final class wc extends vc {
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wc(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[2], (ImageView) r0[5], (ImageView) r0[1], (ImageView) r0[3], (ImageView) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, null);
        this.I = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        String str = this.H;
        long j11 = 3 & j10;
        if ((j10 & 2) != 0) {
            lj.b.c(this.C);
            lj.b.c(this.D);
            lj.b.c(this.E);
            lj.b.c(this.F);
            lj.b.c(this.G);
        }
        if (j11 != 0) {
            lj.b.j(this.E, str);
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
            this.I = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.vc
    public final void n0(String str) {
        this.H = str;
        synchronized (this) {
            this.I |= 1;
        }
        o(67);
        f0();
    }
}
