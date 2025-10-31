package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSize.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductSize {

    @b("code")
    private final String code;

    @b("displayCode")
    private final String displayCode;

    @b("hidden")
    private final Boolean hidden;

    @b("name")
    private final String name;

    public ProductSize(String str, String str2, String str3, Boolean bool) {
        this.code = str;
        this.displayCode = str2;
        this.name = str3;
        this.hidden = bool;
    }

    public static /* synthetic */ ProductSize copy$default(ProductSize productSize, String str, String str2, String str3, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productSize.code;
        }
        if ((i10 & 2) != 0) {
            str2 = productSize.displayCode;
        }
        if ((i10 & 4) != 0) {
            str3 = productSize.name;
        }
        if ((i10 & 8) != 0) {
            bool = productSize.hidden;
        }
        return productSize.copy(str, str2, str3, bool);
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

    @NotNull
    public final ProductSize copy(String str, String str2, String str3, Boolean bool) {
        return new ProductSize(str, str2, str3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductSize)) {
            return false;
        }
        ProductSize productSize = (ProductSize) obj;
        if (Intrinsics.a(this.code, productSize.code) && Intrinsics.a(this.displayCode, productSize.displayCode) && Intrinsics.a(this.name, productSize.name) && Intrinsics.a(this.hidden, productSize.hidden)) {
            return true;
        }
        return false;
    }

    public final String getCode() {
        return this.code;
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
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductSize(code=" + this.code + ", displayCode=" + this.displayCode + ", name=" + this.name + ", hidden=" + this.hidden + ')';
    }
}
