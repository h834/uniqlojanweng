package h9;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import ar.a;
import com.fastretailing.data.common.entity.SPAResponseT;
import h9.t0;
import java.util.UUID;
import java.util.concurrent.Callable;
import jp.cafis.sppay.sdk.api.initialize.CSPSdkInitialize;
import jp.cafis.sppay.sdk.constants.CSPSdkMode;
import jp.cafis.sppay.sdk.factory.CSPApiFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import n9.j;
import org.jetbrains.annotations.NotNull;
import q8.u0;
import vt.a;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class q {

    @NotNull
    public final tr.b<yr.l<Boolean, String, n9.c>> A;

    @NotNull
    public final tr.b<n9.a> B;
    public boolean C;
    public boolean D;

    @NotNull
    public final tr.c<String> E;

    @NotNull
    public final tr.b<y9.d> F;

    @NotNull
    public final tr.b<Boolean> G;

    @NotNull
    public final aq.c H;

    @NotNull
    public final tr.b<y9.g> I;

    @NotNull
    public final tr.b<Boolean> J;

    @NotNull
    public final tr.b<Boolean> K;

    @NotNull
    public final tr.b<y9.g> L;
    public boolean M;

    @NotNull
    public final tr.b<y9.g> N;

    @NotNull
    public final tr.b<Exception> O;

    @NotNull
    public final tr.b<y9.g> P;

    @NotNull
    public final tr.b<Exception> Q;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a8.f f15691a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final t0 f15692b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public k9.u f15693c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15694d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f15695e;

    /* renamed from: f, reason: collision with root package name */
    public String f15696f;

    /* renamed from: g, reason: collision with root package name */
    public String f15697g;
    public String h;

    /* renamed from: i, reason: collision with root package name */
    public s0 f15698i;

    /* renamed from: j, reason: collision with root package name */
    public g9.g f15699j;

    /* renamed from: k, reason: collision with root package name */
    public h9.e f15700k;

    /* renamed from: l, reason: collision with root package name */
    public q8.r f15701l;

    /* renamed from: m, reason: collision with root package name */
    public u0 f15702m;

    /* renamed from: n, reason: collision with root package name */
    public ConnectivityManager f15703n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final tr.b<k9.c> f15704o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final tr.b<Throwable> f15705p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<k9.g> f15706q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f15707r;

    /* renamed from: s, reason: collision with root package name */
    public tr.a<Boolean> f15708s;

    /* renamed from: t, reason: collision with root package name */
    public tr.a<Boolean> f15709t;
    public tr.a<n9.j> u;

    /* renamed from: v, reason: collision with root package name */
    public tr.a<String> f15710v;

    /* renamed from: w, reason: collision with root package name */
    public tr.a<Long> f15711w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<SPAResponseT<k9.y>> f15712x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f15713y;

    /* renamed from: z, reason: collision with root package name */
    public tr.b<String> f15714z;

    /* compiled from: PaymentDataManager.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<wq.b> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return q.this.c(false);
        }
    }

    /* compiled from: PaymentDataManager.kt */
    /* loaded from: classes.dex */
    public static final class b<T, R> implements yq.j {
        public b() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            SPAResponseT<k9.y> it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            q qVar = q.this;
            s0 s0Var = qVar.f15698i;
            if (s0Var != null) {
                s0Var.e(true);
                s0 s0Var2 = qVar.f15698i;
                if (s0Var2 != null) {
                    SharedPreferences sharedPreferences = s0Var2.f15730a;
                    if (sharedPreferences != null) {
                        androidx.activity.b.m(sharedPreferences, "registration_coupon_requested", false);
                        qVar.f15712x.c(it);
                        return Boolean.TRUE;
                    }
                    Intrinsics.k("sharedPreferences");
                    throw null;
                }
                Intrinsics.k("local");
                throw null;
            }
            Intrinsics.k("local");
            throw null;
        }
    }

    /* compiled from: PaymentDataManager.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function0<wq.p<Boolean>> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f15718b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f15718b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.p<Boolean> invoke() {
            return q.this.h(this.f15718b, false);
        }
    }

    /* compiled from: PaymentDataManager.kt */
    /* loaded from: classes.dex */
    public static final class d<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f15719a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f15720b;

        public d(boolean z10, q qVar) {
            this.f15719a = z10;
            this.f15720b = qVar;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            String a10;
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            if (this.f15719a) {
                aq.c cVar = this.f15720b.H;
                cVar.f6224a = it;
                cVar.f6225b = System.currentTimeMillis() + 3600000;
            }
            k9.b bVar = (k9.b) it.getResult();
            if (bVar == null || (a10 = bVar.a()) == null) {
                return "";
            }
            return a10;
        }
    }

    /* compiled from: PaymentDataManager.kt */
    /* loaded from: classes.dex */
    public static final class e extends ms.j implements Function0<wq.p<String>> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f15722b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10) {
            super(0);
            this.f15722b = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.p<String> invoke() {
            return q.this.m(this.f15722b, false);
        }
    }

    /* compiled from: PaymentDataManager.kt */
    /* loaded from: classes.dex */
    public static final class f<T, R> implements yq.j {
        public f() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            q qVar = q.this;
            return w7.s.a(qVar.f15692b.a(), qVar.f15691a, true, new p(qVar)).c(qVar.c(true));
        }
    }

    /* compiled from: PaymentDataManager.kt */
    /* loaded from: classes.dex */
    public static final class g<T> implements yq.e {
        public g() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            q.this.D = true;
        }
    }

    public q(@NotNull Context context, @NotNull a8.f devicesDataManager, @NotNull t0 remote) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(remote, "remote");
        this.f15691a = devicesDataManager;
        this.f15692b = remote;
        this.f15693c = new k9.u(null, false, true);
        this.f15704o = androidx.activity.b.l("create(...)");
        this.f15705p = androidx.activity.b.l("create(...)");
        this.f15706q = androidx.activity.b.l("create(...)");
        this.f15707r = androidx.activity.b.l("create(...)");
        this.f15712x = androidx.activity.b.l("create(...)");
        this.f15713y = androidx.activity.b.l("create(...)");
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        tr.b<yr.l<Boolean, String, n9.c>> bVar = new tr.b<>();
        Intrinsics.checkNotNullExpressionValue(bVar, "create(...)");
        this.A = bVar;
        this.B = androidx.activity.b.l("create(...)");
        tr.c<String> cVar = new tr.c<>();
        Intrinsics.checkNotNullExpressionValue(cVar, "create(...)");
        this.E = cVar;
        this.F = androidx.activity.b.l("create(...)");
        this.G = androidx.activity.b.l("create(...)");
        this.H = new aq.c();
        this.I = androidx.activity.b.l("create(...)");
        this.J = androidx.activity.b.l("create(...)");
        this.K = androidx.activity.b.l("create(...)");
        this.L = androidx.activity.b.l("create(...)");
        this.N = androidx.activity.b.l("create(...)");
        this.O = androidx.activity.b.l("create(...)");
        this.P = androidx.activity.b.l("create(...)");
        this.Q = androidx.activity.b.l("create(...)");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f15703n = (ConnectivityManager) systemService;
        SharedPreferences sharedPreferences = context.getSharedPreferences("account_data", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.f15701l = new q8.r(sharedPreferences);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("uqapp", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
        this.f15702m = new u0(sharedPreferences2);
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        s0 s0Var = s0.f15729b;
        if (s0Var == null) {
            s0Var = new s0();
            s0.f15729b = s0Var;
            Intrinsics.checkNotNullParameter(context, "applicationContext");
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("uqpay", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences3, "getSharedPreferences(...)");
            s0Var.f15730a = sharedPreferences3;
        }
        this.f15698i = s0Var;
        Intrinsics.checkNotNullParameter(context, "context");
        g9.g gVar = g9.g.f14691b;
        if (gVar == null) {
            gVar = new g9.g();
            g9.g.f14691b = gVar;
            CSPSdkInitialize cSPSdkInitialize = (CSPSdkInitialize) CSPApiFactory.getApi(CSPSdkInitialize.class);
            cSPSdkInitialize.getDto().setMode(CSPSdkMode.RELEASE);
            cSPSdkInitialize.getDto().setApplicationContext(context);
            if (cSPSdkInitialize.execute()) {
                vt.a.f33658a.a("CSP init successfully", new Object[0]);
            } else {
                vt.a.f33658a.a("CSP init failed", new Object[0]);
            }
            cSPSdkInitialize.getResultDto().getResult();
        }
        this.f15699j = gVar;
        ah.d c10 = ((ah.h) fe.f.d().b(ah.h.class)).c("firebase");
        Intrinsics.checkNotNullExpressionValue(c10, "getInstance(...)");
        this.f15700k = new h9.e(c10);
        tr.a<Boolean> E = tr.a.E(Boolean.valueOf(s()));
        Intrinsics.checkNotNullExpressionValue(E, "createDefault(...)");
        this.f15709t = E;
        q8.r rVar = this.f15701l;
        if (rVar != null) {
            tr.a<Boolean> E2 = tr.a.E(Boolean.valueOf(rVar.c()));
            Intrinsics.checkNotNullExpressionValue(E2, "createDefault(...)");
            this.f15708s = E2;
            j.a aVar = n9.j.Companion;
            s0 s0Var2 = this.f15698i;
            if (s0Var2 != null) {
                String a10 = s0Var2.a();
                aVar.getClass();
                tr.a<n9.j> E3 = tr.a.E(j.a.a(a10));
                Intrinsics.checkNotNullExpressionValue(E3, "createDefault(...)");
                this.u = E3;
                this.f15714z = androidx.activity.b.l("create(...)");
                s0 s0Var3 = this.f15698i;
                if (s0Var3 != null) {
                    SharedPreferences sharedPreferences4 = s0Var3.f15730a;
                    if (sharedPreferences4 != null) {
                        String string = sharedPreferences4.getString("designated_id", "");
                        tr.a<String> E4 = tr.a.E(string == null ? "" : string);
                        Intrinsics.checkNotNullExpressionValue(E4, "createDefault(...)");
                        this.f15710v = E4;
                        s0 s0Var4 = this.f15698i;
                        if (s0Var4 != null) {
                            SharedPreferences sharedPreferences5 = s0Var4.f15730a;
                            if (sharedPreferences5 != null) {
                                tr.a<Long> E5 = tr.a.E(Long.valueOf(sharedPreferences5.getLong("block_registration_time", 0L)));
                                Intrinsics.checkNotNullExpressionValue(E5, "createDefault(...)");
                                this.f15711w = E5;
                                q8.r rVar2 = this.f15701l;
                                if (rVar2 != null) {
                                    String N = rVar2.N();
                                    cVar.onSuccess(N != null ? N : "");
                                    u0 u0Var = this.f15702m;
                                    if (u0Var != null) {
                                        this.f15696f = u0Var.C();
                                        q8.r rVar3 = this.f15701l;
                                        if (rVar3 != null) {
                                            this.f15697g = rVar3.e();
                                            i();
                                            return;
                                        } else {
                                            Intrinsics.k("accountPreferences");
                                            throw null;
                                        }
                                    }
                                    Intrinsics.k("commonPreferences");
                                    throw null;
                                }
                                Intrinsics.k("accountPreferences");
                                throw null;
                            }
                            Intrinsics.k("sharedPreferences");
                            throw null;
                        }
                        Intrinsics.k("local");
                        throw null;
                    }
                    Intrinsics.k("sharedPreferences");
                    throw null;
                }
                Intrinsics.k("local");
                throw null;
            }
            Intrinsics.k("local");
            throw null;
        }
        Intrinsics.k("accountPreferences");
        throw null;
    }

    public static wq.b g(q qVar, boolean z10, int i10) {
        boolean z11;
        if ((i10 & 1) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        qVar.getClass();
        a.C0488a c0488a = vt.a.f33658a;
        c0488a.a("PaymentDataManager::fetchPaymentAccounts", new Object[0]);
        if (qVar.p() && (z10 || !qVar.f15693c.f20726b)) {
            t0 t0Var = qVar.f15692b;
            t0Var.getClass();
            c0488a.a("fetchPaymentAccounts", new Object[0]);
            w7.b bVar = t0Var.f15735b;
            return w7.s.a(ag.x.d(new ir.f(new ir.d(w7.s.f(t0Var.f15734a.h(bVar.B0(), bVar.getLocale()), t0Var.f15736c), new y(qVar)), new z(qVar)), "ignoreElement(...)"), qVar.f15691a, z11, new a0(qVar));
        }
        qVar.f15704o.c(new k9.c(null, null, null));
        dr.f fVar = dr.f.f12276a;
        Intrinsics.c(fVar);
        return fVar;
    }

    public static /* synthetic */ wq.p n(q qVar, boolean z10, int i10) {
        boolean z11 = false;
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return qVar.m(z10, z11);
    }

    @NotNull
    public final dr.q A(boolean z10) {
        dr.q f10 = new dr.h(new h9.g(this, z10)).f(new q8.c(z10, this));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        return f10;
    }

    public final void B(boolean z10) {
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            SharedPreferences sharedPreferences = s0Var.f15730a;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putBoolean("terminal_auth_enabled", z10).apply();
                J();
                return;
            } else {
                Intrinsics.k("sharedPreferences");
                throw null;
            }
        }
        Intrinsics.k("local");
        throw null;
    }

    @NotNull
    public final ir.s C(boolean z10) {
        ir.d dVar = new ir.d(this.f15692b.c(new k9.q("BANK_ACCOUNT", null, o())), h0.f15658a);
        Intrinsics.checkNotNullExpressionValue(dVar, "doOnError(...)");
        return w7.s.b(dVar, this.f15691a, z10, new i0(this));
    }

    @NotNull
    public final ir.s D(boolean z10) {
        ir.d dVar = new ir.d(this.f15692b.c(new k9.q("CREDIT_CARD", null, o())), k0.f15674a);
        Intrinsics.checkNotNullExpressionValue(dVar, "doOnError(...)");
        return w7.s.b(dVar, this.f15691a, z10, new l0(this));
    }

    @NotNull
    public final ir.s E(@NotNull String openId, boolean z10) {
        Intrinsics.checkNotNullParameter(openId, "openId");
        ir.d dVar = new ir.d(this.f15692b.c(new k9.q("D_PAY", openId, o())), n0.f15684a);
        Intrinsics.checkNotNullExpressionValue(dVar, "doOnError(...)");
        return w7.s.b(dVar, this.f15691a, z10, new o0(this, openId));
    }

    @NotNull
    public final wq.b F(boolean z10) {
        if (z10) {
            this.M = true;
        }
        if (this.D) {
            dr.f fVar = dr.f.f12276a;
            Intrinsics.c(fVar);
            return fVar;
        }
        dr.p l10 = new dr.r(c(true).k(vq.b.a()).o(sr.a.f31337c), new f()).l();
        g gVar = new g();
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        return l10.h(gVar, iVar, hVar, hVar).f(new k(z10, this));
    }

    @NotNull
    public final dr.r G(boolean z10) {
        String str = this.f15696f;
        if (str == null) {
            u0 u0Var = this.f15702m;
            if (u0Var != null) {
                str = u0Var.C();
            } else {
                Intrinsics.k("commonPreferences");
                throw null;
            }
        }
        k9.r messageToken = new k9.r(t(), str);
        t0 t0Var = this.f15692b;
        t0Var.getClass();
        Intrinsics.checkNotNullParameter(messageToken, "messageToken");
        vt.a.f33658a.a("registerNotification : " + messageToken, new Object[0]);
        w7.b bVar = t0Var.f15735b;
        dr.q g4 = w7.s.e(t0Var.f15734a.i(bVar.B0(), bVar.getLocale(), messageToken, "uq-pay"), t0Var.f15736c).g(q0.f15725a);
        Intrinsics.checkNotNullExpressionValue(g4, "doOnError(...)");
        return w7.s.a(g4, this.f15691a, z10, new r0(this));
    }

    @NotNull
    public final dr.q H() {
        aq.c cVar = this.H;
        cVar.f6224a = null;
        cVar.f6225b = 0L;
        z(true);
        B(false);
        v(false);
        x(false);
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            s0Var.e(false);
            q8.r rVar = this.f15701l;
            if (rVar != null) {
                rVar.r(false);
                this.F.c(y9.d.DEFAULT);
                s0 s0Var2 = this.f15698i;
                if (s0Var2 != null) {
                    s0Var2.c("");
                    dr.a c10 = A(false).c(w("", true));
                    dr.q f10 = new dr.h(new k(this)).f(new h9.g(this));
                    Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
                    dr.q f11 = c10.c(f10).c(y(n9.j.UNREGISTERED)).f(new n(0));
                    Intrinsics.checkNotNullExpressionValue(f11, "doOnComplete(...)");
                    return f11;
                }
                Intrinsics.k("local");
                throw null;
            }
            Intrinsics.k("accountPreferences");
            throw null;
        }
        Intrinsics.k("local");
        throw null;
    }

    public final void I(@NotNull String code, @NotNull n9.c type) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(type, "type");
        this.A.c(new yr.l<>(Boolean.valueOf(this.C), code, type));
    }

    public final void J() {
        String registrationStatus;
        q8.r rVar = this.f15701l;
        if (rVar != null) {
            if (!s()) {
                registrationStatus = "Unregistered";
            } else {
                s0 s0Var = this.f15698i;
                if (s0Var != null) {
                    SharedPreferences sharedPreferences = s0Var.f15730a;
                    if (sharedPreferences != null) {
                        if (sharedPreferences.getBoolean("biometric_auth_feature_available", false) && u()) {
                            registrationStatus = "UQPayWithBioAuth";
                        } else {
                            registrationStatus = "UQPayWithoutBioAuth";
                        }
                    } else {
                        Intrinsics.k("sharedPreferences");
                        throw null;
                    }
                } else {
                    Intrinsics.k("local");
                    throw null;
                }
            }
            Intrinsics.checkNotNullParameter(registrationStatus, "registrationStatus");
            a0.a.r(rVar.f28258b, "registration_status", registrationStatus);
            return;
        }
        Intrinsics.k("accountPreferences");
        throw null;
    }

    @NotNull
    public final dr.r a(@NotNull k9.d data, boolean z10) {
        Intrinsics.checkNotNullParameter(data, "data");
        t0 t0Var = this.f15692b;
        t0Var.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        vt.a.f33658a.a("activatePayment : " + data, new Object[0]);
        w7.b bVar = t0Var.f15735b;
        return w7.s.a(w7.s.e(t0Var.f15734a.b(bVar.B0(), bVar.getLocale(), data, true), t0Var.f15736c), this.f15691a, z10, new o(this, data));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(@NotNull String newDeviceId) {
        boolean z10;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(newDeviceId, "newDeviceId");
        String i10 = i();
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder n10 = a2.p.n("checkDeviceIdDoubleRegistered local device id : ", i10, ", new device id : ", newDeviceId, " , getOnboardingCompleted : ");
        n10.append(s());
        c0488a.a(n10.toString(), new Object[0]);
        if (kotlin.text.r.S(i10).toString().length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (kotlin.text.r.S(newDeviceId).toString().length() > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12 && !Intrinsics.a(i10, newDeviceId)) {
                z11 = true;
                if (this.f15694d) {
                    this.K.c(Boolean.valueOf(z11));
                    this.f15694d = false;
                }
                if (z11) {
                    this.M = true;
                    if (s()) {
                        this.I.c(y9.g.f36739a);
                        return true;
                    }
                }
                return false;
            }
        }
        z11 = false;
        if (this.f15694d) {
        }
        if (z11) {
        }
        return false;
    }

    @NotNull
    public final wq.b c(boolean z10) {
        if (this.M) {
            t0 t0Var = this.f15692b;
            dr.a c10 = t0Var.a().c(t0Var.b(new k9.v(i())));
            Intrinsics.checkNotNullExpressionValue(c10, "andThen(...)");
            return w7.s.a(c10, this.f15691a, z10, new a());
        }
        dr.f fVar = dr.f.f12276a;
        Intrinsics.c(fVar);
        return fVar;
    }

    @NotNull
    public final dr.r d(boolean z10) {
        t0 t0Var = this.f15692b;
        t0Var.getClass();
        vt.a.f33658a.a("deleteDeviceWithdrawal", new Object[0]);
        w7.b bVar = t0Var.f15735b;
        return w7.s.a(w7.s.e(t0Var.f15734a.f(bVar.B0(), bVar.getLocale(), true, true), t0Var.f15736c), this.f15691a, z10, new r(this));
    }

    @NotNull
    public final dr.r e(@NotNull n9.c accountType, @NotNull String code, boolean z10) {
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(code, "designatedCode");
        String accountType2 = accountType.name();
        t0 t0Var = this.f15692b;
        t0Var.getClass();
        Intrinsics.checkNotNullParameter(accountType2, "accountType");
        Intrinsics.checkNotNullParameter(code, "code");
        vt.a.f33658a.a(a0.a.l("deletePayment : ", accountType2, " -- ", code), new Object[0]);
        t0.a aVar = t0Var.f15734a;
        w7.b bVar = t0Var.f15735b;
        dr.q g4 = w7.s.e(aVar.c(bVar.B0(), bVar.getLocale(), accountType2, code, true), t0Var.f15736c).g(s.f15728a);
        Intrinsics.checkNotNullExpressionValue(g4, "doOnError(...)");
        return w7.s.a(g4, this.f15691a, z10, new t(this, accountType, code));
    }

    @NotNull
    public final dr.l f() {
        h9.e eVar = this.f15700k;
        if (eVar != null) {
            ir.a aVar = new ir.a(new gl.i(eVar, 3));
            Intrinsics.checkNotNullExpressionValue(aVar, "create(...)");
            dr.l lVar = new dr.l(new dr.j(new ir.f(new ir.r(aVar, null, new k9.u(null, false, true)), new x(this))).l());
            Intrinsics.checkNotNullExpressionValue(lVar, "hide(...)");
            return lVar;
        }
        Intrinsics.k("remoteConfig");
        throw null;
    }

    @NotNull
    public final wq.p<Boolean> h(@NotNull String promotionCode, boolean z10) {
        Intrinsics.checkNotNullParameter(promotionCode, "promotionCode");
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            SharedPreferences sharedPreferences = s0Var.f15730a;
            if (sharedPreferences != null) {
                boolean z11 = false;
                if (!sharedPreferences.getBoolean("registration_promotion_coupon_issued", false)) {
                    if (promotionCode.length() > 0) {
                        z11 = true;
                    }
                    if (z11) {
                        s0 s0Var2 = this.f15698i;
                        if (s0Var2 != null) {
                            SharedPreferences sharedPreferences2 = s0Var2.f15730a;
                            if (sharedPreferences2 != null) {
                                androidx.activity.b.m(sharedPreferences2, "registration_coupon_requested", true);
                                t0 t0Var = this.f15692b;
                                t0Var.getClass();
                                Intrinsics.checkNotNullParameter(promotionCode, "promotionCode");
                                w7.b bVar = t0Var.f15735b;
                                ir.r rVar = new ir.r(new ir.n(w7.s.f(t0Var.f15734a.a(bVar.B0(), bVar.getLocale(), promotionCode), t0Var.f15736c), new b()), new yq.j() { // from class: h9.i
                                    @Override // yq.j
                                    public final Object apply(Object obj) {
                                        Throwable it = (Throwable) obj;
                                        q this$0 = q.this;
                                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        vt.a.f33658a.b(androidx.activity.b.e("PaymentDataManager::ERROR :: fetchPromotionCoupon :", it), new Object[0]);
                                        if (y9.e.a(it) == y9.d.COUPON_DISTRIBUTION_MAX_PER_CUSTOMER) {
                                            s0 s0Var3 = this$0.f15698i;
                                            if (s0Var3 != null) {
                                                s0Var3.e(true);
                                            } else {
                                                Intrinsics.k("local");
                                                throw null;
                                            }
                                        }
                                        return Boolean.FALSE;
                                    }
                                }, null);
                                Intrinsics.checkNotNullExpressionValue(rVar, "onErrorReturn(...)");
                                return w7.s.b(rVar, this.f15691a, z10, new c(promotionCode));
                            }
                            Intrinsics.k("sharedPreferences");
                            throw null;
                        }
                        Intrinsics.k("local");
                        throw null;
                    }
                }
                return new ir.a(new a2.j(12));
            }
            Intrinsics.k("sharedPreferences");
            throw null;
        }
        Intrinsics.k("local");
        throw null;
    }

    public final String i() {
        boolean z10;
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            SharedPreferences sharedPreferences = s0Var.f15730a;
            if (sharedPreferences != null) {
                String str = "";
                String string = sharedPreferences.getString("uuid", "");
                if (string != null) {
                    str = string;
                }
                if (str.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    str = UUID.randomUUID().toString();
                    s0 s0Var2 = this.f15698i;
                    if (s0Var2 != null) {
                        Intrinsics.c(str);
                        s0Var2.c(str);
                    } else {
                        Intrinsics.k("local");
                        throw null;
                    }
                }
                this.h = str;
                a.C0488a c0488a = vt.a.f33658a;
                StringBuilder sb2 = new StringBuilder("locally stored device id : ");
                String str2 = this.h;
                if (str2 != null) {
                    sb2.append(str2);
                    c0488a.a(sb2.toString(), new Object[0]);
                    String str3 = this.h;
                    if (str3 != null) {
                        return str3;
                    }
                    Intrinsics.k("deviceId");
                    throw null;
                }
                Intrinsics.k("deviceId");
                throw null;
            }
            Intrinsics.k("sharedPreferences");
            throw null;
        }
        Intrinsics.k("local");
        throw null;
    }

    @NotNull
    public final ir.l j() {
        tr.c<String> cVar = this.E;
        cVar.getClass();
        ir.l lVar = new ir.l(cVar);
        Intrinsics.checkNotNullExpressionValue(lVar, "hide(...)");
        return lVar;
    }

    @NotNull
    public final hr.f0 k(boolean z10) {
        tr.a<String> aVar = this.f15710v;
        if (aVar != null) {
            hr.f0 f0Var = new hr.f0(or.b.a(this.f15704o, aVar), new c0(z10, this));
            Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
            return f0Var;
        }
        Intrinsics.k("defaultCardSubject");
        throw null;
    }

    @NotNull
    public final String l() {
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            SharedPreferences sharedPreferences = s0Var.f15730a;
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("analytics_payment_stauts", "unregistered");
                if (string == null) {
                    return "unregistered";
                }
                return string;
            }
            Intrinsics.k("sharedPreferences");
            throw null;
        }
        Intrinsics.k("local");
        throw null;
    }

    @NotNull
    public final wq.p<String> m(boolean z10, boolean z11) {
        boolean z12;
        Object obj;
        aq.c cVar = this.H;
        cVar.getClass();
        int i10 = 1;
        if (System.currentTimeMillis() > cVar.f6225b) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12 || (obj = cVar.f6224a) == null) {
            obj = null;
        }
        SPAResponseT sPAResponseT = (SPAResponseT) obj;
        if (z10 && sPAResponseT != null) {
            vt.a.f33658a.a("cachedData == " + sPAResponseT, new Object[0]);
            ir.k kVar = new ir.k(new r8.c(sPAResponseT, i10));
            Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
            return kVar;
        }
        if (s() && !this.f15693c.f20726b) {
            String deviceId = i();
            t0 t0Var = this.f15692b;
            t0Var.getClass();
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            vt.a.f33658a.a("fetchAccessToken : ".concat(deviceId), new Object[0]);
            w7.b bVar = t0Var.f15735b;
            ir.r rVar = new ir.r(new ir.n(w7.s.f(t0Var.f15734a.g(bVar.B0(), bVar.getLocale(), deviceId), t0Var.f15736c), new d(z10, this)), new yq.j() { // from class: h9.m
                @Override // yq.j
                public final Object apply(Object obj2) {
                    Throwable it = (Throwable) obj2;
                    q this$0 = q.this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(it, "it");
                    vt.a.f33658a.b(androidx.activity.b.e("PaymentDataManager::ERROR :: getCustomerAccessToken :", it), new Object[0]);
                    Throwable throwable = new w7.a(new jh.h()).a(it);
                    y9.d failureType = y9.d.DEFAULT;
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Intrinsics.checkNotNullParameter(failureType, "failureType");
                    y9.d a10 = y9.e.a(throwable);
                    if (this$0.s()) {
                        this$0.F.c(a10);
                    }
                    if (a10 == y9.d.PAYMENT_NETWORK_NOT_AVAILABLE) {
                        return "error";
                    }
                    return "";
                }
            }, null);
            Intrinsics.checkNotNullExpressionValue(rVar, "onErrorReturn(...)");
            return w7.s.b(rVar, this.f15691a, z11, new e(z10));
        }
        ir.k kVar2 = new ir.k(new Callable() { // from class: h9.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return "";
            }
        });
        Intrinsics.checkNotNullExpressionValue(kVar2, "fromCallable(...)");
        return kVar2;
    }

    @NotNull
    public final String o() {
        String str = this.h;
        if (str != null) {
            return str;
        }
        Intrinsics.k("deviceId");
        throw null;
    }

    public final boolean p() {
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            SharedPreferences sharedPreferences = s0Var.f15730a;
            if (sharedPreferences != null) {
                return sharedPreferences.getBoolean("onboarding_completed", false);
            }
            Intrinsics.k("sharedPreferences");
            throw null;
        }
        Intrinsics.k("local");
        throw null;
    }

    @NotNull
    public final n9.j q() {
        j.a aVar = n9.j.Companion;
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            String a10 = s0Var.a();
            aVar.getClass();
            return j.a.a(a10);
        }
        Intrinsics.k("local");
        throw null;
    }

    @NotNull
    public final hr.a0 r() {
        tr.a<n9.j> aVar = this.u;
        if (aVar != null) {
            hr.a0 a0Var = new hr.a0(aVar);
            Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
            return a0Var;
        }
        Intrinsics.k("paymentFeatureSubject");
        throw null;
    }

    public final boolean s() {
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            SharedPreferences sharedPreferences = s0Var.f15730a;
            if (sharedPreferences != null) {
                return sharedPreferences.getBoolean("sms_auth_completed", false);
            }
            Intrinsics.k("sharedPreferences");
            throw null;
        }
        Intrinsics.k("local");
        throw null;
    }

    @NotNull
    public final String t() {
        String str = this.f15697g;
        if (str == null) {
            q8.r rVar = this.f15701l;
            if (rVar != null) {
                return rVar.e();
            }
            Intrinsics.k("accountPreferences");
            throw null;
        }
        return str;
    }

    public final boolean u() {
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            SharedPreferences sharedPreferences = s0Var.f15730a;
            if (sharedPreferences != null) {
                return sharedPreferences.getBoolean("terminal_auth_enabled", false);
            }
            Intrinsics.k("sharedPreferences");
            throw null;
        }
        Intrinsics.k("local");
        throw null;
    }

    public final void v(boolean z10) {
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            SharedPreferences sharedPreferences = s0Var.f15730a;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putBoolean("biometric_auth_feature_available", z10).apply();
                J();
                return;
            } else {
                Intrinsics.k("sharedPreferences");
                throw null;
            }
        }
        Intrinsics.k("local");
        throw null;
    }

    @NotNull
    public final dr.q w(@NotNull final String id2, final boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        dr.q f10 = new dr.h(new o7.c(4, id2, this)).f(new yq.a() { // from class: h9.f
            @Override // yq.a
            public final void run() {
                boolean z11;
                q this$0 = q.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String id3 = id2;
                Intrinsics.checkNotNullParameter(id3, "$id");
                aq.c cVar = this$0.H;
                cVar.f6224a = null;
                cVar.f6225b = 0L;
                if (id3.length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                this$0.C = z11;
                if (z10) {
                    tr.a<String> aVar = this$0.f15710v;
                    if (aVar != null) {
                        aVar.c(id3);
                    } else {
                        Intrinsics.k("defaultCardSubject");
                        throw null;
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        return f10;
    }

    public final void x(boolean z10) {
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            SharedPreferences sharedPreferences = s0Var.f15730a;
            if (sharedPreferences != null) {
                androidx.activity.b.m(sharedPreferences, "onboarding_completed", z10);
                return;
            } else {
                Intrinsics.k("sharedPreferences");
                throw null;
            }
        }
        Intrinsics.k("local");
        throw null;
    }

    @NotNull
    public final dr.q y(@NotNull n9.j payStatus) {
        Intrinsics.checkNotNullParameter(payStatus, "payStatus");
        dr.q f10 = new dr.h(new o7.c(5, this, payStatus)).f(new l7.r(7, payStatus, this));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        return f10;
    }

    public final void z(boolean z10) {
        this.f15713y.c(Boolean.valueOf(z10));
        s0 s0Var = this.f15698i;
        if (s0Var != null) {
            SharedPreferences sharedPreferences = s0Var.f15730a;
            if (sharedPreferences != null) {
                androidx.activity.b.m(sharedPreferences, "qr_code_unlocked", z10);
                return;
            } else {
                Intrinsics.k("sharedPreferences");
                throw null;
            }
        }
        Intrinsics.k("local");
        throw null;
    }
}
