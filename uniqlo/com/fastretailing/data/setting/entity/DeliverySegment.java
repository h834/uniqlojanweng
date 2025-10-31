package com.fastretailing.data.setting.entity;

import a0.f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceSettings.kt */
@Metadata
/* loaded from: classes.dex */
public final class DeliverySegment {
    private final int deliverySegmentId;
    private final boolean isEnabled;

    public DeliverySegment(int i10, boolean z10) {
        this.deliverySegmentId = i10;
        this.isEnabled = z10;
    }

    public static /* synthetic */ DeliverySegment copy$default(DeliverySegment deliverySegment, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = deliverySegment.deliverySegmentId;
        }
        if ((i11 & 2) != 0) {
            z10 = deliverySegment.isEnabled;
        }
        return deliverySegment.copy(i10, z10);
    }

    public final int component1() {
        return this.deliverySegmentId;
    }

    public final boolean component2() {
        return this.isEnabled;
    }

    @NotNull
    public final DeliverySegment copy(int i10, boolean z10) {
        return new DeliverySegment(i10, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeliverySegment)) {
            return false;
        }
        DeliverySegment deliverySegment = (DeliverySegment) obj;
        if (this.deliverySegmentId == deliverySegment.deliverySegmentId && this.isEnabled == deliverySegment.isEnabled) {
            return true;
        }
        return false;
    }

    public final int getDeliverySegmentId() {
        return this.deliverySegmentId;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isEnabled) + (Integer.hashCode(this.deliverySegmentId) * 31);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeliverySegment(deliverySegmentId=");
        sb2.append(this.deliverySegmentId);
        sb2.append(", isEnabled=");
        return f.l(sb2, this.isEnabled, ')');
    }
}
