package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.ProductPld;
import io.objectbox.converter.PropertyConverter;
import kotlin.Metadata;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductPldConverter implements PropertyConverter<ProductPld, String> {
    private final /* synthetic */ GenericJsonConverter<ProductPld> $$delegate_0 = new GenericJsonConverter<>(ProductPld.class);

    @Override // io.objectbox.converter.PropertyConverter
    public String convertToDatabaseValue(ProductPld productPld) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<ProductPld>) productPld);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public ProductPld convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }
}
