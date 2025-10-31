package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellHomeSingleMediaBindingImpl.java */
/* loaded from: classes2.dex */
public final class l5 extends k5 implements c.a {

    @NonNull
    public final ConstraintLayout F;
    public final mj.c G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l5(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[1], (TextView) r0[3], (TextView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.H = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.F = constraintLayout;
        constraintLayout.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        if ((9 & j10) != 0) {
            lj.b.l(this.C, null, false, null, false, false, null);
            i1.i.c(this.D, null);
            i1.i.c(this.E, null);
        }
        if ((j10 & 8) != 0) {
            this.F.setOnClickListener(this.G);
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
            this.H = 8L;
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
