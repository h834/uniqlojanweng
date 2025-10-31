package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellIMarkItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class q5 extends p5 implements c.a {
    public final mj.c H;
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q5(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[2], (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.I = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        Integer num;
        String str;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        ek.q1 q1Var = this.E;
        long j11 = 9 & j10;
        int i11 = 0;
        String str2 = null;
        fk.i iVar = null;
        if (j11 != 0) {
            if (q1Var != null) {
                iVar = q1Var.f13191d;
                str = q1Var.f13189b;
                num = q1Var.f13190c;
            } else {
                num = null;
                str = null;
            }
            if (iVar != null) {
                i11 = iVar.getGravity();
            }
            i10 = j0.a.getColor(this.f15082e.getContext(), h1.v.h0(num));
            str2 = str;
        } else {
            i10 = 0;
        }
        if ((j10 & 8) != 0) {
            this.C.setOnClickListener(this.H);
        }
        if (j11 != 0) {
            this.D.setGravity(i11);
            i1.i.c(this.D, str2);
            this.D.setTextColor(i10);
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
        wl.i1 i1Var = this.F;
        xl.d modal = this.G;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.getClass();
            Intrinsics.checkNotNullParameter(modal, "modal");
            i1Var.N4.c(modal);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.p5
    public final void n0(ek.q1 q1Var) {
        this.E = q1Var;
        synchronized (this) {
            this.I |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.p5
    public final void o0(xl.d dVar) {
        this.G = dVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(124);
        f0();
    }

    @Override // ij.p5
    public final void p0(wl.i1 i1Var) {
        this.F = i1Var;
        synchronized (this) {
            this.I |= 4;
        }
        o(207);
        f0();
    }
}
