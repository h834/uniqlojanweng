package com.fastretailing.data.coupon.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CouponEnvironment.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponEnvironment {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CouponEnvironment[] $VALUES;

    @NotNull
    public static final Companion Companion;

    @b("ec")
    public static final CouponEnvironment EC = new CouponEnvironment("EC", 0, "ec");

    @b("store")
    public static final CouponEnvironment STORE = new CouponEnvironment("STORE", 1, "store");

    @NotNull
    private final String value;

    /* compiled from: CouponEnvironment.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CouponEnvironment of(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            for (CouponEnvironment couponEnvironment : CouponEnvironment.values()) {
                if (Intrinsics.a(couponEnvironment.getValue(), value)) {
                    return couponEnvironment;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ CouponEnvironment[] $values() {
        return new CouponEnvironment[]{EC, STORE};
    }

    static {
        CouponEnvironment[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new Companion(null);
    }

    private CouponEnvironment(String str, int i10, String str2) {
        this.value = str2;
    }

    @NotNull
    public static a<CouponEnvironment> getEntries() {
        return $ENTRIES;
    }

    public static CouponEnvironment valueOf(String str) {
        return (CouponEnvironment) Enum.valueOf(CouponEnvironment.class, str);
    }

    public static CouponEnvironment[] values() {
        return (CouponEnvironment[]) $VALUES.clone();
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
