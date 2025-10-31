package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.ProductMultiBuy;
import io.objectbox.converter.PropertyConverter;
import kotlin.Metadata;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductMultiBuyConverter implements PropertyConverter<ProductMultiBuy, String> {
    private final /* synthetic */ GenericJsonConverter<ProductMultiBuy> $$delegate_0 = new GenericJsonConverter<>(ProductMultiBuy.class);

    @Override // io.objectbox.converter.PropertyConverter
    public String convertToDatabaseValue(ProductMultiBuy productMultiBuy) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<ProductMultiBuy>) productMultiBuy);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public ProductMultiBuy convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }
}
