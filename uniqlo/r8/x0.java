package r8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.Product;
import com.fastretailing.data.product.entity.ProductBarcodeReader;
import com.fastretailing.data.product.entity.ProductRecommendationResult;
import com.fastretailing.data.product.entity.ProductTaxonomy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRemoteV1.kt */
/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f29467a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f29468b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.b f29469c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final w7.a f29470d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final z0 f29471e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final a1 f29472f;

    /* compiled from: ProductRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{brand}/{region}/products/taxonomies")
        wq.p<st.d<ProductTaxonomy>> a(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.t("locale") String str3, @ut.t("withSubcategories") Boolean bool);

        @NotNull
        @ut.f("{brand}/{region}/products/l3s/{l3Id}")
        wq.p<st.d<ProductBarcodeReader>> b(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.s("l3Id") @NotNull String str3, @ut.t("locale") String str4, @ut.t("imageRatio") @NotNull String str5);

        @NotNull
        @ut.f("{brand}/{region}/products/recommendation")
        wq.p<st.d<SPAResponseT<ProductRecommendationResult>>> c(@ut.s("region") @NotNull String str, @ut.s("brand") @NotNull String str2, @ut.t("withRanking") boolean z10, @ut.t("screen") @NotNull String str3, @ut.t("scheme") String str4, @ut.t("locale") @NotNull String str5, @ut.t("limit") Integer num, @ut.t("itemIds") String str6, @ut.t("is_discount") Boolean bool, @ut.t("is_new") Boolean bool2, @ut.t("gender") String str7, @ut.t("imageRatio") @NotNull String str8, @ut.t("is_limited_offer") Boolean bool3);
    }

    /* compiled from: ProductRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface b {
        @NotNull
        @ut.f("{brand}/{region}/products/details/{productId}")
        wq.p<st.d<Product>> a(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.s("productId") @NotNull String str3, @ut.t("locale") String str4, @ut.t("imageRatio") @NotNull String str5);
    }

    public x0(@NotNull a api, @NotNull b queueItApi, @NotNull w7.b apiParameter, @NotNull w7.a handler, @NotNull z0 productSpaApi, @NotNull a1 productSpaApiV1) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(queueItApi, "queueItApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(productSpaApi, "productSpaApi");
        Intrinsics.checkNotNullParameter(productSpaApiV1, "productSpaApiV1");
        this.f29467a = api;
        this.f29468b = queueItApi;
        this.f29469c = apiParameter;
        this.f29470d = handler;
        this.f29471e = productSpaApi;
        this.f29472f = productSpaApiV1;
    }

    @NotNull
    public final ir.h a(@NotNull String productId, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        b bVar = this.f29468b;
        w7.b bVar2 = this.f29469c;
        return w7.s.d(bVar.a(bVar2.a(), bVar2.B0(), productId, bVar2.getLocale(), imageRatio), this.f29470d);
    }

    @NotNull
    public final ir.h b(@NotNull String productId, int i10, int i11, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        a1 a1Var = this.f29472f;
        w7.b bVar = this.f29469c;
        return w7.s.d(a1Var.a(bVar.B0(), bVar.getLocale(), productId, str, i10, i11, "sb"), this.f29470d);
    }

    @NotNull
    public final ir.h c(int i10, int i11, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        a1 a1Var = this.f29472f;
        w7.b bVar = this.f29469c;
        return w7.s.d(a1Var.b(bVar.B0(), bVar.getLocale(), productId, i10, i11, "sh"), this.f29470d);
    }
}
