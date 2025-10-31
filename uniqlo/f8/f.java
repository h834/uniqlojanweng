package f8;

import com.fastretailing.data.iq.entity.IqConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: IqRemote.kt */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f13625a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f13626b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f13627c;

    /* compiled from: IqRemote.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/iq-chatbot/iq/admin/iqConfigResponse")
        p<st.d<IqConfig>> a(@s("region") @NotNull String str, @t("country") @NotNull String str2, @t("page") @NotNull String str3, @t("appType") @NotNull String str4, @t("brand") @NotNull String str5);

        @NotNull
        @ut.f("{region}/api/iq-chatbot/en/iq/admin/iqConfigResponse")
        p<st.d<IqConfig>> b(@s("region") @NotNull String str, @t("country") @NotNull String str2, @t("page") @NotNull String str3, @t("appType") @NotNull String str4, @t("brand") @NotNull String str5);
    }

    public f(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f13625a = api;
        this.f13626b = apiParameter;
        this.f13627c = handler;
    }
}
