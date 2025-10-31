package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: FragmentPermissionBindingImpl.java */
/* loaded from: classes2.dex */
public final class jn extends in implements c.a {
    public final mj.c L;
    public final mj.c M;
    public long N;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jn(@NonNull View view, h1.f fVar) {
        super(fVar, view, (Toolbar) r0[1], (TextView) r0[4], (ImageView) r0[2], (TextView) r0[3], (TextView) r0[5]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, null);
        this.N = -1L;
        this.C.setTag(null);
        ((LinearLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 2);
        this.M = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        int i12;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        Boolean bool = this.H;
        sl.a aVar = this.I;
        long j11 = 17 & j10;
        int i13 = 0;
        if (j11 != 0) {
            z10 = h1.v.i0(bool);
            z11 = h1.v.i0(Boolean.valueOf(!z10));
        } else {
            z10 = false;
            z11 = false;
        }
        long j12 = 18 & j10;
        if (j12 != 0 && aVar != null) {
            int rejectText = aVar.getRejectText();
            i11 = aVar.getImage();
            int confirmText = aVar.getConfirmText();
            i10 = aVar.getMessage();
            i12 = rejectText;
            i13 = confirmText;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        if (j11 != 0) {
            lj.b.w(this.C, z11, null, null);
            lj.b.w(this.G, z10, null, null);
        }
        if ((j10 & 16) != 0) {
            this.D.setOnClickListener(this.M);
            this.G.setOnClickListener(this.L);
        }
        if (j12 != 0) {
            this.D.setText(i13);
            this.E.setImageResource(i11);
            this.F.setText(i10);
            this.G.setText(i12);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                sl.d dVar = this.J;
                if (dVar != null) {
                    z10 = true;
                }
                if (z10) {
                    dVar.f31152q.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        sl.d dVar2 = this.J;
        if (dVar2 != null) {
            z10 = true;
        }
        if (z10) {
            dVar2.f31153r.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.in
    public final void o0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.N |= 1;
        }
        o(71);
        f0();
    }

    @Override // ij.in
    public final void p0(sl.a aVar) {
        this.I = aVar;
        synchronized (this) {
            this.N |= 2;
        }
        o(143);
        f0();
    }

    @Override // ij.in
    public final void q0(sl.d dVar) {
        this.J = dVar;
        synchronized (this) {
            this.N |= 4;
        }
        o(207);
        f0();
    }

    @Override // ij.in
    public final void n0(rk.d dVar) {
    }
}
