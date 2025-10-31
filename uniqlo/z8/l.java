package z8;

import com.fastretailing.data.storebasket.entity.L2StoreBasket;
import com.fastretailing.data.storebasket.entity.L2StoreBasketItem;
import com.fastretailing.data.storebasket.entity.L2StoreBaskets;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.o;
import ut.s;
import wq.p;

/* compiled from: StoreBasketRemote.kt */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f38174a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f38175b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f38176c;

    /* compiled from: StoreBasketRemote.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @o("{region}/api/native-app/v5/{locale}/baskets/store/mine/l2s")
        @NotNull
        p<st.d<L2StoreBasket>> a(@ut.i("etag") String str, @s("locale") @NotNull String str2, @s("region") @NotNull String str3, @ut.a @NotNull L2StoreBasketItem l2StoreBasketItem);

        @ut.p("{region}/api/native-app/v5/{locale}/baskets/store/mine/l2s")
        @NotNull
        p<st.d<L2StoreBasket>> b(@ut.i("etag") String str, @s("locale") @NotNull String str2, @s("region") @NotNull String str3, @ut.a @NotNull L2StoreBasketItem l2StoreBasketItem);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/baskets")
        p<st.d<L2StoreBaskets>> c(@s("locale") @NotNull String str, @s("region") @NotNull String str2);
    }

    public l(@NotNull a spaApi, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(spaApi, "spaApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f38174a = spaApi;
        this.f38175b = apiParameter;
        this.f38176c = handler;
    }
}
