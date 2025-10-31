package ij;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductItemReturnPolicyBindingImpl.java */
/* loaded from: classes2.dex */
public final class sb extends rb implements c.a {
    public final mj.c E;
    public long F;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sb(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.F = -1L;
        this.C.setTag(null);
        ((LinearLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.E);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.F != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.F = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.i1 i1Var = this.D;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.getClass();
            i1Var.V.c(new fo.a3());
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.rb
    public final void n0(wl.i1 i1Var) {
        this.D = i1Var;
        synchronized (this) {
            this.F |= 1;
        }
        o(207);
        f0();
    }
}
