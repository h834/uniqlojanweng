package r8;

import com.fastretailing.data.product.entity.ProductStylesResponseV1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSpaApiV1.kt */
@Metadata
/* loaded from: classes.dex */
public interface a1 {
    @NotNull
    @ut.f("{region}/api/commerce/v3/{locale}/products/{productId}/styles")
    wq.p<st.d<ProductStylesResponseV1>> a(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.s("productId") @NotNull String str3, @ut.t("departmentIds") String str4, @ut.t("limit") int i10, @ut.t("offset") int i11, @ut.t("type") @NotNull String str5);

    @NotNull
    @ut.f("{region}/api/commerce/v3/{locale}/products/{productId}/styles")
    wq.p<st.d<ProductStylesResponseV1>> b(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.s("productId") @NotNull String str3, @ut.t("limit") int i10, @ut.t("offset") int i11, @ut.t("type") @NotNull String str4);
}
