package com.fastretailing.data.setting.entity;

import androidx.activity.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceSettings.kt */
@Metadata
/* loaded from: classes.dex */
public final class DeviceSettings {

    @NotNull
    private final List<DeliverySegment> deliverySegments;

    @NotNull
    private final String deviceHash;

    public DeviceSettings(@NotNull List<DeliverySegment> deliverySegments, @NotNull String deviceHash) {
        Intrinsics.checkNotNullParameter(deliverySegments, "deliverySegments");
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        this.deliverySegments = deliverySegments;
        this.deviceHash = deviceHash;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeviceSettings copy$default(DeviceSettings deviceSettings, List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = deviceSettings.deliverySegments;
        }
        if ((i10 & 2) != 0) {
            str = deviceSettings.deviceHash;
        }
        return deviceSettings.copy(list, str);
    }

    @NotNull
    public final List<DeliverySegment> component1() {
        return this.deliverySegments;
    }

    @NotNull
    public final String component2() {
        return this.deviceHash;
    }

    @NotNull
    public final DeviceSettings copy(@NotNull List<DeliverySegment> deliverySegments, @NotNull String deviceHash) {
        Intrinsics.checkNotNullParameter(deliverySegments, "deliverySegments");
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        return new DeviceSettings(deliverySegments, deviceHash);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSettings)) {
            return false;
        }
        DeviceSettings deviceSettings = (DeviceSettings) obj;
        if (Intrinsics.a(this.deliverySegments, deviceSettings.deliverySegments) && Intrinsics.a(this.deviceHash, deviceSettings.deviceHash)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<DeliverySegment> getDeliverySegments() {
        return this.deliverySegments;
    }

    @NotNull
    public final String getDeviceHash() {
        return this.deviceHash;
    }

    public int hashCode() {
        return this.deviceHash.hashCode() + (this.deliverySegments.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceSettings(deliverySegments=");
        sb2.append(this.deliverySegments);
        sb2.append(", deviceHash=");
        return b.h(sb2, this.deviceHash, ')');
    }
}
