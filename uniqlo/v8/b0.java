package v8;

import com.fastretailing.data.search.entity.RecommendedStoresResponseV1;
import com.fastretailing.data.search.entity.SearchProducts;
import com.fastretailing.data.search.entity.SearchStores;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchRemoteV1.kt */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f33104a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f33105b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f33106c;

    /* compiled from: SearchRemoteV1.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{brand}/{region}/search/recommendedStores")
        wq.p<st.d<RecommendedStoresResponseV1>> a(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.t("limit") int i10);

        @NotNull
        @ut.f("{brand}/{region}/search/products")
        wq.p<st.d<SearchProducts>> b(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.t("locale") String str3, @ut.t("limit") Integer num, @ut.t("offset") Integer num2, @ut.t("q") String str4, @ut.t("sort") Integer num3, @ut.t("colorCode") String str5, @ut.t("sizeCode") String str6, @ut.t("tagCode") String str7, @ut.t("flagCode") String str8, @ut.t("targetKeys") String str9, @ut.t("genderId") Integer num4, @ut.t("classId") Integer num5, @ut.t("categoryId") Integer num6, @ut.t("subcategoryId") Integer num7, @ut.t("priceRange") String str10, @ut.t("ratingRange") String str11, @ut.t("onlyAggregation") boolean z10, @ut.t("productIds") String str12, @ut.t("priceGroups") String str13, @ut.t("colorName") String str14, @ut.t("imageRatio") @NotNull String str15);

        @NotNull
        @ut.f("{brand}/{region}/search/new-stores")
        wq.p<st.d<SearchStores>> c(@ut.s("brand") @NotNull String str, @ut.s("region") @NotNull String str2, @ut.t("locale") String str3, @ut.t("skuId") String str4, @ut.t("l2Id") String str5, @ut.t("lat") String str6, @ut.t("lon") String str7, @ut.t("keyword") String str8, @ut.t("stateCode") String str9, @ut.t("limit") int i10, @ut.t("offset") int i11, @ut.t("sort") String str10, @ut.t("storeTypeCode") String str11, @ut.t("storeId") String str12, @ut.t("productType") String str13, @ut.t("parkingFlag") Boolean bool, @ut.t("maxDistance") String str14, @ut.t("clickAndCollectFlg") Integer num, @ut.t("myStoreFlag") Integer num2, @ut.t("unit") String str15, @ut.t("businessStatus") String str16);
    }

    public b0(@NotNull a api, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f33104a = api;
        this.f33105b = apiParameter;
        this.f33106c = handler;
    }
}
