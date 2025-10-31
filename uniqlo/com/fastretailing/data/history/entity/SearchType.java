package com.fastretailing.data.history.entity;

import fs.a;
import fs.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchHistory.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ SearchType[] $VALUES;

    @NotNull
    public static final Companion Companion;
    private final int value;
    public static final SearchType KEYWORD = new SearchType("KEYWORD", 0, 0);
    public static final SearchType CATEGORY = new SearchType("CATEGORY", 1, 1);
    public static final SearchType FEATURE = new SearchType("FEATURE", 2, 2);
    public static final SearchType NEWCATEGORY = new SearchType("NEWCATEGORY", 3, 3);

    /* compiled from: SearchHistory.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SearchType getByValue(int i10) {
            SearchType searchType = SearchType.KEYWORD;
            if (i10 != searchType.getValue()) {
                SearchType searchType2 = SearchType.CATEGORY;
                if (i10 != searchType2.getValue()) {
                    searchType2 = SearchType.FEATURE;
                    if (i10 != searchType2.getValue()) {
                        searchType2 = SearchType.NEWCATEGORY;
                        if (i10 != searchType2.getValue()) {
                            return searchType;
                        }
                    }
                }
                return searchType2;
            }
            return searchType;
        }
    }

    private static final /* synthetic */ SearchType[] $values() {
        return new SearchType[]{KEYWORD, CATEGORY, FEATURE, NEWCATEGORY};
    }

    static {
        SearchType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
        Companion = new Companion(null);
    }

    private SearchType(String str, int i10, int i11) {
        this.value = i11;
    }

    @NotNull
    public static a<SearchType> getEntries() {
        return $ENTRIES;
    }

    public static SearchType valueOf(String str) {
        return (SearchType) Enum.valueOf(SearchType.class, str);
    }

    public static SearchType[] values() {
        return (SearchType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
