package com.fastretailing.data.message.entity;

import a0.a;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class MessageResult {

    @b("items")
    private final List<MessageItem> items;

    @b("lastMessageId")
    @NotNull
    private final String lastMessageId;

    @b("lastTimestamp")
    private final int lastTimestamp;

    public MessageResult(int i10, @NotNull String lastMessageId, List<MessageItem> list) {
        Intrinsics.checkNotNullParameter(lastMessageId, "lastMessageId");
        this.lastTimestamp = i10;
        this.lastMessageId = lastMessageId;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MessageResult copy$default(MessageResult messageResult, int i10, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = messageResult.lastTimestamp;
        }
        if ((i11 & 2) != 0) {
            str = messageResult.lastMessageId;
        }
        if ((i11 & 4) != 0) {
            list = messageResult.items;
        }
        return messageResult.copy(i10, str, list);
    }

    public final int component1() {
        return this.lastTimestamp;
    }

    @NotNull
    public final String component2() {
        return this.lastMessageId;
    }

    public final List<MessageItem> component3() {
        return this.items;
    }

    @NotNull
    public final MessageResult copy(int i10, @NotNull String lastMessageId, List<MessageItem> list) {
        Intrinsics.checkNotNullParameter(lastMessageId, "lastMessageId");
        return new MessageResult(i10, lastMessageId, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageResult)) {
            return false;
        }
        MessageResult messageResult = (MessageResult) obj;
        if (this.lastTimestamp == messageResult.lastTimestamp && Intrinsics.a(this.lastMessageId, messageResult.lastMessageId) && Intrinsics.a(this.items, messageResult.items)) {
            return true;
        }
        return false;
    }

    public final List<MessageItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getLastMessageId() {
        return this.lastMessageId;
    }

    public final int getLastTimestamp() {
        return this.lastTimestamp;
    }

    public int hashCode() {
        int hashCode;
        int d5 = a.d(this.lastMessageId, Integer.hashCode(this.lastTimestamp) * 31, 31);
        List<MessageItem> list = this.items;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return d5 + hashCode;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("MessageResult(lastTimestamp=");
        sb2.append(this.lastTimestamp);
        sb2.append(", lastMessageId=");
        sb2.append(this.lastMessageId);
        sb2.append(", items=");
        return x.j(sb2, this.items, ')');
    }

    public MessageResult() {
        this(0, "", null);
    }
}
