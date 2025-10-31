package com.fastretailing.data.search.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchStoreItemCategoryLabel.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchStoreItemCategoryLabel {

    @b("name")
    private final String name;

    public SearchStoreItemCategoryLabel(String str) {
        this.name = str;
    }

    public static /* synthetic */ SearchStoreItemCategoryLabel copy$default(SearchStoreItemCategoryLabel searchStoreItemCategoryLabel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = searchStoreItemCategoryLabel.name;
        }
        return searchStoreItemCategoryLabel.copy(str);
    }

    public final String component1() {
        return this.name;
    }

    @NotNull
    public final SearchStoreItemCategoryLabel copy(String str) {
        return new SearchStoreItemCategoryLabel(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof SearchStoreItemCategoryLabel) && Intrinsics.a(this.name, ((SearchStoreItemCategoryLabel) obj).name)) {
            return true;
        }
        return false;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.name;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return androidx.activity.b.h(new StringBuilder("SearchStoreItemCategoryLabel(name="), this.name, ')');
    }
}
