package w7;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: QueueItApiEndpoint.kt */
/* loaded from: classes.dex */
public final class a0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a0[] $VALUES;
    public static final a0 PRODUCT_DETAILS = new a0("PRODUCT_DETAILS", 0);
    public static final a0 ADD_TO_CART = new a0("ADD_TO_CART", 1);

    private static final /* synthetic */ a0[] $values() {
        return new a0[]{PRODUCT_DETAILS, ADD_TO_CART};
    }

    static {
        a0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private a0(String str, int i10) {
    }

    @NotNull
    public static fs.a<a0> getEntries() {
        return $ENTRIES;
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) $VALUES.clone();
    }
}
