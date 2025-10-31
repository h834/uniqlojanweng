package ll;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MessageBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String label;
    private final int position;
    private final int value;
    public static final e WHATS_NEW = new e("WHATS_NEW", 0, 1, 1, "tab_whats_new");
    public static final e FOR_YOU = new e("FOR_YOU", 1, 2, 0, "tab_for_you");
    public static final e ORDER_STATUS = new e("ORDER_STATUS", 2, 3, 2, "order_status");

    /* compiled from: MessageBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ e[] $values() {
        return new e[]{WHATS_NEW, FOR_YOU, ORDER_STATUS};
    }

    static {
        e[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private e(String str, int i10, int i11, int i12, String str2) {
        this.value = i11;
        this.position = i12;
        this.label = str2;
    }

    @NotNull
    public static fs.a<e> getEntries() {
        return $ENTRIES;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getValue() {
        return this.value;
    }
}
