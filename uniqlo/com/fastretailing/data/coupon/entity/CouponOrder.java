package com.fastretailing.data.coupon.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CouponOrder.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponOrder {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CouponOrder[] $VALUES;

    @b("asc")
    public static final CouponOrder ASCENDING = new CouponOrder("ASCENDING", 0, "asc");

    @b("desc")
    public static final CouponOrder DESCENDING = new CouponOrder("DESCENDING", 1, "desc");

    @NotNull
    private final String value;

    private static final /* synthetic */ CouponOrder[] $values() {
        return new CouponOrder[]{ASCENDING, DESCENDING};
    }

    static {
        CouponOrder[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private CouponOrder(String str, int i10, String str2) {
        this.value = str2;
    }

    @NotNull
    public static a<CouponOrder> getEntries() {
        return $ENTRIES;
    }

    public static CouponOrder valueOf(String str) {
        return (CouponOrder) Enum.valueOf(CouponOrder.class, str);
    }

    public static CouponOrder[] values() {
        return (CouponOrder[]) $VALUES.clone();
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
