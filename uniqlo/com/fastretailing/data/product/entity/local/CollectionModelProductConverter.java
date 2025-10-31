package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.CollectionModelProduct;
import io.objectbox.converter.PropertyConverter;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionModelProductConverter implements PropertyConverter<List<? extends CollectionModelProduct>, String> {
    private final /* synthetic */ GenericJsonConverter<List<CollectionModelProduct>> $$delegate_0;

    /* compiled from: GenericJsonConverter.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class a extends oh.a<List<? extends CollectionModelProduct>> {
    }

    public CollectionModelProductConverter() {
        Type type = new a().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        this.$$delegate_0 = new GenericJsonConverter<>(type);
    }

    /* renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(List<CollectionModelProduct> list) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<List<CollectionModelProduct>>) list);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public List<CollectionModelProduct> convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(List<? extends CollectionModelProduct> list) {
        return convertToDatabaseValue2((List<CollectionModelProduct>) list);
    }
}
