package gk;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InventoryStockStatus.kt */
/* loaded from: classes2.dex */
public final class r {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ r[] $VALUES;

    @NotNull
    public static final a Companion;
    private final boolean isAvailable;
    private final boolean isPreOrder;
    private final int rawValue;
    private final int stockTextResId;
    public static final r OUT_OF_STOCK = new r("OUT_OF_STOCK", 0, 1, false, R.string.text_outofstock, false);
    public static final r LOW_STOCK = new r("LOW_STOCK", 1, 2, true, R.string.text_lowstock, false);
    public static final r IN_STOCK = new r("IN_STOCK", 2, 3, true, R.string.text_instock, false);
    public static final r BACK_ORDER_MAY_TRANSIT = new r("BACK_ORDER_MAY_TRANSIT", 3, 4, true, R.string.text_back_order_may_happen, false);
    public static final r BACK_ORDER_WILL_TRANSIT = new r("BACK_ORDER_WILL_TRANSIT", 4, 5, true, R.string.text_back_order_will_happen, false);
    public static final r PRE_ORDER = new r("PRE_ORDER", 5, 6, true, R.string.ng_product, true);
    public static final r UNKNOWN = new r("UNKNOWN", 6, 99, false, R.string.text_product_not_carried, false);

    /* compiled from: InventoryStockStatus.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ r[] $values() {
        return new r[]{OUT_OF_STOCK, LOW_STOCK, IN_STOCK, BACK_ORDER_MAY_TRANSIT, BACK_ORDER_WILL_TRANSIT, PRE_ORDER, UNKNOWN};
    }

    static {
        r[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private r(String str, int i10, int i11, boolean z10, int i12, boolean z11) {
        this.rawValue = i11;
        this.isAvailable = z10;
        this.stockTextResId = i12;
        this.isPreOrder = z11;
    }

    @NotNull
    public static fs.a<r> getEntries() {
        return $ENTRIES;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }

    public final int getRawValue() {
        return this.rawValue;
    }

    public final int getStockTextResId() {
        return this.stockTextResId;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isPreOrder() {
        return this.isPreOrder;
    }
}
