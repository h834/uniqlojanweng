package com.fastretailing.data.collection.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CollectionStockStatus.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionStockStatus {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CollectionStockStatus[] $VALUES;

    @b("1")
    public static final CollectionStockStatus OUT_OF_STOCK = new CollectionStockStatus("OUT_OF_STOCK", 0);

    @b("2")
    public static final CollectionStockStatus LOW_STOCK = new CollectionStockStatus("LOW_STOCK", 1);

    @b("3")
    public static final CollectionStockStatus IN_STOCK = new CollectionStockStatus("IN_STOCK", 2);

    @b("4")
    public static final CollectionStockStatus NG_STORE = new CollectionStockStatus("NG_STORE", 3);

    @b("5")
    public static final CollectionStockStatus NG_PRODUCT = new CollectionStockStatus("NG_PRODUCT", 4);

    @b("99")
    public static final CollectionStockStatus UNKNOWN = new CollectionStockStatus("UNKNOWN", 5);

    private static final /* synthetic */ CollectionStockStatus[] $values() {
        return new CollectionStockStatus[]{OUT_OF_STOCK, LOW_STOCK, IN_STOCK, NG_STORE, NG_PRODUCT, UNKNOWN};
    }

    static {
        CollectionStockStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private CollectionStockStatus(String str, int i10) {
    }

    @NotNull
    public static a<CollectionStockStatus> getEntries() {
        return $ENTRIES;
    }

    public static CollectionStockStatus valueOf(String str) {
        return (CollectionStockStatus) Enum.valueOf(CollectionStockStatus.class, str);
    }

    public static CollectionStockStatus[] values() {
        return (CollectionStockStatus[]) $VALUES.clone();
    }
}
