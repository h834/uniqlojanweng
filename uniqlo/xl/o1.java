package xl;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PDPBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class o1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ o1[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int colorRes;

    @NotNull
    private final String key;
    public static final o1 PRIMARY = new o1("PRIMARY", 0, "primary", R.color.primary_white);
    public static final o1 SECONDARY = new o1("SECONDARY", 1, "secondary", R.color.primary_black);
    public static final o1 ATTENTION = new o1("ATTENTION", 2, "attention", R.color.primary_white);

    /* compiled from: PDPBannerBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ o1[] $values() {
        return new o1[]{PRIMARY, SECONDARY, ATTENTION};
    }

    static {
        o1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private o1(String str, int i10, String str2, int i11) {
        this.key = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<o1> getEntries() {
        return $ENTRIES;
    }

    public static o1 valueOf(String str) {
        return (o1) Enum.valueOf(o1.class, str);
    }

    public static o1[] values() {
        return (o1[]) $VALUES.clone();
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
