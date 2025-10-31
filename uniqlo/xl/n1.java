package xl;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PDPBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class n1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ n1[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int colorRes;

    @NotNull
    private final String key;
    public static final n1 PRIMARY = new n1("PRIMARY", 0, "primary", R.color.secondary);
    public static final n1 SECONDARY = new n1("SECONDARY", 1, "secondary", R.color.tertiary_gray_050);
    public static final n1 ATTENTION = new n1("ATTENTION", 2, "attention", R.color.promotional);

    /* compiled from: PDPBannerBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ n1[] $values() {
        return new n1[]{PRIMARY, SECONDARY, ATTENTION};
    }

    static {
        n1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private n1(String str, int i10, String str2, int i11) {
        this.key = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<n1> getEntries() {
        return $ENTRIES;
    }

    public static n1 valueOf(String str) {
        return (n1) Enum.valueOf(n1.class, str);
    }

    public static n1[] values() {
        return (n1[]) $VALUES.clone();
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
