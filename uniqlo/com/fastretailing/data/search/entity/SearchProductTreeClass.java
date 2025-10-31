package com.fastretailing.data.search.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchProductTreeClass.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchProductTreeClass {

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final int f8159id;

    @b("name")
    private final String name;

    public SearchProductTreeClass(int i10, String str) {
        this.f8159id = i10;
        this.name = str;
    }

    public static /* synthetic */ SearchProductTreeClass copy$default(SearchProductTreeClass searchProductTreeClass, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = searchProductTreeClass.f8159id;
        }
        if ((i11 & 2) != 0) {
            str = searchProductTreeClass.name;
        }
        return searchProductTreeClass.copy(i10, str);
    }

    public final int component1() {
        return this.f8159id;
    }

    public final String component2() {
        return this.name;
    }

    @NotNull
    public final SearchProductTreeClass copy(int i10, String str) {
        return new SearchProductTreeClass(i10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchProductTreeClass)) {
            return false;
        }
        SearchProductTreeClass searchProductTreeClass = (SearchProductTreeClass) obj;
        if (this.f8159id == searchProductTreeClass.f8159id && Intrinsics.a(this.name, searchProductTreeClass.name)) {
            return true;
        }
        return false;
    }

    public final int getId() {
        return this.f8159id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f8159id) * 31;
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
        StringBuilder sb2 = new StringBuilder("SearchProductTreeClass(id=");
        sb2.append(this.f8159id);
        sb2.append(", name=");
        return androidx.activity.b.h(sb2, this.name, ')');
    }
}
