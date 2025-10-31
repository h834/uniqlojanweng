package gk;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Gender.kt */
/* loaded from: classes2.dex */
public final class q {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;
    private final int label;
    public static final q MEN = new q("MEN", 0, R.string.text_men);
    public static final q WOMEN = new q("WOMEN", 1, R.string.text_women);
    public static final q KIDS = new q("KIDS", 2, R.string.text_carrykids);
    public static final q BABY = new q("BABY", 3, R.string.text_carrybaby);
    public static final q MATERNITY = new q("MATERNITY", 4, R.string.text_carrymaternity);

    private static final /* synthetic */ q[] $values() {
        return new q[]{MEN, WOMEN, KIDS, BABY, MATERNITY};
    }

    static {
        q[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private q(String str, int i10, int i11) {
        this.label = i11;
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

    public final int getLabel() {
        return this.label;
    }
}
