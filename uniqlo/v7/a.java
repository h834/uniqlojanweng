package v7;

import com.fastretailing.data.collection.entity.BackInStock;
import com.fastretailing.data.collection.entity.CollectionProductsIdsV1;
import com.fastretailing.data.collection.entity.ProductCollection;
import h1.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import st.d;
import ut.f;
import ut.h;
import ut.o;
import ut.s;
import ut.t;
import wq.p;

/* compiled from: CollectionRemoteV1.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC0471a f33045a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f33046b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f33047c;

    /* compiled from: CollectionRemoteV1.kt */
    @Metadata
    /* renamed from: v7.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0471a {
        @o("{brand}/{region}/collections/products")
        @NotNull
        wq.b a(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @ut.a @NotNull List<CollectionProductsIdsV1> list);

        @h(hasBody = v.f15075w, method = "DELETE", path = "{brand}/{region}/collections/products")
        @NotNull
        wq.b b(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @ut.a @NotNull List<CollectionProductsIdsV1> list);

        @NotNull
        @f("{brand}/{region}/collections/products")
        p<d<ProductCollection>> c(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("locale") String str3, @t("storeIds") String str4, @t("limit") Integer num, @t("offset") Integer num2, @t("imageRatio") @NotNull String str5);

        @o("{brand}/{region}/collections/back-in-stock")
        @NotNull
        wq.b d(@s("brand") @NotNull String str, @s("region") @NotNull String str2, @t("locale") String str3, @ut.a @NotNull BackInStock backInStock);
    }

    public a(@NotNull InterfaceC0471a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f33045a = api;
        this.f33046b = apiParameter;
        this.f33047c = handler;
    }
}
