package rl;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OrderStatusBusinessModel.kt */
/* loaded from: classes2.dex */
public final class u {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String apiVal;
    public static final u FRONT_DOOR = new u("FRONT_DOOR", 0, "FRONTDOOR");
    public static final u DELIVERY_BOX = new u("DELIVERY_BOX", 1, "DELIVERY_BOX");
    public static final u BICYCLE_BASKET = new u("BICYCLE_BASKET", 2, "BICYCLE_BASKET");
    public static final u METER_BOX = new u("METER_BOX", 3, "METER_BOX");
    public static final u GARAGE = new u("GARAGE", 4, "GARAGE");
    public static final u STORAGE = new u("STORAGE", 5, "STORAGE");
    public static final u RECEPTION = new u("RECEPTION", 6, "RECEPTION");
    public static final u UNDEFINED = new u("UNDEFINED", 7, "");

    /* compiled from: OrderStatusBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ u[] $values() {
        return new u[]{FRONT_DOOR, DELIVERY_BOX, BICYCLE_BASKET, METER_BOX, GARAGE, STORAGE, RECEPTION, UNDEFINED};
    }

    static {
        u[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private u(String str, int i10, String str2) {
        this.apiVal = str2;
    }

    @NotNull
    public static fs.a<u> getEntries() {
        return $ENTRIES;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}
