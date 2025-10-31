package ek;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class s {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String color;
    private final int colorRes;
    public static final s WHITE = new s("WHITE", 0, "white", R.color.primary_white);
    public static final s BLACK = new s("BLACK", 1, "black", R.color.primary_black);

    /* compiled from: CmsERLayoutBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ s[] $values() {
        return new s[]{WHITE, BLACK};
    }

    static {
        s[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private s(String str, int i10, String str2, int i11) {
        this.color = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<s> getEntries() {
        return $ENTRIES;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final int getColorRes() {
        return this.colorRes;
    }
}
