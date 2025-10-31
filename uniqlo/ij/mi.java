package ij;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellVideoPlusTextBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class mi extends li {

    @NonNull
    public final ConstraintLayout G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mi(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[2], (PlayerView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.H = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        float f10;
        Resources resources;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        ek.r1 r1Var = this.E;
        Boolean bool = this.F;
        if ((j10 & 10) != 0 && r1Var != null) {
            str = r1Var.f13199f;
        } else {
            str = null;
        }
        long j12 = j10 & 12;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j12 != 0) {
                if (i02) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            if (i02) {
                resources = this.G.getResources();
                i10 = R.dimen.xm_spacing;
            } else {
                resources = this.G.getResources();
                i10 = R.dimen.no_space;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
        }
        if ((10 & j10) != 0) {
            ImageView imageView = this.C;
            Intrinsics.checkNotNullParameter(imageView, "<this>");
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ConstraintLayout.b) layoutParams).G = str;
            PlayerView playerView = this.D;
            Intrinsics.checkNotNullParameter(playerView, "<this>");
            ViewGroup.LayoutParams layoutParams2 = playerView.getLayoutParams();
            Intrinsics.d(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ConstraintLayout.b) layoutParams2).G = str;
        }
        if ((j10 & 12) != 0) {
            lj.b.q(this.G, f10);
            lj.b.o(this.G, f10);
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
        return false;
    }

    @Override // ij.li
    public final void n0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.H |= 4;
        }
        o(82);
        f0();
    }

    @Override // ij.li
    public final void o0(ek.r1 r1Var) {
        this.E = r1Var;
        synchronized (this) {
            this.H |= 2;
        }
        o(103);
        f0();
    }
}
