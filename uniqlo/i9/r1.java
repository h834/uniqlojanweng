package i9;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import ar.a;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import l7.a;
import m9.b;
import m9.c;

/* compiled from: LibPaymentFragmentCardRegistrationBindingImpl.java */
/* loaded from: classes.dex */
public final class r1 extends q1 implements b.a, c.a {

    /* renamed from: d0, reason: collision with root package name */
    public static final SparseIntArray f16968d0;

    @NonNull
    public final ImageButton Q;
    public final m9.b R;
    public final m9.c S;
    public final m9.c T;
    public final m9.b U;
    public final m9.c V;
    public final m9.c W;
    public final m9.b X;
    public final a Y;
    public final b Z;

    /* renamed from: a0, reason: collision with root package name */
    public final c f16969a0;

    /* renamed from: b0, reason: collision with root package name */
    public final d f16970b0;

    /* renamed from: c0, reason: collision with root package name */
    public long f16971c0;

    /* compiled from: LibPaymentFragmentCardRegistrationBindingImpl.java */
    /* loaded from: classes.dex */
    public class a implements h1.h {
        public a() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            r1 r1Var = r1.this;
            String a10 = i1.i.a(r1Var.D);
            v9.d0 d0Var = r1Var.O;
            boolean z11 = true;
            if (d0Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.o<String> oVar = d0Var.f33211w;
                if (oVar == null) {
                    z11 = false;
                }
                if (z11) {
                    oVar.s(a10);
                }
            }
        }
    }

    /* compiled from: LibPaymentFragmentCardRegistrationBindingImpl.java */
    /* loaded from: classes.dex */
    public class b implements h1.h {
        public b() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            r1 r1Var = r1.this;
            String a10 = i1.i.a(r1Var.F);
            v9.d0 d0Var = r1Var.O;
            boolean z11 = true;
            if (d0Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.o<String> oVar = d0Var.f33208s;
                if (oVar == null) {
                    z11 = false;
                }
                if (z11) {
                    oVar.s(a10);
                }
            }
        }
    }

    /* compiled from: LibPaymentFragmentCardRegistrationBindingImpl.java */
    /* loaded from: classes.dex */
    public class c implements h1.h {
        public c() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            r1 r1Var = r1.this;
            String a10 = i1.i.a(r1Var.H);
            v9.d0 d0Var = r1Var.O;
            boolean z11 = true;
            if (d0Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.o<String> oVar = d0Var.u;
                if (oVar == null) {
                    z11 = false;
                }
                if (z11) {
                    oVar.s(a10);
                }
            }
        }
    }

    /* compiled from: LibPaymentFragmentCardRegistrationBindingImpl.java */
    /* loaded from: classes.dex */
    public class d implements h1.h {
        public d() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            r1 r1Var = r1.this;
            String a10 = i1.i.a(r1Var.K);
            v9.d0 d0Var = r1Var.O;
            boolean z11 = true;
            if (d0Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.o<String> oVar = d0Var.f33210v;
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
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16968d0 = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 13);
        sparseIntArray.put(R.id.toolbar, 14);
        sparseIntArray.put(R.id.form_credit_card_number_title, 15);
        sparseIntArray.put(R.id.form_expiry_date_title, 16);
        sparseIntArray.put(R.id.guidelineHalf, 17);
        sparseIntArray.put(R.id.form_security_code_title, 18);
        sparseIntArray.put(R.id.form_card_holder_title, 19);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r1(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r17, r18, r19, r20, (ImageView) r16[4], (Toolbar) r16[14]);
        Object[] b02 = h1.v.b0(fVar, view, 20, null, f16968d0);
        ImageView imageView = (ImageView) b02[3];
        TextInputEditText textInputEditText = (TextInputEditText) b02[11];
        TextInputLayout textInputLayout = (TextInputLayout) b02[10];
        TextInputEditText textInputEditText2 = (TextInputEditText) b02[2];
        TextInputLayout textInputLayout2 = (TextInputLayout) b02[1];
        TextInputEditText textInputEditText3 = (TextInputEditText) b02[6];
        TextInputLayout textInputLayout3 = (TextInputLayout) b02[5];
        TextView textView = (TextView) b02[12];
        TextInputEditText textInputEditText4 = (TextInputEditText) b02[8];
        TextInputLayout textInputLayout4 = (TextInputLayout) b02[7];
        this.Y = new a();
        this.Z = new b();
        this.f16969a0 = new c();
        this.f16970b0 = new d();
        this.f16971c0 = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        ImageButton imageButton = (ImageButton) b02[9];
        this.Q = imageButton;
        imageButton.setTag(null);
        this.M.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.R = new m9.b(this, 7);
        this.S = new m9.c(this, 3);
        this.T = new m9.c(this, 1);
        this.U = new m9.b(this, 5);
        this.V = new m9.c(this, 4);
        this.W = new m9.c(this, 6);
        this.X = new m9.b(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0172  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        String str2;
        String str3;
        int i10;
        String str4;
        String str5;
        int i11;
        boolean z10;
        String str6;
        String str7;
        String str8;
        long j11;
        long j12;
        long j13;
        h1.n nVar;
        boolean z11;
        long j14;
        h1.o<String> oVar;
        h1.n nVar2;
        boolean z12;
        long j15;
        h1.n nVar3;
        boolean z13;
        long j16;
        h1.o<String> oVar2;
        h1.o<String> oVar3;
        h1.o<String> oVar4;
        h1.n nVar4;
        boolean z14;
        long j17;
        h1.o<Integer> oVar5;
        Integer num;
        h1.n nVar5;
        int i12;
        long j18;
        synchronized (this) {
            j10 = this.f16971c0;
            this.f16971c0 = 0L;
        }
        v9.d0 d0Var = this.O;
        if ((4095 & j10) != 0) {
            long j19 = j10 & 3073;
            if (j19 != 0) {
                if (d0Var != null) {
                    nVar5 = d0Var.K;
                } else {
                    nVar5 = null;
                }
                k0(0, nVar5);
                if (nVar5 != null) {
                    z10 = nVar5.f15069b;
                } else {
                    z10 = false;
                }
                if (j19 != 0) {
                    if (z10) {
                        j18 = 32768;
                    } else {
                        j18 = 16384;
                    }
                    j10 |= j18;
                }
                TextView textView = this.J;
                if (z10) {
                    i12 = R.color.lib_payment_primary_black_900;
                } else {
                    i12 = R.color.lib_payment_tertiary_gray_150;
                }
                i10 = h1.v.I(textView, i12);
            } else {
                i10 = 0;
                z10 = false;
            }
            if ((j10 & 3074) != 0) {
                if (d0Var != null) {
                    oVar5 = d0Var.f33209t;
                } else {
                    oVar5 = null;
                }
                k0(1, oVar5);
                if (oVar5 != null) {
                    num = oVar5.f15070b;
                } else {
                    num = null;
                }
                i11 = h1.v.h0(num);
            } else {
                i11 = 0;
            }
            long j20 = j10 & 3076;
            if (j20 != 0) {
                if (d0Var != null) {
                    nVar4 = d0Var.f33214z;
                } else {
                    nVar4 = null;
                }
                k0(2, nVar4);
                if (nVar4 != null) {
                    z14 = nVar4.f15069b;
                } else {
                    z14 = false;
                }
                if (j20 != 0) {
                    if (z14) {
                        j17 = 524288;
                    } else {
                        j17 = 262144;
                    }
                    j10 |= j17;
                }
                if (z14) {
                    str4 = this.G.getResources().getString(R.string.text_uqpay_error_input);
                } else {
                    str4 = "";
                }
            } else {
                str4 = null;
            }
            if ((j10 & 3080) != 0) {
                if (d0Var != null) {
                    oVar4 = d0Var.f33211w;
                } else {
                    oVar4 = null;
                }
                k0(3, oVar4);
                if (oVar4 != null) {
                    str5 = oVar4.f15070b;
                    if ((j10 & 3088) != 0) {
                        if (d0Var != null) {
                            oVar3 = d0Var.u;
                        } else {
                            oVar3 = null;
                        }
                        k0(4, oVar3);
                        if (oVar3 != null) {
                            str6 = oVar3.f15070b;
                            if ((j10 & 3104) != 0) {
                                if (d0Var != null) {
                                    oVar2 = d0Var.f33208s;
                                } else {
                                    oVar2 = null;
                                }
                                k0(5, oVar2);
                                if (oVar2 != null) {
                                    str8 = oVar2.f15070b;
                                    j11 = j10 & 3136;
                                    if (j11 == 0) {
                                        if (d0Var != null) {
                                            nVar3 = d0Var.B;
                                        } else {
                                            nVar3 = null;
                                        }
                                        k0(6, nVar3);
                                        if (nVar3 != null) {
                                            z13 = nVar3.f15069b;
                                        } else {
                                            z13 = false;
                                        }
                                        if (j11 != 0) {
                                            if (z13) {
                                                j16 = 131072;
                                            } else {
                                                j16 = 65536;
                                            }
                                            j10 |= j16;
                                        }
                                        if (z13) {
                                            str2 = this.L.getResources().getString(R.string.text_uqpay_error_title);
                                        } else {
                                            str2 = "";
                                        }
                                    } else {
                                        str2 = null;
                                    }
                                    j12 = j10 & 3200;
                                    if (j12 == 0) {
                                        if (d0Var != null) {
                                            nVar2 = d0Var.A;
                                        } else {
                                            nVar2 = null;
                                        }
                                        k0(7, nVar2);
                                        if (nVar2 != null) {
                                            z12 = nVar2.f15069b;
                                        } else {
                                            z12 = false;
                                        }
                                        if (j12 != 0) {
                                            if (z12) {
                                                j15 = 2097152;
                                            } else {
                                                j15 = 1048576;
                                            }
                                            j10 |= j15;
                                        }
                                        if (z12) {
                                            str3 = this.I.getResources().getString(R.string.text_uqpay_error_input);
                                        } else {
                                            str3 = "";
                                        }
                                    } else {
                                        str3 = null;
                                    }
                                    if ((j10 & 3328) != 0) {
                                        if (d0Var != null) {
                                            oVar = d0Var.f33210v;
                                        } else {
                                            oVar = null;
                                        }
                                        k0(8, oVar);
                                        if (oVar != null) {
                                            str7 = oVar.f15070b;
                                            j13 = j10 & 3584;
                                            if (j13 != 0) {
                                                if (d0Var != null) {
                                                    nVar = d0Var.C;
                                                } else {
                                                    nVar = null;
                                                }
                                                k0(9, nVar);
                                                if (nVar != null) {
                                                    z11 = nVar.f15069b;
                                                } else {
                                                    z11 = false;
                                                }
                                                if (j13 != 0) {
                                                    if (z11) {
                                                        j14 = 8192;
                                                    } else {
                                                        j14 = 4096;
                                                    }
                                                    j10 |= j14;
                                                }
                                                if (z11) {
                                                    str = this.E.getResources().getString(R.string.text_uqpay_error_title);
                                                } else {
                                                    str = "";
                                                }
                                            } else {
                                                str = null;
                                            }
                                        }
                                    }
                                    str7 = null;
                                    j13 = j10 & 3584;
                                    if (j13 != 0) {
                                    }
                                }
                            }
                            str8 = null;
                            j11 = j10 & 3136;
                            if (j11 == 0) {
                            }
                            j12 = j10 & 3200;
                            if (j12 == 0) {
                            }
                            if ((j10 & 3328) != 0) {
                            }
                            str7 = null;
                            j13 = j10 & 3584;
                            if (j13 != 0) {
                            }
                        }
                    }
                    str6 = null;
                    if ((j10 & 3104) != 0) {
                    }
                    str8 = null;
                    j11 = j10 & 3136;
                    if (j11 == 0) {
                    }
                    j12 = j10 & 3200;
                    if (j12 == 0) {
                    }
                    if ((j10 & 3328) != 0) {
                    }
                    str7 = null;
                    j13 = j10 & 3584;
                    if (j13 != 0) {
                    }
                }
            }
            str5 = null;
            if ((j10 & 3088) != 0) {
            }
            str6 = null;
            if ((j10 & 3104) != 0) {
            }
            str8 = null;
            j11 = j10 & 3136;
            if (j11 == 0) {
            }
            j12 = j10 & 3200;
            if (j12 == 0) {
            }
            if ((j10 & 3328) != 0) {
            }
            str7 = null;
            j13 = j10 & 3584;
            if (j13 != 0) {
            }
        } else {
            str = null;
            str2 = null;
            str3 = null;
            i10 = 0;
            str4 = null;
            str5 = null;
            i11 = 0;
            z10 = false;
            str6 = null;
            str7 = null;
            str8 = null;
        }
        if ((j10 & 3074) != 0) {
            this.C.setImageResource(i11);
        }
        if ((2048 & j10) != 0) {
            this.D.setOnFocusChangeListener(this.W);
            i1.i.d(this.D, null, this.Y);
            this.F.setOnFocusChangeListener(this.T);
            i1.i.d(this.F, null, this.Z);
            this.H.setOnFocusChangeListener(this.S);
            i1.i.d(this.H, null, this.f16969a0);
            this.K.setOnFocusChangeListener(this.V);
            i1.i.d(this.K, null, this.f16970b0);
            this.Q.setOnClickListener(this.U);
            this.M.setOnClickListener(this.X);
        }
        if ((j10 & 3080) != 0) {
            i1.i.c(this.D, str5);
        }
        if ((j10 & 3584) != 0) {
            this.E.setError(str);
        }
        if ((3104 & j10) != 0) {
            i1.i.c(this.F, str8);
        }
        if ((j10 & 3076) != 0) {
            this.G.setError(str4);
        }
        if ((3088 & j10) != 0) {
            i1.i.c(this.H, str6);
        }
        if ((3200 & j10) != 0) {
            this.I.setError(str3);
        }
        if ((j10 & 3073) != 0) {
            this.J.setBackground(new ColorDrawable(i10));
            this.J.setFocusable(z10);
            i1.j.b(this.J, this.R, z10);
        }
        if ((3328 & j10) != 0) {
            i1.i.c(this.K, str7);
        }
        if ((j10 & 3136) != 0) {
            this.L.setError(str2);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.f16971c0 != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.f16971c0 = 2048L;
        }
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        boolean z11 = true;
        if (i10 != 2) {
            if (i10 != 5) {
                if (i10 == 7) {
                    v9.d0 d0Var = this.O;
                    if (d0Var != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        d0Var.getClass();
                        vt.a.f33658a.a("onRegisterButtonClicked clicked", new Object[0]);
                        d0Var.K.s(false);
                        d0Var.L.s(true);
                        d0Var.f33214z.s(false);
                        d0Var.A.s(false);
                        d0Var.B.s(false);
                        d0Var.C.s(false);
                        d0Var.N.c(y9.g.f36739a);
                        wq.b a10 = a.C0288a.a(d0Var.f33206q, false, true, true, false, 9);
                        v9.m mVar = new v9.m(d0Var);
                        a.i iVar = ar.a.f6229d;
                        a.h hVar = ar.a.f6228c;
                        dr.o k10 = new dr.e(a10.h(mVar, iVar, hVar, hVar), new l7.q(d0Var, 8)).o(sr.a.f31337c).k(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
                        or.a.a(or.c.j(k10, new v9.n(d0Var), null, 2), d0Var.f14664d);
                        return;
                    }
                    return;
                }
                return;
            }
            v9.d0 d0Var2 = this.O;
            if (d0Var2 == null) {
                z11 = false;
            }
            if (z11) {
                d0Var2.Q.c(y9.g.f36739a);
                return;
            }
            return;
        }
        v9.d0 d0Var3 = this.O;
        if (d0Var3 == null) {
            z11 = false;
        }
        if (z11) {
            d0Var3.M.c(y9.g.f36739a);
        }
    }

    @Override // m9.c.a
    public final void b(int i10, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        String str = "";
        boolean z16 = false;
        if (i10 != 1) {
            if (i10 != 6) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        v9.d0 d0Var = this.O;
                        if (d0Var != null) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            if (!z10) {
                                String str2 = d0Var.f33210v.f15070b;
                                if (str2 != null) {
                                    str = str2;
                                }
                                if (str.length() > 0) {
                                    z16 = true;
                                }
                                if (z16) {
                                    d0Var.B.s(!d0Var.A());
                                    return;
                                }
                                return;
                            }
                            d0Var.getClass();
                            return;
                        }
                        return;
                    }
                    return;
                }
                v9.d0 d0Var2 = this.O;
                if (d0Var2 != null) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14) {
                    if (!z10) {
                        String str3 = d0Var2.u.f15070b;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.length() > 0) {
                            z16 = true;
                        }
                        if (z16) {
                            d0Var2.A.s(!d0Var2.y());
                            return;
                        }
                        return;
                    }
                    d0Var2.getClass();
                    return;
                }
                return;
            }
            v9.d0 d0Var3 = this.O;
            if (d0Var3 != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                if (!z10) {
                    h1.o<String> oVar = d0Var3.f33211w;
                    String str4 = oVar.f15070b;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String obj = kotlin.text.r.S(str4).toString();
                    if (!Intrinsics.a(str4, obj)) {
                        oVar.s(obj);
                    }
                    if (obj.length() > 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        h1.n nVar = d0Var3.C;
                        String str5 = d0Var3.f33211w.f15070b;
                        if (str5 != null) {
                            str = str5;
                        }
                        if (str.length() > 0) {
                            z16 = true;
                        }
                        nVar.s(!z16);
                        return;
                    }
                    return;
                }
                d0Var3.getClass();
                return;
            }
            return;
        }
        v9.d0 d0Var4 = this.O;
        if (d0Var4 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (!z10) {
                String str6 = d0Var4.f33208s.f15070b;
                if (str6 != null) {
                    str = str6;
                }
                if (str.length() > 0) {
                    z16 = true;
                }
                if (z16) {
                    d0Var4.f33214z.s(!d0Var4.z());
                    return;
                }
                return;
            }
            d0Var4.getClass();
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        switch (i10) {
            case 0:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16971c0 |= 1;
                }
                return true;
            case 1:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16971c0 |= 2;
                }
                return true;
            case 2:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16971c0 |= 4;
                }
                return true;
            case 3:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16971c0 |= 8;
                }
                return true;
            case 4:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16971c0 |= 16;
                }
                return true;
            case 5:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16971c0 |= 32;
                }
                return true;
            case 6:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16971c0 |= 64;
                }
                return true;
            case 7:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16971c0 |= 128;
                }
                return true;
            case 8:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16971c0 |= 256;
                }
                return true;
            case 9:
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f16971c0 |= 512;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // i9.q1
    public final void n0(v9.d0 d0Var) {
        this.O = d0Var;
        synchronized (this) {
            this.f16971c0 |= 1024;
        }
        o(211);
        f0();
    }
}
