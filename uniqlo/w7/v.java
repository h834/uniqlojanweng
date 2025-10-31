package w7;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ImageRatio.kt */
/* loaded from: classes.dex */
public final class v {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ v[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final v ONE_BY_ONE = new v("ONE_BY_ONE", 0, "1x1", "h,1:1");
    public static final v THREE_BY_FOUR = new v("THREE_BY_FOUR", 1, "3x4", "h,3:4");

    @NotNull
    private final String imageRatioValue;

    @NotNull
    private final String key;

    /* compiled from: ImageRatio.kt */
    /* loaded from: classes.dex */
    public static final class a {
        @NotNull
        public static String a(String str) {
            v vVar = v.ONE_BY_ONE;
            if (Intrinsics.a(str, vVar.getKey())) {
                return vVar.getImageRatioValue();
            }
            v vVar2 = v.THREE_BY_FOUR;
            if (Intrinsics.a(str, vVar2.getKey())) {
                return vVar2.getImageRatioValue();
            }
            return vVar.getImageRatioValue();
        }

        @NotNull
        public static String b() {
            return v.ONE_BY_ONE.getKey();
        }
    }

    private static final /* synthetic */ v[] $values() {
        return new v[]{ONE_BY_ONE, THREE_BY_FOUR};
    }

    static {
        v[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private v(String str, int i10, String str2, String str3) {
        this.key = str2;
        this.imageRatioValue = str3;
    }

    @NotNull
    public static fs.a<v> getEntries() {
        return $ENTRIES;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) $VALUES.clone();
    }

    @NotNull
    public final String getImageRatioValue() {
        return this.imageRatioValue;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
