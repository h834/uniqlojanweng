package u8;

import com.fastretailing.data.review.entity.ReviewV1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: ReviewRemoteV1.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f32341a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f32342b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f32343c;

    /* compiled from: ReviewRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{brand}/{region}/reviews/products/{productId}")
        p<st.d<ReviewV1>> a(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @s("productId") @NotNull String str3, @t("locale") String str4, @t("limit") Integer num, @t("offset") Integer num2);
    }

    public d(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f32341a = api;
        this.f32342b = apiParameter;
        this.f32343c = handler;
    }
}
