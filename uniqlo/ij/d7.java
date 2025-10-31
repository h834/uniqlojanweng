package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellNewHomeBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class d7 extends c7 implements c.a {
    public final mj.c D;
    public long E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d7(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.E = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.D = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        long j11 = 10 & j10;
        if ((j10 & 8) != 0) {
            this.C.setOnClickListener(this.D);
        }
        if (j11 != 0) {
            lj.b.l(this.C, null, false, null, false, false, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.E = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
