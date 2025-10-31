package u8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.review.entity.FeedBackReviewV2;
import com.fastretailing.data.review.entity.ReviewCountsResult;
import com.fastretailing.data.review.entity.ReviewResultV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.o;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: ReviewRemoteV2.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f32344a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f32345b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f32346c;

    /* compiled from: ReviewRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/products/{productId}/reviews")
        p<st.d<SPAResponseT<ReviewResultV2>>> a(@s("region") @NotNull String str, @s("productId") @NotNull String str2, @s("locale") String str3, @t("limit") Integer num, @t("offset") Integer num2, @t("sort") String str4, @t("order") String str5);

        @o("{region}/api/native-app/v5/{locale}/feedback/{reviewId}")
        @NotNull
        p<st.d<SPAResponseT<ReviewCountsResult>>> b(@s("region") @NotNull String str, @s("locale") String str2, @s("reviewId") @NotNull String str3, @ut.a @NotNull FeedBackReviewV2 feedBackReviewV2);
    }

    public e(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f32344a = api;
        this.f32345b = apiParameter;
        this.f32346c = handler;
    }
}
