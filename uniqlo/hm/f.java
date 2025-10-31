package hm;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReviewBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int rating;
    private final int res;
    public static final f TIGHT = new f("TIGHT", 0, 1, R.string.text_tight);
    public static final f BIT_TIGHT = new f("BIT_TIGHT", 1, 2, R.string.text_bit_tight);
    public static final f TRUE_TO_SIZE = new f("TRUE_TO_SIZE", 2, 3, R.string.text_truetosize);
    public static final f BIT_LOOSE = new f("BIT_LOOSE", 3, 4, R.string.text_bit_loose);
    public static final f LOOSE = new f("LOOSE", 4, 5, R.string.text_loose);

    /* compiled from: ReviewBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ f[] $values() {
        return new f[]{TIGHT, BIT_TIGHT, TRUE_TO_SIZE, BIT_LOOSE, LOOSE};
    }

    static {
        f[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private f(String str, int i10, int i11, int i12) {
        this.rating = i11;
        this.res = i12;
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

    public final int getRating() {
        return this.rating;
    }

    public final int getRes() {
        return this.res;
    }
}
