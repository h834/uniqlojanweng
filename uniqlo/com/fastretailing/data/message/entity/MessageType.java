package com.fastretailing.data.message.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MessageType.kt */
@Metadata
/* loaded from: classes.dex */
public final class MessageType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ MessageType[] $VALUES;

    @b("1")
    public static final MessageType DELIVERY = new MessageType("DELIVERY", 0);

    @b("2")
    public static final MessageType MEMBERSHIP = new MessageType("MEMBERSHIP", 1);

    @b("3")
    public static final MessageType PURCHASE = new MessageType("PURCHASE", 2);

    @b("4")
    public static final MessageType EVENT = new MessageType("EVENT", 3);

    @b("5")
    public static final MessageType RECOMMEND = new MessageType("RECOMMEND", 4);

    private static final /* synthetic */ MessageType[] $values() {
        return new MessageType[]{DELIVERY, MEMBERSHIP, PURCHASE, EVENT, RECOMMEND};
    }

    static {
        MessageType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private MessageType(String str, int i10) {
    }

    @NotNull
    public static a<MessageType> getEntries() {
        return $ENTRIES;
    }

    public static MessageType valueOf(String str) {
        return (MessageType) Enum.valueOf(MessageType.class, str);
    }

    public static MessageType[] values() {
        return (MessageType[]) $VALUES.clone();
    }
}
