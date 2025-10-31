package i9;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import m9.b;

/* compiled from: LibPaymentLockBindingImpl.java */
/* loaded from: classes.dex */
public final class p2 extends o2 implements b.a {
    public static final SparseIntArray G;
    public final m9.b E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.lockIcon, 1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p2(@NonNull View view, h1.f fVar) {
        super(view, (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, G);
        this.F = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new m9.b(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        long j11;
        boolean z12;
        h1.n nVar;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        s9.k kVar = this.D;
        long j12 = j10 & 15;
        h1.n nVar2 = null;
        int i10 = 0;
        if (j12 != 0) {
            if (kVar != null) {
                nVar = kVar.f30611v;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            } else {
                z10 = false;
            }
            if (j12 != 0) {
                j10 = z10 ? j10 | 128 : j10 | 64;
            }
        } else {
            z10 = false;
        }
        boolean z13 = true;
        if ((j10 & 64) != 0) {
            if (kVar != null) {
                nVar2 = kVar.M;
            }
            k0(1, nVar2);
            if (nVar2 != null) {
                z12 = nVar2.f15069b;
            } else {
                z12 = false;
            }
            z11 = !z12;
        } else {
            z11 = false;
        }
        long j13 = j10 & 15;
        if (j13 != 0) {
            if (!z10) {
                z13 = z11;
            }
            if (j13 != 0) {
                if (z13) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            if (z13) {
                i10 = 8;
            }
        }
        if ((8 & j10) != 0) {
            this.C.setOnClickListener(this.E);
        }
        if ((j10 & 15) != 0) {
            this.C.setVisibility(i10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.F != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.F = 8L;
        }
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        s9.k kVar = this.D;
        if (kVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            kVar.u.c(y9.g.f36739a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 1;
        }
        return true;
    }

    @Override // i9.o2
    public final void n0(s9.k kVar) {
        this.D = kVar;
        synchronized (this) {
            this.F |= 4;
        }
        o(211);
        f0();
    }
}
