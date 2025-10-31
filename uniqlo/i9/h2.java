package i9;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: LibPaymentFragmentSmsAuthenticationBindingImpl.java */
/* loaded from: classes.dex */
public final class h2 extends g2 {
    public static final v.f I;
    public long H;

    static {
        v.f fVar = new v.f(4);
        I = fVar;
        fVar.a(0, new int[]{2, 3}, new int[]{R.layout.lib_payment_fragment_sms_send, R.layout.lib_payment_fragment_sms_code}, new String[]{"lib_payment_fragment_sms_send", "lib_payment_fragment_sms_code"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h2(@NonNull View view, h1.f fVar) {
        super(fVar, view, (i2) r0[3], (k2) r0[2], (Toolbar) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, I, null);
        this.H = -1L;
        i2 i2Var = this.C;
        if (i2Var != null) {
            i2Var.f15088s = this;
        }
        k2 k2Var = this.D;
        if (k2Var != null) {
            k2Var.f15088s = this;
        }
        ((LinearLayout) b02[0]).setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        String str;
        h1.o<Integer> oVar;
        Integer num;
        Object[] objArr;
        int i11;
        long j11;
        long j12;
        long j13;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        r9.w wVar = this.F;
        String str2 = null;
        h1.o<String> oVar2 = null;
        int i12 = 0;
        if ((57 & j10) != 0) {
            long j14 = j10 & 49;
            if (j14 != 0) {
                if (wVar != null) {
                    oVar = wVar.f29587x;
                } else {
                    oVar = null;
                }
                k0(0, oVar);
                if (oVar != null) {
                    num = oVar.f15070b;
                } else {
                    num = null;
                }
                int h02 = h1.v.h0(num);
                boolean z10 = true;
                if (h02 == 1) {
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (h02 != 0) {
                    z10 = false;
                }
                if (j14 != 0) {
                    if (objArr != false) {
                        j13 = 128;
                    } else {
                        j13 = 64;
                    }
                    j10 |= j13;
                }
                if ((j10 & 49) != 0) {
                    if (z10) {
                        j11 = j10 | 512;
                        j12 = 2048;
                    } else {
                        j11 = j10 | 256;
                        j12 = 1024;
                    }
                    j10 = j11 | j12;
                }
                if (objArr != false) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                if (z10) {
                    str = this.E.getResources().getString(R.string.text_uqpay_sms_authentication_title);
                } else {
                    str = this.E.getResources().getString(R.string.text_uqpay_input_sms_authentication_title);
                }
                if (!z10) {
                    i12 = 8;
                }
                int i13 = i11;
                i10 = i12;
                i12 = i13;
            } else {
                str = null;
                i10 = 0;
            }
            if ((j10 & 56) != 0) {
                if (wVar != null) {
                    oVar2 = wVar.f29584t;
                }
                k0(3, oVar2);
                if (oVar2 != null) {
                    String str3 = oVar2.f15070b;
                }
            }
            str2 = str;
        } else {
            i10 = 0;
        }
        if ((49 & j10) != 0) {
            this.C.f15082e.setVisibility(i12);
            this.D.f15082e.setVisibility(i10);
            this.E.setTitle(str2);
        }
        if ((56 & j10) != 0) {
            this.C.n0();
        }
        if ((j10 & 48) != 0) {
            this.C.o0(wVar);
            this.D.n0(wVar);
        }
        this.D.D();
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            if (this.D.X() || this.C.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 32L;
        }
        this.D.Z();
        this.C.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return false;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.H |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    @Override // i9.g2
    public final void n0(r9.w wVar) {
        this.F = wVar;
        synchronized (this) {
            this.H |= 16;
        }
        o(211);
        f0();
    }
}
