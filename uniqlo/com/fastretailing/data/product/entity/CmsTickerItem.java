package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsTickerItem extends CmsItem {

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("messageOne")
    @NotNull
    private final String messageOne;

    @b("toggleCloseButton")
    private final Boolean toggleCloseButton;

    @b("typeOne")
    private final String typeOne;

    @b("url")
    private final String url;

    @b("variant")
    private final String variant;

    public /* synthetic */ CmsTickerItem(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? Boolean.FALSE : bool, str4, str5, str6);
    }

    public static /* synthetic */ CmsTickerItem copy$default(CmsTickerItem cmsTickerItem, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsTickerItem.messageOne;
        }
        if ((i10 & 2) != 0) {
            str2 = cmsTickerItem.typeOne;
        }
        String str7 = str2;
        if ((i10 & 4) != 0) {
            str3 = cmsTickerItem.variant;
        }
        String str8 = str3;
        if ((i10 & 8) != 0) {
            bool = cmsTickerItem.toggleCloseButton;
        }
        Boolean bool2 = bool;
        if ((i10 & 16) != 0) {
            str4 = cmsTickerItem.url;
        }
        String str9 = str4;
        if ((i10 & 32) != 0) {
            str5 = cmsTickerItem.gaCategory;
        }
        String str10 = str5;
        if ((i10 & 64) != 0) {
            str6 = cmsTickerItem.gaLabel;
        }
        return cmsTickerItem.copy(str, str7, str8, bool2, str9, str10, str6);
    }

    @NotNull
    public final String component1() {
        return this.messageOne;
    }

    public final String component2() {
        return this.typeOne;
    }

    public final String component3() {
        return this.variant;
    }

    public final Boolean component4() {
        return this.toggleCloseButton;
    }

    public final String component5() {
        return this.url;
    }

    public final String component6() {
        return this.gaCategory;
    }

    public final String component7() {
        return this.gaLabel;
    }

    @NotNull
    public final CmsTickerItem copy(@NotNull String messageOne, String str, String str2, Boolean bool, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(messageOne, "messageOne");
        return new CmsTickerItem(messageOne, str, str2, bool, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsTickerItem)) {
            return false;
        }
        CmsTickerItem cmsTickerItem = (CmsTickerItem) obj;
        if (Intrinsics.a(this.messageOne, cmsTickerItem.messageOne) && Intrinsics.a(this.typeOne, cmsTickerItem.typeOne) && Intrinsics.a(this.variant, cmsTickerItem.variant) && Intrinsics.a(this.toggleCloseButton, cmsTickerItem.toggleCloseButton) && Intrinsics.a(this.url, cmsTickerItem.url) && Intrinsics.a(this.gaCategory, cmsTickerItem.gaCategory) && Intrinsics.a(this.gaLabel, cmsTickerItem.gaLabel)) {
            return true;
        }
        return false;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    @NotNull
    public final String getMessageOne() {
        return this.messageOne;
    }

    public final Boolean getToggleCloseButton() {
        return this.toggleCloseButton;
    }

    public final String getTypeOne() {
        return this.typeOne;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVariant() {
        return this.variant;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6 = this.messageOne.hashCode() * 31;
        String str = this.typeOne;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode6 + hashCode) * 31;
        String str2 = this.variant;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool = this.toggleCloseButton;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.url;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.gaCategory;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str5 = this.gaLabel;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsTickerItem(messageOne=");
        sb2.append(this.messageOne);
        sb2.append(", typeOne=");
        sb2.append(this.typeOne);
        sb2.append(", variant=");
        sb2.append(this.variant);
        sb2.append(", toggleCloseButton=");
        sb2.append(this.toggleCloseButton);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        return androidx.activity.b.h(sb2, this.gaLabel, ')');
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmsTickerItem(@NotNull String messageOne, String str, String str2, Boolean bool, String str3, String str4, String str5) {
        super(LayoutType.CMS_TICKER);
        Intrinsics.checkNotNullParameter(messageOne, "messageOne");
        this.messageOne = messageOne;
        this.typeOne = str;
        this.variant = str2;
        this.toggleCloseButton = bool;
        this.url = str3;
        this.gaCategory = str4;
        this.gaLabel = str5;
    }
}
