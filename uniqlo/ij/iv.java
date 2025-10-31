package ij;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewHomeTopBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class iv extends hv implements c.a {
    public final mj.c E;
    public long F;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public iv(@NonNull View view, h1.f fVar) {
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
        float f10;
        boolean z10;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        long j12 = j10 & 66;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(null);
            if (j12 != 0) {
                if (i02) {
                    j11 = 256;
                } else {
                    j11 = 128;
                }
                j10 |= j11;
            }
            Resources resources = this.C.getResources();
            if (i02) {
                i10 = R.dimen.home_banner_horizon_margin;
            } else {
                i10 = R.dimen.home_banner_no_margin;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
        }
        long j13 = 80 & j10;
        if (j13 != 0) {
            z10 = h1.v.i0(Boolean.valueOf(!h1.v.i0(null)));
        } else {
            z10 = false;
        }
        long j14 = 96 & j10;
        if ((66 & j10) != 0) {
            lj.b.p(this.C, f10);
        }
        if (j13 != 0) {
            this.C.setEnabled(z10);
            i1.j.b(this.C, this.E, z10);
        }
        if ((j10 & 65) != 0) {
            lj.b.l(this.C, null, false, null, false, true, null);
        }
        if (j14 != 0 && h1.v.f15074v >= 4) {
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
            this.F = 64L;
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
