package v8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.StoreProductsRankingResult;
import com.fastretailing.data.search.entity.SearchRecommendedStore;
import com.fastretailing.data.search.entity.SearchStoreResult;
import com.fastretailing.data.store.entity.StoreList;
import com.fastretailing.data.store.entity.StoreStockDetailList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchRemoteV2.kt */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f33109a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f33110b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f33111c;

    /* compiled from: SearchRemoteV2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/stores")
        wq.p<st.d<SPAResponseT<StoreList>>> a(@ut.s("region") @NotNull String str, @ut.s("locale") String str2, @ut.t("payAtStore") Boolean bool, @ut.t("clickAndCollect") Boolean bool2, @ut.t("unit") String str3, @ut.t("lat") String str4, @ut.t("lon") String str5, @ut.t("keyword") String str6, @ut.t("areaCode") String str7, @ut.t("offset") int i10, @ut.t("limit") int i11, @ut.t("httpFailure") boolean z10);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/l2s/{l2Id}/stores")
        wq.p<st.d<SPAResponseT<StoreStockDetailList>>> b(@ut.s("region") @NotNull String str, @ut.s("locale") String str2, @ut.s("l2Id") @NotNull String str3, @ut.t("areaCode") String str4, @ut.t("keyword") String str5, @ut.t("unit") String str6, @ut.t("lat") String str7, @ut.t("lon") String str8, @ut.t("storeTypeCode") String str9, @ut.t("storeItemCode") String str10, @ut.t("storeIds") String str11, @ut.t("parkingFlg") Integer num, @ut.t("businessStatus") String str12, @ut.t("onlyStoreWithStock") Boolean bool, @ut.t("offset") int i10, @ut.t("limit") int i11, @ut.t("httpFailure") boolean z10);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/l2s/{communicationCode}/stores")
        wq.p<st.d<SPAResponseT<SearchStoreResult>>> c(@ut.s("region") @NotNull String str, @ut.s("locale") String str2, @ut.s("communicationCode") String str3, @ut.t("areaCode") String str4, @ut.t("keyword") String str5, @ut.t("unit") String str6, @ut.t("lat") String str7, @ut.t("lon") String str8, @ut.t("storeTypeCode") String str9, @ut.t("storeItemCode") String str10, @ut.t("parkingFlg") Integer num, @ut.t("limit") int i10, @ut.t("offset") int i11, @ut.t("httpFailure") boolean z10);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/recommended-stores")
        wq.p<st.d<SPAResponseT<List<SearchRecommendedStore>>>> d(@ut.s("region") @NotNull String str, @ut.s("locale") String str2, @ut.t("limit") int i10, @ut.t("storeId") String str3, @ut.t("httpFailure") boolean z10);

        @NotNull
        @ut.f("{region}/api/native-app/v5/{locale}/stores/{storeId}/products/ranking")
        wq.p<st.d<SPAResponseT<StoreProductsRankingResult>>> e(@ut.s("region") @NotNull String str, @ut.s("locale") String str2, @ut.s("storeId") @NotNull String str3, @ut.t("gender") @NotNull String str4, @ut.t("limit") int i10, @ut.t("httpFailure") boolean z10);
    }

    public c0(@NotNull a webApi, @NotNull w7.b apiParameter, @NotNull w7.a handler) {
        Intrinsics.checkNotNullParameter(webApi, "webApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f33109a = webApi;
        this.f33110b = apiParameter;
        this.f33111c = handler;
    }

    @NotNull
    public final ir.h a(@NotNull String l2Id, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, Integer num, int i10) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        a aVar = this.f33109a;
        w7.b bVar = this.f33110b;
        return w7.s.f(aVar.b(bVar.B0(), bVar.getLocale(), l2Id, str, str2, str3, str4, str5, str6, str7, str8, num, str9, bool, i10, 20, true), this.f33111c);
    }
}
