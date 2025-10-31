package com.fastretailing.data.inventory.entity;

import fs.a;
import io.objectbox.converter.PropertyConverter;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InventoryStockStatus.kt */
@Metadata
/* loaded from: classes.dex */
public final class InventoryStockStatus {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ InventoryStockStatus[] $VALUES;

    @NotNull
    public static final Companion Companion;
    private final int rawValue;

    @b("1")
    public static final InventoryStockStatus OUT_OF_STOCK = new InventoryStockStatus("OUT_OF_STOCK", 0, 1);

    @b("2")
    public static final InventoryStockStatus LOW_STOCK = new InventoryStockStatus("LOW_STOCK", 1, 2);

    @b("3")
    public static final InventoryStockStatus IN_STOCK = new InventoryStockStatus("IN_STOCK", 2, 3);

    @b("4")
    public static final InventoryStockStatus BACK_ORDER_MAY_TRANSIT = new InventoryStockStatus("BACK_ORDER_MAY_TRANSIT", 3, 4);

    @b("5")
    public static final InventoryStockStatus BACK_ORDER_WILL_TRANSIT = new InventoryStockStatus("BACK_ORDER_WILL_TRANSIT", 4, 5);

    @b("6")
    public static final InventoryStockStatus PRE_ORDER = new InventoryStockStatus("PRE_ORDER", 5, 6);

    /* compiled from: InventoryStockStatus.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InventoryStockStatus getByValue(Integer num) {
            boolean z10;
            if (num == null) {
                return null;
            }
            for (InventoryStockStatus inventoryStockStatus : InventoryStockStatus.values()) {
                if (inventoryStockStatus.getRawValue() == num.intValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return inventoryStockStatus;
                }
            }
            return null;
        }
    }

    /* compiled from: InventoryStockStatus.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Converter implements PropertyConverter<InventoryStockStatus, Integer> {
        @Override // io.objectbox.converter.PropertyConverter
        public Integer convertToDatabaseValue(InventoryStockStatus inventoryStockStatus) {
            if (inventoryStockStatus == null) {
                return null;
            }
            return Integer.valueOf(inventoryStockStatus.getRawValue());
        }

        @Override // io.objectbox.converter.PropertyConverter
        public InventoryStockStatus convertToEntityProperty(Integer num) {
            return InventoryStockStatus.Companion.getByValue(num);
        }
    }

    private static final /* synthetic */ InventoryStockStatus[] $values() {
        return new InventoryStockStatus[]{OUT_OF_STOCK, LOW_STOCK, IN_STOCK, BACK_ORDER_MAY_TRANSIT, BACK_ORDER_WILL_TRANSIT, PRE_ORDER};
    }

    static {
        InventoryStockStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new Companion(null);
    }

    private InventoryStockStatus(String str, int i10, int i11) {
        this.rawValue = i11;
    }

    @NotNull
    public static a<InventoryStockStatus> getEntries() {
        return $ENTRIES;
    }

    public static InventoryStockStatus valueOf(String str) {
        return (InventoryStockStatus) Enum.valueOf(InventoryStockStatus.class, str);
    }

    public static InventoryStockStatus[] values() {
        return (InventoryStockStatus[]) $VALUES.clone();
    }

    public final int getRawValue() {
        return this.rawValue;
    }
}
