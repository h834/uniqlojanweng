package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: FragmentNewOnboardingPushNotificationBindingImpl.java */
/* loaded from: classes2.dex */
public final class bn extends an {
    public static final v.f I;
    public static final SparseIntArray J;
    public long H;

    static {
        v.f fVar = new v.f(5);
        I = fVar;
        fVar.a(1, new int[]{2}, new int[]{R.layout.layout_new_onboarding_header}, new String[]{"layout_new_onboarding_header"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.imagePushNotification, 3);
        sparseIntArray.put(R.id.textTitle, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bn(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1, r2);
        Object[] b02 = h1.v.b0(fVar, view, 5, I, J);
        ir irVar = (ir) b02[2];
        ScrollView scrollView = (ScrollView) b02[0];
        this.H = -1L;
        ir irVar2 = this.C;
        if (irVar2 != null) {
            irVar2.f15088s = this;
        }
        ((ConstraintLayout) b02[1]).setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        ol.a aVar = this.E;
        ol.e eVar = this.F;
        long j11 = 10 & j10;
        long j12 = j10 & 12;
        if (j11 != 0) {
            this.C.n0(aVar);
        }
        if (j12 != 0) {
            this.C.o0(eVar);
        }
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            if (this.C.X()) {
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
        this.C.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.an
    public final void n0(ol.a aVar) {
        this.E = aVar;
        synchronized (this) {
            this.H |= 2;
        }
        o(140);
        f0();
    }

    @Override // ij.an
    public final void o0(ol.e eVar) {
        this.F = eVar;
        synchronized (this) {
            this.H |= 4;
        }
        o(207);
        f0();
    }
}
