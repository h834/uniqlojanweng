package com.fastretailing.data.product.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductColorSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductColorSpa {

    @b("code")
    @NotNull
    private final String code;

    @b("display")
    @NotNull
    private final DisplayFlag display;

    @b("displayCode")
    @NotNull
    private final String displayCode;

    @b("filterCode")
    @NotNull
    private final String filterCode;

    @b("name")
    @NotNull
    private final String name;

    public ProductColorSpa(@NotNull String code, @NotNull String displayCode, @NotNull String filterCode, @NotNull String name, @NotNull DisplayFlag display) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayCode, "displayCode");
        Intrinsics.checkNotNullParameter(filterCode, "filterCode");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        this.code = code;
        this.displayCode = displayCode;
        this.filterCode = filterCode;
        this.name = name;
        this.display = display;
    }

    public static /* synthetic */ ProductColorSpa copy$default(ProductColorSpa productColorSpa, String str, String str2, String str3, String str4, DisplayFlag displayFlag, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productColorSpa.code;
        }
        if ((i10 & 2) != 0) {
            str2 = productColorSpa.displayCode;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = productColorSpa.filterCode;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = productColorSpa.name;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            displayFlag = productColorSpa.display;
        }
        return productColorSpa.copy(str, str5, str6, str7, displayFlag);
    }

    @NotNull
    public final String component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.displayCode;
    }

    @NotNull
    public final String component3() {
        return this.filterCode;
    }

    @NotNull
    public final String component4() {
        return this.name;
    }

    @NotNull
    public final DisplayFlag component5() {
        return this.display;
    }

    @NotNull
    public final ProductColorSpa copy(@NotNull String code, @NotNull String displayCode, @NotNull String filterCode, @NotNull String name, @NotNull DisplayFlag display) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayCode, "displayCode");
        Intrinsics.checkNotNullParameter(filterCode, "filterCode");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        return new ProductColorSpa(code, displayCode, filterCode, name, display);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductColorSpa)) {
            return false;
        }
        ProductColorSpa productColorSpa = (ProductColorSpa) obj;
        if (Intrinsics.a(this.code, productColorSpa.code) && Intrinsics.a(this.displayCode, productColorSpa.displayCode) && Intrinsics.a(this.filterCode, productColorSpa.filterCode) && Intrinsics.a(this.name, productColorSpa.name) && Intrinsics.a(this.display, productColorSpa.display)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final DisplayFlag getDisplay() {
        return this.display;
    }

    @NotNull
    public final String getDisplayCode() {
        return this.displayCode;
    }

    @NotNull
    public final String getFilterCode() {
        return this.filterCode;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.display.hashCode() + a.d(this.name, a.d(this.filterCode, a.d(this.displayCode, this.code.hashCode() * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        return "ProductColorSpa(code=" + this.code + ", displayCode=" + this.displayCode + ", filterCode=" + this.filterCode + ", name=" + this.name + ", display=" + this.display + ')';
    }
}
