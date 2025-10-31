package e8;

import com.fastretailing.data.inventory.entity.Inventory;
import com.fastretailing.data.inventory.entity.StoreInventory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: InventoryRemoteV1.kt */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f12617a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f12618b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f12619c;

    /* compiled from: InventoryRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{brand}/{region}/inventories/l2s")
        p<st.d<Inventory>> a(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("productId") String str3, @t("locale") String str4, @t("l2Ids") String str5);

        @NotNull
        @ut.f("{brand}/{region}/inventories/stores")
        p<st.d<StoreInventory>> b(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("skuId") @NotNull String str3, @t("storeIds") @NotNull String str4);
    }

    public n(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f12617a = api;
        this.f12618b = apiParameter;
        this.f12619c = handler;
    }
}
