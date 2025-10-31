package com.fastretailing.data.coupon.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CouponSortBy.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponSortBy {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CouponSortBy[] $VALUES;

    @NotNull
    private final String value;

    @b("priority")
    public static final CouponSortBy PRIORITY = new CouponSortBy("PRIORITY", 0, "priority");

    @b("startTime")
    public static final CouponSortBy STARTTIME = new CouponSortBy("STARTTIME", 1, "startTime");

    @b("creationTime")
    public static final CouponSortBy CREATIONTIME = new CouponSortBy("CREATIONTIME", 2, "creationTime");

    @b("deliveryTime")
    public static final CouponSortBy DELIVERYTIME = new CouponSortBy("DELIVERYTIME", 3, "deliveryTime");

    private static final /* synthetic */ CouponSortBy[] $values() {
        return new CouponSortBy[]{PRIORITY, STARTTIME, CREATIONTIME, DELIVERYTIME};
    }

    static {
        CouponSortBy[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private CouponSortBy(String str, int i10, String str2) {
        this.value = str2;
    }

    @NotNull
    public static a<CouponSortBy> getEntries() {
        return $ENTRIES;
    }

    public static CouponSortBy valueOf(String str) {
        return (CouponSortBy) Enum.valueOf(CouponSortBy.class, str);
    }

    public static CouponSortBy[] values() {
        return (CouponSortBy[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.value;
    }
}
