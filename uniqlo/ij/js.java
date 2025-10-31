package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LibPaymentPromotionBindingImpl.java */
/* loaded from: classes2.dex */
public final class js extends is implements c.a {

    @NonNull
    public final ImageView E;
    public final mj.c F;
    public long G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public js(@NonNull View view, h1.f fVar) {
        super(fVar, view, (LinearLayout) r0[0]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.G = -1L;
        ImageView imageView = (ImageView) b02[1];
        this.E = imageView;
        imageView.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.o<String> oVar;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        gl.j jVar = this.D;
        long j11 = 7 & j10;
        String str = null;
        if (j11 != 0) {
            if (jVar != null) {
                oVar = jVar.K;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                str = oVar.f15070b;
            }
        }
        String str2 = str;
        if (j11 != 0) {
            lj.b.l(this.E, str2, false, null, false, false, null);
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.F);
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
            this.G = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        gl.j jVar = this.D;
        if (jVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            jVar.f14895z.c(gl.c.BANNER);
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

    @Override // ij.is
    public final void n0(gl.j jVar) {
        this.D = jVar;
        synchronized (this) {
            this.G |= 2;
        }
        o(211);
        f0();
    }
}
