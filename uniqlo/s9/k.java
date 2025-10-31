package s9;

import android.content.SharedPreferences;
import h9.g0;
import h9.s0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt.a;

/* compiled from: PaymentCardViewModel.kt */
/* loaded from: classes.dex */
public final class k extends g9.b {

    @NotNull
    public final h1.n A;

    @NotNull
    public final tr.b<y9.g> B;

    @NotNull
    public final tr.b<y9.g> C;

    @NotNull
    public final tr.b<y9.g> D;
    public h1.n E;

    @NotNull
    public final ArrayList F;

    @NotNull
    public final h1.n G;

    @NotNull
    public final tr.b<Boolean> H;

    @NotNull
    public final tr.b<y9.g> I;

    @NotNull
    public final tr.b<y9.g> J;

    @NotNull
    public final h1.o<String> K;

    @NotNull
    public final tr.b<Boolean> L;

    @NotNull
    public final h1.n M;

    @NotNull
    public final h1.n N;

    @NotNull
    public final h1.n O;

    @NotNull
    public final h1.n P;

    @NotNull
    public final h1.n Q;

    @NotNull
    public final h1.n R;

    @NotNull
    public final h1.n S;

    @NotNull
    public final h1.o<String> T;

    @NotNull
    public final tr.b<k9.x> U;

    @NotNull
    public final tr.b<y9.g> V;

    @NotNull
    public final tr.b<y9.g> W;

    @NotNull
    public final tr.b<y9.g> X;
    public boolean Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f30604a0;

    /* renamed from: b0, reason: collision with root package name */
    @NotNull
    public final h1.o<s9.a> f30605b0;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final h9.q f30606p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final g9.h f30607q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final h1.n f30608r;

    /* renamed from: s, reason: collision with root package name */
    public y9.f f30609s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f30610t;

    @NotNull
    public final tr.b<y9.g> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1.n f30611v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f30612w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f30613x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final h1.n f30614y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final h1.o<n9.a> f30615z;

    /* compiled from: PaymentCardViewModel.kt */
    /* loaded from: classes.dex */
    public static final class a<T, R> implements yq.j {
        public a() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            String it = (String) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return h9.q.g(k.this.f30606p, false, 3);
        }
    }

    /* compiled from: PaymentCardViewModel.kt */
    /* loaded from: classes.dex */
    public static final class b<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public static final b<T> f30617a = new b<>();

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.a(androidx.activity.b.e("PaymentCard fetchPaymentAccounts error = ", it), new Object[0]);
        }
    }

    /* compiled from: PaymentCardViewModel.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function1<k9.i, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(k9.i iVar) {
            k9.i it = iVar;
            Intrinsics.checkNotNullParameter(it, "it");
            boolean z10 = it.f20687a;
            k kVar = k.this;
            if (z10) {
                StringBuilder sb2 = new StringBuilder("API: CSPAccountOTATokenRequest");
                sb2.append("resultDto.statusCode: " + it.f20688b + ", resultDto.errorMessage: " + it.f20690d + ", resultDto.developmentMessage: " + it.f20689c + " resultDto.moreInfo: " + it.f20691e);
                String sb3 = sb2.toString();
                kVar.f30607q.e(sb3, new Exception(sb3));
            }
            try {
                kVar.K.s(kVar.B(it.f20686f));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return Unit.f21786a;
        }
    }

    public k(@NotNull h9.q paymentDataManager, @NotNull g9.h paymentHelper) {
        Intrinsics.checkNotNullParameter(paymentDataManager, "paymentDataManager");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        this.f30606p = paymentDataManager;
        this.f30607q = paymentHelper;
        this.f30608r = new h1.n(false);
        new h1.o("");
        new h1.o("");
        tr.b<y9.g> bVar = new tr.b<>();
        Intrinsics.checkNotNullExpressionValue(bVar, "create(...)");
        this.f30610t = bVar;
        this.u = androidx.activity.b.l("create(...)");
        this.f30611v = new h1.n(true);
        this.f30612w = androidx.activity.b.l("create(...)");
        this.f30613x = new h1.o<>(paymentHelper.f14698f);
        this.f30614y = new h1.n(false);
        this.f30615z = new h1.o<>();
        this.A = new h1.n(false);
        this.B = androidx.activity.b.l("create(...)");
        this.C = androidx.activity.b.l("create(...)");
        this.D = androidx.activity.b.l("create(...)");
        this.F = new ArrayList();
        this.G = new h1.n(false);
        this.H = androidx.activity.b.l("create(...)");
        this.I = androidx.activity.b.l("create(...)");
        this.J = androidx.activity.b.l("create(...)");
        this.K = new h1.o<>("");
        this.L = androidx.activity.b.l("create(...)");
        this.M = new h1.n(false);
        this.N = new h1.n(false);
        this.O = new h1.n(false);
        this.P = new h1.n(true);
        this.Q = new h1.n(false);
        this.R = new h1.n(false);
        this.S = new h1.n(false);
        this.T = new h1.o<>("");
        this.U = androidx.activity.b.l("create(...)");
        this.V = androidx.activity.b.l("create(...)");
        this.W = androidx.activity.b.l("create(...)");
        this.X = androidx.activity.b.l("create(...)");
        this.f30605b0 = new h1.o<>(s9.a.MODE_LOADING);
    }

    public static void G(k kVar, boolean z10, boolean z11, boolean z12, int i10) {
        boolean z13 = false;
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        if ((i10 & 8) != 0) {
            z13 = true;
        }
        kVar.Q.s(z10);
        kVar.O.s(z11);
        kVar.P.s(z12);
        kVar.S.s(z13);
    }

    public final void A() {
        boolean z10;
        h9.q qVar = this.f30606p;
        if (qVar.u()) {
            z10 = false;
        } else {
            s0 s0Var = qVar.f15698i;
            if (s0Var != null) {
                SharedPreferences sharedPreferences = s0Var.f15730a;
                if (sharedPreferences != null) {
                    z10 = sharedPreferences.getBoolean("qr_code_unlocked", true);
                } else {
                    Intrinsics.k("sharedPreferences");
                    throw null;
                }
            } else {
                Intrinsics.k("local");
                throw null;
            }
        }
        qVar.f15713y.c(Boolean.valueOf(z10));
    }

    public final String B(String str) {
        String str2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        String str3;
        String str4;
        n9.c cVar;
        this.f30612w.c(y9.g.f36739a);
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder sb2 = new StringBuilder("generateQrCode :memberId : ");
        h1.o<String> oVar = this.f30613x;
        c0488a.a(androidx.activity.b.h(sb2, oVar.f15070b, ' '), new Object[0]);
        String str5 = oVar.f15070b;
        if (str5 == null) {
            return "0";
        }
        if (this.f30605b0.f15070b == s9.a.MODE_QR) {
            h1.o<n9.a> oVar2 = this.f30615z;
            n9.a aVar = oVar2.f15070b;
            if (aVar != null) {
                str2 = aVar.f24302d;
            } else {
                str2 = null;
            }
            if (str2 != null && str2.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                if (str.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    h9.q qVar = this.f30606p;
                    if (qVar.o().length() == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        if (qVar.t().length() == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (!z13) {
                            g9.h hVar = this.f30607q;
                            if (hVar.f14697e.length() == 0) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (!z14) {
                                String[] strArr = new String[9];
                                strArr[0] = "2";
                                strArr[1] = str5;
                                strArr[2] = hVar.f14697e;
                                strArr[3] = str;
                                strArr[4] = qVar.t();
                                n9.a aVar2 = oVar2.f15070b;
                                if (aVar2 == null || (cVar = aVar2.f24299a) == null || (str3 = cVar.getCode()) == null) {
                                    str3 = "";
                                }
                                strArr[5] = str3;
                                strArr[6] = "A000000016";
                                strArr[7] = qVar.o();
                                n9.a aVar3 = oVar2.f15070b;
                                if (aVar3 != null) {
                                    str4 = aVar3.f24302d;
                                } else {
                                    str4 = null;
                                }
                                strArr[8] = str4;
                                String j10 = zr.m.j(strArr, "!", null, null, 62);
                                c0488a.a("generateQrCode : " + j10 + ' ', new Object[0]);
                                return j10;
                            }
                        }
                    }
                }
            }
        }
        c0488a.a("generateQrCode : " + str5 + ' ', new Object[0]);
        return str5;
    }

    public final boolean C(boolean z10) {
        boolean z11;
        String str = this.K.f15070b;
        h1.n nVar = this.f30614y;
        if (z10 && !nVar.f15069b) {
            return true;
        }
        if (str != null && str.length() != 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if ((z11 || Intrinsics.a(str, this.f30613x.f15070b)) && !nVar.f15069b) {
            return true;
        }
        return false;
    }

    public final void D(@NotNull String defaultCardId) {
        Intrinsics.checkNotNullParameter(defaultCardId, "defaultCardId");
        dr.o k10 = this.f30606p.w(defaultCardId, true).k(vq.b.a());
        cr.f fVar = new cr.f(new o7.b(this, 5));
        k10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14664d);
    }

    public final void E(boolean z10) {
        h1.n nVar = this.f30611v;
        boolean z11 = nVar.f15069b;
        nVar.s(z10);
        if (z11 != z10) {
            this.f30606p.z(z10);
        }
    }

    public final void F() {
        h9.q qVar = this.f30606p;
        dr.a c10 = qVar.H().c(h9.q.g(qVar, false, 3));
        kr.f fVar = sr.a.f31337c;
        xq.b m4 = c10.k(fVar).o(fVar).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14664d);
    }

    public final void H(boolean z10) {
        String str;
        h1.o<n9.a> oVar = this.f30615z;
        n9.a aVar = oVar.f15070b;
        String str2 = null;
        if (aVar != null) {
            str = aVar.f24303e;
        } else {
            str = null;
        }
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder sb2 = new StringBuilder("[PaymentCardViewModel] getPaymentQrCode code = ");
        sb2.append(str);
        sb2.append(", force = ");
        sb2.append(z10);
        sb2.append(", qrCodeLoading = ");
        h1.n nVar = this.f30614y;
        c0488a.a(a0.f.l(sb2, nVar.f15069b, ' '), new Object[0]);
        c0488a.a("[PaymentCardViewModel] getPaymentQrCode isDefaultCardSet = " + this.f30604a0 + ", sUpdateNeeded = " + C(z10) + ' ', new Object[0]);
        if (this.f30604a0 && C(z10)) {
            nVar.s(true);
            if (str == null) {
                nVar.s(false);
                this.K.s(B(""));
                return;
            }
            n9.a aVar2 = oVar.f15070b;
            if (aVar2 != null) {
                str2 = aVar2.f24302d;
            }
            h9.q qVar = this.f30606p;
            qVar.getClass();
            ir.h hVar = new ir.h(new ir.h(new ir.h(new ir.d(h9.q.n(qVar, true, 2), h9.d0.f15642a), new h9.e0(qVar)), new h9.f0(qVar, str2)), new g0(qVar));
            Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
            ir.t k10 = new ir.c(hVar, new s7.c(this, 5)).g(vq.b.a()).k(sr.a.f31337c);
            Intrinsics.checkNotNullExpressionValue(k10, "subscribeOn(...)");
            or.a.a(or.c.d(k10, or.c.f26909b, new c()), this.f14664d);
        }
    }

    public final void x(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.T.s(text);
    }

    public final void y() {
        String str;
        boolean z10;
        h9.q qVar = this.f30606p;
        k9.t tVar = qVar.f15693c.f20725a;
        if (tVar != null) {
            str = tVar.a();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            xq.b i10 = qVar.h(str, true).k(sr.a.f31337c).i();
            Intrinsics.checkNotNullExpressionValue(i10, "subscribe(...)");
            or.a.a(i10, this.f14664d);
        }
    }

    public final void z() {
        vt.a.f33658a.a("PaymentCardViewModel::fetchPaymentAccounts", new Object[0]);
        this.F.clear();
        t();
        dr.e eVar = new dr.e(new ir.i(this.f30606p.j(), new a()).k(vq.b.a()).o(sr.a.f31337c).g(b.f30617a).l(), new l7.b(this, 6));
        Intrinsics.checkNotNullExpressionValue(eVar, "doFinally(...)");
        or.a.a(or.c.j(eVar, null, null, 3), this.f14664d);
    }
}
