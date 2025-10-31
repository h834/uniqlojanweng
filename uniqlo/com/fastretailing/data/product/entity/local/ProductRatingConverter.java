package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.ProductRating;
import io.objectbox.converter.PropertyConverter;
import kotlin.Metadata;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductRatingConverter implements PropertyConverter<ProductRating, String> {
    private final /* synthetic */ GenericJsonConverter<ProductRating> $$delegate_0 = new GenericJsonConverter<>(ProductRating.class);

    @Override // io.objectbox.converter.PropertyConverter
    public String convertToDatabaseValue(ProductRating productRating) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<ProductRating>) productRating);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public ProductRating convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }
}
