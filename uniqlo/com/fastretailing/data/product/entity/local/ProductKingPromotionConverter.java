package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.ProductKingPromotion;
import io.objectbox.converter.PropertyConverter;
import kotlin.Metadata;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductKingPromotionConverter implements PropertyConverter<ProductKingPromotion, String> {
    private final /* synthetic */ GenericJsonConverter<ProductKingPromotion> $$delegate_0 = new GenericJsonConverter<>(ProductKingPromotion.class);

    @Override // io.objectbox.converter.PropertyConverter
    public String convertToDatabaseValue(ProductKingPromotion productKingPromotion) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<ProductKingPromotion>) productKingPromotion);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public ProductKingPromotion convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }
}
