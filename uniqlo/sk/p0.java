package sk;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class p0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ p0[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String color;
    private final int colorRes;
    public static final p0 WHITE = new p0("WHITE", 0, "white", R.color.primary_white);
    public static final p0 BLACK = new p0("BLACK", 1, "black", R.color.primary_black);

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ p0[] $values() {
        return new p0[]{WHITE, BLACK};
    }

    static {
        p0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private p0(String str, int i10, String str2, int i11) {
        this.color = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<p0> getEntries() {
        return $ENTRIES;
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) $VALUES.clone();
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final int getColorRes() {
        return this.colorRes;
    }
}
