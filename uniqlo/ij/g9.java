package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductCategorySearchBindingImpl.java */
/* loaded from: classes2.dex */
public final class g9 extends f9 implements c.a {
    public static final SparseIntArray L;
    public final mj.c J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.title, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g9(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ConstraintLayout) r0[0], (ImageView) r0[2], (VideoImageERWidget) r0[1], (TextView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, L);
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        int i11;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        Boolean bool = this.I;
        long j13 = j10 & 12;
        int i12 = 0;
        if (j13 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j13 != 0) {
                if (i02) {
                    j11 = j10 | 32;
                    j12 = 128;
                } else {
                    j11 = j10 | 16;
                    j12 = 64;
                }
                j10 = j11 | j12;
            }
            if (i02) {
                i11 = 0;
            } else {
                i11 = 4;
            }
            if (i02) {
                i12 = 8;
            }
            i10 = i12;
            i12 = i11;
        } else {
            i10 = 0;
        }
        if ((8 & j10) != 0) {
            this.C.setOnClickListener(this.J);
        }
        if ((j10 & 12) != 0) {
            this.D.setVisibility(i12);
            this.E.setVisibility(i10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        ak.d dVar = this.G;
        ek.t tVar = this.H;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.x(tVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.f9
    public final void n0(ek.t tVar) {
        this.H = tVar;
        synchronized (this) {
            this.K |= 2;
        }
        o(36);
        f0();
    }

    @Override // ij.f9
    public final void o0(Boolean bool) {
        this.I = bool;
        synchronized (this) {
            this.K |= 4;
        }
        o(81);
        f0();
    }

    @Override // ij.f9
    public final void p0(ak.d dVar) {
        this.G = dVar;
        synchronized (this) {
            this.K |= 1;
        }
        o(211);
        f0();
    }
}
