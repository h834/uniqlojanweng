package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutOnboardNewButtonPartBindingImpl.java */
/* loaded from: classes2.dex */
public final class nr extends mr implements c.a {
    public static final SparseIntArray L;
    public final mj.c H;
    public final mj.c I;
    public final mj.c J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.indicator, 4);
        sparseIntArray.put(R.id.skip_continue_container, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nr(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, r9, r10);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, L);
        Button button = (Button) b02[3];
        Button button2 = (Button) b02[2];
        SmartTabLayout smartTabLayout = (SmartTabLayout) b02[4];
        Button button3 = (Button) b02[1];
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        this.I = new mj.c(this, 2);
        this.J = new mj.c(this, 3);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.n nVar;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        ol.s sVar = this.G;
        long j11 = 7 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (sVar != null) {
                nVar = sVar.f26680w;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.J);
            this.D.setOnClickListener(this.I);
            this.F.setOnClickListener(this.H);
        }
        if (j11 != 0) {
            lj.b.w(this.F, z10, null, null);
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
            this.K = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    ol.s sVar = this.G;
                    if (sVar != null) {
                        z10 = true;
                    }
                    if (z10) {
                        sVar.u.c(an.o1.f1589a);
                        return;
                    }
                    return;
                }
                return;
            }
            ol.s sVar2 = this.G;
            if (sVar2 != null) {
                z10 = true;
            }
            if (z10) {
                sVar2.f26677s.c(an.o1.f1589a);
                return;
            }
            return;
        }
        ol.s sVar3 = this.G;
        if (sVar3 != null) {
            z10 = true;
        }
        if (z10) {
            sVar3.f26676r.c(an.o1.f1589a);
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
            this.K |= 1;
        }
        return true;
    }

    @Override // ij.mr
    public final void n0(ol.s sVar) {
        this.G = sVar;
        synchronized (this) {
            this.K |= 2;
        }
        o(207);
        f0();
    }
}
