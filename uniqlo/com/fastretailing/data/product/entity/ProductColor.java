package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductColor.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductColor {

    @b("code")
    private final String code;

    @b("display")
    private final DisplayFlag display;

    @b("displayCode")
    private final String displayCode;

    @b("filterCode")
    private final String filterCode;

    @b("hidden")
    private final Boolean hidden;

    @b("isFavorite")
    private final Boolean isFavorite;

    @b("name")
    private final String name;

    public ProductColor(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, DisplayFlag displayFlag) {
        this.code = str;
        this.displayCode = str2;
        this.filterCode = str3;
        this.name = str4;
        this.hidden = bool;
        this.isFavorite = bool2;
        this.display = displayFlag;
    }

    public static /* synthetic */ ProductColor copy$default(ProductColor productColor, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, DisplayFlag displayFlag, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productColor.code;
        }
        if ((i10 & 2) != 0) {
            str2 = productColor.displayCode;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = productColor.filterCode;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = productColor.name;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            bool = productColor.hidden;
        }
        Boolean bool3 = bool;
        if ((i10 & 32) != 0) {
            bool2 = productColor.isFavorite;
        }
        Boolean bool4 = bool2;
        if ((i10 & 64) != 0) {
            displayFlag = productColor.display;
        }
        return productColor.copy(str, str5, str6, str7, bool3, bool4, displayFlag);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.displayCode;
    }

    public final String component3() {
        return this.filterCode;
    }

    public final String component4() {
        return this.name;
    }

    public final Boolean component5() {
        return this.hidden;
    }

    public final Boolean component6() {
        return this.isFavorite;
    }

    public final DisplayFlag component7() {
        return this.display;
    }

    @NotNull
    public final ProductColor copy(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, DisplayFlag displayFlag) {
        return new ProductColor(str, str2, str3, str4, bool, bool2, displayFlag);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductColor)) {
            return false;
        }
        ProductColor productColor = (ProductColor) obj;
        if (Intrinsics.a(this.code, productColor.code) && Intrinsics.a(this.displayCode, productColor.displayCode) && Intrinsics.a(this.filterCode, productColor.filterCode) && Intrinsics.a(this.name, productColor.name) && Intrinsics.a(this.hidden, productColor.hidden) && Intrinsics.a(this.isFavorite, productColor.isFavorite) && Intrinsics.a(this.display, productColor.display)) {
            return true;
        }
        return false;
    }

    public final String getCode() {
        return this.code;
    }

    public final DisplayFlag getDisplay() {
        return this.display;
    }

    public final String getDisplayCode() {
        return this.displayCode;
    }

    public final String getFilterCode() {
        return this.filterCode;
    }

    public final Boolean getHidden() {
        return this.hidden;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        String str = this.code;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.displayCode;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.filterCode;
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
        Boolean bool = this.hidden;
        if (bool == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = bool.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Boolean bool2 = this.isFavorite;
        if (bool2 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = bool2.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        DisplayFlag displayFlag = this.display;
        if (displayFlag != null) {
            i10 = displayFlag.hashCode();
        }
        return i16 + i10;
    }

    public final Boolean isFavorite() {
        return this.isFavorite;
    }

    @NotNull
    public String toString() {
        return "ProductColor(code=" + this.code + ", displayCode=" + this.displayCode + ", filterCode=" + this.filterCode + ", name=" + this.name + ", hidden=" + this.hidden + ", isFavorite=" + this.isFavorite + ", display=" + this.display + ')';
    }

    public /* synthetic */ ProductColor(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, DisplayFlag displayFlag, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, bool, bool2, (i10 & 64) != 0 ? null : displayFlag);
    }
}
