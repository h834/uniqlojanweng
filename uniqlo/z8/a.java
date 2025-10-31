package z8;

import com.fastretailing.data.storebasket.entity.BasketProductCount;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: StoreBasketCount.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC0545a f38142a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f38143b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f38144c;

    /* compiled from: StoreBasketCount.kt */
    @Metadata
    /* renamed from: z8.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0545a {
        @NotNull
        @ut.f("{brand}/{region}/baskets")
        p<st.d<BasketProductCount>> a(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("basketId") String str3);
    }

    public a(@NotNull InterfaceC0545a spaApi, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(spaApi, "spaApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f38142a = spaApi;
        this.f38143b = apiParameter;
        this.f38144c = handler;
    }
}
