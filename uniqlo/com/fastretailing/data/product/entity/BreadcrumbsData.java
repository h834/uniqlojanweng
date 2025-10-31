package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class BreadcrumbsData {

    @b("level")
    private final Integer level;

    @b("locale")
    private final String locale;

    @b("name")
    private final String name;

    public BreadcrumbsData(Integer num, String str, String str2) {
        this.level = num;
        this.name = str;
        this.locale = str2;
    }

    public static /* synthetic */ BreadcrumbsData copy$default(BreadcrumbsData breadcrumbsData, Integer num, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = breadcrumbsData.level;
        }
        if ((i10 & 2) != 0) {
            str = breadcrumbsData.name;
        }
        if ((i10 & 4) != 0) {
            str2 = breadcrumbsData.locale;
        }
        return breadcrumbsData.copy(num, str, str2);
    }

    public final Integer component1() {
        return this.level;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.locale;
    }

    @NotNull
    public final BreadcrumbsData copy(Integer num, String str, String str2) {
        return new BreadcrumbsData(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BreadcrumbsData)) {
            return false;
        }
        BreadcrumbsData breadcrumbsData = (BreadcrumbsData) obj;
        if (Intrinsics.a(this.level, breadcrumbsData.level) && Intrinsics.a(this.name, breadcrumbsData.name) && Intrinsics.a(this.locale, breadcrumbsData.locale)) {
            return true;
        }
        return false;
    }

    public final Integer getLevel() {
        return this.level;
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
        Integer num = this.level;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.name;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.locale;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BreadcrumbsData(level=");
        sb2.append(this.level);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", locale=");
        return androidx.activity.b.h(sb2, this.locale, ')');
    }
}
