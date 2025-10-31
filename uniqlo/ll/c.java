package ll;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MessageBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;

    @NotNull
    private final String deliveryIdType;
    public static final c TIMER = new c("TIMER", 0, "1");
    public static final c IMMEDIATE = new c("IMMEDIATE", 1, "2");
    public static final c ORDER_STATUS = new c("ORDER_STATUS", 2, "4");

    private static final /* synthetic */ c[] $values() {
        return new c[]{TIMER, IMMEDIATE, ORDER_STATUS};
    }

    static {
        c[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private c(String str, int i10, String str2) {
        this.deliveryIdType = str2;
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
    public final String getDeliveryIdType() {
        return this.deliveryIdType;
    }
}
