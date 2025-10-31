package w7;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VideoInlineERAspectRatio.kt */
/* loaded from: classes.dex */
public final class c0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c0[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String aspectRatioValue;

    @NotNull
    private final String key;
    public static final c0 ONE_BY_ONE = new c0("ONE_BY_ONE", 0, "1x1", "h,1:1");
    public static final c0 THREE_BY_FOUR = new c0("THREE_BY_FOUR", 1, "3x4", "h,3:4");
    public static final c0 SIXTEEN_BY_NINE = new c0("SIXTEEN_BY_NINE", 2, "16x9", "h,16:9");
    public static final c0 NINE_BY_SIXTEEN = new c0("NINE_BY_SIXTEEN", 3, "9x16", "h,9:16");

    /* compiled from: VideoInlineERAspectRatio.kt */
    /* loaded from: classes.dex */
    public static final class a {
        @NotNull
        public static String a(String str) {
            c0 c0Var = c0.ONE_BY_ONE;
            if (Intrinsics.a(str, c0Var.getKey())) {
                return c0Var.getAspectRatioValue();
            }
            c0 c0Var2 = c0.THREE_BY_FOUR;
            if (Intrinsics.a(str, c0Var2.getKey())) {
                return c0Var2.getAspectRatioValue();
            }
            c0 c0Var3 = c0.SIXTEEN_BY_NINE;
            if (Intrinsics.a(str, c0Var3.getKey())) {
                return c0Var3.getAspectRatioValue();
            }
            c0 c0Var4 = c0.NINE_BY_SIXTEEN;
            if (Intrinsics.a(str, c0Var4.getKey())) {
                return c0Var4.getAspectRatioValue();
            }
            return c0Var2.getAspectRatioValue();
        }
    }

    private static final /* synthetic */ c0[] $values() {
        return new c0[]{ONE_BY_ONE, THREE_BY_FOUR, SIXTEEN_BY_NINE, NINE_BY_SIXTEEN};
    }

    static {
        c0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private c0(String str, int i10, String str2, String str3) {
        this.key = str2;
        this.aspectRatioValue = str3;
    }

    @NotNull
    public static fs.a<c0> getEntries() {
        return $ENTRIES;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) $VALUES.clone();
    }

    @NotNull
    public final String getAspectRatioValue() {
        return this.aspectRatioValue;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
