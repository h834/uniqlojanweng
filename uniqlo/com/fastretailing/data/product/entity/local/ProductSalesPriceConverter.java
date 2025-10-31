package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.ProductSalesPrice;
import io.objectbox.converter.PropertyConverter;
import kotlin.Metadata;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductSalesPriceConverter implements PropertyConverter<ProductSalesPrice, String> {
    private final /* synthetic */ GenericJsonConverter<ProductSalesPrice> $$delegate_0 = new GenericJsonConverter<>(ProductSalesPrice.class);

    @Override // io.objectbox.converter.PropertyConverter
    public String convertToDatabaseValue(ProductSalesPrice productSalesPrice) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<ProductSalesPrice>) productSalesPrice);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public ProductSalesPrice convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }
}
