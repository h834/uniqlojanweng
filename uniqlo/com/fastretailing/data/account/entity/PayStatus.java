package com.fastretailing.data.account.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AccountLinkageWithPayInfoResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class PayStatus {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ PayStatus[] $VALUES;

    @NotNull
    private final String text;

    @b("enable")
    public static final PayStatus ENABLE = new PayStatus("ENABLE", 0, "enable");

    @b("unregistered")
    public static final PayStatus UNREGISTERED = new PayStatus("UNREGISTERED", 1, "unregistered");

    @b("blocked")
    public static final PayStatus BLOCKED = new PayStatus("BLOCKED", 2, "blocked");

    private static final /* synthetic */ PayStatus[] $values() {
        return new PayStatus[]{ENABLE, UNREGISTERED, BLOCKED};
    }

    static {
        PayStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private PayStatus(String str, int i10, String str2) {
        this.text = str2;
    }

    @NotNull
    public static a<PayStatus> getEntries() {
        return $ENTRIES;
    }

    public static PayStatus valueOf(String str) {
        return (PayStatus) Enum.valueOf(PayStatus.class, str);
    }

    public static PayStatus[] values() {
        return (PayStatus[]) $VALUES.clone();
    }

    @NotNull
    public final String getText() {
        return this.text;
    }
}
