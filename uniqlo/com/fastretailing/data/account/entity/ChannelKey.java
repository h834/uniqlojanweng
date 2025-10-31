package com.fastretailing.data.account.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChannelKey.kt */
@Metadata
/* loaded from: classes.dex */
public final class ChannelKey {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ChannelKey[] $VALUES;

    @b("gds-jp")
    public static final ChannelKey GDS_JP = new ChannelKey("GDS_JP", 0);

    @b("uqapp-jp")
    public static final ChannelKey UQAPP_JP = new ChannelKey("UQAPP_JP", 1);

    @b("uqdw-us")
    public static final ChannelKey UQDW_US = new ChannelKey("UQDW_US", 2);

    @b("plec-jp")
    public static final ChannelKey PLST = new ChannelKey("PLST", 3);

    private static final /* synthetic */ ChannelKey[] $values() {
        return new ChannelKey[]{GDS_JP, UQAPP_JP, UQDW_US, PLST};
    }

    static {
        ChannelKey[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private ChannelKey(String str, int i10) {
    }

    @NotNull
    public static a<ChannelKey> getEntries() {
        return $ENTRIES;
    }

    public static ChannelKey valueOf(String str) {
        return (ChannelKey) Enum.valueOf(ChannelKey.class, str);
    }

    public static ChannelKey[] values() {
        return (ChannelKey[]) $VALUES.clone();
    }
}
