package com.fastretailing.data.cms.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsInfoContentSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class PriceSizeType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ PriceSizeType[] $VALUES;

    @b("large")
    public static final PriceSizeType LARGE = new PriceSizeType("LARGE", 0);

    @b("small")
    public static final PriceSizeType SMALL = new PriceSizeType("SMALL", 1);

    private static final /* synthetic */ PriceSizeType[] $values() {
        return new PriceSizeType[]{LARGE, SMALL};
    }

    static {
        PriceSizeType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private PriceSizeType(String str, int i10) {
    }

    @NotNull
    public static a<PriceSizeType> getEntries() {
        return $ENTRIES;
    }

    public static PriceSizeType valueOf(String str) {
        return (PriceSizeType) Enum.valueOf(PriceSizeType.class, str);
    }

    public static PriceSizeType[] values() {
        return (PriceSizeType[]) $VALUES.clone();
    }
}
