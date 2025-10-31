package com.fastretailing.data.search.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchProductTreeCategory.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchProductTreeCategory {

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final int f8158id;

    @b("name")
    private final String name;

    public SearchProductTreeCategory(int i10, String str) {
        this.f8158id = i10;
        this.name = str;
    }

    public static /* synthetic */ SearchProductTreeCategory copy$default(SearchProductTreeCategory searchProductTreeCategory, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = searchProductTreeCategory.f8158id;
        }
        if ((i11 & 2) != 0) {
            str = searchProductTreeCategory.name;
        }
        return searchProductTreeCategory.copy(i10, str);
    }

    public final int component1() {
        return this.f8158id;
    }

    public final String component2() {
        return this.name;
    }

    @NotNull
    public final SearchProductTreeCategory copy(int i10, String str) {
        return new SearchProductTreeCategory(i10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchProductTreeCategory)) {
            return false;
        }
        SearchProductTreeCategory searchProductTreeCategory = (SearchProductTreeCategory) obj;
        if (this.f8158id == searchProductTreeCategory.f8158id && Intrinsics.a(this.name, searchProductTreeCategory.name)) {
            return true;
        }
        return false;
    }

    public final int getId() {
        return this.f8158id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f8158id) * 31;
        String str = this.name;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchProductTreeCategory(id=");
        sb2.append(this.f8158id);
        sb2.append(", name=");
        return androidx.activity.b.h(sb2, this.name, ')');
    }
}
