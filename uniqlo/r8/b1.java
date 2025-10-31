package r8;

import com.fastretailing.data.product.entity.ProductStylesResponseV2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSpaApiV2.kt */
@Metadata
/* loaded from: classes.dex */
public interface b1 {
    @NotNull
    @ut.f("{region}/api/native-app/v5/{locale}/products/{productId}/styles")
    wq.p<st.d<ProductStylesResponseV2>> a(@ut.s("region") @NotNull String str, @ut.s("locale") @NotNull String str2, @ut.s("productId") @NotNull String str3, @ut.t("limit") int i10, @ut.t("offset") int i11);
}
