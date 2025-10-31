package pm;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChangeSkuType.kt */
/* loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final int title;
    public static final a COLOR = new a("COLOR", 0, R.string.text_color);
    public static final a SIZE = new a("SIZE", 1, R.string.text_size);
    public static final a LENGTH = new a("LENGTH", 2, R.string.text_length_no_colon);

    private static final /* synthetic */ a[] $values() {
        return new a[]{COLOR, SIZE, LENGTH};
    }

    static {
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private a(String str, int i10, int i11) {
        this.title = i11;
    }

    @NotNull
    public static fs.a<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int getTitle() {
        return this.title;
    }
}
