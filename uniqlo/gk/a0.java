package gk;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StoreParking.kt */
/* loaded from: classes2.dex */
public final class a0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a0[] $VALUES;
    private final Integer label;
    private final int rawValue;
    public static final a0 TRUE = new a0("TRUE", 0, 1, Integer.valueOf(R.string.text_parkinglot_available));
    public static final a0 FALSE = new a0("FALSE", 1, 0, null);

    private static final /* synthetic */ a0[] $values() {
        return new a0[]{TRUE, FALSE};
    }

    static {
        a0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private a0(String str, int i10, int i11, Integer num) {
        this.rawValue = i11;
        this.label = num;
    }

    @NotNull
    public static fs.a<a0> getEntries() {
        return $ENTRIES;
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) $VALUES.clone();
    }

    public final Integer getLabel() {
        return this.label;
    }

    public final int getRawValue() {
        return this.rawValue;
    }
}
