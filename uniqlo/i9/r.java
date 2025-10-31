package i9;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import m9.b;

/* compiled from: LibPaymentCellBankListBindingImpl.java */
/* loaded from: classes.dex */
public final class r extends q implements b.a {
    public static final SparseIntArray N;

    @NonNull
    public final ConstraintLayout K;
    public final m9.b L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.container, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, (TextView) r0[2], (ImageView) r0[5], (View) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, N);
        TextView textView = (TextView) b02[1];
        ImageView imageView = (ImageView) b02[3];
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new m9.b(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a7  */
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
        String str;
        boolean z11;
        String str2;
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
            j10 = this.M;
            this.M = 0L;
        }
        p9.t tVar = this.H;
        n9.e eVar = this.I;
        boolean z13 = this.J;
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
                Context context = this.F.getContext();
                if (z12) {
                    i11 = R.drawable.lib_payment_background_white_oval;
                } else {
                    i11 = R.drawable.lib_payment_background_teal_oval;
                }
                drawable = j.a.a(context, i11);
                Context context2 = this.F.getContext();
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
                        if (eVar != null) {
                            str = eVar.f24322r;
                            z11 = eVar.f24301c;
                            str2 = eVar.f24321q;
                            aVar = eVar.f24304f;
                        } else {
                            aVar = null;
                            str = null;
                            z11 = false;
                            str2 = null;
                        }
                        if (aVar != null) {
                            i10 = aVar.getImageRes();
                        } else {
                            i10 = 0;
                        }
                    } else {
                        i10 = 0;
                        str = null;
                        z11 = false;
                        str2 = null;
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
                            f10 = this.K.getResources().getDimension(R.dimen.lib_payment_card_list_elevation);
                        }
                    }
                    float f11 = f10;
                    if ((j10 & 40) != 0) {
                        i1.i.c(this.C, str);
                        this.D.setImageResource(i10);
                        i1.i.c(this.E, str2);
                        l9.c.a(this.F, z11, null, null);
                    }
                    if ((j10 & 48) != 0) {
                        if (h1.v.f15074v >= 21) {
                            this.K.setElevation(f11);
                        }
                        l9.c.a(this.G, z13, null, null);
                    }
                    if ((38 & j10) != 0) {
                        this.K.setFocusable(z10);
                        i1.j.b(this.K, this.L, z10);
                    }
                    if ((j10 & 37) == 0) {
                        this.F.setBackground(drawable);
                        this.F.setImageDrawable(drawable2);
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
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 32L;
        }
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        p9.t tVar = this.H;
        n9.e eVar = this.I;
        if (tVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            tVar.A(eVar);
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
                this.M |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    @Override // i9.q
    public final void n0(n9.e eVar) {
        this.I = eVar;
        synchronized (this) {
            this.M |= 8;
        }
        o(10);
        f0();
    }

    @Override // i9.q
    public final void o0(boolean z10) {
        this.J = z10;
        synchronized (this) {
            this.M |= 16;
        }
        o(164);
        f0();
    }

    @Override // i9.q
    public final void p0(p9.t tVar) {
        this.H = tVar;
        synchronized (this) {
            this.M |= 4;
        }
        o(211);
        f0();
    }
}
