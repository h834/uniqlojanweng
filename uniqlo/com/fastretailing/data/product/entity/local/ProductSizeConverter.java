package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.ProductSize;
import io.objectbox.converter.PropertyConverter;
import kotlin.Metadata;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductSizeConverter implements PropertyConverter<ProductSize, String> {
    private final /* synthetic */ GenericJsonConverter<ProductSize> $$delegate_0 = new GenericJsonConverter<>(ProductSize.class);

    @Override // io.objectbox.converter.PropertyConverter
    public String convertToDatabaseValue(ProductSize productSize) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<ProductSize>) productSize);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public ProductSize convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }
}
