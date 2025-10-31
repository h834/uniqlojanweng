package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.ProductPld;
import io.objectbox.converter.PropertyConverter;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductPldListConverter implements PropertyConverter<List<? extends ProductPld>, String> {
    private final /* synthetic */ GenericJsonConverter<List<ProductPld>> $$delegate_0;

    /* compiled from: GenericJsonConverter.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class a extends oh.a<List<? extends ProductPld>> {
    }

    public ProductPldListConverter() {
        Type type = new a().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        this.$$delegate_0 = new GenericJsonConverter<>(type);
    }

    /* renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(List<ProductPld> list) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<List<ProductPld>>) list);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public List<ProductPld> convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(List<? extends ProductPld> list) {
        return convertToDatabaseValue2((List<ProductPld>) list);
    }
}
