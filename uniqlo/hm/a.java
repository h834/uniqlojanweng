package hm;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReviewBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    @NotNull
    public static final C0214a Companion;
    public static final a UNHANDLED = new a("UNHANDLED", 0);
    public static final a AGE_0_TO_6_MONTHS = new a("AGE_0_TO_6_MONTHS", 1);
    public static final a AGE_7_TO_12_MONTHS = new a("AGE_7_TO_12_MONTHS", 2);
    public static final a AGE_1_TO_2 = new a("AGE_1_TO_2", 3);
    public static final a AGE_2_TO_3 = new a("AGE_2_TO_3", 4);
    public static final a AGE_4_TO_6 = new a("AGE_4_TO_6", 5);
    public static final a AGE_7_TO_9 = new a("AGE_7_TO_9", 6);
    public static final a AGE_10_TO_14 = new a("AGE_10_TO_14", 7);
    public static final a AGE_15_TO_19 = new a("AGE_15_TO_19", 8);
    public static final a AGE_20_TO_24 = new a("AGE_20_TO_24", 9);
    public static final a AGE_25_TO_34 = new a("AGE_25_TO_34", 10);
    public static final a AGE_35_TO_44 = new a("AGE_35_TO_44", 11);
    public static final a AGE_45_TO_54 = new a("AGE_45_TO_54", 12);
    public static final a AGE_55_TO_64 = new a("AGE_55_TO_64", 13);
    public static final a AGE_65_OR_OVER = new a("AGE_65_OR_OVER", 14);

    /* compiled from: ReviewBusinessModel.kt */
    /* renamed from: hm.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0214a {
    }

    private static final /* synthetic */ a[] $values() {
        return new a[]{UNHANDLED, AGE_0_TO_6_MONTHS, AGE_7_TO_12_MONTHS, AGE_1_TO_2, AGE_2_TO_3, AGE_4_TO_6, AGE_7_TO_9, AGE_10_TO_14, AGE_15_TO_19, AGE_20_TO_24, AGE_25_TO_34, AGE_35_TO_44, AGE_45_TO_54, AGE_55_TO_64, AGE_65_OR_OVER};
    }

    static {
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new C0214a();
    }

    private a(String str, int i10) {
    }

    @NotNull
    public static fs.a<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
