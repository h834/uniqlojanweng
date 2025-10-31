package l7;

import com.fastretailing.data.account.entity.Account;
import com.fastretailing.data.account.entity.AccountLinkageResult;
import com.fastretailing.data.account.entity.AuthenticationCode;
import com.fastretailing.data.account.entity.WebViewSessionItem;
import com.fastretailing.data.uqpay.entity.PayInformation;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class e0<ACCOUNT, LINKAGE> implements a<ACCOUNT, LINKAGE> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final g0 f22250a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final i0 f22251b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.x<ACCOUNT, Account> f22252c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final w7.x<LINKAGE, Pair<Boolean, AccountLinkageResult>> f22253d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final y7.a f22254e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final a8.f f22255f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w7.a f22256g;

    @NotNull
    public final q8.b h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<Boolean, AccountLinkageResult>> f22257i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.b<yr.l<String, List<String>, String>> f22258j;

    public e0(@NotNull g0 remote, @NotNull i0 local, @NotNull w7.a apiErrorHandler, @NotNull w7.x accountMapper, @NotNull w7.x accountSettingsMapper, @NotNull y7.a cookieDataManager, @NotNull a8.f devicesDataManager, @NotNull q8.b accountPreferencesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(accountMapper, "accountMapper");
        Intrinsics.checkNotNullParameter(accountSettingsMapper, "accountSettingsMapper");
        Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        this.f22250a = remote;
        this.f22251b = local;
        this.f22252c = accountMapper;
        this.f22253d = accountSettingsMapper;
        this.f22254e = cookieDataManager;
        this.f22255f = devicesDataManager;
        this.f22256g = apiErrorHandler;
        this.h = accountPreferencesDataManager;
        tr.a<Pair<Boolean, AccountLinkageResult>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f22257i = D;
        this.f22258j = androidx.activity.b.l("create(...)");
    }

    @Override // l7.a
    @NotNull
    public final hr.a0 E() {
        tr.b<yr.l<String, List<String>, String>> bVar = this.f22258j;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // l7.a
    @NotNull
    public final dr.r a(boolean z10, boolean z11) {
        g0 g0Var = this.f22250a;
        w7.b bVar = g0Var.f22267b;
        dr.q f10 = w7.s.e(g0Var.f22266a.c(bVar.B0(), bVar.getLocale(), z11, true), g0Var.f22268c).c(this.f22254e.a()).f(new q(this, 0));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        return w7.s.a(f10, this.f22255f, z10, new b0(this));
    }

    @Override // l7.a
    @NotNull
    public final ir.s b(@NotNull String code, @NotNull String codeVerifier, String str, String str2, boolean z10, Boolean bool, boolean z11) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        Boolean valueOf = Boolean.valueOf(z11);
        g0 g0Var = this.f22250a;
        g0Var.getClass();
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        w7.b bVar = g0Var.f22267b;
        ir.n nVar = new ir.n(w7.s.f(g0Var.f22266a.d(bVar.B0(), bVar.getLocale(), new AuthenticationCode(code, codeVerifier, str, str2, null, valueOf, 16, null), true), g0Var.f22268c), new z(this));
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return w7.s.b(nVar, this.f22255f, z10, new a0(this, code, codeVerifier, str, str2, bool, z11));
    }

    @Override // l7.a
    @NotNull
    public final dr.r c(@NotNull String redirectUrl, @NotNull String basketId, boolean z10, boolean z11, boolean z12, PayInformation payInformation) {
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        g0 g0Var = this.f22250a;
        g0Var.getClass();
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        w7.b bVar = g0Var.f22267b;
        wq.p<st.d<JSONObject>> b9 = g0Var.f22266a.b(bVar.B0(), bVar.getLocale(), new WebViewSessionItem(redirectUrl, basketId, !z11, z12, payInformation));
        c0 c0Var = new c0(this, redirectUrl);
        b9.getClass();
        ir.i iVar = new ir.i(b9, c0Var);
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return w7.s.a(iVar, this.f22255f, z10, new d0(this, redirectUrl, basketId, z11, z12, payInformation));
    }

    @Override // l7.a
    @NotNull
    public final ir.i d(boolean z10, boolean z11, boolean z12, boolean z13) {
        i0 i0Var = this.f22251b;
        if (z12) {
            ir.i iVar = new ir.i(i0Var.a(true), new x(this, z11, z10));
            Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
            return iVar;
        }
        ir.i iVar2 = new ir.i(i0Var.a(z12), new u(z11, this, z10, z12, z13));
        Intrinsics.checkNotNullExpressionValue(iVar2, "flatMapCompletable(...)");
        return iVar2;
    }

    @Override // l7.a
    @NotNull
    public final hr.f0 j() {
        y yVar = new y(this);
        tr.a<Pair<Boolean, AccountLinkageResult>> aVar = this.f22257i;
        aVar.getClass();
        hr.f0 f0Var = new hr.f0(aVar, yVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }
}
