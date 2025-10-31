package u9;

import com.fastretailing.uqpay.exceptions.CspRegisterBankException;
import jp.cafis.sppay.sdk.api.account.bankpay.CSPAccountBankPayDelegate;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantInputInformationQueryResultDto;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import l9.g;
import org.jetbrains.annotations.NotNull;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class i0 extends g9.b implements l9.g {

    @NotNull
    public final h1.n A;

    @NotNull
    public final h1.o<z0> B;

    @NotNull
    public final h1.o<a> C;

    @NotNull
    public final tr.b<CspRegisterBankException> D;

    @NotNull
    public final h1.n E;

    @NotNull
    public final h1.n F;

    @NotNull
    public final tr.b<a1> G;

    @NotNull
    public final tr.b<y9.g> H;

    @NotNull
    public final tr.b<Boolean> I;

    @NotNull
    public final tr.b<y9.g> J;

    @NotNull
    public final tr.b<y9.g> K;

    @NotNull
    public final h1.n L;

    @NotNull
    public String M;

    @NotNull
    public String N;
    public CSPAccountBankPayDelegate O;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final h9.q f32404p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final g9.h f32405q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final l7.a<x9.b, x9.a> f32406r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f32407s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final h1.o<CSPAccountInstantInputInformationQueryResultDto> f32408t;

    @NotNull
    public final h1.o<String> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f32409v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final h1.o<a1> f32410w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f32411x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f32412y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final h1.n f32413z;

    public i0(@NotNull l7.a accountDataManager, @NotNull g9.h paymentHelper, @NotNull h9.q manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        this.f32404p = manager;
        this.f32405q = paymentHelper;
        this.f32406r = accountDataManager;
        this.f32407s = new h1.o<>("");
        this.f32408t = new h1.o<>();
        this.u = new h1.o<>("");
        this.f32409v = new h1.o<>("");
        this.f32410w = new h1.o<>(a1.NONE);
        this.f32411x = new h1.o<>("");
        this.f32412y = new h1.o<>("");
        this.f32413z = new h1.n(false);
        this.A = new h1.n(false);
        this.B = new h1.o<>(z0.NONE);
        this.C = new h1.o<>(a.NONE);
        this.D = androidx.activity.b.l("create(...)");
        this.E = new h1.n(false);
        this.F = new h1.n(false);
        this.G = androidx.activity.b.l("create(...)");
        this.H = androidx.activity.b.l("create(...)");
        this.I = androidx.activity.b.l("create(...)");
        this.J = androidx.activity.b.l("create(...)");
        this.K = androidx.activity.b.l("create(...)");
        this.L = new h1.n(paymentHelper.f14699g <= 0);
        this.M = "";
        this.N = "";
    }

    public static boolean z(CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto, String receiver) {
        boolean z10;
        if (receiver != null && receiver.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return false;
        }
        if (!cSPAccountInstantInputInformationQueryResultDto.getAccountNameFlag().booleanValue()) {
            return true;
        }
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return new Regex("^[\\u30A0-\\u30FF]+$").c(receiver);
    }

    public final boolean A(CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto) {
        if (!cSPAccountInstantInputInformationQueryResultDto.getAccountNumFlag().booleanValue()) {
            return true;
        }
        String str = this.f32412y.f15070b;
        if (str == null) {
            str = "";
        }
        if (g.a.a(str) && str.length() == 7) {
            return true;
        }
        return false;
    }

    public final boolean B(CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto) {
        if (!cSPAccountInstantInputInformationQueryResultDto.getBranchCodeFlag().booleanValue()) {
            return true;
        }
        String str = this.f32411x.f15070b;
        if (str == null) {
            str = "";
        }
        if (g.a.a(str) && str.length() == 3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        if (r3.compareTo(r5) >= 0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        boolean z10;
        boolean z11;
        h1.n nVar = this.E;
        boolean z12 = false;
        nVar.s(false);
        CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto = this.f32408t.f15070b;
        if (cSPAccountInstantInputInformationQueryResultDto != null) {
            Boolean accountNameFlag = cSPAccountInstantInputInformationQueryResultDto.getAccountNameFlag();
            Intrinsics.checkNotNullExpressionValue(accountNameFlag, "getAccountNameFlag(...)");
            if (!accountNameFlag.booleanValue()) {
                Boolean depositTypeFlag = cSPAccountInstantInputInformationQueryResultDto.getDepositTypeFlag();
                Intrinsics.checkNotNullExpressionValue(depositTypeFlag, "getDepositTypeFlag(...)");
                if (!depositTypeFlag.booleanValue()) {
                    Boolean branchCodeFlag = cSPAccountInstantInputInformationQueryResultDto.getBranchCodeFlag();
                    Intrinsics.checkNotNullExpressionValue(branchCodeFlag, "getBranchCodeFlag(...)");
                    if (!branchCodeFlag.booleanValue()) {
                        Boolean accountNumFlag = cSPAccountInstantInputInformationQueryResultDto.getAccountNumFlag();
                        Intrinsics.checkNotNullExpressionValue(accountNumFlag, "getAccountNumFlag(...)");
                        if (!accountNumFlag.booleanValue()) {
                            z10 = false;
                            if (z10 && z(cSPAccountInstantInputInformationQueryResultDto, this.u.f15070b) && z(cSPAccountInstantInputInformationQueryResultDto, this.f32409v.f15070b)) {
                                if (cSPAccountInstantInputInformationQueryResultDto.getDepositTypeFlag().booleanValue()) {
                                    a1 a1Var = this.f32410w.f15070b;
                                    if (a1Var != null) {
                                        Intrinsics.checkNotNullParameter(a1Var, "<this>");
                                        a1 a1Var2 = a1.SAVINGS;
                                        if (a1Var.compareTo(a1.CHECKING) <= 0) {
                                        }
                                    }
                                    z11 = false;
                                    if (z11 && B(cSPAccountInstantInputInformationQueryResultDto) && A(cSPAccountInstantInputInformationQueryResultDto)) {
                                        z12 = true;
                                    }
                                }
                                z11 = true;
                                if (z11) {
                                    z12 = true;
                                }
                            }
                            nVar.s(z12);
                        }
                    }
                }
            }
            z10 = true;
            if (z10) {
                if (cSPAccountInstantInputInformationQueryResultDto.getDepositTypeFlag().booleanValue()) {
                }
                z11 = true;
                if (z11) {
                }
            }
            nVar.s(z12);
        }
    }

    @Override // l9.g
    public final boolean k(@NotNull String str) {
        return g.a.a(str);
    }

    @Override // g9.b, androidx.lifecycle.p0
    public final void r() {
        super.r();
        this.O = null;
    }

    public final void x() {
        ir.c cVar = new ir.c(new ir.e(new ir.h(new ir.d(new ir.h(new ir.d(new ir.h(new ir.d(this.f32404p.j(), h.f32401a), new i(this)), j.f32414a), new k(this)), l.f32423a), new m(this)).k(sr.a.f31337c).g(vq.b.a()), new n(this)), new l7.q(this, 7));
        Intrinsics.checkNotNullExpressionValue(cVar, "doFinally(...)");
        or.a.a(or.c.d(cVar, new p(this), new g(this)), this.f14664d);
    }

    public final String y() {
        String str = this.u.f15070b;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = this.f32409v.f15070b;
        if (str3 != null) {
            str2 = str3;
        }
        return str + (char) 12288 + str2;
    }
}
