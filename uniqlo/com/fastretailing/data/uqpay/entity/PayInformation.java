package com.fastretailing.data.uqpay.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PayInformation.kt */
@Metadata
/* loaded from: classes.dex */
public final class PayInformation {

    @b("defaultPaymentMethod")
    @NotNull
    private final String defaultPaymentMethod;

    @b("defaultPaymentMethodCode")
    @NotNull
    private final String defaultPaymentMethodCode;

    @b("deviceId")
    @NotNull
    private final String deviceId;

    @b("paymentMethodId")
    @NotNull
    private final String paymentMethodId;

    @b("uqPayUserType")
    @NotNull
    private final String uqPayUserTYpe;

    public PayInformation(@NotNull String uqPayUserTYpe, @NotNull String deviceId, @NotNull String defaultPaymentMethodCode, @NotNull String defaultPaymentMethod, @NotNull String paymentMethodId) {
        Intrinsics.checkNotNullParameter(uqPayUserTYpe, "uqPayUserTYpe");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(defaultPaymentMethodCode, "defaultPaymentMethodCode");
        Intrinsics.checkNotNullParameter(defaultPaymentMethod, "defaultPaymentMethod");
        Intrinsics.checkNotNullParameter(paymentMethodId, "paymentMethodId");
        this.uqPayUserTYpe = uqPayUserTYpe;
        this.deviceId = deviceId;
        this.defaultPaymentMethodCode = defaultPaymentMethodCode;
        this.defaultPaymentMethod = defaultPaymentMethod;
        this.paymentMethodId = paymentMethodId;
    }

    public static /* synthetic */ PayInformation copy$default(PayInformation payInformation, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = payInformation.uqPayUserTYpe;
        }
        if ((i10 & 2) != 0) {
            str2 = payInformation.deviceId;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = payInformation.defaultPaymentMethodCode;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = payInformation.defaultPaymentMethod;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = payInformation.paymentMethodId;
        }
        return payInformation.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.uqPayUserTYpe;
    }

    @NotNull
    public final String component2() {
        return this.deviceId;
    }

    @NotNull
    public final String component3() {
        return this.defaultPaymentMethodCode;
    }

    @NotNull
    public final String component4() {
        return this.defaultPaymentMethod;
    }

    @NotNull
    public final String component5() {
        return this.paymentMethodId;
    }

    @NotNull
    public final PayInformation copy(@NotNull String uqPayUserTYpe, @NotNull String deviceId, @NotNull String defaultPaymentMethodCode, @NotNull String defaultPaymentMethod, @NotNull String paymentMethodId) {
        Intrinsics.checkNotNullParameter(uqPayUserTYpe, "uqPayUserTYpe");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(defaultPaymentMethodCode, "defaultPaymentMethodCode");
        Intrinsics.checkNotNullParameter(defaultPaymentMethod, "defaultPaymentMethod");
        Intrinsics.checkNotNullParameter(paymentMethodId, "paymentMethodId");
        return new PayInformation(uqPayUserTYpe, deviceId, defaultPaymentMethodCode, defaultPaymentMethod, paymentMethodId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayInformation)) {
            return false;
        }
        PayInformation payInformation = (PayInformation) obj;
        if (Intrinsics.a(this.uqPayUserTYpe, payInformation.uqPayUserTYpe) && Intrinsics.a(this.deviceId, payInformation.deviceId) && Intrinsics.a(this.defaultPaymentMethodCode, payInformation.defaultPaymentMethodCode) && Intrinsics.a(this.defaultPaymentMethod, payInformation.defaultPaymentMethod) && Intrinsics.a(this.paymentMethodId, payInformation.paymentMethodId)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getDefaultPaymentMethod() {
        return this.defaultPaymentMethod;
    }

    @NotNull
    public final String getDefaultPaymentMethodCode() {
        return this.defaultPaymentMethodCode;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final String getPaymentMethodId() {
        return this.paymentMethodId;
    }

    @NotNull
    public final String getUqPayUserTYpe() {
        return this.uqPayUserTYpe;
    }

    public int hashCode() {
        return this.paymentMethodId.hashCode() + a.d(this.defaultPaymentMethod, a.d(this.defaultPaymentMethodCode, a.d(this.deviceId, this.uqPayUserTYpe.hashCode() * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PayInformation(uqPayUserTYpe=");
        sb2.append(this.uqPayUserTYpe);
        sb2.append(", deviceId=");
        sb2.append(this.deviceId);
        sb2.append(", defaultPaymentMethodCode=");
        sb2.append(this.defaultPaymentMethodCode);
        sb2.append(", defaultPaymentMethod=");
        sb2.append(this.defaultPaymentMethod);
        sb2.append(", paymentMethodId=");
        return androidx.activity.b.h(sb2, this.paymentMethodId, ')');
    }
}
