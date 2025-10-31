package ij;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.cmsER.AnnotationERWidget;
import com.uniqlo.ja.catalogue.view.widget.cmsER.ButtonERWidget;
import com.uniqlo.ja.catalogue.view.widget.cmsER.TextERWidget;
import com.uniqlo.sg.catalogue.R;

/* compiled from: PlpErMediaEnhancementCornerContentBindingImpl.java */
/* loaded from: classes2.dex */
public final class vs extends us {
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vs(@NonNull View view, h1.f fVar) {
        super(fVar, view, (AnnotationERWidget) r0[2], (ButtonERWidget) r0[1], (FrameLayout) r0[0], (TextERWidget) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.I = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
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
            j10 = this.I;
            this.I = 0L;
        }
        ek.w0 w0Var = this.G;
        long j11 = j10 & 3;
        if (j11 != 0 && w0Var != null) {
            z10 = ((Boolean) w0Var.f13259f.getValue()).booleanValue();
            z11 = ((Boolean) w0Var.f13258e.getValue()).booleanValue();
            z12 = ((Boolean) w0Var.f13257d.getValue()).booleanValue();
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
        }
        if (j11 != 0) {
            lj.b.w(this.C, z10, null, null);
            lj.b.w(this.D, z12, null, null);
            lj.b.w(this.F, z11, null, null);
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

    @Override // ij.us
    public final void n0(ek.w0 w0Var) {
        this.G = w0Var;
        synchronized (this) {
            this.I |= 1;
        }
        o(33);
        f0();
    }
}
