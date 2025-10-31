package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c0[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String value;
    public static final c0 THREE_COLUMN = new c0("THREE_COLUMN", 0, "threeColumn");
    public static final c0 THREE_COLUMN_SMALL = new c0("THREE_COLUMN_SMALL", 1, "threeColumnSmall");
    public static final c0 FOUR_COLUMN = new c0("FOUR_COLUMN", 2, "fourColumn");
    public static final c0 FOUR_COLUMN_SMALL = new c0("FOUR_COLUMN_SMALL", 3, "fourColumnSmall");
    public static final c0 WITH_PRODUCT_COLLECTION = new c0("WITH_PRODUCT_COLLECTION", 4, "withProductCollection");
    public static final c0 SINGLE_MEDIA = new c0("SINGLE_MEDIA", 5, "singleMedia");
    public static final c0 UNDEFINED = new c0("UNDEFINED", 6, "");

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static c0 a(String str) {
            c0 c0Var;
            c0[] values = c0.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    c0Var = values[i10];
                    if (Intrinsics.a(c0Var.getValue(), str)) {
                        break;
                    }
                    i10++;
                } else {
                    c0Var = null;
                    break;
                }
            }
            if (c0Var == null) {
                return c0.UNDEFINED;
            }
            return c0Var;
        }
    }

    private static final /* synthetic */ c0[] $values() {
        return new c0[]{THREE_COLUMN, THREE_COLUMN_SMALL, FOUR_COLUMN, FOUR_COLUMN_SMALL, WITH_PRODUCT_COLLECTION, SINGLE_MEDIA, UNDEFINED};
    }

    static {
        c0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private c0(String str, int i10, String str2) {
        this.value = str2;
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
    public final String getValue() {
        return this.value;
    }
}
