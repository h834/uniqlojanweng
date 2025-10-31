package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPld.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductPld {

    @b("code")
    private final String code;

    @b("display")
    private final DisplayFlag display;

    @b("displayCode")
    private final String displayCode;

    @b("hidden")
    private final Boolean hidden;

    @b("name")
    private final String name;

    public ProductPld(String str, String str2, String str3, Boolean bool, DisplayFlag displayFlag) {
        this.code = str;
        this.displayCode = str2;
        this.name = str3;
        this.hidden = bool;
        this.display = displayFlag;
    }

    public static /* synthetic */ ProductPld copy$default(ProductPld productPld, String str, String str2, String str3, Boolean bool, DisplayFlag displayFlag, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productPld.code;
        }
        if ((i10 & 2) != 0) {
            str2 = productPld.displayCode;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            str3 = productPld.name;
        }
        String str5 = str3;
        if ((i10 & 8) != 0) {
            bool = productPld.hidden;
        }
        Boolean bool2 = bool;
        if ((i10 & 16) != 0) {
            displayFlag = productPld.display;
        }
        return productPld.copy(str, str4, str5, bool2, displayFlag);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.displayCode;
    }

    public final String component3() {
        return this.name;
    }

    public final Boolean component4() {
        return this.hidden;
    }

    public final DisplayFlag component5() {
        return this.display;
    }

    @NotNull
    public final ProductPld copy(String str, String str2, String str3, Boolean bool, DisplayFlag displayFlag) {
        return new ProductPld(str, str2, str3, bool, displayFlag);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductPld)) {
            return false;
        }
        ProductPld productPld = (ProductPld) obj;
        if (Intrinsics.a(this.code, productPld.code) && Intrinsics.a(this.displayCode, productPld.displayCode) && Intrinsics.a(this.name, productPld.name) && Intrinsics.a(this.hidden, productPld.hidden) && Intrinsics.a(this.display, productPld.display)) {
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
        String str3 = this.name;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Boolean bool = this.hidden;
        if (bool == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bool.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        DisplayFlag displayFlag = this.display;
        if (displayFlag != null) {
            i10 = displayFlag.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductPld(code=" + this.code + ", displayCode=" + this.displayCode + ", name=" + this.name + ", hidden=" + this.hidden + ", display=" + this.display + ')';
    }

    public /* synthetic */ ProductPld(String str, String str2, String str3, Boolean bool, DisplayFlag displayFlag, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, bool, (i10 & 16) != 0 ? null : displayFlag);
    }
}
