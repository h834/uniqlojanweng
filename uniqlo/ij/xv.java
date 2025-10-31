package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: ViewMessageBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class xv extends wv implements c.a {
    public final mj.c H;
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xv(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.I = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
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
        long j11 = 12 & j10;
        if ((j10 & 8) != 0) {
            this.C.setOnClickListener(this.H);
        }
        if (j11 != 0) {
            lj.b.l(this.C, str, false, null, false, false, null);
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
        rk.j jVar = this.D;
        sk.m destination = this.F;
        if (jVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            jVar.getClass();
            Intrinsics.checkNotNullParameter(destination, "destination");
            hj.j.t(jVar.f29774d, "message_box", "click_cms_contents", destination.f31005b, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            jVar.f29775e.c(destination);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.wv
    public final void n0(sk.m mVar) {
        this.F = mVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(36);
        f0();
    }

    @Override // ij.wv
    public final void o0(String str) {
        this.E = str;
        synchronized (this) {
            this.I |= 4;
        }
        o(68);
        f0();
    }

    @Override // ij.wv
    public final void p0(rk.j jVar) {
        this.D = jVar;
        synchronized (this) {
            this.I |= 1;
        }
        o(211);
        f0();
    }
}
