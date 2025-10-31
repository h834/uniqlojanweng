package l7;

import com.fastretailing.data.account.entity.Account;
import com.fastretailing.data.account.entity.AccountLinkage;
import com.fastretailing.data.account.entity.AccountLinkageResult;
import com.fastretailing.data.account.entity.AuthenticationCode;
import com.fastretailing.data.uqpay.entity.PayInformation;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import l7.f0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: AccountDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class p<ACCOUNT, LINKAGE> implements a<ACCOUNT, LINKAGE> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final f0 f22297a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final i0 f22298b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.x<ACCOUNT, Account> f22299c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final w7.x<LINKAGE, Pair<Boolean, AccountLinkageResult>> f22300d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final y7.a f22301e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final a8.f f22302f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w7.a f22303g;

    @NotNull
    public final q8.b h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<Boolean, AccountLinkageResult>> f22304i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.b<yr.l<String, List<String>, String>> f22305j;

    public p(@NotNull f0 remote, @NotNull i0 local, @NotNull w7.a apiErrorHandler, @NotNull w7.x accountMapper, @NotNull w7.x accountSettingsMapper, @NotNull y7.a cookieDataManager, @NotNull a8.f devicesDataManager, @NotNull q8.b accountPreferencesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(accountMapper, "accountMapper");
        Intrinsics.checkNotNullParameter(accountSettingsMapper, "accountSettingsMapper");
        Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        this.f22297a = remote;
        this.f22298b = local;
        this.f22299c = accountMapper;
        this.f22300d = accountSettingsMapper;
        this.f22301e = cookieDataManager;
        this.f22302f = devicesDataManager;
        this.f22303g = apiErrorHandler;
        this.h = accountPreferencesDataManager;
        tr.a<Pair<Boolean, AccountLinkageResult>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f22304i = D;
        this.f22305j = androidx.activity.b.l("create(...)");
    }

    public static final dr.r e(p pVar, boolean z10, boolean z11) {
        f0 f0Var = pVar.f22297a;
        w7.b bVar = f0Var.f22263c;
        wq.p<st.d<AccountLinkage>> a10 = f0Var.f22261a.a(bVar.a(), bVar.B0());
        f fVar = new f(pVar, z10);
        a10.getClass();
        ir.i iVar = new ir.i(a10, fVar);
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return w7.s.a(iVar, pVar.f22302f, z11, new g(pVar));
    }

    @Override // l7.a
    @NotNull
    public final hr.a0 E() {
        tr.b<yr.l<String, List<String>, String>> bVar = this.f22305j;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // l7.a
    @NotNull
    public final dr.r a(boolean z10, boolean z11) {
        f0 f0Var = this.f22297a;
        w7.b bVar = f0Var.f22263c;
        dr.q f10 = w7.s.c(f0Var.f22261a.d(bVar.a(), bVar.B0()), f0Var.f22264d).c(this.f22301e.a()).f(new b(this, 0));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        return w7.s.a(f10, this.f22302f, z10, new j(this));
    }

    @Override // l7.a
    @NotNull
    public final ir.s b(@NotNull String code, @NotNull String codeVerifier, String str, String str2, boolean z10, Boolean bool, boolean z11) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        f0 f0Var = this.f22297a;
        f0Var.getClass();
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        w7.b bVar = f0Var.f22263c;
        ir.n nVar = new ir.n(w7.s.d(f0Var.f22261a.b(bVar.a(), bVar.B0(), new AuthenticationCode(code, codeVerifier, str, str2, null, null, 48, null)), f0Var.f22264d), new h(this));
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return w7.s.b(nVar, this.f22302f, z10, new i(this, code, codeVerifier, str, str2, bool, z11));
    }

    @Override // l7.a
    @NotNull
    public final dr.r c(@NotNull String redirectUrl, @NotNull String basketId, boolean z10, boolean z11, boolean z12, PayInformation payInformation) {
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        f0 f0Var = this.f22297a;
        f0Var.getClass();
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        f0.a aVar = f0Var.f22261a;
        w7.b bVar = f0Var.f22263c;
        wq.p<st.d<JSONObject>> c10 = aVar.c(bVar.a(), bVar.B0(), redirectUrl, basketId, !z11);
        m mVar = new m(payInformation, this);
        c10.getClass();
        ir.i iVar = new ir.i(new ir.h(c10, mVar), new n(this, redirectUrl));
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return w7.s.a(iVar, this.f22302f, z10, new o(this, redirectUrl, basketId, z11, z12, payInformation));
    }

    @Override // l7.a
    @NotNull
    public final ir.i d(boolean z10, boolean z11, boolean z12, boolean z13) {
        ir.i iVar = new ir.i(this.f22298b.a(z12), new d(z13, this, z12, z10, z11));
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return iVar;
    }

    @Override // l7.a
    @NotNull
    public final hr.f0 j() {
        e eVar = new e(this);
        tr.a<Pair<Boolean, AccountLinkageResult>> aVar = this.f22304i;
        aVar.getClass();
        hr.f0 f0Var = new hr.f0(aVar, eVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }
}
