package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.ProductMaterial;
import io.objectbox.converter.PropertyConverter;
import kotlin.Metadata;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductMaterialConverter implements PropertyConverter<ProductMaterial, String> {
    private final /* synthetic */ GenericJsonConverter<ProductMaterial> $$delegate_0 = new GenericJsonConverter<>(ProductMaterial.class);

    @Override // io.objectbox.converter.PropertyConverter
    public String convertToDatabaseValue(ProductMaterial productMaterial) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<ProductMaterial>) productMaterial);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public ProductMaterial convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }
}
