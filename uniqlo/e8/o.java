package e8;

import com.fastretailing.data.inventory.entity.StoreInventoryV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: InventoryRemoteV2.kt */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f12620a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f12621b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f12622c;

    /* compiled from: InventoryRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/products/{productId}/price-groups/{priceGroup}/stores/stock")
        p<st.d<StoreInventoryV2>> a(@s("region") @NotNull String str, @s("locale") String str2, @s("productId") @NotNull String str3, @s("priceGroup") @NotNull String str4, @t("storeIds") @NotNull String str5, @t("httpFailure") boolean z10);
    }

    public o(@NotNull a spaApi, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(spaApi, "spaApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f12620a = spaApi;
        this.f12621b = apiParameter;
        this.f12622c = handler;
    }
}
