package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ImageVideoErWidgetBindingImpl.java */
/* loaded from: classes2.dex */
public final class bq extends aq {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.video_view, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bq(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[1], (ImageView) r0[2], (PlayerView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, J);
        this.I = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        ek.b0 b0Var = this.F;
        ek.r1 r1Var = this.G;
        long j11 = 5 & j10;
        String str3 = null;
        if (j11 != 0 && b0Var != null) {
            String str4 = b0Var.f13005b;
            str = b0Var.f13006c;
            str2 = str4;
        } else {
            str = null;
            str2 = null;
        }
        long j12 = j10 & 6;
        if (j12 != 0 && r1Var != null) {
            str3 = r1Var.f13197d;
        }
        if (j11 != 0) {
            if (h1.v.f15074v >= 4) {
                this.C.setContentDescription(str);
            }
            lj.b.l(this.C, str2, false, lj.m0.MAIN, false, false, null);
        }
        if (j12 != 0 && h1.v.f15074v >= 4) {
            this.D.setContentDescription(str3);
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
            this.I = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.aq
    public final void n0(ek.b0 b0Var) {
        this.F = b0Var;
        synchronized (this) {
            this.I |= 1;
        }
        o(65);
        f0();
    }

    @Override // ij.aq
    public final void o0(ek.r1 r1Var) {
        this.G = r1Var;
        synchronized (this) {
            this.I |= 2;
        }
        o(205);
        f0();
    }
}
