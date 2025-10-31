package p7;

import com.fastretailing.data.basket.entity.BasketMergeV2Ids;
import com.fastretailing.data.basket.entity.BasketResultV2;
import com.fastretailing.data.basket.entity.NewBasketItemV2;
import com.fastretailing.data.common.entity.SPAResponseT;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.o;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: BasketRemoteV2.kt */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f27196a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f27197b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f27198c;

    /* compiled from: BasketRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @o("{region}/api/native-app/v5/{locale}/baskets/mine/l2s")
        @NotNull
        p<st.d<SPAResponseT<BasketResultV2>>> a(@ut.i("x-query-addtocart") @NotNull String str, @ut.i("If-Match") String str2, @s("region") @NotNull String str3, @s("locale") String str4, @ut.a @NotNull NewBasketItemV2 newBasketItemV2, @t("createBasketOnError") Boolean bool, @t("httpFailure") boolean z10);

        @ut.p("{region}/api/native-app/v5/{locale}/baskets/merge")
        @NotNull
        p<st.d<SPAResponseT<BasketResultV2>>> b(@s("region") @NotNull String str, @s("locale") @NotNull String str2, @ut.a @NotNull BasketMergeV2Ids basketMergeV2Ids, @t("httpFailure") boolean z10);
    }

    public j(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f27196a = api;
        this.f27197b = apiParameter;
        this.f27198c = handler;
    }
}
