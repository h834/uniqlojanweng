package com.fastretailing.data.iq.entity;

import a0.a;
import com.fastretailing.data.common.entity.SPABFFResponse;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IqConfig.kt */
@Metadata
/* loaded from: classes.dex */
public final class IqConfig implements SPABFFResponse {

    @b("appType")
    @NotNull
    private final String appType;

    @b("brand")
    @NotNull
    private final String brand;

    @b("bubble")
    @NotNull
    private final Bubble bubble;

    @b("country")
    @NotNull
    private final String country;

    @b("icon")
    @NotNull
    private final Icon icon;

    @b("page")
    @NotNull
    private final String page;

    public IqConfig(@NotNull String page, @NotNull String brand, @NotNull String country, @NotNull String appType, @NotNull Icon icon, @NotNull Bubble bubble) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(appType, "appType");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        this.page = page;
        this.brand = brand;
        this.country = country;
        this.appType = appType;
        this.icon = icon;
        this.bubble = bubble;
    }

    public static /* synthetic */ IqConfig copy$default(IqConfig iqConfig, String str, String str2, String str3, String str4, Icon icon, Bubble bubble, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iqConfig.page;
        }
        if ((i10 & 2) != 0) {
            str2 = iqConfig.brand;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = iqConfig.country;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = iqConfig.appType;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            icon = iqConfig.icon;
        }
        Icon icon2 = icon;
        if ((i10 & 32) != 0) {
            bubble = iqConfig.bubble;
        }
        return iqConfig.copy(str, str5, str6, str7, icon2, bubble);
    }

    @NotNull
    public final String component1() {
        return this.page;
    }

    @NotNull
    public final String component2() {
        return this.brand;
    }

    @NotNull
    public final String component3() {
        return this.country;
    }

    @NotNull
    public final String component4() {
        return this.appType;
    }

    @NotNull
    public final Icon component5() {
        return this.icon;
    }

    @NotNull
    public final Bubble component6() {
        return this.bubble;
    }

    @NotNull
    public final IqConfig copy(@NotNull String page, @NotNull String brand, @NotNull String country, @NotNull String appType, @NotNull Icon icon, @NotNull Bubble bubble) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(appType, "appType");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        return new IqConfig(page, brand, country, appType, icon, bubble);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IqConfig)) {
            return false;
        }
        IqConfig iqConfig = (IqConfig) obj;
        if (Intrinsics.a(this.page, iqConfig.page) && Intrinsics.a(this.brand, iqConfig.brand) && Intrinsics.a(this.country, iqConfig.country) && Intrinsics.a(this.appType, iqConfig.appType) && Intrinsics.a(this.icon, iqConfig.icon) && Intrinsics.a(this.bubble, iqConfig.bubble)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getAppType() {
        return this.appType;
    }

    @NotNull
    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    public final Bubble getBubble() {
        return this.bubble;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getPage() {
        return this.page;
    }

    public int hashCode() {
        return this.bubble.hashCode() + ((this.icon.hashCode() + a.d(this.appType, a.d(this.country, a.d(this.brand, this.page.hashCode() * 31, 31), 31), 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "IqConfig(page=" + this.page + ", brand=" + this.brand + ", country=" + this.country + ", appType=" + this.appType + ", icon=" + this.icon + ", bubble=" + this.bubble + ')';
    }
}
