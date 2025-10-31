package r8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.HomeStylingListResult;
import com.fastretailing.data.product.entity.KeywordSuggestionResult;
import com.fastretailing.data.product.entity.L2Id;
import com.fastretailing.data.product.entity.ProductBarcodeReaderResultSpa;
import com.fastretailing.data.product.entity.ProductDetailResult;
import com.fastretailing.data.product.entity.ProductRecommendationResult;
import com.fastretailing.data.product.entity.ProductResultSpa;
import com.fastretailing.data.product.entity.ProductStock;
import com.fastretailing.data.product.entity.ProductStyleBookResult;
import com.fastretailing.data.product.entity.ProductStyleHintResult;
import com.fastretailing.data.product.entity.ProductTaxonomyResult;
import com.fastretailing.data.product.entity.SimilarProductsResult;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSpaApi.kt */
@Metadata
/* loaded from: classes.dex */
public interface z0 {
    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/products")
    wq.p<st.d<SPAResponseT<ProductResultSpa>>> a(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("colorCodes") String str3, @ut.t("flagCodes") String str4, @ut.t("path") String str5, @ut.t("limit") Integer num, @ut.t("offset") Integer num2, @ut.t("sort") Integer num3, @ut.t("q") String str6, @ut.t("qs") String str7, @ut.t("sizeCodes") String str8, @ut.t("priceRanges") String str9, @ut.t("ratingRanges") String str10, @ut.t("categoryId") Integer num4, @ut.t("promoId") Integer num5, @ut.t("httpFailure") Boolean bool, @ut.t("productIds") String str11, @ut.t("priceGroups") String str12, @ut.t("aggregations[]") List<String> list, @ut.t("inventoryCondition") int i10, @ut.t("storeId") String str13, @ut.t("queryRelaxationFlag") Boolean bool2);

    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/products/{productId}/price-groups/{priceGroup}/similar-products")
    wq.p<st.d<SPAResponseT<SimilarProductsResult>>> b(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.s("productId") @NotNull String str3, @ut.s("priceGroup") @NotNull String str4);

    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/products/{productId}/price-groups/{priceGroup}/prices")
    wq.p<st.d<SPAResponseT<Map<String, L2Id>>>> c(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.s("productId") @NotNull String str3, @ut.s("priceGroup") @NotNull String str4, @ut.t("httpFailure") boolean z10);

    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/styles/images/sh/normal")
    wq.p<st.d<SPAResponseT<HomeStylingListResult>>> d(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("styleIds") String str3, @ut.t("order") String str4, @ut.t("limit") int i10, @ut.t("offset") Integer num, @ut.t("hashTags") String str5, @ut.t("productId") String str6);

    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/styles/images/sb/normal")
    wq.p<st.d<SPAResponseT<HomeStylingListResult>>> e(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("styleIds") String str3, @ut.t("order") String str4, @ut.t("limit") int i10, @ut.t("offset") Integer num, @ut.t("productIds") String str5);

    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/products/{productId}/price-groups/{priceGroup}")
    wq.p<st.d<SPAResponseT<ProductDetailResult>>> f(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.s("productId") @NotNull String str3, @ut.s("priceGroup") @NotNull String str4, @ut.t("httpFailure") boolean z10, @ut.t("device") @NotNull String str5);

    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/l3s/{l3Id}")
    wq.p<st.d<SPAResponseT<ProductBarcodeReaderResultSpa>>> g(@ut.s("region") @NotNull String str, @ut.s("locale") String str2, @ut.s("l3Id") @NotNull String str3, @ut.t("httpFailure") boolean z10);

    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/products/{productId}/sh-styles")
    wq.p<st.d<SPAResponseT<ProductStyleHintResult>>> h(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.s("productId") @NotNull String str3, @ut.t("departmentIds") String str4, @ut.t("minModelHeight") Integer num, @ut.t("maxModelHeight") Integer num2, @ut.t("productColorCodes") String str5, @ut.t("productSizeCode") String str6, @ut.t("unit") @NotNull String str7, @ut.t("limit") int i10, @ut.t("order") String str8, @ut.t("offset") int i11);

    @NotNull
    @ut.f("{region}/api/typeahead-proxy/v1/{locale}/typeahead")
    wq.p<st.d<SPAResponseT<KeywordSuggestionResult>>> i(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("q") @NotNull String str3, @ut.t("keywordsLimit") int i10, @ut.t("featuresLimit") int i11, @ut.t("categoriesLimit") int i12);

    @NotNull
    @ut.f("{region}/api/typeahead-proxy/v1/{locale}/trending-words")
    wq.p<st.d<SPAResponseT<com.fastretailing.data.product.entity.local.o>>> j(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2);

    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/products/{productId}/price-groups/{priceGroup}/stock")
    wq.p<st.d<SPAResponseT<Map<String, ProductStock>>>> k(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.s("productId") @NotNull String str3, @ut.s("priceGroup") @NotNull String str4, @ut.t("storeId") String str5);

    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/products/recommendations")
    wq.p<st.d<SPAResponseT<ProductRecommendationResult>>> l(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("screen") @NotNull String str3, @ut.t("trackingId") @NotNull String str4, @ut.t("sub") String str5, @ut.t("eventId") String str6, @ut.t("scheme") String str7, @ut.t("itemIds") String str8, @ut.t("gender") String str9, @ut.t("locale") String str10, @ut.t("limit") Integer num, @ut.t("withRanking") boolean z10, @ut.t("withHistory") boolean z11, @ut.t("httpFailure") boolean z12);

    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/products/{productId}/sb-styles")
    wq.p<st.d<SPAResponseT<ProductStyleBookResult>>> m(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.s("productId") @NotNull String str3, @ut.t("limit") int i10, @ut.t("offset") int i11);

    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/products/taxonomies")
    wq.p<st.d<SPAResponseT<ProductTaxonomyResult>>> n(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.t("withSubcategories") Boolean bool);
}
