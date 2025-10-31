package com.fastretailing.data.history.entity;

import io.objectbox.converter.PropertyConverter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchHistory.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchTypeConverter implements PropertyConverter<SearchType, Integer> {
    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ SearchType convertToEntityProperty(Integer num) {
        return convertToEntityProperty(num.intValue());
    }

    @Override // io.objectbox.converter.PropertyConverter
    @NotNull
    public Integer convertToDatabaseValue(@NotNull SearchType entityProperty) {
        Intrinsics.checkNotNullParameter(entityProperty, "entityProperty");
        return Integer.valueOf(entityProperty.getValue());
    }

    @NotNull
    public SearchType convertToEntityProperty(int i10) {
        for (SearchType searchType : SearchType.values()) {
            if (searchType.getValue() == i10) {
                return searchType;
            }
        }
        return SearchType.KEYWORD;
    }
}
