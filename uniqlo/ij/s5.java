package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellImageItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class s5 extends r5 {
    public long E;

    public s5(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.E = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        ek.b0 b0Var = this.D;
        long j11 = j10 & 3;
        if (j11 != 0 && b0Var != null) {
            str = b0Var.f13005b;
        } else {
            str = null;
        }
        String str2 = str;
        if (j11 != 0) {
            lj.b.l(this.C, str2, false, lj.m0.MAIN, false, false, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.E = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.r5
    public final void n0(ek.b0 b0Var) {
        this.D = b0Var;
        synchronized (this) {
            this.E |= 1;
        }
        o(103);
        f0();
    }
}
