package rl;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OrderStatusBusinessModel.kt */
/* loaded from: classes2.dex */
public final class s {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String apiVal;
    public static final s BOOKING_AWAIT = new s("BOOKING_AWAIT", 0, "BOOKING_AWAIT");
    public static final s BOOKING_STATED = new s("BOOKING_STATED", 1, "BOOKING_STATED");
    public static final s STORE_INVENTORY_ALLOCATION_NOT_OPERATED = new s("STORE_INVENTORY_ALLOCATION_NOT_OPERATED", 2, "STORE_INVENTORY_ALLOCATION_NOT_OPERATED");
    public static final s STORE_INVENTORY_ALLOCATION_PICKING = new s("STORE_INVENTORY_ALLOCATION_PICKING", 3, "STORE_INVENTORY_ALLOCATION_PICKING");
    public static final s STORE_INVENTORY_ALLOCATION_PICKED = new s("STORE_INVENTORY_ALLOCATION_PICKED", 4, "STORE_INVENTORY_ALLOCATION_PICKED");
    public static final s STORE_INVENTORY_ALLOCATION_BOOKING_UNAVAILABLE = new s("STORE_INVENTORY_ALLOCATION_BOOKING_UNAVAILABLE", 5, "STORE_INVENTORY_ALLOCATION_BOOKING_UNAVAILABLE");
    public static final s STORE_INVENTORY_ALLOCATION_CONFIRMED = new s("STORE_INVENTORY_ALLOCATION_CONFIRMED", 6, "STORE_INVENTORY_ALLOCATION_CONFIRMED");
    public static final s STORE_INVENTORY_ALLOCATION_RETURN = new s("STORE_INVENTORY_ALLOCATION_RETURN", 7, "STORE_INVENTORY_ALLOCATION_RETURN");
    public static final s BOOKING_FAILED = new s("BOOKING_FAILED", 8, "BOOKING_FAILED");
    public static final s BOOKING_COMPLETED = new s("BOOKING_COMPLETED", 9, "BOOKING_COMPLETED");
    public static final s ARRIVE_WAIT = new s("ARRIVE_WAIT", 10, "ARRIVE_WAIT");
    public static final s PARTLY_RECEIVED_COMPLETE = new s("PARTLY_RECEIVED_COMPLETE", 11, "PARTLY_RECEIVED_COMPLETE");
    public static final s RECEIVABLE = new s("RECEIVABLE", 12, "RECEIVABLE");
    public static final s RECEIVED_COMPLETE = new s("RECEIVED_COMPLETE", 13, "RECEIVED_COMPLETE");
    public static final s RETURNING_ITEM_PICKUP = new s("RETURNING_ITEM_PICKUP", 14, "RETURNING_ITEM_PICKUP");
    public static final s RETURNING_ITEM_COMPLETE = new s("RETURNING_ITEM_COMPLETE", 15, "RETURNING_ITEM_COMPLETE");
    public static final s PARTLY_RETURNING_ITEM_PICKUP = new s("PARTLY_RETURNING_ITEM_PICKUP", 16, "PARTLY_RETURNING_ITEM_PICKUP");
    public static final s PARTLY_RETURNING_ITEM_COMPLETE = new s("PARTLY_RETURNING_ITEM_COMPLETE", 17, "PARTLY_RETURNING_ITEM_COMPLETE");
    public static final s NONE = new s("NONE", 18, "NONE");
    public static final s UNDEFINED = new s("UNDEFINED", 19, "");

    /* compiled from: OrderStatusBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ s[] $values() {
        return new s[]{BOOKING_AWAIT, BOOKING_STATED, STORE_INVENTORY_ALLOCATION_NOT_OPERATED, STORE_INVENTORY_ALLOCATION_PICKING, STORE_INVENTORY_ALLOCATION_PICKED, STORE_INVENTORY_ALLOCATION_BOOKING_UNAVAILABLE, STORE_INVENTORY_ALLOCATION_CONFIRMED, STORE_INVENTORY_ALLOCATION_RETURN, BOOKING_FAILED, BOOKING_COMPLETED, ARRIVE_WAIT, PARTLY_RECEIVED_COMPLETE, RECEIVABLE, RECEIVED_COMPLETE, RETURNING_ITEM_PICKUP, RETURNING_ITEM_COMPLETE, PARTLY_RETURNING_ITEM_PICKUP, PARTLY_RETURNING_ITEM_COMPLETE, NONE, UNDEFINED};
    }

    static {
        s[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private s(String str, int i10, String str2) {
        this.apiVal = str2;
    }

    @NotNull
    public static fs.a<s> getEntries() {
        return $ENTRIES;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }
}
