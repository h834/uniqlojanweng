package com.fastretailing.data.order.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import io.objectbox.converter.PropertyConverter;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o8.j;

/* compiled from: OrderStatusEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class PreviousOrderStatusCacheConverter implements PropertyConverter<List<? extends j>, String> {
    private final /* synthetic */ GenericJsonConverter<List<j>> $$delegate_0;

    /* compiled from: GenericJsonConverter.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class a extends oh.a<List<? extends j>> {
    }

    public PreviousOrderStatusCacheConverter() {
        Type type = new a().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        this.$$delegate_0 = new GenericJsonConverter<>(type);
    }

    /* renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(List<j> list) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<List<j>>) list);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public List<j> convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(List<? extends j> list) {
        return convertToDatabaseValue2((List<j>) list);
    }
}
