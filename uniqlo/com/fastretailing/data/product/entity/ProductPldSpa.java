package com.fastretailing.data.product.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPldSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductPldSpa {

    @b("code")
    @NotNull
    private final String code;

    @b("display")
    @NotNull
    private final DisplayFlag display;

    @b("displayCode")
    @NotNull
    private final String displayCode;

    @b("name")
    @NotNull
    private final String name;

    public ProductPldSpa(@NotNull String code, @NotNull String displayCode, @NotNull String name, @NotNull DisplayFlag display) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayCode, "displayCode");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        this.code = code;
        this.displayCode = displayCode;
        this.name = name;
        this.display = display;
    }

    public static /* synthetic */ ProductPldSpa copy$default(ProductPldSpa productPldSpa, String str, String str2, String str3, DisplayFlag displayFlag, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productPldSpa.code;
        }
        if ((i10 & 2) != 0) {
            str2 = productPldSpa.displayCode;
        }
        if ((i10 & 4) != 0) {
            str3 = productPldSpa.name;
        }
        if ((i10 & 8) != 0) {
            displayFlag = productPldSpa.display;
        }
        return productPldSpa.copy(str, str2, str3, displayFlag);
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
        return this.name;
    }

    @NotNull
    public final DisplayFlag component4() {
        return this.display;
    }

    @NotNull
    public final ProductPldSpa copy(@NotNull String code, @NotNull String displayCode, @NotNull String name, @NotNull DisplayFlag display) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayCode, "displayCode");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        return new ProductPldSpa(code, displayCode, name, display);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductPldSpa)) {
            return false;
        }
        ProductPldSpa productPldSpa = (ProductPldSpa) obj;
        if (Intrinsics.a(this.code, productPldSpa.code) && Intrinsics.a(this.displayCode, productPldSpa.displayCode) && Intrinsics.a(this.name, productPldSpa.name) && Intrinsics.a(this.display, productPldSpa.display)) {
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
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.display.hashCode() + a.d(this.name, a.d(this.displayCode, this.code.hashCode() * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        return "ProductPldSpa(code=" + this.code + ", displayCode=" + this.displayCode + ", name=" + this.name + ", display=" + this.display + ')';
    }
}
