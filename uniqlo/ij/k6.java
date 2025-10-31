package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellListImageTextBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class k6 extends j6 {
    public static final SparseIntArray J;

    @NonNull
    public final ConstraintLayout H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.image_video_widget, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k6(@NonNull View view, h1.f fVar) {
        super(fVar, view, (AppCompatTextView) r0[2], (VideoImageERWidget) r0[3], (AppCompatTextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, J);
        this.I = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.H = constraintLayout;
        constraintLayout.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        float f10;
        Resources resources;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        ek.j0 j0Var = this.F;
        boolean z10 = this.G;
        if ((j10 & 5) != 0 && j0Var != null) {
            str = j0Var.f13103a;
            str2 = j0Var.f13104b;
        } else {
            str = null;
            str2 = null;
        }
        long j12 = j10 & 6;
        if (j12 != 0) {
            if (j12 != 0) {
                if (z10) {
                    j11 = 16;
                } else {
                    j11 = 8;
                }
                j10 |= j11;
            }
            if (z10) {
                resources = this.H.getResources();
                i10 = R.dimen.xs_spacing;
            } else {
                resources = this.H.getResources();
                i10 = R.dimen.no_spacer;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
        }
        if ((5 & j10) != 0) {
            i1.i.c(this.C, str2);
            i1.i.c(this.E, str);
        }
        if ((j10 & 6) != 0) {
            lj.b.r(this.H, f10);
            lj.b.n(this.H, f10);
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

    @Override // ij.j6
    public final void n0(ek.j0 j0Var) {
        this.F = j0Var;
        synchronized (this) {
            this.I |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.j6
    public final void o0(boolean z10) {
        this.G = z10;
        synchronized (this) {
            this.I |= 2;
        }
        o(172);
        f0();
    }
}
