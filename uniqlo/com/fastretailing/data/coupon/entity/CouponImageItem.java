package com.fastretailing.data.coupon.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponImageItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponImageItem {

    @b("height")
    private final Integer height;

    @b("url")
    private final String url;

    @b("width")
    private final Integer width;

    public CouponImageItem(String str, Integer num, Integer num2) {
        this.url = str;
        this.height = num;
        this.width = num2;
    }

    public static /* synthetic */ CouponImageItem copy$default(CouponImageItem couponImageItem, String str, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = couponImageItem.url;
        }
        if ((i10 & 2) != 0) {
            num = couponImageItem.height;
        }
        if ((i10 & 4) != 0) {
            num2 = couponImageItem.width;
        }
        return couponImageItem.copy(str, num, num2);
    }

    public final String component1() {
        return this.url;
    }

    public final Integer component2() {
        return this.height;
    }

    public final Integer component3() {
        return this.width;
    }

    @NotNull
    public final CouponImageItem copy(String str, Integer num, Integer num2) {
        return new CouponImageItem(str, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponImageItem)) {
            return false;
        }
        CouponImageItem couponImageItem = (CouponImageItem) obj;
        if (Intrinsics.a(this.url, couponImageItem.url) && Intrinsics.a(this.height, couponImageItem.height) && Intrinsics.a(this.width, couponImageItem.width)) {
            return true;
        }
        return false;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.url;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.height;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num2 = this.width;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CouponImageItem(url=");
        sb2.append(this.url);
        sb2.append(", height=");
        sb2.append(this.height);
        sb2.append(", width=");
        return a.m(sb2, this.width, ')');
    }
}
