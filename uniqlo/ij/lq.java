package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: LayoutButtonWithModalBindingImpl.java */
/* loaded from: classes2.dex */
public final class lq extends kq implements c.a {
    public final mj.c G;
    public long H;

    public lq(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.H = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        ek.f fVar = this.E;
        long j11 = 5 & j10;
        if (j11 != 0 && fVar != null) {
            str = fVar.f13054b;
        } else {
            str = null;
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.G);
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
            this.H = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        ek.f item = this.E;
        zl.m1 m1Var = this.D;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            m1Var.f38786v0.c(an.o1.f1589a);
            m1Var.f38775p0.c(item);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.kq
    public final void n0(ek.f fVar) {
        this.E = fVar;
        synchronized (this) {
            this.H |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.kq
    public final void o0(zl.m1 m1Var) {
        this.D = m1Var;
        synchronized (this) {
            this.H |= 2;
        }
        o(111);
        f0();
    }
}
