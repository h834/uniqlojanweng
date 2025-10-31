package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellRegionSettingBindingImpl.java */
/* loaded from: classes2.dex */
public final class se extends re implements c.a {

    @NonNull
    public final ConstraintLayout H;
    public final mj.c I;
    public long J;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public se(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[1], (TextView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.J = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.H = constraintLayout;
        constraintLayout.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        boolean z10;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        an.s1 s1Var = this.E;
        boolean z11 = this.F;
        long j11 = 9 & j10;
        if (j11 != 0 && s1Var != null) {
            str = s1Var.name();
        } else {
            str = null;
        }
        long j12 = 10 & j10;
        if (j12 != 0) {
            z10 = !z11;
        } else {
            z10 = false;
        }
        if (j12 != 0) {
            lj.b.m(this.C, z10);
        }
        if ((j10 & 8) != 0) {
            this.H.setOnClickListener(this.I);
        }
        if (j11 != 0) {
            i1.i.c(this.D, str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.J != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.J = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        an.s1 region = this.E;
        fm.d dVar = this.G;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.getClass();
            Intrinsics.checkNotNullParameter(region, "region");
            or.a.a(or.c.j(dVar.f14014p.l1(region), null, new fm.c(dVar, region), 1), dVar.f29715i);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.re
    public final void n0(fm.d dVar) {
        this.G = dVar;
        synchronized (this) {
            this.J |= 4;
        }
        o(52);
        f0();
    }

    @Override // ij.re
    public final void o0(an.s1 s1Var) {
        this.E = s1Var;
        synchronized (this) {
            this.J |= 1;
        }
        o(156);
        f0();
    }

    @Override // ij.re
    public final void p0(boolean z10) {
        this.F = z10;
        synchronized (this) {
            this.J |= 2;
        }
        o(162);
        f0();
    }
}
