package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.cmsER.MediaEnhancementCornerContent;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;
import com.uniqlo.sg.catalogue.R;

/* compiled from: PlpMediaEnhancementErBindingImpl.java */
/* loaded from: classes2.dex */
public final class ft extends et {
    public static final SparseIntArray L;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.image_video_widget, 5);
        sparseIntArray.put(R.id.mid_guide_line, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ft(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, (MediaEnhancementCornerContent) r0[1], (MediaEnhancementCornerContent) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, L);
        MediaEnhancementCornerContent mediaEnhancementCornerContent = (MediaEnhancementCornerContent) b02[3];
        MediaEnhancementCornerContent mediaEnhancementCornerContent2 = (MediaEnhancementCornerContent) b02[4];
        VideoImageERWidget videoImageERWidget = (VideoImageERWidget) b02[5];
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        float f11;
        boolean z10;
        boolean z11;
        boolean z12;
        ek.w0 w0Var;
        ek.w0 w0Var2;
        ek.w0 w0Var3;
        ek.w0 w0Var4;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        boolean z13 = this.I;
        ek.x0 x0Var = this.H;
        long j13 = j10 & 9;
        if (j13 != 0) {
            if (j13 != 0) {
                if (z13) {
                    j11 = j10 | 32;
                    j12 = 128;
                } else {
                    j11 = j10 | 16;
                    j12 = 64;
                }
                j10 = j11 | j12;
            }
            Resources resources = this.C.getResources();
            if (z13) {
                f10 = resources.getDimension(R.dimen.l_spacing);
            } else {
                f10 = resources.getDimension(R.dimen.s_spacing);
            }
            if (z13) {
                f11 = this.D.getResources().getDimension(R.dimen.l_spacing);
            } else {
                f11 = this.D.getResources().getDimension(R.dimen.s_spacing);
            }
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        long j14 = 10 & j10;
        boolean z14 = false;
        if (j14 != 0) {
            if (x0Var != null) {
                w0Var2 = x0Var.f13277i;
                w0Var3 = x0Var.f13273c;
                w0Var4 = x0Var.f13278p;
                w0Var = x0Var.f13272b;
            } else {
                w0Var = null;
                w0Var2 = null;
                w0Var3 = null;
                w0Var4 = null;
            }
            if (w0Var2 != null) {
                z10 = w0Var2.a();
            } else {
                z10 = false;
            }
            if (w0Var3 != null) {
                z11 = w0Var3.a();
            } else {
                z11 = false;
            }
            if (w0Var4 != null) {
                z12 = w0Var4.a();
            } else {
                z12 = false;
            }
            if (w0Var != null) {
                z14 = w0Var.a();
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
        }
        if ((j10 & 9) != 0) {
            lj.b.n(this.C, f10);
            lj.b.n(this.D, f11);
        }
        if (j14 != 0) {
            lj.b.w(this.C, z14, null, null);
            lj.b.w(this.D, z11, null, null);
            lj.b.w(this.F, z10, null, null);
            lj.b.w(this.G, z12, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.et
    public final void o0(boolean z10) {
        this.I = z10;
        synchronized (this) {
            this.K |= 1;
        }
        o(79);
        f0();
    }

    @Override // ij.et
    public final void p0(ek.x0 x0Var) {
        this.H = x0Var;
        synchronized (this) {
            this.K |= 2;
        }
        o(118);
        f0();
    }

    @Override // ij.et
    public final void n0() {
    }
}
