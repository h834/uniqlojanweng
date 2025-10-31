package ij;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: ViewCategoryBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class lu extends ku implements c.a {
    public final mj.c I;
    public long J;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lu(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[1], (FrameLayout) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.J = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (h1.v.h0(r4) > 1) goto L11;
     */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        Integer num = this.G;
        long j11 = 9 & j10;
        if (j11 != 0) {
            z10 = true;
        }
        z10 = false;
        if ((j10 & 8) != 0) {
            this.C.setOnClickListener(this.I);
        }
        if (j11 != 0) {
            lj.b.w(this.D, z10, null, null);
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
        zl.m1 m1Var = this.E;
        zl.a data = this.F;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            String str = data.f38519b;
            if (!kotlin.text.n.p(str, "https://")) {
                str = "https://www.uniqlo.com/jp/ja".concat(str);
            }
            m1Var.Z.c(str);
            hj.j.t(m1Var.u, data.f38520c, "click_banner", data.f38521d, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ku
    public final void n0(Integer num) {
        this.G = num;
        synchronized (this) {
            this.J |= 1;
        }
        o(11);
        f0();
    }

    @Override // ij.ku
    public final void o0(zl.a aVar) {
        this.F = aVar;
        synchronized (this) {
            this.J |= 4;
        }
        o(33);
        f0();
    }

    @Override // ij.ku
    public final void p0(zl.m1 m1Var) {
        this.E = m1Var;
        synchronized (this) {
            this.J |= 2;
        }
        o(207);
        f0();
    }
}
