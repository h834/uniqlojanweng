package a8;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LoginHashProviderImpl.kt */
/* loaded from: classes.dex */
public final class d0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ d0[] $VALUES;
    public static final d0 ADVERTISING_ID = new d0("ADVERTISING_ID", 0, "1");
    public static final d0 ANDROID_ID = new d0("ANDROID_ID", 1, "2");
    public static final d0 UUID = new d0("UUID", 2, "3");

    @NotNull
    private final String method;

    private static final /* synthetic */ d0[] $values() {
        return new d0[]{ADVERTISING_ID, ANDROID_ID, UUID};
    }

    static {
        d0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private d0(String str, int i10, String str2) {
        this.method = str2;
    }

    @NotNull
    public static fs.a<d0> getEntries() {
        return $ENTRIES;
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) $VALUES.clone();
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }
}
