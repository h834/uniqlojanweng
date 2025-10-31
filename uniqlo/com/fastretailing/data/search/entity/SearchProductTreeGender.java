package com.fastretailing.data.search.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchProductTreeGender.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchProductTreeGender {

    @b("genderKey")
    private final String genderKey;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final int f8160id;

    @b("name")
    private final String name;

    public SearchProductTreeGender(int i10, String str, String str2) {
        this.f8160id = i10;
        this.name = str;
        this.genderKey = str2;
    }

    public static /* synthetic */ SearchProductTreeGender copy$default(SearchProductTreeGender searchProductTreeGender, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = searchProductTreeGender.f8160id;
        }
        if ((i11 & 2) != 0) {
            str = searchProductTreeGender.name;
        }
        if ((i11 & 4) != 0) {
            str2 = searchProductTreeGender.genderKey;
        }
        return searchProductTreeGender.copy(i10, str, str2);
    }

    public final int component1() {
        return this.f8160id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.genderKey;
    }

    @NotNull
    public final SearchProductTreeGender copy(int i10, String str, String str2) {
        return new SearchProductTreeGender(i10, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchProductTreeGender)) {
            return false;
        }
        SearchProductTreeGender searchProductTreeGender = (SearchProductTreeGender) obj;
        if (this.f8160id == searchProductTreeGender.f8160id && Intrinsics.a(this.name, searchProductTreeGender.name) && Intrinsics.a(this.genderKey, searchProductTreeGender.genderKey)) {
            return true;
        }
        return false;
    }

    public final String getGenderKey() {
        return this.genderKey;
    }

    public final int getId() {
        return this.f8160id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f8160id) * 31;
        String str = this.name;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        String str2 = this.genderKey;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchProductTreeGender(id=");
        sb2.append(this.f8160id);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", genderKey=");
        return androidx.activity.b.h(sb2, this.genderKey, ')');
    }
}
