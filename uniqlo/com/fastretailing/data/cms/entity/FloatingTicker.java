package com.fastretailing.data.cms.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FloatingTicker.kt */
@Metadata
/* loaded from: classes.dex */
public final class FloatingTicker {

    @b("enableClose")
    private final Boolean enableClose;

    @b(alternate = {"analyticsEventCategory"}, value = "gaCategory")
    private final String gaCategory;

    @b(alternate = {"analyticsEventLabel"}, value = "gaLabel")
    private final String gaLabel;

    @b("linkUrl")
    private final String linkUrl;

    @b("message")
    private final String message;

    public FloatingTicker(Boolean bool, String str, String str2, String str3, String str4) {
        this.enableClose = bool;
        this.message = str;
        this.linkUrl = str2;
        this.gaCategory = str3;
        this.gaLabel = str4;
    }

    public static /* synthetic */ FloatingTicker copy$default(FloatingTicker floatingTicker, Boolean bool, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = floatingTicker.enableClose;
        }
        if ((i10 & 2) != 0) {
            str = floatingTicker.message;
        }
        String str5 = str;
        if ((i10 & 4) != 0) {
            str2 = floatingTicker.linkUrl;
        }
        String str6 = str2;
        if ((i10 & 8) != 0) {
            str3 = floatingTicker.gaCategory;
        }
        String str7 = str3;
        if ((i10 & 16) != 0) {
            str4 = floatingTicker.gaLabel;
        }
        return floatingTicker.copy(bool, str5, str6, str7, str4);
    }

    public final Boolean component1() {
        return this.enableClose;
    }

    public final String component2() {
        return this.message;
    }

    public final String component3() {
        return this.linkUrl;
    }

    public final String component4() {
        return this.gaCategory;
    }

    public final String component5() {
        return this.gaLabel;
    }

    @NotNull
    public final FloatingTicker copy(Boolean bool, String str, String str2, String str3, String str4) {
        return new FloatingTicker(bool, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FloatingTicker)) {
            return false;
        }
        FloatingTicker floatingTicker = (FloatingTicker) obj;
        if (Intrinsics.a(this.enableClose, floatingTicker.enableClose) && Intrinsics.a(this.message, floatingTicker.message) && Intrinsics.a(this.linkUrl, floatingTicker.linkUrl) && Intrinsics.a(this.gaCategory, floatingTicker.gaCategory) && Intrinsics.a(this.gaLabel, floatingTicker.gaLabel)) {
            return true;
        }
        return false;
    }

    public final Boolean getEnableClose() {
        return this.enableClose;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        Boolean bool = this.enableClose;
        int i10 = 0;
        if (bool == null) {
            hashCode = 0;
        } else {
            hashCode = bool.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.message;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.linkUrl;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.gaCategory;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.gaLabel;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FloatingTicker(enableClose=");
        sb2.append(this.enableClose);
        sb2.append(", message=");
        sb2.append(this.message);
        sb2.append(", linkUrl=");
        sb2.append(this.linkUrl);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        return androidx.activity.b.h(sb2, this.gaLabel, ')');
    }
}
