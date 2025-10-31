package com.fastretailing.data.message.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpdateDeviceInfoBody.kt */
@Metadata
/* loaded from: classes.dex */
public final class UpdateDeviceInfoBody {

    @b("deviceHash")
    @NotNull
    private final String deviceHash;

    @b("deviceName")
    @NotNull
    private final String deviceName;

    @b("deviceToken")
    private final String deviceToken;

    public UpdateDeviceInfoBody(@NotNull String deviceHash, @NotNull String deviceName, String str) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.deviceHash = deviceHash;
        this.deviceName = deviceName;
        this.deviceToken = str;
    }

    public static /* synthetic */ UpdateDeviceInfoBody copy$default(UpdateDeviceInfoBody updateDeviceInfoBody, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = updateDeviceInfoBody.deviceHash;
        }
        if ((i10 & 2) != 0) {
            str2 = updateDeviceInfoBody.deviceName;
        }
        if ((i10 & 4) != 0) {
            str3 = updateDeviceInfoBody.deviceToken;
        }
        return updateDeviceInfoBody.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.deviceHash;
    }

    @NotNull
    public final String component2() {
        return this.deviceName;
    }

    public final String component3() {
        return this.deviceToken;
    }

    @NotNull
    public final UpdateDeviceInfoBody copy(@NotNull String deviceHash, @NotNull String deviceName, String str) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        return new UpdateDeviceInfoBody(deviceHash, deviceName, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateDeviceInfoBody)) {
            return false;
        }
        UpdateDeviceInfoBody updateDeviceInfoBody = (UpdateDeviceInfoBody) obj;
        if (Intrinsics.a(this.deviceHash, updateDeviceInfoBody.deviceHash) && Intrinsics.a(this.deviceName, updateDeviceInfoBody.deviceName) && Intrinsics.a(this.deviceToken, updateDeviceInfoBody.deviceToken)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getDeviceHash() {
        return this.deviceHash;
    }

    @NotNull
    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getDeviceToken() {
        return this.deviceToken;
    }

    public int hashCode() {
        int hashCode;
        int d5 = a.d(this.deviceName, this.deviceHash.hashCode() * 31, 31);
        String str = this.deviceToken;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return d5 + hashCode;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("UpdateDeviceInfoBody(deviceHash=");
        sb2.append(this.deviceHash);
        sb2.append(", deviceName=");
        sb2.append(this.deviceName);
        sb2.append(", deviceToken=");
        return androidx.activity.b.h(sb2, this.deviceToken, ')');
    }
}
