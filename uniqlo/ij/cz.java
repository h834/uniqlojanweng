package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewVerticalPagerIndicatorItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class cz extends m1 {

    @NonNull
    public final AppCompatRadioButton C;
    public long D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 1, null, null);
        this.D = -1L;
        AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) b02[0];
        this.C = appCompatRadioButton;
        appCompatRadioButton.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.D;
            this.D = 0L;
        }
        long j11 = j10 & 3;
        if (j11 != 0) {
            z10 = h1.v.i0(null);
        } else {
            z10 = false;
        }
        if (j11 != 0) {
            i1.e.a(this.C, z10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.D != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.D = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
