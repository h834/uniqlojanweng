package gk;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DistanceUnit.kt */
/* loaded from: classes2.dex */
public final class m {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;
    private final int format;

    @NotNull
    private final String label;
    public static final m KM = new m("KM", 0, "Km", R.string.distance_text_km);
    public static final m M = new m("M", 1, "Meter", R.string.distance_text_m);
    public static final m MILE = new m("MILE", 2, "Mile", R.string.distance_text_mi);
    public static final m INCH = new m("INCH", 3, "Inch", R.string.distance_text_in);
    public static final m CM = new m("CM", 4, "cm", R.string.distance_text_cm);

    private static final /* synthetic */ m[] $values() {
        return new m[]{KM, M, MILE, INCH, CM};
    }

    static {
        m[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private m(String str, int i10, String str2, int i11) {
        this.label = str2;
        this.format = i11;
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

    public final int getFormat() {
        return this.format;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }
}
