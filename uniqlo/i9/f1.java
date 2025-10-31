package i9;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import m9.b;

/* compiled from: LibPaymentFragmentBankAgreementBindingImpl.java */
/* loaded from: classes.dex */
public final class f1 extends e1 implements b.a {
    public static final SparseIntArray M;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;
    public final m9.b J;
    public final m9.b K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 5);
        sparseIntArray.put(R.id.toolbar, 6);
        sparseIntArray.put(R.id.agreement_button_view, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f1(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, (Toolbar) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, M);
        TextView textView = (TextView) b02[1];
        View view2 = (View) b02[2];
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        TextView textView2 = (TextView) b02[3];
        this.H = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) b02[4];
        this.I = textView3;
        textView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new m9.b(this, 1);
        this.K = new m9.b(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        String str;
        h1.o<String> oVar;
        String str2;
        String str3;
        h1.n nVar;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        u9.c cVar = this.F;
        long j11 = j10 & 15;
        if (j11 != 0) {
            if ((j10 & 13) != 0) {
                if (cVar != null) {
                    oVar = cVar.f32363p;
                } else {
                    oVar = null;
                }
                k0(0, oVar);
                if (oVar != null) {
                    str2 = oVar.f15070b;
                } else {
                    str2 = null;
                }
                str = this.H.getResources().getString(R.string.text_uqpay_bankpay_bank_terms_of_use, str2);
            } else {
                str = null;
                oVar = null;
                str2 = null;
            }
            if (cVar != null) {
                nVar = cVar.f32364q;
            } else {
                nVar = null;
            }
            k0(1, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            } else {
                z10 = false;
            }
            if (j11 != 0) {
                j10 = z10 ? j10 | 32 : j10 | 16;
            }
        } else {
            z10 = false;
            str = null;
            oVar = null;
            str2 = null;
        }
        if ((32 & j10) != 0) {
            if (cVar != null) {
                oVar = cVar.f32363p;
            }
            k0(0, oVar);
            if (oVar != null) {
                str2 = oVar.f15070b;
            }
            str3 = this.C.getResources().getString(R.string.text_uqpay_bankpay_terms_of_use_description, str2);
        } else {
            str3 = null;
        }
        long j12 = 15 & j10;
        if (j12 != 0) {
            if (!z10) {
                str3 = this.C.getResources().getString(R.string.text_uqpay_bankpay_terms_of_use_description_empty_bankname);
            }
        } else {
            str3 = null;
        }
        if (j12 != 0) {
            i1.i.c(this.C, str3);
        }
        if ((14 & j10) != 0) {
            l9.c.a(this.D, z10, null, null);
            l9.c.a(this.H, z10, null, null);
        }
        if ((8 & j10) != 0) {
            this.H.setOnClickListener(this.J);
            this.I.setOnClickListener(this.K);
        }
        if ((j10 & 13) != 0) {
            i1.i.c(this.H, str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 8L;
        }
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                u9.c cVar = this.F;
                if (cVar != null) {
                    z10 = true;
                }
                if (z10) {
                    cVar.f32366s.c(y9.g.f36739a);
                    return;
                }
                return;
            }
            return;
        }
        u9.c cVar2 = this.F;
        if (cVar2 != null) {
            z10 = true;
        }
        if (z10) {
            cVar2.f32365r.c(y9.g.f36739a);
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
                this.L |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    @Override // i9.e1
    public final void n0(u9.c cVar) {
        this.F = cVar;
        synchronized (this) {
            this.L |= 4;
        }
        o(211);
        f0();
    }
}
