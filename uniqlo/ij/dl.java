package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import rj.a;

/* compiled from: FragmentAccountSettingBindingImpl.java */
/* loaded from: classes2.dex */
public final class dl extends cl {
    public static final v.f J;
    public static final SparseIntArray K;
    public final au G;
    public final ow H;
    public long I;

    static {
        v.f fVar = new v.f(7);
        J = fVar;
        fVar.a(0, new int[]{3, 4}, new int[]{R.layout.view_account_logged_out, R.layout.view_account_menu}, new String[]{"view_account_logged_out", "view_account_menu"});
        fVar.a(1, new int[]{2}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 5);
        sparseIntArray.put(R.id.toolbar, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dl(@NonNull View view, h1.f fVar) {
        super(fVar, view, (cu) r0[4], (Toolbar) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 7, J, K);
        this.I = -1L;
        cu cuVar = this.C;
        if (cuVar != null) {
            cuVar.f15088s = this;
        }
        ((CoordinatorLayout) b02[0]).setTag(null);
        au auVar = (au) b02[3];
        this.G = auVar;
        if (auVar != null) {
            auVar.f15088s = this;
        }
        ((FrameLayout) b02[1]).setTag(null);
        ow owVar = (ow) b02[2];
        this.H = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x003b  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        boolean z14;
        int i11;
        long j11;
        long j12;
        a.b bVar;
        boolean z15;
        long j13;
        long j14;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        sj.f fVar = this.E;
        long j15 = j10 & 27;
        h1.n nVar = null;
        int i12 = 0;
        if (j15 != 0) {
            if ((j10 & 25) != 0) {
                if (fVar != null) {
                    bVar = fVar.f29714f;
                } else {
                    bVar = null;
                }
                k0(0, bVar);
                if (bVar != null) {
                    z12 = bVar.f15069b;
                    if (fVar != null) {
                        nVar = fVar.f30853v;
                    }
                    k0(1, nVar);
                    if (nVar == null) {
                        z15 = nVar.f15069b;
                    } else {
                        z15 = false;
                    }
                    if (j15 != 0) {
                        if (z15) {
                            j14 = 64;
                        } else {
                            j14 = 32;
                        }
                        j10 |= j14;
                    }
                    z10 = !z15;
                    if ((j10 & 27) != 0) {
                        if (z10) {
                            j13 = 4096;
                        } else {
                            j13 = 2048;
                        }
                        j10 |= j13;
                    }
                    a.b bVar2 = bVar;
                    z11 = z15;
                    nVar = bVar2;
                }
            } else {
                bVar = null;
            }
            z12 = false;
            if (fVar != null) {
            }
            k0(1, nVar);
            if (nVar == null) {
            }
            if (j15 != 0) {
            }
            z10 = !z15;
            if ((j10 & 27) != 0) {
            }
            a.b bVar22 = bVar;
            z11 = z15;
            nVar = bVar22;
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
        }
        if ((4160 & j10) != 0) {
            if (fVar != null) {
                nVar = fVar.f29714f;
            }
            k0(0, nVar);
            if (nVar != null) {
                z12 = nVar.f15069b;
            }
            z13 = !z12;
        } else {
            z13 = false;
        }
        long j16 = j10 & 27;
        if (j16 != 0) {
            if (z11) {
                z14 = z13;
            } else {
                z14 = false;
            }
            if (!z10) {
                z13 = false;
            }
            if (j16 != 0) {
                if (z14) {
                    j12 = 1024;
                } else {
                    j12 = 512;
                }
                j10 |= j12;
            }
            if ((j10 & 27) != 0) {
                if (z13) {
                    j11 = 256;
                } else {
                    j11 = 128;
                }
                j10 |= j11;
            }
            if (z14) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            if (!z13) {
                i12 = 8;
            }
            i10 = i12;
            i12 = i11;
        } else {
            i10 = 0;
        }
        if ((27 & j10) != 0) {
            this.C.f15082e.setVisibility(i12);
            this.G.f15082e.setVisibility(i10);
        }
        if ((24 & j10) != 0) {
            this.G.n0(fVar);
        }
        if ((j10 & 25) != 0) {
            this.H.n0(Boolean.valueOf(z12));
        }
        this.H.D();
        this.G.D();
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            if (this.H.X() || this.G.X() || this.C.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 16L;
        }
        this.H.Z();
        this.G.Z();
        this.C.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return false;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.cl
    public final void n0(sj.f fVar) {
        this.E = fVar;
        synchronized (this) {
            this.I |= 8;
        }
        o(211);
        f0();
    }
}
