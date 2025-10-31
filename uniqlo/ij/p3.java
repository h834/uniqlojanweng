package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellHomeBannerCollectionBindingImpl.java */
/* loaded from: classes2.dex */
public final class p3 extends o3 implements c.a {
    public final mj.c J;
    public final mj.c K;
    public final mj.c L;
    public final mj.c M;
    public final mj.c N;
    public long O;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p3(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r13[6], (ImageView) r13[7], (ImageView) r13[1], (ImageView) r13[3], (ImageView) r13[4], (LinearLayout) r13[2], (LinearLayout) r13[5]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, null);
        this.O = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 5);
        this.K = new mj.c(this, 3);
        this.L = new mj.c(this, 1);
        this.M = new mj.c(this, 4);
        this.N = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.O;
            this.O = 0L;
        }
        long j11 = 9 & j10;
        if (j11 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((j10 & 8) != 0) {
            this.C.setOnClickListener(this.M);
            this.D.setOnClickListener(this.J);
            this.E.setOnClickListener(this.L);
            this.F.setOnClickListener(this.N);
            this.G.setOnClickListener(this.K);
        }
        if (j11 != 0) {
            lj.b.m(this.D, z10);
            lj.b.m(this.G, z10);
            lj.b.w(this.H, false, null, null);
            lj.b.w(this.I, false, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.O != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.O = 8L;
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
