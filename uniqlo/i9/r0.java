package i9;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibPaymentCellSmsAuthBindingImpl.java */
/* loaded from: classes.dex */
public final class r0 extends q0 {

    @NonNull
    public final View H;
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r0(@NonNull View view, h1.f fVar) {
        super(view, (View) r0[3], (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.I = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        View view2 = (View) b02[2];
        this.H = view2;
        view2.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        boolean z11 = this.F;
        String str = this.E;
        View.OnClickListener onClickListener = this.G;
        long j11 = 9 & j10;
        boolean z12 = false;
        if (j11 != 0) {
            z10 = !z11;
        } else {
            z10 = false;
        }
        long j12 = 10 & j10;
        long j13 = j10 & 12;
        if (j13 != 0 && onClickListener != null) {
            z12 = true;
        }
        if (j11 != 0) {
            l9.c.a(this.H, z10, null, null);
            l9.c.a(this.C, z11, null, null);
        }
        if (j12 != 0) {
            i1.i.c(this.D, str);
        }
        if (j13 != 0) {
            i1.j.b(this.D, onClickListener, z12);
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
            this.I = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // i9.q0
    public final void n0(m9.b bVar) {
        this.G = bVar;
        synchronized (this) {
            this.I |= 4;
        }
        o(129);
        f0();
    }

    @Override // i9.q0
    public final void o0() {
        this.F = true;
        synchronized (this) {
            this.I |= 1;
        }
        o(176);
        f0();
    }

    @Override // i9.q0
    public final void p0(String str) {
        this.E = str;
        synchronized (this) {
            this.I |= 2;
        }
        o(198);
        f0();
    }
}
