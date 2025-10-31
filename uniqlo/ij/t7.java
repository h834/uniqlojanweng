package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellNewHomeLinkListItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class t7 extends s7 implements c.a {

    @NonNull
    public final ConstraintLayout E;
    public final mj.c F;
    public long G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t7(@NonNull View view, h1.f fVar) {
        super(view, (View) r0[2], (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.G = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        long j11 = 18 & j10;
        long j12 = 24 & j10;
        if (j12 != 0) {
            z10 = h1.v.i0(null);
        } else {
            z10 = false;
        }
        if (j12 != 0) {
            lj.b.w(this.C, z10, null, null);
        }
        if ((j10 & 16) != 0) {
            this.E.setOnClickListener(this.F);
        }
        if (j11 != 0) {
            i1.i.c(this.D, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 16L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
