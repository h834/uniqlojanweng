package ek;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class q0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ q0[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String color;
    private final int colorRes;
    public static final q0 WHITE = new q0("WHITE", 0, "white", R.color.primary_white);
    public static final q0 BLACK = new q0("BLACK", 1, "black", R.color.primary_black);

    /* compiled from: CmsERLayoutBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ q0[] $values() {
        return new q0[]{WHITE, BLACK};
    }

    static {
        q0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private q0(String str, int i10, String str2, int i11) {
        this.color = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<q0> getEntries() {
        return $ENTRIES;
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) $VALUES.clone();
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final int getColorRes() {
        return this.colorRes;
    }
}
