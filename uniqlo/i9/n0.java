package i9;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import m9.b;

/* compiled from: LibPaymentCellDpayListBindingImpl.java */
/* loaded from: classes.dex */
public final class n0 extends m0 implements b.a {
    public static final SparseIntArray L;

    @NonNull
    public final ConstraintLayout I;
    public final m9.b J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.container, 4);
        sparseIntArray.put(R.id.brand, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n0(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, (ImageView) r0[3], (View) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, L);
        ImageView imageView = (ImageView) b02[1];
        this.K = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new m9.b(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a2  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        Drawable drawable;
        Drawable drawable2;
        boolean z10;
        int i10;
        boolean z11;
        long j11;
        long j12;
        v9.a aVar;
        h1.n nVar;
        h1.n nVar2;
        boolean z12;
        int i11;
        int i12;
        long j13;
        long j14;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        p9.t tVar = this.F;
        n9.g gVar = this.G;
        boolean z13 = this.H;
        if ((39 & j10) != 0) {
            long j15 = j10 & 37;
            if (j15 != 0) {
                if (tVar != null) {
                    nVar2 = tVar.f27328t;
                } else {
                    nVar2 = null;
                }
                k0(0, nVar2);
                if (nVar2 != null) {
                    z12 = nVar2.f15069b;
                } else {
                    z12 = false;
                }
                if (j15 != 0) {
                    if (z12) {
                        j13 = j10 | 128;
                        j14 = 512;
                    } else {
                        j13 = j10 | 64;
                        j14 = 256;
                    }
                    j10 = j13 | j14;
                }
                Context context = this.D.getContext();
                if (z12) {
                    i11 = R.drawable.lib_payment_background_white_oval;
                } else {
                    i11 = R.drawable.lib_payment_background_teal_oval;
                }
                drawable = j.a.a(context, i11);
                Context context2 = this.D.getContext();
                if (z12) {
                    i12 = R.drawable.lib_payment_ic_privacy;
                } else {
                    i12 = R.drawable.lib_payment_ic_common_check_teal;
                }
                drawable2 = j.a.a(context2, i12);
            } else {
                drawable = null;
                drawable2 = null;
            }
            if ((j10 & 38) != 0) {
                if (tVar != null) {
                    nVar = tVar.J;
                } else {
                    nVar = null;
                }
                k0(1, nVar);
                if (nVar != null) {
                    z10 = nVar.f15069b;
                    if ((j10 & 40) == 0) {
                        if (gVar != null) {
                            z11 = gVar.f24301c;
                            aVar = gVar.f24304f;
                        } else {
                            aVar = null;
                            z11 = false;
                        }
                        if (aVar != null) {
                            i10 = aVar.getImageRes();
                        } else {
                            i10 = 0;
                        }
                    } else {
                        i10 = 0;
                        z11 = false;
                    }
                    j11 = j10 & 48;
                    float f10 = 0.0f;
                    if (j11 != 0) {
                        if (j11 != 0) {
                            if (z13) {
                                j12 = 2048;
                            } else {
                                j12 = 1024;
                            }
                            j10 |= j12;
                        }
                        if (!z13) {
                            f10 = this.I.getResources().getDimension(R.dimen.lib_payment_card_list_elevation);
                        }
                    }
                    float f11 = f10;
                    if ((j10 & 40) != 0) {
                        this.C.setImageResource(i10);
                        l9.c.a(this.D, z11, null, null);
                    }
                    if ((j10 & 48) != 0) {
                        if (h1.v.f15074v >= 21) {
                            this.I.setElevation(f11);
                        }
                        l9.c.a(this.E, z13, null, null);
                    }
                    if ((38 & j10) != 0) {
                        this.I.setFocusable(z10);
                        i1.j.b(this.I, this.J, z10);
                    }
                    if ((j10 & 37) == 0) {
                        this.D.setBackground(drawable);
                        this.D.setImageDrawable(drawable2);
                        return;
                    }
                    return;
                }
            }
        } else {
            drawable = null;
            drawable2 = null;
        }
        z10 = false;
        if ((j10 & 40) == 0) {
        }
        j11 = j10 & 48;
        float f102 = 0.0f;
        if (j11 != 0) {
        }
        float f112 = f102;
        if ((j10 & 40) != 0) {
        }
        if ((j10 & 48) != 0) {
        }
        if ((38 & j10) != 0) {
        }
        if ((j10 & 37) == 0) {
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
            this.K = 32L;
        }
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        p9.t tVar = this.F;
        n9.g gVar = this.G;
        if (tVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            tVar.A(gVar);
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
                this.K |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    @Override // i9.m0
    public final void n0(n9.g gVar) {
        this.G = gVar;
        synchronized (this) {
            this.K |= 8;
        }
        o(39);
        f0();
    }

    @Override // i9.m0
    public final void o0(boolean z10) {
        this.H = z10;
        synchronized (this) {
            this.K |= 16;
        }
        o(164);
        f0();
    }

    @Override // i9.m0
    public final void p0(p9.t tVar) {
        this.F = tVar;
        synchronized (this) {
            this.K |= 4;
        }
        o(211);
        f0();
    }
}
