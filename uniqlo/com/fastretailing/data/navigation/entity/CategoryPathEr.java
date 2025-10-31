package com.fastretailing.data.navigation.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CategoryPathEr.kt */
@Metadata
/* loaded from: classes.dex */
public final class CategoryPathEr {

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final String f7989id;

    @b("locale")
    private final String locale;

    @b("name")
    private final String name;

    public CategoryPathEr(String str, String str2, String str3) {
        this.f7989id = str;
        this.locale = str2;
        this.name = str3;
    }

    public static /* synthetic */ CategoryPathEr copy$default(CategoryPathEr categoryPathEr, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = categoryPathEr.f7989id;
        }
        if ((i10 & 2) != 0) {
            str2 = categoryPathEr.locale;
        }
        if ((i10 & 4) != 0) {
            str3 = categoryPathEr.name;
        }
        return categoryPathEr.copy(str, str2, str3);
    }

    public final String component1() {
        return this.f7989id;
    }

    public final String component2() {
        return this.locale;
    }

    public final String component3() {
        return this.name;
    }

    @NotNull
    public final CategoryPathEr copy(String str, String str2, String str3) {
        return new CategoryPathEr(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoryPathEr)) {
            return false;
        }
        CategoryPathEr categoryPathEr = (CategoryPathEr) obj;
        if (Intrinsics.a(this.f7989id, categoryPathEr.f7989id) && Intrinsics.a(this.locale, categoryPathEr.locale) && Intrinsics.a(this.name, categoryPathEr.name)) {
            return true;
        }
        return false;
    }

    public final String getId() {
        return this.f7989id;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.f7989id;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.locale;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.name;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CategoryPathEr(id=");
        sb2.append(this.f7989id);
        sb2.append(", locale=");
        sb2.append(this.locale);
        sb2.append(", name=");
        return androidx.activity.b.h(sb2, this.name, ')');
    }
}
