package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.ProductAlteration;
import io.objectbox.converter.PropertyConverter;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductAlterationConverter implements PropertyConverter<Map<String, ? extends ProductAlteration>, String> {
    private final /* synthetic */ GenericJsonConverter<Map<String, ProductAlteration>> $$delegate_0;

    /* compiled from: GenericJsonConverter.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class a extends oh.a<Map<String, ? extends ProductAlteration>> {
    }

    public ProductAlterationConverter() {
        Type type = new a().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        this.$$delegate_0 = new GenericJsonConverter<>(type);
    }

    /* renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(Map<String, ProductAlteration> map) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<Map<String, ProductAlteration>>) map);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public Map<String, ProductAlteration> convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(Map<String, ? extends ProductAlteration> map) {
        return convertToDatabaseValue2((Map<String, ProductAlteration>) map);
    }
}
