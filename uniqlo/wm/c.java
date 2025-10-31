package wm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ColorFilterCode.kt */
/* loaded from: classes2.dex */
public final class c {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String code;

    @NotNull
    private final String hex;
    public static final c WHITE = new c("WHITE", 0, "WHITE", "#ffffff");
    public static final c GRAY = new c("GRAY", 1, "GRAY", "#dedede");
    public static final c BLACK = new c("BLACK", 2, "BLACK", "#3d3d3d");
    public static final c PINK = new c("PINK", 3, "PINK", "#f5c0c9");
    public static final c RED = new c("RED", 4, "RED", "#eb3417");
    public static final c ORANGE = new c("ORANGE", 5, "ORANGE", "#f3a72c");
    public static final c BEIGE = new c("BEIGE", 6, "BEIGE", "#efebd4");
    public static final c BROWN = new c("BROWN", 7, "BROWN", "#714e36");
    public static final c YELLOW = new c("YELLOW", 8, "YELLOW", "#ffff3f");
    public static final c GREEN = new c("GREEN", 9, "GREEN", "#387d1f");
    public static final c BLUE = new c("BLUE", 10, "BLUE", "#0003f9");
    public static final c PURPLE = new c("PURPLE", 11, "PURPLE", "#741a7c");

    /* compiled from: ColorFilterCode.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static c a(@NotNull String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            for (c cVar : c.values()) {
                if (Intrinsics.a(cVar.getCode(), code)) {
                    return cVar;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ c[] $values() {
        return new c[]{WHITE, GRAY, BLACK, PINK, RED, ORANGE, BEIGE, BROWN, YELLOW, GREEN, BLUE, PURPLE};
    }

    static {
        c[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private c(String str, int i10, String str2, String str3) {
        this.code = str2;
        this.hex = str3;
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
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getHex() {
        return this.hex;
    }
}
