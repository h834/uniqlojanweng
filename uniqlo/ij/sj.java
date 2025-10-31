package ij;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: DialogLoginCautionBindingImpl.java */
/* loaded from: classes2.dex */
public final class sj extends rj implements c.a {
    public final mj.c G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sj(@NonNull View view, h1.f fVar) {
        super(view, (Button) r0[2], (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.H = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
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
        ml.d dVar = this.E;
        long j11 = 3 & j10;
        if (j11 != 0 && dVar != null) {
            str = dVar.y(R.string.text_login_imark_description01) + dVar.y(R.string.text_login_imark_description02) + dVar.y(R.string.text_login_imark_description03) + dVar.y(R.string.text_login_imark_description04);
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        } else {
            str = null;
        }
        if ((j10 & 2) != 0) {
            this.C.setOnClickListener(this.G);
        }
        if (j11 != 0) {
            i1.i.c(this.D, str);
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
            this.H = 2L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        ml.d dVar = this.E;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.D.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.rj
    public final void n0(ml.d dVar) {
        this.E = dVar;
        synchronized (this) {
            this.H |= 1;
        }
        o(207);
        f0();
    }
}
