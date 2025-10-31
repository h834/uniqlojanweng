package ao;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ShopLocation.kt */
/* loaded from: classes2.dex */
public final class q {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String location;
    private final int resourceId;
    public static final q LAWSON = new q("LAWSON", 0, "LAWSON", R.string.text_cvs_lawson_ministop);
    public static final q FAMILYMART = new q("FAMILYMART", 1, "FAMILY_MART", R.string.text_cvs_family_mart);
    public static final q SEVENELEVEN = new q("SEVENELEVEN", 2, "SEVEN_ELEVEN", R.string.text_cvs_seven_eleven);

    /* compiled from: ShopLocation.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ q[] $values() {
        return new q[]{LAWSON, FAMILYMART, SEVENELEVEN};
    }

    static {
        q[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private q(String str, int i10, String str2, int i11) {
        this.location = str2;
        this.resourceId = i11;
    }

    @NotNull
    public static fs.a<q> getEntries() {
        return $ENTRIES;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    public final int getResourceId() {
        return this.resourceId;
    }
}
