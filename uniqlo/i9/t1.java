package i9;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import m9.b;

/* compiled from: LibPaymentFragmentCardSettingBindingImpl.java */
/* loaded from: classes.dex */
public final class t1 extends s1 implements b.a {
    public static final v.f M;
    public final k0 F;
    public final k0 G;
    public final k0 H;
    public final m9.b I;
    public final m9.b J;
    public final m9.b K;
    public long L;

    static {
        v.f fVar = new v.f(6);
        M = fVar;
        fVar.a(1, new int[]{2, 3, 4, 5}, new int[]{R.layout.lib_payment_cell_card_setting, R.layout.lib_payment_cell_card_setting, R.layout.lib_payment_cell_card_setting, R.layout.lib_payment_cell_card_setting}, new String[]{"lib_payment_cell_card_setting", "lib_payment_cell_card_setting", "lib_payment_cell_card_setting", "lib_payment_cell_card_setting"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t1(@NonNull View view, h1.f fVar) {
        super(fVar, view, (k0) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 6, M, null);
        this.L = -1L;
        k0 k0Var = this.C;
        if (k0Var != null) {
            k0Var.f15088s = this;
        }
        ((ScrollView) b02[0]).setTag(null);
        ((LinearLayout) b02[1]).setTag(null);
        k0 k0Var2 = (k0) b02[3];
        this.F = k0Var2;
        if (k0Var2 != null) {
            k0Var2.f15088s = this;
        }
        k0 k0Var3 = (k0) b02[4];
        this.G = k0Var3;
        if (k0Var3 != null) {
            k0Var3.f15088s = this;
        }
        k0 k0Var4 = (k0) b02[5];
        this.H = k0Var4;
        if (k0Var4 != null) {
            k0Var4.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        this.I = new m9.b(this, 3);
        this.J = new m9.b(this, 1);
        this.K = new m9.b(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d9  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        h1.n nVar;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        p9.t0 t0Var = this.D;
        long j11 = 14 & j10;
        if (j11 != 0) {
            if (t0Var != null) {
                nVar = t0Var.f27345v;
            } else {
                nVar = null;
            }
            k0(1, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
                if ((j10 & 8) != 0) {
                    this.C.n0(j.a.a(this.f15082e.getContext(), R.drawable.lib_payment_ic_phonelock));
                    this.C.s0(this.f15082e.getResources().getString(R.string.text_uqpay_use_device_authentication));
                    this.C.q0();
                    this.F.n0(j.a.a(this.f15082e.getContext(), R.drawable.lib_payment_ic_contact_default));
                    this.F.o0(this.J);
                    this.F.s0(this.f15082e.getResources().getString(R.string.text_uqpay_inquiry));
                    this.G.n0(j.a.a(this.f15082e.getContext(), R.drawable.lib_payment_ic_question));
                    this.G.o0(this.K);
                    this.G.s0(this.f15082e.getResources().getString(R.string.text_uqpay_how_to_uqpay));
                    this.H.n0(j.a.a(this.f15082e.getContext(), R.drawable.lib_payment_ic_unchain_small_default));
                    this.H.o0(this.I);
                    this.H.p0();
                    this.H.s0(this.f15082e.getResources().getString(R.string.text_uqpay_withdrawal_uqpay));
                }
                if (j11 != 0) {
                    this.C.r0(z10);
                }
                this.C.D();
                this.F.D();
                this.G.D();
                this.H.D();
            }
        }
        z10 = false;
        if ((j10 & 8) != 0) {
        }
        if (j11 != 0) {
        }
        this.C.D();
        this.F.D();
        this.G.D();
        this.H.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            if (this.C.X() || this.F.X() || this.G.X() || this.H.X()) {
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
        this.C.Z();
        this.F.Z();
        this.G.Z();
        this.H.Z();
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    p9.t0 t0Var = this.D;
                    if (t0Var != null) {
                        z10 = true;
                    }
                    if (z10) {
                        t0Var.getClass();
                        if (!aj.t.U()) {
                            t0Var.u.c(y9.g.f36739a);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            p9.t0 t0Var2 = this.D;
            if (t0Var2 != null) {
                z10 = true;
            }
            if (z10) {
                t0Var2.getClass();
                if (!aj.t.U()) {
                    t0Var2.f27344t.c(y9.g.f36739a);
                    return;
                }
                return;
            }
            return;
        }
        p9.t0 t0Var3 = this.D;
        if (t0Var3 != null) {
            z10 = true;
        }
        if (z10) {
            t0Var3.getClass();
            if (!aj.t.U()) {
                t0Var3.f27343s.c(y9.g.f36739a);
            }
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

    @Override // i9.s1
    public final void n0(p9.t0 t0Var) {
        this.D = t0Var;
        synchronized (this) {
            this.L |= 4;
        }
        o(211);
        f0();
    }
}
