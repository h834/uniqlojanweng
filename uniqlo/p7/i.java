package p7;

import com.fastretailing.data.basket.entity.Basket;
import com.fastretailing.data.basket.entity.BasketMergence;
import com.fastretailing.data.basket.entity.NewBasketItemV1;
import com.fastretailing.data.basket.entity.QueueItBasket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.o;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: BasketRemoteV1.kt */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f27192a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f27193b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.b f27194c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final w7.a f27195d;

    /* compiled from: BasketRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @o("{brand}/{region}/baskets")
        @NotNull
        p<st.d<Basket>> a(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @ut.a @NotNull NewBasketItemV1 newBasketItemV1);

        @ut.p("{brand}/{region}/baskets/merge")
        @NotNull
        p<st.d<Basket>> b(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @ut.a @NotNull BasketMergence basketMergence);
    }

    /* compiled from: BasketRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface b {
        @NotNull
        @ut.f("{brand}/{region}/queue-it/add-to-cart/{productId}/{locale}")
        p<st.d<QueueItBasket>> a(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @s("productId") @NotNull String str3, @s("locale") @NotNull String str4, @t("locale") String str5);
    }

    public i(@NotNull a api, @NotNull b queueItApi, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(queueItApi, "queueItApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f27192a = api;
        this.f27193b = queueItApi;
        this.f27194c = apiParameter;
        this.f27195d = handler;
    }
}
