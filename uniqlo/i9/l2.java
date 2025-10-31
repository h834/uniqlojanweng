package i9;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import m9.b;

/* compiled from: LibPaymentFragmentSmsSendBindingImpl.java */
/* loaded from: classes.dex */
public final class l2 extends k2 implements b.a {
    public static final v.f O;
    public final q0 G;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView J;
    public final m9.b K;
    public final m9.b L;
    public final a M;
    public long N;

    /* compiled from: LibPaymentFragmentSmsSendBindingImpl.java */
    /* loaded from: classes.dex */
    public class a implements h1.h {
        public a() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            l2 l2Var = l2.this;
            String a10 = i1.i.a(l2Var.D);
            r9.w wVar = l2Var.F;
            boolean z11 = true;
            if (wVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.o<String> oVar = wVar.u;
                if (oVar == null) {
                    z11 = false;
                }
                if (z11) {
                    oVar.s(a10);
                }
            }
        }
    }

    static {
        v.f fVar = new v.f(8);
        O = fVar;
        fVar.a(0, new int[]{7}, new int[]{R.layout.lib_payment_cell_sms_auth}, new String[]{"lib_payment_cell_sms_auth"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l2(@NonNull View view, h1.f fVar) {
        super(fVar, view, (Button) r0[6], (TextInputEditText) r0[5], (TextInputLayout) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 8, O, null);
        this.M = new a();
        this.N = -1L;
        this.C.setTag(null);
        ((LinearLayout) b02[0]).setTag(null);
        q0 q0Var = (q0) b02[7];
        this.G = q0Var;
        if (q0Var != null) {
            q0Var.f15088s = this;
        }
        TextView textView = (TextView) b02[1];
        this.H = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) b02[2];
        this.I = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) b02[3];
        this.J = textView3;
        textView3.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new m9.b(this, 1);
        this.L = new m9.b(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00a8  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        String str2;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        long j11;
        h1.n nVar;
        boolean z13;
        h1.o<String> oVar;
        h1.n nVar2;
        boolean z14;
        long j12;
        h1.n nVar3;
        h1.n nVar4;
        boolean z15;
        long j13;
        long j14;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        r9.w wVar = this.F;
        if ((127 & j10) != 0) {
            long j15 = j10 & 97;
            if (j15 != 0) {
                if (wVar != null) {
                    nVar4 = wVar.f29589z;
                } else {
                    nVar4 = null;
                }
                k0(0, nVar4);
                if (nVar4 != null) {
                    z15 = nVar4.f15069b;
                } else {
                    z15 = false;
                }
                if (j15 != 0) {
                    if (z15) {
                        j14 = 256;
                    } else {
                        j14 = 128;
                    }
                    j10 |= j14;
                }
                boolean z16 = !z15;
                i12 = 8;
                if (z15) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                if ((j10 & 97) != 0) {
                    if (z16) {
                        j13 = 4096;
                    } else {
                        j13 = 2048;
                    }
                    j10 |= j13;
                }
                if (z16) {
                    i12 = 0;
                }
            } else {
                i11 = 0;
                i12 = 0;
            }
            if ((j10 & 98) != 0) {
                if (wVar != null) {
                    nVar3 = wVar.f29586w;
                } else {
                    nVar3 = null;
                }
                k0(1, nVar3);
                if (nVar3 != null) {
                    z12 = nVar3.f15069b;
                    j11 = j10 & 100;
                    if (j11 == 0) {
                        if (wVar != null) {
                            nVar2 = wVar.f29585v;
                        } else {
                            nVar2 = null;
                        }
                        k0(2, nVar2);
                        if (nVar2 != null) {
                            z14 = nVar2.f15069b;
                        } else {
                            z14 = false;
                        }
                        if (j11 != 0) {
                            if (z14) {
                                j12 = 1024;
                            } else {
                                j12 = 512;
                            }
                            j10 |= j12;
                        }
                        if (z14) {
                            str2 = this.E.getResources().getString(R.string.text_uqpay_error_mobile_phone_number);
                        } else {
                            str2 = "";
                        }
                    } else {
                        str2 = null;
                    }
                    if ((j10 & 104) != 0) {
                        if (wVar != null) {
                            oVar = wVar.u;
                        } else {
                            oVar = null;
                        }
                        k0(3, oVar);
                        if (oVar != null) {
                            str = oVar.f15070b;
                            if ((j10 & 112) != 0) {
                                if (wVar != null) {
                                    nVar = wVar.f29589z;
                                } else {
                                    nVar = null;
                                }
                                k0(4, nVar);
                                if (nVar != null) {
                                    z13 = nVar.f15069b;
                                } else {
                                    z13 = false;
                                }
                                boolean z17 = true ^ z13;
                                i10 = i12;
                                z11 = z12;
                                z10 = z17;
                            } else {
                                z11 = z12;
                                i10 = i12;
                                z10 = false;
                            }
                        }
                    }
                    str = null;
                    if ((j10 & 112) != 0) {
                    }
                }
            }
            z12 = false;
            j11 = j10 & 100;
            if (j11 == 0) {
            }
            if ((j10 & 104) != 0) {
            }
            str = null;
            if ((j10 & 112) != 0) {
            }
        } else {
            str = null;
            str2 = null;
            i10 = 0;
            z10 = false;
            i11 = 0;
            z11 = false;
        }
        if ((98 & j10) != 0) {
            this.C.setEnabled(z11);
        }
        if ((64 & j10) != 0) {
            this.C.setOnClickListener(this.K);
            this.G.n0(this.L);
            this.G.o0();
            this.G.p0(this.f15082e.getResources().getString(R.string.text_uqpay_help_faq));
            i1.i.d(this.D, null, this.M);
        }
        if ((j10 & 97) != 0) {
            this.H.setVisibility(i10);
            this.I.setVisibility(i11);
            this.J.setVisibility(i11);
        }
        if ((112 & j10) != 0) {
            this.D.setFocusable(z10);
        }
        if ((104 & j10) != 0) {
            i1.i.c(this.D, str);
        }
        if ((j10 & 100) != 0) {
            this.E.setError(str2);
        }
        this.G.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            if (this.G.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 64L;
        }
        this.G.Z();
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                r9.w wVar = this.F;
                if (wVar != null) {
                    z10 = true;
                }
                if (z10) {
                    wVar.I.c(y9.g.f36739a);
                    return;
                }
                return;
            }
            return;
        }
        r9.w wVar2 = this.F;
        if (wVar2 != null) {
            z10 = true;
        }
        if (z10) {
            wVar2.y();
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            return false;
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

    @Override // i9.k2
    public final void n0(r9.w wVar) {
        this.F = wVar;
        synchronized (this) {
            this.N |= 32;
        }
        o(211);
        f0();
    }
}
