package com.fastretailing.data.message.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageNewDevicesHash.kt */
@Metadata
/* loaded from: classes.dex */
public final class MessageNewDevicesHash {

    @b("deviceHash")
    @NotNull
    private final String devicesHash;

    @b("oldDeviceHash")
    @NotNull
    private final String oldDeviceHash;

    public MessageNewDevicesHash(@NotNull String devicesHash, @NotNull String oldDeviceHash) {
        Intrinsics.checkNotNullParameter(devicesHash, "devicesHash");
        Intrinsics.checkNotNullParameter(oldDeviceHash, "oldDeviceHash");
        this.devicesHash = devicesHash;
        this.oldDeviceHash = oldDeviceHash;
    }

    public static /* synthetic */ MessageNewDevicesHash copy$default(MessageNewDevicesHash messageNewDevicesHash, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = messageNewDevicesHash.devicesHash;
        }
        if ((i10 & 2) != 0) {
            str2 = messageNewDevicesHash.oldDeviceHash;
        }
        return messageNewDevicesHash.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.devicesHash;
    }

    @NotNull
    public final String component2() {
        return this.oldDeviceHash;
    }

    @NotNull
    public final MessageNewDevicesHash copy(@NotNull String devicesHash, @NotNull String oldDeviceHash) {
        Intrinsics.checkNotNullParameter(devicesHash, "devicesHash");
        Intrinsics.checkNotNullParameter(oldDeviceHash, "oldDeviceHash");
        return new MessageNewDevicesHash(devicesHash, oldDeviceHash);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageNewDevicesHash)) {
            return false;
        }
        MessageNewDevicesHash messageNewDevicesHash = (MessageNewDevicesHash) obj;
        if (Intrinsics.a(this.devicesHash, messageNewDevicesHash.devicesHash) && Intrinsics.a(this.oldDeviceHash, messageNewDevicesHash.oldDeviceHash)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getDevicesHash() {
        return this.devicesHash;
    }

    @NotNull
    public final String getOldDeviceHash() {
        return this.oldDeviceHash;
    }

    public int hashCode() {
        return this.oldDeviceHash.hashCode() + (this.devicesHash.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("MessageNewDevicesHash(devicesHash=");
        sb2.append(this.devicesHash);
        sb2.append(", oldDeviceHash=");
        return androidx.activity.b.h(sb2, this.oldDeviceHash, ')');
    }
}
