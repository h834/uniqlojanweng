package po;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ParentType.kt */
/* loaded from: classes2.dex */
public final class f implements Serializable {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final f HOME = new f("HOME", 0, "home");
    public static final f SEARCH_TAB = new f("SEARCH_TAB", 1, "search_tab");

    @NotNull
    private final String key;

    private static final /* synthetic */ f[] $values() {
        return new f[]{HOME, SEARCH_TAB};
    }

    static {
        f[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private f(String str, int i10, String str2) {
        this.key = str2;
    }

    @NotNull
    public static fs.a<f> getEntries() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
