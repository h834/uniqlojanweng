package com.fastretailing.data.product.entity;

import fs.a;
import fs.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductSku.kt */
@Metadata
/* loaded from: classes.dex */
public final class LimitedPurchaseDescriptionKind {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ LimitedPurchaseDescriptionKind[] $VALUES;
    public static final LimitedPurchaseDescriptionKind Product = new LimitedPurchaseDescriptionKind("Product", 0);
    public static final LimitedPurchaseDescriptionKind ProductColor = new LimitedPurchaseDescriptionKind("ProductColor", 1);
    public static final LimitedPurchaseDescriptionKind Color = new LimitedPurchaseDescriptionKind("Color", 2);

    private static final /* synthetic */ LimitedPurchaseDescriptionKind[] $values() {
        return new LimitedPurchaseDescriptionKind[]{Product, ProductColor, Color};
    }

    static {
        LimitedPurchaseDescriptionKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
    }

    private LimitedPurchaseDescriptionKind(String str, int i10) {
    }

    @NotNull
    public static a<LimitedPurchaseDescriptionKind> getEntries() {
        return $ENTRIES;
    }

    public static LimitedPurchaseDescriptionKind valueOf(String str) {
        return (LimitedPurchaseDescriptionKind) Enum.valueOf(LimitedPurchaseDescriptionKind.class, str);
    }

    public static LimitedPurchaseDescriptionKind[] values() {
        return (LimitedPurchaseDescriptionKind[]) $VALUES.clone();
    }
}
