package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewSpinnerDropdownTextBindingImpl.java */
/* loaded from: classes2.dex */
public final class xx extends wx implements c.a {

    @NonNull
    public final TextView G;
    public final mj.c H;
    public long I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 1, null, null);
        this.I = -1L;
        TextView textView = (TextView) b02[0];
        this.G = textView;
        textView.setTag(null);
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
        String str = this.C;
        long j11 = 12 & j10;
        if ((j10 & 8) != 0) {
            this.G.setOnClickListener(this.H);
        }
        if (j11 != 0) {
            i1.i.c(this.G, str);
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
        Integer num = this.D;
        rk.u0 u0Var = this.E;
        String str = this.C;
        if (u0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int intValue = num.intValue();
            if (str != null) {
                u0Var.f29847s0.s(str);
                u0Var.f29836h0 = str;
            }
            u0Var.O.c(Integer.valueOf(intValue));
            u0Var.N.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.wx
    public final void n0(String str) {
        this.C = str;
        synchronized (this) {
            this.I |= 4;
        }
        o(49);
        f0();
    }

    @Override // ij.wx
    public final void o0(Integer num) {
        this.D = num;
        synchronized (this) {
            this.I |= 1;
        }
        o(144);
        f0();
    }

    @Override // ij.wx
    public final void p0(rk.u0 u0Var) {
        this.E = u0Var;
        synchronized (this) {
            this.I |= 2;
        }
        o(207);
        f0();
    }
}
