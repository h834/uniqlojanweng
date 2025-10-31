package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: FragmentOnboardingBindingImpl.java */
/* loaded from: classes2.dex */
public final class fn extends en {
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fn(@NonNull View view, h1.f fVar) {
        super(fVar, view, (LottieAnimationView) r0[1], (TextView) r0[3], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.H = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        int i11;
        int i12;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        ol.m mVar = this.F;
        long j11 = j10 & 3;
        if (j11 != 0 && mVar != null) {
            i10 = mVar.getMessage();
            i11 = mVar.getAnimation();
            i12 = mVar.getTitle();
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        if (j11 != 0) {
            this.C.setAnimation(i11);
            this.D.setText(i10);
            this.E.setText(i12);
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

    @Override // ij.en
    public final void n0(ol.m mVar) {
        this.F = mVar;
        synchronized (this) {
            this.H |= 1;
        }
        o(140);
        f0();
    }
}
