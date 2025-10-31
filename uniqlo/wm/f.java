package wm;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FilterType.kt */
/* loaded from: classes2.dex */
public final class f {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    private final int titleResId;
    public static final f GENDER = new f("GENDER", 0, R.string.text_gender);
    public static final f HEIGHT = new f("HEIGHT", 1, R.string.text_height);
    public static final f COLOR = new f("COLOR", 2, R.string.text_color);
    public static final f SIZE = new f("SIZE", 3, R.string.text_size);

    private static final /* synthetic */ f[] $values() {
        return new f[]{GENDER, HEIGHT, COLOR, SIZE};
    }

    static {
        f[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private f(String str, int i10, int i11) {
        this.titleResId = i11;
    }

    @NotNull
    public static fs.a<f> getEntries() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public final int getTitleResId() {
        return this.titleResId;
    }
}
