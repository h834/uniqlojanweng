package i9;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import m9.b;
import m9.d;

/* compiled from: LibPaymentFragmentSmsCodeBindingImpl.java */
/* loaded from: classes.dex */
public final class j2 extends i2 implements b.a, d.a {
    public static final v.f M;
    public final q0 E;
    public final q0 F;

    @NonNull
    public final Button G;
    public final m9.b H;
    public final m9.b I;
    public final m9.d J;
    public final m9.b K;
    public long L;

    static {
        v.f fVar = new v.f(5);
        M = fVar;
        fVar.a(0, new int[]{3, 4}, new int[]{R.layout.lib_payment_cell_sms_auth, R.layout.lib_payment_cell_sms_auth}, new String[]{"lib_payment_cell_sms_auth", "lib_payment_cell_sms_auth"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j2(@NonNull View view, h1.f fVar) {
        super(fVar, view, (EditText) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 5, M, null);
        this.L = -1L;
        ((LinearLayout) b02[0]).setTag(null);
        q0 q0Var = (q0) b02[3];
        this.E = q0Var;
        if (q0Var != null) {
            q0Var.f15088s = this;
        }
        q0 q0Var2 = (q0) b02[4];
        this.F = q0Var2;
        if (q0Var2 != null) {
            q0Var2.f15088s = this;
        }
        Button button = (Button) b02[2];
        this.G = button;
        button.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new m9.b(this, 3);
        this.I = new m9.b(this, 4);
        this.J = new m9.d(this);
        this.K = new m9.b(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        h1.o<String> oVar;
        int i10;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        r9.w wVar = this.D;
        long j11 = 11 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (wVar != null) {
                oVar = wVar.f29584t;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                str = oVar.f15070b;
            } else {
                str = null;
            }
            if (str != null) {
                i10 = str.length();
            } else {
                i10 = 0;
            }
            if (i10 > 5) {
                z10 = true;
            }
        } else {
            str = null;
        }
        if ((j10 & 8) != 0) {
            this.E.n0(this.H);
            this.E.p0(this.f15082e.getResources().getString(R.string.text_uqpay_resend_sms));
            this.F.n0(this.I);
            this.F.o0();
            this.F.p0(this.f15082e.getResources().getString(R.string.text_uqpay_help_unsend_sms));
            this.G.setOnClickListener(this.K);
            i1.i.d(this.C, this.J, null);
        }
        if (j11 != 0) {
            this.G.setEnabled(z10);
            i1.i.c(this.C, str);
        }
        this.E.D();
        this.F.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            if (this.E.X() || this.F.X()) {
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
        this.E.Z();
        this.F.Z();
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10 = true;
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 == 4) {
                    r9.w wVar = this.D;
                    if (wVar == null) {
                        z10 = false;
                    }
                    if (z10) {
                        wVar.J.c(y9.g.f36739a);
                        return;
                    }
                    return;
                }
                return;
            }
            r9.w wVar2 = this.D;
            if (wVar2 == null) {
                z10 = false;
            }
            if (z10) {
                wVar2.C.c(y9.g.f36739a);
                wVar2.f29587x.s(0);
                return;
            }
            return;
        }
        r9.w wVar3 = this.D;
        if (wVar3 == null) {
            z10 = false;
        }
        if (z10) {
            wVar3.x();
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
            this.L |= 1;
        }
        return true;
    }

    @Override // i9.i2
    public final void o0(r9.w wVar) {
        this.D = wVar;
        synchronized (this) {
            this.L |= 2;
        }
        o(211);
        f0();
    }

    @Override // i9.i2
    public final void n0() {
    }
}
