package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewHomeMediaBannerItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class su extends ru implements c.a {
    public final mj.c E;
    public long F;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public su(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[2], (PlayerView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.F = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        long j11 = 33 & j10;
        long j12 = 40 & j10;
        if (j12 != 0) {
            z10 = h1.v.i0(Boolean.valueOf(!h1.v.i0(null)));
        } else {
            z10 = false;
        }
        long j13 = j10 & 48;
        if (j12 != 0) {
            this.C.setEnabled(z10);
            i1.j.b(this.C, this.E, z10);
        }
        if (j11 != 0) {
            lj.b.l(this.C, null, false, null, false, true, null);
        }
        if (j13 != 0 && h1.v.f15074v >= 4) {
            this.D.setContentDescription(null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.F != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.F = 32L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
