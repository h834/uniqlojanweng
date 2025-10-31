package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductFeatureItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class u9 extends t9 implements c.a {
    public final mj.c H;
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u9(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[1], (TextView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.I = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((LinearLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        String str = this.E;
        if ((9 & j10) != 0) {
            lj.b.i(this.C, str);
        }
        if ((j10 & 8) != 0) {
            this.D.setOnClickListener(this.H);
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

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        Integer num = this.G;
        wl.i1 i1Var = this.F;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.f34601q3.c(Integer.valueOf(num.intValue()));
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.t9
    public final void n0(Integer num) {
        this.G = num;
        synchronized (this) {
            this.I |= 4;
        }
        o(21);
        f0();
    }

    @Override // ij.t9
    public final void o0(String str) {
        this.E = str;
        synchronized (this) {
            this.I |= 1;
        }
        o(26);
        f0();
    }

    @Override // ij.t9
    public final void p0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.I |= 2;
        }
        o(207);
        f0();
    }
}
