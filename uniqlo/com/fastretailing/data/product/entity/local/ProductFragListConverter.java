package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.ProductFlag;
import io.objectbox.converter.PropertyConverter;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductFragListConverter implements PropertyConverter<List<? extends ProductFlag>, String> {
    private final /* synthetic */ GenericJsonConverter<List<ProductFlag>> $$delegate_0;

    /* compiled from: GenericJsonConverter.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class a extends oh.a<List<? extends ProductFlag>> {
    }

    public ProductFragListConverter() {
        Type type = new a().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        this.$$delegate_0 = new GenericJsonConverter<>(type);
    }

    /* renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(List<ProductFlag> list) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<List<ProductFlag>>) list);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public List<ProductFlag> convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(List<? extends ProductFlag> list) {
        return convertToDatabaseValue2((List<ProductFlag>) list);
    }
}
