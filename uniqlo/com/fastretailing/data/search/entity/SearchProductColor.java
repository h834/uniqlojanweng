package com.fastretailing.data.search.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchProductColor.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchProductColor {

    @b("code")
    private final String code;

    @b("filterCode")
    private final String filterCode;

    @b("hexBackgroundColor")
    private final String hexBackgroundColor;

    @b("hexTextColor")
    private final String hexTextColor;

    @b("name")
    private final String name;

    public SearchProductColor(String str, String str2, String str3, String str4, String str5) {
        this.filterCode = str;
        this.hexBackgroundColor = str2;
        this.hexTextColor = str3;
        this.name = str4;
        this.code = str5;
    }

    public static /* synthetic */ SearchProductColor copy$default(SearchProductColor searchProductColor, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = searchProductColor.filterCode;
        }
        if ((i10 & 2) != 0) {
            str2 = searchProductColor.hexBackgroundColor;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = searchProductColor.hexTextColor;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = searchProductColor.name;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = searchProductColor.code;
        }
        return searchProductColor.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.filterCode;
    }

    public final String component2() {
        return this.hexBackgroundColor;
    }

    public final String component3() {
        return this.hexTextColor;
    }

    public final String component4() {
        return this.name;
    }

    public final String component5() {
        return this.code;
    }

    @NotNull
    public final SearchProductColor copy(String str, String str2, String str3, String str4, String str5) {
        return new SearchProductColor(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchProductColor)) {
            return false;
        }
        SearchProductColor searchProductColor = (SearchProductColor) obj;
        if (Intrinsics.a(this.filterCode, searchProductColor.filterCode) && Intrinsics.a(this.hexBackgroundColor, searchProductColor.hexBackgroundColor) && Intrinsics.a(this.hexTextColor, searchProductColor.hexTextColor) && Intrinsics.a(this.name, searchProductColor.name) && Intrinsics.a(this.code, searchProductColor.code)) {
            return true;
        }
        return false;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getFilterCode() {
        return this.filterCode;
    }

    public final String getHexBackgroundColor() {
        return this.hexBackgroundColor;
    }

    public final String getHexTextColor() {
        return this.hexTextColor;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String str = this.filterCode;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.hexBackgroundColor;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.hexTextColor;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.name;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.code;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchProductColor(filterCode=");
        sb2.append(this.filterCode);
        sb2.append(", hexBackgroundColor=");
        sb2.append(this.hexBackgroundColor);
        sb2.append(", hexTextColor=");
        sb2.append(this.hexTextColor);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", code=");
        return androidx.activity.b.h(sb2, this.code, ')');
    }
}
