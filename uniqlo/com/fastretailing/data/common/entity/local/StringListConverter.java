package com.fastretailing.data.common.entity.local;

import io.objectbox.converter.PropertyConverter;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CommonConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class StringListConverter implements PropertyConverter<List<? extends String>, String> {
    private final /* synthetic */ GenericJsonConverter<List<String>> $$delegate_0;

    /* compiled from: GenericJsonConverter.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class a extends oh.a<List<? extends String>> {
    }

    public StringListConverter() {
        Type type = new a().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        this.$$delegate_0 = new GenericJsonConverter<>(type);
    }

    /* renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(List<String> list) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<List<String>>) list);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public List<String> convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(List<? extends String> list) {
        return convertToDatabaseValue2((List<String>) list);
    }
}
