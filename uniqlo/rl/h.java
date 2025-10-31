package rl;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OrderStatusBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String apiVal;
    public static final h ORDER_ACCEPTANCE = new h("ORDER_ACCEPTANCE", 0, "ORDER_ACCEPTANCE");
    public static final h ORDER_CONFIRMATION = new h("ORDER_CONFIRMATION", 1, "ORDER_CONFIRMATION");
    public static final h ORDER_PENDING = new h("ORDER_PENDING", 2, "ORDER_PENDING");
    public static final h SHIPMENT_ORDER_WAIT = new h("SHIPMENT_ORDER_WAIT", 3, "SHIPMENT_ORDER_WAIT");
    public static final h PROVISIONAL_ORDER = new h("PROVISIONAL_ORDER", 4, "PROVISIONAL_ORDER");
    public static final h PROVISIONAL_ORDER_CANCEL = new h("PROVISIONAL_ORDER_CANCEL", 5, "PROVISIONAL_ORDER_CANCEL");
    public static final h SHIPMENT_ORDER = new h("SHIPMENT_ORDER", 6, "SHIPMENT_ORDER");
    public static final h SHIPMENT_ORDERED = new h("SHIPMENT_ORDERED", 7, "SHIPMENT_ORDERED");
    public static final h SHIPMENT_PENDING = new h("SHIPMENT_PENDING", 8, "SHIPMENT_PENDING");
    public static final h SHIPMENT_CONFIRMED = new h("SHIPMENT_CONFIRMED", 9, "SHIPMENT_CONFIRMED");
    public static final h DELIVERY_COMPLETED = new h("DELIVERY_COMPLETED", 10, "DELIVERY_COMPLETE");
    public static final h ORDER_CANCEL = new h("ORDER_CANCEL", 11, "ORDER_CANCELED");
    public static final h UNDEFINED = new h("UNDEFINED", 12, "");

    /* compiled from: OrderStatusBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ h[] $values() {
        return new h[]{ORDER_ACCEPTANCE, ORDER_CONFIRMATION, ORDER_PENDING, SHIPMENT_ORDER_WAIT, PROVISIONAL_ORDER, PROVISIONAL_ORDER_CANCEL, SHIPMENT_ORDER, SHIPMENT_ORDERED, SHIPMENT_PENDING, SHIPMENT_CONFIRMED, DELIVERY_COMPLETED, ORDER_CANCEL, UNDEFINED};
    }

    static {
        h[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private h(String str, int i10, String str2) {
        this.apiVal = str2;
    }

    @NotNull
    public static fs.a<h> getEntries() {
        return $ENTRIES;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
