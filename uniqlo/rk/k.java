package rk;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeGender.kt */
/* loaded from: classes2.dex */
public final class k {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int label;
    public static final k WOMEN = new k("WOMEN", 0, R.string.text_app_header_women);
    public static final k MEN = new k("MEN", 1, R.string.text_app_header_men);
    public static final k KIDS = new k("KIDS", 2, R.string.text_app_header_kids);
    public static final k BABY = new k("BABY", 3, R.string.text_app_header_baby);

    /* compiled from: HomeGender.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ k[] $values() {
        return new k[]{WOMEN, MEN, KIDS, BABY};
    }

    static {
        k[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private k(String str, int i10, int i11) {
        this.label = i11;
    }

    @NotNull
    public static fs.a<k> getEntries() {
        return $ENTRIES;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }

    public final int getLabel() {
        return this.label;
    }
}
