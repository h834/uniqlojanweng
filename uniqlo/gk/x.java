package gk;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StockStatus.kt */
/* loaded from: classes2.dex */
public final class x {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ x[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final x EMPTY;
    public static final x IN_STOCK;
    public static final x LOW_STOCK;
    public static final x NG_PRODUCT;
    public static final x NG_STORE;
    public static final x NOT_AVAILABLE;
    public static final x NOT_CARRIED;
    public static final x ONLINE_LIMITED;
    public static final x OUT_OF_STOCK;
    public static final x TEMPORARY_DATA;
    public static final x UNKNOWN;
    private final boolean isAvailable;
    private final int rawValue;
    private final Integer stockImageResId;
    private final Integer stockTextResId;

    /* compiled from: StockStatus.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static x a(Integer num) {
            x xVar;
            boolean z10;
            x[] values = x.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    xVar = values[i10];
                    int rawValue = xVar.getRawValue();
                    if (num != null && rawValue == num.intValue()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    i10++;
                } else {
                    xVar = null;
                    break;
                }
            }
            if (xVar == null) {
                return x.UNKNOWN;
            }
            return xVar;
        }
    }

    private static final /* synthetic */ x[] $values() {
        return new x[]{OUT_OF_STOCK, LOW_STOCK, IN_STOCK, NG_STORE, NG_PRODUCT, NOT_CARRIED, NOT_AVAILABLE, ONLINE_LIMITED, TEMPORARY_DATA, EMPTY, UNKNOWN};
    }

    static {
        Integer valueOf = Integer.valueOf(R.string.text_store_inventory_status_unavailable_in_store);
        Integer valueOf2 = Integer.valueOf(R.drawable.icn_inventory_outofstock);
        OUT_OF_STOCK = new x("OUT_OF_STOCK", 0, 1, false, valueOf, valueOf2);
        LOW_STOCK = new x("LOW_STOCK", 1, 2, true, Integer.valueOf(R.string.text_store_inventory_status_low_stock), Integer.valueOf(R.drawable.icn_inventory_few));
        IN_STOCK = new x("IN_STOCK", 2, 3, true, Integer.valueOf(R.string.text_available), Integer.valueOf(R.drawable.ic_storeinventory_available_japan));
        NG_STORE = new x("NG_STORE", 3, 4, false, valueOf, valueOf2);
        x xVar = new x("NG_PRODUCT", 4, 5, false, valueOf, valueOf2);
        NG_PRODUCT = xVar;
        Integer valueOf3 = Integer.valueOf(R.string.text_store_inventory_status_product_currently_unavailable_in_store);
        Integer valueOf4 = Integer.valueOf(R.drawable.ic_storeinventory_unavailable);
        NOT_CARRIED = new x("NOT_CARRIED", 5, 6, false, valueOf3, valueOf4);
        NOT_AVAILABLE = new x("NOT_AVAILABLE", 6, 7, false, Integer.valueOf(R.string.text_store_inventory_status_product_online_limited), valueOf4);
        ONLINE_LIMITED = new x("ONLINE_LIMITED", 7, 8, false, valueOf, valueOf4);
        TEMPORARY_DATA = new x("TEMPORARY_DATA", 8, 97, xVar.isAvailable, xVar.stockTextResId, xVar.stockImageResId);
        EMPTY = new x("EMPTY", 9, 98, false, null, null);
        UNKNOWN = new x("UNKNOWN", 10, 99, false, Integer.valueOf(R.string.text_error_failed_get_product_inventory), Integer.valueOf(R.drawable.icn_inventory_none));
        x[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private x(String str, int i10, int i11, boolean z10, Integer num, Integer num2) {
        this.rawValue = i11;
        this.isAvailable = z10;
        this.stockTextResId = num;
        this.stockImageResId = num2;
    }

    @NotNull
    public static fs.a<x> getEntries() {
        return $ENTRIES;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) $VALUES.clone();
    }

    public final int getRawValue() {
        return this.rawValue;
    }

    public final Integer getStockImageResId() {
        return this.stockImageResId;
    }

    public final Integer getStockTextResId() {
        return this.stockTextResId;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }
}
