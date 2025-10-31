package com.fastretailing.data.message.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MessageDeliveryIdType.kt */
@Metadata
/* loaded from: classes.dex */
public final class MessageDeliveryIdType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ MessageDeliveryIdType[] $VALUES;

    @b("1")
    public static final MessageDeliveryIdType TIMER = new MessageDeliveryIdType("TIMER", 0);

    @b("2")
    public static final MessageDeliveryIdType IMMEDIATE = new MessageDeliveryIdType("IMMEDIATE", 1);

    @b("4")
    public static final MessageDeliveryIdType ORDER_STATUS = new MessageDeliveryIdType("ORDER_STATUS", 2);

    private static final /* synthetic */ MessageDeliveryIdType[] $values() {
        return new MessageDeliveryIdType[]{TIMER, IMMEDIATE, ORDER_STATUS};
    }

    static {
        MessageDeliveryIdType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private MessageDeliveryIdType(String str, int i10) {
    }

    @NotNull
    public static a<MessageDeliveryIdType> getEntries() {
        return $ENTRIES;
    }

    public static MessageDeliveryIdType valueOf(String str) {
        return (MessageDeliveryIdType) Enum.valueOf(MessageDeliveryIdType.class, str);
    }

    public static MessageDeliveryIdType[] values() {
        return (MessageDeliveryIdType[]) $VALUES.clone();
    }
}
