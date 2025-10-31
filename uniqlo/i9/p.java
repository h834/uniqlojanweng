package i9;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.uniqlo.sg.catalogue.R;
import m9.b;

/* compiled from: LibPaymentButtonAddPaymentMethodBindingImpl.java */
/* loaded from: classes.dex */
public final class p extends o implements b.a {
    public static final SparseIntArray K;
    public final m9.b I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.chevron, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (ImageView) r0[1], (TextView) r0[3], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, K);
        CardView cardView = (CardView) b02[0];
        this.J = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new m9.b(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        int i11;
        Drawable drawable;
        boolean z10;
        boolean z11;
        long j11;
        h1.n nVar;
        h1.n nVar2;
        int i12;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        p9.e1 e1Var = this.H;
        p9.t tVar = this.G;
        boolean z12 = false;
        if ((j10 & 20) != 0) {
            if (e1Var != null) {
                i11 = e1Var.getTitle();
                i12 = e1Var.getImage();
                i10 = e1Var.getDescription();
            } else {
                i10 = 0;
                i11 = 0;
                i12 = 0;
            }
            drawable = this.f15082e.getContext().getDrawable(i12);
        } else {
            i10 = 0;
            i11 = 0;
            drawable = null;
        }
        long j12 = j10 & 27;
        if (j12 != 0) {
            if (tVar != null) {
                nVar2 = tVar.K;
            } else {
                nVar2 = null;
            }
            k0(0, nVar2);
            if (nVar2 != null) {
                z10 = nVar2.f15069b;
            } else {
                z10 = false;
            }
            if (j12 != 0) {
                j10 = z10 ? j10 | 64 : j10 | 32;
            }
        } else {
            z10 = false;
        }
        if ((j10 & 64) != 0) {
            if (tVar != null) {
                nVar = tVar.J;
            } else {
                nVar = null;
            }
            k0(1, nVar);
            if (nVar != null) {
                z11 = nVar.f15069b;
                j11 = 27 & j10;
                if (j11 != 0 && z10) {
                    z12 = z11;
                }
                if ((16 & j10) != 0) {
                    this.C.setOnClickListener(this.I);
                }
                if (j11 != 0) {
                    this.C.setEnabled(z12);
                }
                if ((j10 & 20) == 0) {
                    this.D.setImageDrawable(drawable);
                    this.E.setText(i10);
                    this.F.setText(i11);
                    return;
                }
                return;
            }
        }
        z11 = false;
        j11 = 27 & j10;
        if (j11 != 0) {
            z12 = z11;
        }
        if ((16 & j10) != 0) {
        }
        if (j11 != 0) {
        }
        if ((j10 & 20) == 0) {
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
            this.J = 16L;
        }
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        p9.t tVar = this.G;
        p9.e1 e1Var = this.H;
        if (tVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            tVar.y(e1Var);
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
                this.J |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.J |= 1;
        }
        return true;
    }

    @Override // i9.o
    public final void n0(p9.e1 e1Var) {
        this.H = e1Var;
        synchronized (this) {
            this.J |= 4;
        }
        o(103);
        f0();
    }

    @Override // i9.o
    public final void o0(p9.t tVar) {
        this.G = tVar;
        synchronized (this) {
            this.J |= 8;
        }
        o(211);
        f0();
    }
}
