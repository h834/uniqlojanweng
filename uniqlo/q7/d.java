package q7;

import com.fastretailing.data.bodygram.entity.GarmentSupportResponse;
import com.fastretailing.data.bodygram.entity.GetGarmentSupportRequest;
import com.fastretailing.data.bodygram.entity.GetRecommendedSizeRequest;
import com.fastretailing.data.bodygram.entity.RecommendedSizeResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.o;
import wq.p;

/* compiled from: BodygramRemote.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f28173a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.a f28174b;

    /* compiled from: BodygramRemote.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @o("GetRecommendedSize")
        @NotNull
        p<st.d<RecommendedSizeResponse>> a(@ut.a @NotNull GetRecommendedSizeRequest getRecommendedSizeRequest);

        @o("CreateSession")
        @NotNull
        p<st.d<GarmentSupportResponse>> b(@ut.a @NotNull GetGarmentSupportRequest getGarmentSupportRequest);
    }

    public d(@NotNull a api, @NotNull w7.a apiErrorHandler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        this.f28173a = api;
        this.f28174b = apiErrorHandler;
    }
}
