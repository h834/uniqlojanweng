package pm;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StoreListFilterType.kt */
/* loaded from: classes2.dex */
public final class r {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ r[] $VALUES;
    private final int title;
    public static final r STORE_TYPE = new r("STORE_TYPE", 0, R.string.text_store_type);
    public static final r STORE_SIZE = new r("STORE_SIZE", 1, R.string.text_store_size);
    public static final r PARKING_LOT = new r("PARKING_LOT", 2, R.string.text_parkinglot);
    public static final r PREFECTURE = new r("PREFECTURE", 3, R.string.text_prefecture);

    private static final /* synthetic */ r[] $values() {
        return new r[]{STORE_TYPE, STORE_SIZE, PARKING_LOT, PREFECTURE};
    }

    static {
        r[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private r(String str, int i10, int i11) {
        this.title = i11;
    }

    @NotNull
    public static fs.a<r> getEntries() {
        return $ENTRIES;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }

    public final int getTitle() {
        return this.title;
    }
}
