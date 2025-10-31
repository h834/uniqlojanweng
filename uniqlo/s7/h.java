package s7;

import com.fastretailing.data.cms.entity.CmsInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: CmsInfoRemoteV1.kt */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f30558a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f30559b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f30560c;

    /* compiled from: CmsInfoRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/commerce/v3/{locale}/cms")
        p<st.d<CmsInfo>> a(@s("region") @NotNull String str, @s("locale") @NotNull String str2, @t("device") @NotNull String str3, @t("path") @NotNull String str4);
    }

    public h(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f30558a = api;
        this.f30559b = apiParameter;
        this.f30560c = handler;
    }
}
