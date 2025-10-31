package m8;

import com.fastretailing.data.optout.account.entity.DeleteAccountBody;
import h1.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.h;
import ut.s;
import ut.t;

/* compiled from: PhAccountRemoteV2.kt */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f23138a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f23139b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f23140c;

    /* compiled from: PhAccountRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @h(hasBody = v.f15075w, method = "DELETE", path = "{region}/api/native-app/v5/{locale}/accounts/app")
        @NotNull
        wq.b a(@ut.a @NotNull DeleteAccountBody deleteAccountBody, @s("region") @NotNull String str, @s("locale") @NotNull String str2, @t("httpFailure") boolean z10);
    }

    public f(@NotNull a webApi, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(webApi, "webApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f23138a = webApi;
        this.f23139b = apiParameter;
        this.f23140c = handler;
    }
}
