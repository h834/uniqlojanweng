package ij;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductItemStoreInventoryStatusPlaceholderBindingImpl.java */
/* loaded from: classes2.dex */
public final class gc extends fc {

    @NonNull
    public final ConstraintLayout G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gc(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[2], (ImageView) r0[3], (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.H = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        Resources resources;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        Boolean bool = this.F;
        long j12 = j10 & 3;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j12 != 0) {
                if (i02) {
                    j11 = 8;
                } else {
                    j11 = 4;
                }
                j10 |= j11;
            }
            if (i02) {
                resources = this.G.getResources();
                i10 = R.dimen.cell_two_icon_placeholder_elevation;
            } else {
                resources = this.G.getResources();
                i10 = R.dimen.no_space;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
        }
        if ((2 & j10) != 0) {
            lj.b.c(this.C);
            lj.b.c(this.D);
            lj.b.c(this.E);
        }
        if ((j10 & 3) != 0 && h1.v.f15074v >= 21) {
            this.G.setElevation(f10);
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
            this.H = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.fc
    public final void n0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.H |= 1;
        }
        o(203);
        f0();
    }
}
