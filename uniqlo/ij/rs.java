package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.cmsER.ImagePlusTextERWidget;
import com.uniqlo.ja.catalogue.view.widget.cmsER.MediaBannerERWidget;
import com.uniqlo.ja.catalogue.view.widget.cmsER.MediaEnhancementERWidget;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LinkLayoutWidgetBindingImpl.java */
/* loaded from: classes2.dex */
public final class rs extends qs {
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rs(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImagePlusTextERWidget) r0[1], (MediaBannerERWidget) r0[3], (MediaEnhancementERWidget) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.H = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        ek.n0 n0Var = this.F;
        long j11 = j10 & 3;
        if (j11 != 0 && n0Var != null) {
            z10 = ((Boolean) n0Var.f13143q.getValue()).booleanValue();
            z11 = ((Boolean) n0Var.f13144r.getValue()).booleanValue();
            z12 = ((Boolean) n0Var.f13142p.getValue()).booleanValue();
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
        }
        if (j11 != 0) {
            lj.b.w(this.C, z12, null, null);
            lj.b.w(this.D, z11, null, null);
            lj.b.w(this.E, z10, null, null);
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

    @Override // ij.qs
    public final void n0(ek.n0 n0Var) {
        this.F = n0Var;
        synchronized (this) {
            this.H |= 1;
        }
        o(109);
        f0();
    }
}
