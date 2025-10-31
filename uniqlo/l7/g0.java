package l7;

import com.fastretailing.data.account.entity.Account;
import com.fastretailing.data.account.entity.AccountLinkageResultSpa;
import com.fastretailing.data.account.entity.AccountLinkageWithPayInfoResult;
import com.fastretailing.data.account.entity.AuthenticationCode;
import com.fastretailing.data.account.entity.WebViewSessionItem;
import com.fastretailing.data.common.entity.SPAResponseT;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: AccountRemoteV2.kt */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f22266a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f22267b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f22268c;

    /* compiled from: AccountRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/linkages")
        wq.p<st.d<SPAResponseT<List<AccountLinkageResultSpa>>>> a(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2);

        @ut.o("{region}/api/native-app/v5/{locale}/webview-session")
        @NotNull
        wq.p<st.d<JSONObject>> b(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.a @NotNull WebViewSessionItem webViewSessionItem);

        @NotNull
        @ut.b("{region}/api/native-app/v5/{locale}/linkages")
        wq.b c(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("isUQPayEnabled") boolean z10, @ut.t("httpFailure") boolean z11);

        @ut.o("{region}/api/native-app/v5/{locale}/login")
        @NotNull
        wq.p<st.d<Account>> d(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.a @NotNull AuthenticationCode authenticationCode, @ut.t("httpFailure") boolean z10);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/uqpay/linkage")
        wq.p<st.d<SPAResponseT<AccountLinkageWithPayInfoResult>>> e(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2);
    }

    public g0(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f22266a = api;
        this.f22267b = apiParameter;
        this.f22268c = handler;
    }
}
