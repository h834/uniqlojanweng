package com.fastretailing.data.product.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductsResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class SimilarProductColor {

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

    public SimilarProductColor(@NotNull String name, @NotNull String code, @NotNull String displayCode, @NotNull String filterCode, @NotNull DisplayFlag display) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayCode, "displayCode");
        Intrinsics.checkNotNullParameter(filterCode, "filterCode");
        Intrinsics.checkNotNullParameter(display, "display");
        this.name = name;
        this.code = code;
        this.displayCode = displayCode;
        this.filterCode = filterCode;
        this.display = display;
    }

    public static /* synthetic */ SimilarProductColor copy$default(SimilarProductColor similarProductColor, String str, String str2, String str3, String str4, DisplayFlag displayFlag, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = similarProductColor.name;
        }
        if ((i10 & 2) != 0) {
            str2 = similarProductColor.code;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = similarProductColor.displayCode;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = similarProductColor.filterCode;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            displayFlag = similarProductColor.display;
        }
        return similarProductColor.copy(str, str5, str6, str7, displayFlag);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.code;
    }

    @NotNull
    public final String component3() {
        return this.displayCode;
    }

    @NotNull
    public final String component4() {
        return this.filterCode;
    }

    @NotNull
    public final DisplayFlag component5() {
        return this.display;
    }

    @NotNull
    public final SimilarProductColor copy(@NotNull String name, @NotNull String code, @NotNull String displayCode, @NotNull String filterCode, @NotNull DisplayFlag display) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayCode, "displayCode");
        Intrinsics.checkNotNullParameter(filterCode, "filterCode");
        Intrinsics.checkNotNullParameter(display, "display");
        return new SimilarProductColor(name, code, displayCode, filterCode, display);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimilarProductColor)) {
            return false;
        }
        SimilarProductColor similarProductColor = (SimilarProductColor) obj;
        if (Intrinsics.a(this.name, similarProductColor.name) && Intrinsics.a(this.code, similarProductColor.code) && Intrinsics.a(this.displayCode, similarProductColor.displayCode) && Intrinsics.a(this.filterCode, similarProductColor.filterCode) && Intrinsics.a(this.display, similarProductColor.display)) {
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
        return this.display.hashCode() + a.d(this.filterCode, a.d(this.displayCode, a.d(this.code, this.name.hashCode() * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        return "SimilarProductColor(name=" + this.name + ", code=" + this.code + ", displayCode=" + this.displayCode + ", filterCode=" + this.filterCode + ", display=" + this.display + ')';
    }
}
