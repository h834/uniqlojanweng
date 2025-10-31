package sk;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class m0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ m0[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String color;
    private final int colorRes;
    public static final m0 WHITE = new m0("WHITE", 0, "white", R.color.primary_white);
    public static final m0 BLACK = new m0("BLACK", 1, "black", R.color.primary_black);
    public static final m0 LIGHT = new m0("LIGHT", 2, "lightText", R.color.primary_white);
    public static final m0 DARK = new m0("DARK", 3, "darkText", R.color.primary_black);

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static int a(String str) {
            boolean a10;
            m0 m0Var = m0.DARK;
            if (Intrinsics.a(str, m0Var.getColor())) {
                a10 = true;
            } else {
                a10 = Intrinsics.a(str, m0.BLACK.getColor());
            }
            if (a10) {
                return m0Var.getColorRes();
            }
            return m0.LIGHT.getColorRes();
        }
    }

    private static final /* synthetic */ m0[] $values() {
        return new m0[]{WHITE, BLACK, LIGHT, DARK};
    }

    static {
        m0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private m0(String str, int i10, String str2, int i11) {
        this.color = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<m0> getEntries() {
        return $ENTRIES;
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) $VALUES.clone();
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final int getColorRes() {
        return this.colorRes;
    }
}
