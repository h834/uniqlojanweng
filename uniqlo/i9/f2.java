package i9;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import m9.b;

/* compiled from: LibPaymentFragmentPaycardBindingImpl.java */
/* loaded from: classes.dex */
public final class f2 extends e2 implements b.a {
    public static final v.f O;
    public static final SparseIntArray P;
    public final m9.b L;
    public final m9.b M;
    public long N;

    static {
        v.f fVar = new v.f(7);
        O = fVar;
        fVar.a(1, new int[]{3, 4, 5}, new int[]{R.layout.lib_payment_loading, R.layout.lib_payment_qr_view, R.layout.lib_payment_lock}, new String[]{"lib_payment_loading", "lib_payment_qr_view", "lib_payment_lock"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.brightness_mask, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f2(@NonNull View view, h1.f fVar) {
        super(fVar, view, (FrameLayout) r0[2], (ImageView) r0[6], (CardView) r0[1], (ConstraintLayout) r0[0], (m2) r0[3], (o2) r0[5], (q2) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 7, O, P);
        this.N = -1L;
        this.C.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        m2 m2Var = this.G;
        if (m2Var != null) {
            m2Var.f15088s = this;
        }
        o2 o2Var = this.H;
        if (o2Var != null) {
            o2Var.f15088s = this;
        }
        q2 q2Var = this.I;
        if (q2Var != null) {
            q2Var.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        this.L = new m9.b(this, 1);
        this.M = new m9.b(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        float f10;
        boolean z10;
        int i10;
        float f11;
        boolean z11;
        long j11;
        int i11;
        h1.n nVar;
        boolean z12;
        long j12;
        h1.n nVar2;
        h1.n nVar3;
        boolean z13;
        int i12;
        Resources resources;
        int i13;
        long j13;
        long j14;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        s9.k kVar = this.J;
        float f12 = 0.0f;
        if ((696 & j10) != 0) {
            long j15 = j10 & 648;
            if (j15 != 0) {
                if (kVar != null) {
                    nVar3 = kVar.S;
                } else {
                    nVar3 = null;
                }
                k0(3, nVar3);
                if (nVar3 != null) {
                    z13 = nVar3.f15069b;
                } else {
                    z13 = false;
                }
                if (j15 != 0) {
                    if (z13) {
                        j13 = j10 | 2048;
                        j14 = 8192;
                    } else {
                        j13 = j10 | 1024;
                        j14 = 4096;
                    }
                    j10 = j13 | j14;
                }
                Resources resources2 = this.E.getResources();
                if (z13) {
                    i12 = R.dimen.lib_payment_card_elevation_high;
                } else {
                    i12 = R.dimen.lib_payment_card_elevation_low;
                }
                f11 = resources2.getDimension(i12);
                if (z13) {
                    resources = this.C.getResources();
                    i13 = R.dimen.lib_payment_brightness_elevation_high;
                } else {
                    resources = this.C.getResources();
                    i13 = R.dimen.lib_payment_brightness_elevation_low;
                }
                f12 = resources.getDimension(i13);
            } else {
                f11 = 0.0f;
            }
            if ((j10 & 656) != 0) {
                if (kVar != null) {
                    nVar2 = kVar.Q;
                } else {
                    nVar2 = null;
                }
                k0(4, nVar2);
                if (nVar2 != null) {
                    z11 = nVar2.f15069b;
                    j11 = j10 & 672;
                    if (j11 != 0) {
                        if (kVar != null) {
                            nVar = kVar.P;
                        } else {
                            nVar = null;
                        }
                        k0(5, nVar);
                        if (nVar != null) {
                            z12 = nVar.f15069b;
                        } else {
                            z12 = false;
                        }
                        if (j11 != 0) {
                            if (z12) {
                                j12 = 32768;
                            } else {
                                j12 = 16384;
                            }
                            j10 |= j12;
                        }
                        if (z12) {
                            i11 = 8;
                            f10 = f11;
                            z10 = z11;
                            i10 = i11;
                        }
                    }
                    i11 = 0;
                    f10 = f11;
                    z10 = z11;
                    i10 = i11;
                }
            }
            z11 = false;
            j11 = j10 & 672;
            if (j11 != 0) {
            }
            i11 = 0;
            f10 = f11;
            z10 = z11;
            i10 = i11;
        } else {
            f10 = 0.0f;
            z10 = false;
            i10 = 0;
        }
        if ((648 & j10) != 0 && h1.v.f15074v >= 21) {
            this.C.setElevation(f12);
            this.E.setElevation(f10);
        }
        if ((512 & j10) != 0) {
            this.C.setOnClickListener(this.M);
        }
        if ((j10 & 672) != 0) {
            this.C.setVisibility(i10);
        }
        if ((656 & j10) != 0) {
            i1.j.b(this.E, this.L, z10);
        }
        if ((j10 & 640) != 0) {
            this.G.n0(kVar);
            this.H.n0(kVar);
            this.I.n0(kVar);
        }
        this.G.D();
        this.I.D();
        this.H.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            if (this.G.X() || this.I.X() || this.H.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 512L;
        }
        this.G.Z();
        this.I.Z();
        this.H.Z();
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                s9.k kVar = this.J;
                if (kVar != null) {
                    z10 = true;
                }
                if (z10) {
                    kVar.L.c(Boolean.valueOf(kVar.G.f15069b));
                    return;
                }
                return;
            }
            return;
        }
        s9.k kVar2 = this.J;
        if (kVar2 != null) {
            z10 = true;
        }
        if (z10) {
            if (kVar2.f30611v.f15069b || !kVar2.M.f15069b) {
                if (kVar2.A.f15069b) {
                    kVar2.V.c(y9.g.f36739a);
                } else if (kVar2.f30606p.q().isBlocked()) {
                    kVar2.X.c(y9.g.f36739a);
                } else {
                    kVar2.f30610t.c(y9.g.f36739a);
                }
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return false;
                            }
                            if (i11 != 0) {
                                return false;
                            }
                            synchronized (this) {
                                this.N |= 32;
                            }
                            return true;
                        }
                        if (i11 != 0) {
                            return false;
                        }
                        synchronized (this) {
                            this.N |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.N |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.N |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 1;
        }
        return true;
    }

    @Override // i9.e2
    public final void p0(s9.k kVar) {
        this.J = kVar;
        synchronized (this) {
            this.N |= 128;
        }
        o(211);
        f0();
    }

    @Override // i9.e2
    public final void n0() {
    }

    @Override // i9.e2
    public final void o0() {
    }
}
