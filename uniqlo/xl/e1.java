package xl;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductStylingBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ e1[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final e1 BOOK = new e1("BOOK", 0);
    public static final e1 HINT = new e1("HINT", 1);

    /* compiled from: ProductStylingBusinessModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35865a;

        static {
            int[] iArr = new int[e1.values().length];
            try {
                iArr[e1.BOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f35865a = iArr;
        }
    }

    private static final /* synthetic */ e1[] $values() {
        return new e1[]{BOOK, HINT};
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [xl.e1$a] */
    static {
        e1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new Object() { // from class: xl.e1.a
        };
    }

    private e1(String str, int i10) {
    }

    @NotNull
    public static fs.a<e1> getEntries() {
        return $ENTRIES;
    }

    public static e1 valueOf(String str) {
        return (e1) Enum.valueOf(e1.class, str);
    }

    public static e1[] values() {
        return (e1[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        if (b.f35865a[ordinal()] == 1) {
            return "sb";
        }
        return "sh";
    }
}
