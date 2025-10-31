package gk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductType.kt */
/* loaded from: classes2.dex */
public final class s {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final s FLOWER = new s("FLOWER", 0, "flower");
    public static final s UNKNOWN = new s("UNKNOWN", 1, "unknown");

    @NotNull
    private final String type;

    /* compiled from: ProductType.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static s a(String str) {
            s sVar = s.FLOWER;
            if (!Intrinsics.a(str, sVar.getType())) {
                s sVar2 = s.UNKNOWN;
                Intrinsics.a(str, sVar2.getType());
                return sVar2;
            }
            return sVar;
        }
    }

    private static final /* synthetic */ s[] $values() {
        return new s[]{FLOWER, UNKNOWN};
    }

    static {
        s[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private s(String str, int i10, String str2) {
        this.type = str2;
    }

    @NotNull
    public static fs.a<s> getEntries() {
        return $ENTRIES;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
