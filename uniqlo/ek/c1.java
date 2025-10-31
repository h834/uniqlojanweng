package ek;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c1[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String color;
    private final int colorRes;
    public static final c1 WHITE = new c1("WHITE", 0, "white", R.color.primary_white);
    public static final c1 BLACK = new c1("BLACK", 1, "black", R.color.primary_black);

    /* compiled from: CmsERLayoutBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ c1[] $values() {
        return new c1[]{WHITE, BLACK};
    }

    static {
        c1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private c1(String str, int i10, String str2, int i11) {
        this.color = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<c1> getEntries() {
        return $ENTRIES;
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) $VALUES.clone();
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final int getColorRes() {
        return this.colorRes;
    }
}
