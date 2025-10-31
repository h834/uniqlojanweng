package y8;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StoreSelectionLocal.kt */
/* loaded from: classes.dex */
public final class d {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d USER_SELECTED = new d("USER_SELECTED", 0);
    public static final d APP_RECOMMENDED = new d("APP_RECOMMENDED", 1);

    private static final /* synthetic */ d[] $values() {
        return new d[]{USER_SELECTED, APP_RECOMMENDED};
    }

    static {
        d[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private d(String str, int i10) {
    }

    @NotNull
    public static fs.a<d> getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
