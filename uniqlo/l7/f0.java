package l7;

import com.fastretailing.data.account.entity.Account;
import com.fastretailing.data.account.entity.AccountLinkage;
import com.fastretailing.data.account.entity.AuthenticationCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: AccountRemoteV1.kt */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f22261a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final a9.a f22262b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.b f22263c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final w7.a f22264d;

    /* compiled from: AccountRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{brand}/{region}/accounts/linkage")
        wq.p<st.d<AccountLinkage>> a(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2);

        @ut.o("{brand}/{region}/accounts/login")
        @NotNull
        wq.p<st.d<Account>> b(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.a @NotNull AuthenticationCode authenticationCode);

        @NotNull
        @ut.f("{brand}/{region}/accounts/login/openWebview")
        wq.p<st.d<JSONObject>> c(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.t("redirectUrl") @NotNull String str3, @ut.t("basketId") String str4, @ut.t("shouldMergeCart") boolean z10);

        @NotNull
        @ut.b("{brand}/{region}/accounts/linkage")
        wq.b d(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2);
    }

    public f0(@NotNull a api, @NotNull a9.a uqPaySpaApi, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(uqPaySpaApi, "uqPaySpaApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f22261a = api;
        this.f22262b = uqPaySpaApi;
        this.f22263c = apiParameter;
        this.f22264d = handler;
    }
}
