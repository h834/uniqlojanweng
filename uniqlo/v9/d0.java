package v9;

import com.fastretailing.uqpay.exceptions.CspRegisterCardException;
import jp.cafis.sppay.sdk.api.account.credit.CSPAccountCreditDelegate;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import l9.g;
import org.jetbrains.annotations.NotNull;
import v9.a;

/* compiled from: CardRegistrationViewModel.kt */
/* loaded from: classes.dex */
public final class d0 extends g9.b implements l9.g {

    @NotNull
    public final h1.n A;

    @NotNull
    public final h1.n B;

    @NotNull
    public final h1.n C;

    @NotNull
    public final tr.b<y9.g> D;

    @NotNull
    public final tr.b<y9.g> E;

    @NotNull
    public final tr.b<Pair<String, Integer>> F;

    @NotNull
    public final tr.b<Pair<String, Integer>> G;

    @NotNull
    public final tr.b<y9.g> H;

    @NotNull
    public final tr.b<y9.g> I;

    @NotNull
    public final tr.b<y9.g> J;

    @NotNull
    public final h1.n K;

    @NotNull
    public final h1.n L;

    @NotNull
    public final tr.b<y9.g> M;

    @NotNull
    public final tr.b<y9.g> N;

    @NotNull
    public final tr.b<String> O;

    @NotNull
    public final tr.b<Boolean> P;

    @NotNull
    public final tr.b<y9.g> Q;

    @NotNull
    public final tr.b<y9.g> R;

    @NotNull
    public final tr.b<y9.g> S;

    @NotNull
    public final tr.b<y9.g> T;

    @NotNull
    public final tr.b<CspRegisterCardException> U;

    @NotNull
    public String V;
    public CSPAccountCreditDelegate W;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final h9.q f33205p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final l7.a<x9.b, x9.a> f33206q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final g9.h f33207r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f33208s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final h1.o<Integer> f33209t;

    @NotNull
    public final h1.o<String> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f33210v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f33211w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public String f33212x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public String f33213y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final h1.n f33214z;

    public d0(@NotNull l7.a accountDataManager, @NotNull g9.h paymentHelper, @NotNull h9.q manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        this.f33205p = manager;
        this.f33206q = accountDataManager;
        this.f33207r = paymentHelper;
        this.f33208s = new h1.o<>("");
        this.f33209t = new h1.o<>(0);
        this.u = new h1.o<>("");
        this.f33210v = new h1.o<>("");
        this.f33211w = new h1.o<>("");
        this.f33212x = "";
        this.f33213y = "";
        this.f33214z = new h1.n(false);
        this.A = new h1.n(false);
        this.B = new h1.n(false);
        this.C = new h1.n(false);
        this.D = androidx.activity.b.l("create(...)");
        this.E = androidx.activity.b.l("create(...)");
        this.F = androidx.activity.b.l("create(...)");
        this.G = androidx.activity.b.l("create(...)");
        this.H = androidx.activity.b.l("create(...)");
        this.I = androidx.activity.b.l("create(...)");
        this.J = androidx.activity.b.l("create(...)");
        this.K = new h1.n(false);
        this.L = new h1.n(false);
        this.M = androidx.activity.b.l("create(...)");
        this.N = androidx.activity.b.l("create(...)");
        this.O = androidx.activity.b.l("create(...)");
        this.P = androidx.activity.b.l("create(...)");
        this.Q = androidx.activity.b.l("create(...)");
        this.R = androidx.activity.b.l("create(...)");
        this.S = androidx.activity.b.l("create(...)");
        this.T = androidx.activity.b.l("create(...)");
        this.U = androidx.activity.b.l("create(...)");
        this.V = "";
    }

    @NotNull
    public static String x(@NotNull String receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        StringBuilder sb2 = new StringBuilder(new Regex("/").replace(receiver, ""));
        if (sb2.length() > 2) {
            sb2.insert(2, "/");
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        return sb3;
    }

    public final boolean A() {
        boolean z10;
        String str = this.f33210v.f15070b;
        if (str == null) {
            str = "";
        }
        if (!g.a.a(str)) {
            return false;
        }
        int length = str.length();
        if (3 <= length && length < 5) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    public final void B() {
        boolean z10;
        h1.n nVar = this.K;
        boolean z11 = false;
        if (z() && y() && A()) {
            String str = this.f33211w.f15070b;
            if (str == null) {
                str = "";
            }
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                z11 = true;
            }
        }
        nVar.s(z11);
    }

    @Override // l9.g
    public final boolean k(@NotNull String str) {
        return g.a.a(str);
    }

    @Override // g9.b, androidx.lifecycle.p0
    public final void r() {
        super.r();
        this.W = null;
    }

    public final boolean y() {
        String receiver = this.u.f15070b;
        if (receiver == null) {
            receiver = "";
        }
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (new Regex("^\\d{2}/\\d{2}$").c(receiver) && g.a.e(receiver)) {
            return true;
        }
        return false;
    }

    public final boolean z() {
        String str = this.f33208s.f15070b;
        if (str == null) {
            str = "";
        }
        a.Companion.getClass();
        a a10 = a.C0477a.a(str);
        if (a10 != a.UNKNOWN && str.length() == a10.getNumberLength()) {
            return true;
        }
        return false;
    }
}
