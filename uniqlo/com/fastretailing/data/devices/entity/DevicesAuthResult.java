package com.fastretailing.data.devices.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DevicesAuthResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class DevicesAuthResult {

    @b("channelUID")
    private final String channelUID;

    @b(alternate = {"memberId"}, value = "guestMemberId")
    @NotNull
    private final String memberId;

    @b("sub")
    private final String sub;

    public DevicesAuthResult(@NotNull String memberId, String str, String str2) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        this.memberId = memberId;
        this.sub = str;
        this.channelUID = str2;
    }

    public static /* synthetic */ DevicesAuthResult copy$default(DevicesAuthResult devicesAuthResult, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = devicesAuthResult.memberId;
        }
        if ((i10 & 2) != 0) {
            str2 = devicesAuthResult.sub;
        }
        if ((i10 & 4) != 0) {
            str3 = devicesAuthResult.channelUID;
        }
        return devicesAuthResult.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.memberId;
    }

    public final String component2() {
        return this.sub;
    }

    public final String component3() {
        return this.channelUID;
    }

    @NotNull
    public final DevicesAuthResult copy(@NotNull String memberId, String str, String str2) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        return new DevicesAuthResult(memberId, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DevicesAuthResult)) {
            return false;
        }
        DevicesAuthResult devicesAuthResult = (DevicesAuthResult) obj;
        if (Intrinsics.a(this.memberId, devicesAuthResult.memberId) && Intrinsics.a(this.sub, devicesAuthResult.sub) && Intrinsics.a(this.channelUID, devicesAuthResult.channelUID)) {
            return true;
        }
        return false;
    }

    public final String getChannelUID() {
        return this.channelUID;
    }

    @NotNull
    public final String getMemberId() {
        return this.memberId;
    }

    public final String getSub() {
        return this.sub;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.memberId.hashCode() * 31;
        String str = this.sub;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        String str2 = this.channelUID;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DevicesAuthResult(memberId=");
        sb2.append(this.memberId);
        sb2.append(", sub=");
        sb2.append(this.sub);
        sb2.append(", channelUID=");
        return androidx.activity.b.h(sb2, this.channelUID, ')');
    }
}
