package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellNewHomeSingleMediaItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class w7 extends v7 implements c.a {

    @NonNull
    public final ConstraintLayout H;
    public final mj.c I;
    public long J;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w7(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[2], (ConstraintLayout) r0[0], (PlayerView) r0[3], (TextView) r0[5], (TextView) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, null);
        this.J = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.H = constraintLayout;
        constraintLayout.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        if ((9 & j10) != 0) {
            lj.b.l(this.C, null, false, null, false, false, null);
            i1.i.c(this.F, null);
            i1.i.c(this.G, null);
            if (h1.v.f15074v >= 4) {
                this.E.setContentDescription(null);
            }
        }
        if ((j10 & 8) != 0) {
            this.H.setOnClickListener(this.I);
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

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
