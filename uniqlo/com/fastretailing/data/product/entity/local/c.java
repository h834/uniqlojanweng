package com.fastretailing.data.product.entity.local;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductCache.kt */
/* loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c DiscountFlagColor = new c("DiscountFlagColor", 0, "discountFlagColor");
    public static final c NormalFlagColor = new c("NormalFlagColor", 1, "normalFlagColor");

    @NotNull
    private final String color;

    private static final /* synthetic */ c[] $values() {
        return new c[]{DiscountFlagColor, NormalFlagColor};
    }

    static {
        c[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private c(String str, int i10, String str2) {
        this.color = str2;
    }

    @NotNull
    public static fs.a<c> getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }
}
