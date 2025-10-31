package ij;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellSelectableBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class cf extends bf {

    @NonNull
    public final View G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cf(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RadioButton) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.H = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        View view2 = (View) b02[2];
        this.G = view2;
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        Boolean bool = this.F;
        Integer num = this.E;
        String str = this.D;
        long j11 = 17 & j10;
        if (j11 != 0) {
            z10 = h1.v.i0(Boolean.valueOf(!h1.v.i0(bool)));
        } else {
            z10 = false;
        }
        long j12 = 18 & j10;
        long j13 = j10 & 20;
        if (j12 != 0 && h1.v.f15074v >= 21) {
            this.C.setButtonTintList(ColorStateList.valueOf(num.intValue()));
        }
        if (j13 != 0) {
            i1.i.c(this.C, str);
        }
        if (j11 != 0) {
            lj.b.w(this.G, z10, null, null);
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
            this.H = 16L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.bf
    public final void n0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.H |= 1;
        }
        o(85);
        f0();
    }

    @Override // ij.bf
    public final void o0(String str) {
        this.D = str;
        synchronized (this) {
            this.H |= 4;
        }
        o(125);
        f0();
    }

    @Override // ij.bf
    public final void p0(Integer num) {
        this.E = num;
        synchronized (this) {
            this.H |= 2;
        }
        o(197);
        f0();
    }
}
