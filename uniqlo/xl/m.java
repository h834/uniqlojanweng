package xl;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PDPBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class m {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int colorRes;

    @NotNull
    private final String key;
    public static final m NORMAL = new m("NORMAL", 0, "normal", R.color.primary_black);
    public static final m WEAK = new m("WEAK", 1, "weak", R.color.secondary);
    public static final m CAUTION = new m("CAUTION", 2, "caution", R.color.promotional);

    /* compiled from: PDPBannerBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ m[] $values() {
        return new m[]{NORMAL, WEAK, CAUTION};
    }

    static {
        m[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private m(String str, int i10, String str2, int i11) {
        this.key = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<m> getEntries() {
        return $ENTRIES;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
