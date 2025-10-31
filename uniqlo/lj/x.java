package lj;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ImageViewExt.kt */
/* loaded from: classes2.dex */
public final class x {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ x[] $VALUES;

    @NotNull
    private final String authority;

    @NotNull
    private final String format;

    @NotNull
    private final String width;
    public static final x SCENE7 = new x("SCENE7", 0, "uniqlo.scene7.com", "wid", "fmt");
    public static final x AKAMAI = new x("AKAMAI", 1, "image.uniqlo.com", "width", "imformat");

    private static final /* synthetic */ x[] $values() {
        return new x[]{SCENE7, AKAMAI};
    }

    static {
        x[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private x(String str, int i10, String str2, String str3, String str4) {
        this.authority = str2;
        this.width = str3;
        this.format = str4;
    }

    @NotNull
    public static fs.a<x> getEntries() {
        return $ENTRIES;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) $VALUES.clone();
    }

    @NotNull
    public final String getAuthority() {
        return this.authority;
    }

    @NotNull
    public final String getFormat() {
        return this.format;
    }

    @NotNull
    public final String getWidth() {
        return this.width;
    }
}
