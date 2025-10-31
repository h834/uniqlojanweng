package com.fastretailing.data.message.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Message.kt */
@Metadata
/* loaded from: classes.dex */
public final class Message {

    @b("result")
    @NotNull
    private final MessageResult result;

    @b("status")
    @NotNull
    private final String status;

    public Message(@NotNull String status, @NotNull MessageResult result) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        this.status = status;
        this.result = result;
    }

    public static /* synthetic */ Message copy$default(Message message, String str, MessageResult messageResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = message.status;
        }
        if ((i10 & 2) != 0) {
            messageResult = message.result;
        }
        return message.copy(str, messageResult);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @NotNull
    public final MessageResult component2() {
        return this.result;
    }

    @NotNull
    public final Message copy(@NotNull String status, @NotNull MessageResult result) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        return new Message(status, result);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Message)) {
            return false;
        }
        Message message = (Message) obj;
        if (Intrinsics.a(this.status, message.status) && Intrinsics.a(this.result, message.result)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final MessageResult getResult() {
        return this.result;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.result.hashCode() + (this.status.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "Message(status=" + this.status + ", result=" + this.result + ')';
    }
}
