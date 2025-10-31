package s7;

import com.fastretailing.data.cms.entity.CmsInfoResultSpa;
import com.fastretailing.data.cms.entity.CmsV2;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.navigation.entity.CmsResultEr;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: CmsRemoteV1.kt */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f30563a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f30564b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f30565c;

    /* compiled from: CmsRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{brand}/{region}/cms/items")
        p<st.d<SPAResponseT<CmsResultEr>>> a(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("locale") String str3, @t("path") @NotNull String str4);

        @NotNull
        @ut.f("{brand}/{region}/cms/message/new-items")
        p<st.d<CmsV2>> b(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("locale") String str3);

        @NotNull
        @ut.f("{brand}/{region}/cms/items")
        p<st.d<u7.a>> c(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("locale") String str3, @t("path") @NotNull String str4);

        @NotNull
        @ut.f("{brand}/{region}/cms/pdp/items")
        p<st.d<SPAResponseT<CmsInfoResultSpa>>> d(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("locale") String str3);

        @NotNull
        @ut.f("{brand}/{region}/cms/items")
        p<st.d<SPAResponseT<CmsResultEr>>> e(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("locale") String str3, @t("path") @NotNull String str4);
    }

    public j(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f30563a = api;
        this.f30564b = apiParameter;
        this.f30565c = handler;
    }
}
