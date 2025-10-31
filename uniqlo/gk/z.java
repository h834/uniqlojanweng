package gk;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StoreDepartment.kt */
/* loaded from: classes2.dex */
public final class z {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ z[] $VALUES;
    public static final z BABY = new z("BABY", 0, 10001, Integer.valueOf(R.string.text_carrybaby), 1);
    public static final z KIDS = new z("KIDS", 1, 10002, Integer.valueOf(R.string.text_carrykids), 2);
    public static final z MATERNITY = new z("MATERNITY", 2, 10005, Integer.valueOf(R.string.text_carrymaternity), 3);
    private final Integer label;
    private final int rawValue;
    private final int sortNumber;

    private static final /* synthetic */ z[] $values() {
        return new z[]{BABY, KIDS, MATERNITY};
    }

    static {
        z[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private z(String str, int i10, int i11, Integer num, int i12) {
        this.rawValue = i11;
        this.label = num;
        this.sortNumber = i12;
    }

    @NotNull
    public static fs.a<z> getEntries() {
        return $ENTRIES;
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) $VALUES.clone();
    }

    public final Integer getLabel() {
        return this.label;
    }

    public final int getRawValue() {
        return this.rawValue;
    }

    public final int getSortNumber() {
        return this.sortNumber;
    }
}
