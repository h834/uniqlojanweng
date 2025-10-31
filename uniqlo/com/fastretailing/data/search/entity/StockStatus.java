package com.fastretailing.data.search.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchStoreItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class StockStatus {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ StockStatus[] $VALUES;

    @NotNull
    public static final Companion Companion;
    private final int rawValue;

    @b(alternate = {"OUT_OF_STOCK", "STOCK_OUT"}, value = "1")
    public static final StockStatus OUT_OF_STOCK = new StockStatus("OUT_OF_STOCK", 0, 1);

    @b(alternate = {"LOW_STOCK"}, value = "2")
    public static final StockStatus LOW_STOCK = new StockStatus("LOW_STOCK", 1, 2);

    @b(alternate = {"IN_STOCK"}, value = "3")
    public static final StockStatus IN_STOCK = new StockStatus("IN_STOCK", 2, 3);

    @b(alternate = {"NG_STORE"}, value = "4")
    public static final StockStatus NG_STORE = new StockStatus("NG_STORE", 3, 4);

    @b(alternate = {"NG_PRODUCT"}, value = "5")
    public static final StockStatus NG_PRODUCT = new StockStatus("NG_PRODUCT", 4, 5);

    @b(alternate = {"STORE_INVENTORY_NOT_CARRIED"}, value = "6")
    public static final StockStatus NOT_CARRIED = new StockStatus("NOT_CARRIED", 5, 6);

    @b(alternate = {"STORE_INVENTORY_NOT_AVAILABLE"}, value = "7")
    public static final StockStatus NOT_AVAILABLE = new StockStatus("NOT_AVAILABLE", 6, 7);

    @b("8")
    public static final StockStatus ONLINE_LIMITED = new StockStatus("ONLINE_LIMITED", 7, 8);

    @b(alternate = {"NONE", "ERROR"}, value = "99")
    public static final StockStatus UNKNOWN = new StockStatus("UNKNOWN", 8, 99);

    /* compiled from: SearchStoreItem.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StockStatus getByValue(int i10) {
            for (StockStatus stockStatus : StockStatus.values()) {
                if (stockStatus.getRawValue() == i10) {
                    return stockStatus;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ StockStatus[] $values() {
        return new StockStatus[]{OUT_OF_STOCK, LOW_STOCK, IN_STOCK, NG_STORE, NG_PRODUCT, NOT_CARRIED, NOT_AVAILABLE, ONLINE_LIMITED, UNKNOWN};
    }

    static {
        StockStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new Companion(null);
    }

    private StockStatus(String str, int i10, int i11) {
        this.rawValue = i11;
    }

    @NotNull
    public static a<StockStatus> getEntries() {
        return $ENTRIES;
    }

    public static StockStatus valueOf(String str) {
        return (StockStatus) Enum.valueOf(StockStatus.class, str);
    }

    public static StockStatus[] values() {
        return (StockStatus[]) $VALUES.clone();
    }

    public final int getRawValue() {
        return this.rawValue;
    }
}
