package s7;

import com.fastretailing.data.cms.entity.CmsInfoResultSpa;
import com.fastretailing.data.cms.entity.CmsMembershipBannerSpa;
import com.fastretailing.data.common.entity.SPAResponseT;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: CmsRemoteV2.kt */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f30566a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f30567b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f30568c;

    /* compiled from: CmsRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/cms/membership-banners")
        p<st.d<SPAResponseT<CmsMembershipBannerSpa>>> a(@s("region") @NotNull String str, @s("locale") @NotNull String str2);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/cms")
        p<st.d<SPAResponseT<CmsInfoResultSpa>>> b(@s("region") @NotNull String str, @s("locale") @NotNull String str2, @t("path") @NotNull String str3, @t("device") @NotNull String str4);
    }

    public k(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f30566a = api;
        this.f30567b = apiParameter;
        this.f30568c = handler;
    }

    @NotNull
    public final ir.h a(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        w7.b bVar = this.f30567b;
        return w7.s.f(this.f30566a.b(bVar.B0(), bVar.getLocale(), path, bVar.b(true)), this.f30568c);
    }
}
