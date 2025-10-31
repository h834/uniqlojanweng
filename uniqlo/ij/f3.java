package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellFilterItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class f3 extends e3 implements c.a {
    public final mj.c F;
    public long G;

    public f3(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.G = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.n nVar;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        zl.m1 m1Var = this.D;
        long j11 = j10 & 13;
        boolean z10 = false;
        if (j11 != 0) {
            if (m1Var != null) {
                nVar = m1Var.K0;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
            z10 = !z10;
        }
        if (j11 != 0) {
            this.C.setEnabled(z10);
            i1.j.b(this.C, this.F, z10);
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
            this.G = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        em.b filterSectionType = this.E;
        zl.m1 m1Var = this.D;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(filterSectionType, "filterSectionType");
            if (m1Var.f38771m0 == filterSectionType) {
                m1Var.Q();
                return;
            }
            m1Var.Q();
            m1Var.V0.s(true);
            m1Var.f38786v0.c(an.o1.f1589a);
            m1Var.f38777q0.c(filterSectionType);
            m1Var.f38771m0 = filterSectionType;
            m1Var.K.s(true);
            m1Var.f38779r0.c((TextView) view);
            m1Var.f38752b1.s(true);
        }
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
            this.G |= 1;
        }
        return true;
    }

    @Override // ij.e3
    public final void n0(zl.m1 m1Var) {
        this.D = m1Var;
        synchronized (this) {
            this.G |= 4;
        }
        o(111);
        f0();
    }

    @Override // ij.e3
    public final void o0(em.b bVar) {
        this.E = bVar;
        synchronized (this) {
            this.G |= 2;
        }
        o(202);
        f0();
    }
}
