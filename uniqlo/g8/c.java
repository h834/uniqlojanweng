package g8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.liveStation.entity.LiveStationResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import st.d;
import ut.f;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: LiveStationBannerRemote.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f14660a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f14661b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f14662c;

    /* compiled from: LiveStationBannerRemote.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @f("{brand}/{region}/cms/layouts")
        p<d<SPAResponseT<LiveStationResult>>> a(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("locale") String str3, @t("includeOnly") @NotNull String str4);
    }

    public c(@NotNull a liveStationApi, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(liveStationApi, "liveStationApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f14660a = liveStationApi;
        this.f14661b = apiParameter;
        this.f14662c = handler;
    }
}
