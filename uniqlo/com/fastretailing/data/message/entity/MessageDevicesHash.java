package com.fastretailing.data.message.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageDevicesHash.kt */
@Metadata
/* loaded from: classes.dex */
public final class MessageDevicesHash {

    @b("devicesHash")
    @NotNull
    private final String devicesHash;

    @b("messageId")
    @NotNull
    private final String messageId;

    public MessageDevicesHash(@NotNull String devicesHash, @NotNull String messageId) {
        Intrinsics.checkNotNullParameter(devicesHash, "devicesHash");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.devicesHash = devicesHash;
        this.messageId = messageId;
    }

    public static /* synthetic */ MessageDevicesHash copy$default(MessageDevicesHash messageDevicesHash, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = messageDevicesHash.devicesHash;
        }
        if ((i10 & 2) != 0) {
            str2 = messageDevicesHash.messageId;
        }
        return messageDevicesHash.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.devicesHash;
    }

    @NotNull
    public final String component2() {
        return this.messageId;
    }

    @NotNull
    public final MessageDevicesHash copy(@NotNull String devicesHash, @NotNull String messageId) {
        Intrinsics.checkNotNullParameter(devicesHash, "devicesHash");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        return new MessageDevicesHash(devicesHash, messageId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageDevicesHash)) {
            return false;
        }
        MessageDevicesHash messageDevicesHash = (MessageDevicesHash) obj;
        if (Intrinsics.a(this.devicesHash, messageDevicesHash.devicesHash) && Intrinsics.a(this.messageId, messageDevicesHash.messageId)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getDevicesHash() {
        return this.devicesHash;
    }

    @NotNull
    public final String getMessageId() {
        return this.messageId;
    }

    public int hashCode() {
        return this.messageId.hashCode() + (this.devicesHash.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("MessageDevicesHash(devicesHash=");
        sb2.append(this.devicesHash);
        sb2.append(", messageId=");
        return androidx.activity.b.h(sb2, this.messageId, ')');
    }
}
