package com.fastretailing.data.coupon.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponUsedV1.kt */
@Metadata
/* loaded from: classes.dex */
public class CouponUsedV1 {

    @b("consumedAt")
    private final Long consumedAt;

    @b("environment")
    @NotNull
    private final CouponEnvironment environment;

    @b("locationId")
    private final String locationId;

    @b("locationName")
    private final String locationName;

    @b("posId")
    private final String posId;

    @b("storeId")
    private final String storeId;

    @b("transactionId")
    private final String transactionId;

    public CouponUsedV1(@NotNull CouponEnvironment environment, Long l10, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.environment = environment;
        this.consumedAt = l10;
        this.locationId = str;
        this.locationName = str2;
        this.posId = str3;
        this.storeId = str4;
        this.transactionId = str5;
    }

    public final Long getConsumedAt() {
        return this.consumedAt;
    }

    @NotNull
    public final CouponEnvironment getEnvironment() {
        return this.environment;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final String getLocationName() {
        return this.locationName;
    }

    public final String getPosId() {
        return this.posId;
    }

    public final String getStoreId() {
        return this.storeId;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }
}
