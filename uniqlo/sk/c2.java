package sk;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c2 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c2[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int colorRes;

    @NotNull
    private final String type;
    public static final c2 NORMAL = new c2("NORMAL", 0, "normal", R.color.primary_black);
    public static final c2 CAUTION = new c2("CAUTION", 1, "caution", R.color.primary_red);
    public static final c2 EMPHASIS = new c2("EMPHASIS", 2, "emphasis", R.color.secondary_teal);
    public static final c2 WEAK = new c2("WEAK", 3, "weak", R.color.tertiary_gray_500);

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static int a(String str) {
            c2 c2Var = c2.NORMAL;
            if (Intrinsics.a(str, c2Var.getType())) {
                return c2Var.getColorRes();
            }
            c2 c2Var2 = c2.CAUTION;
            if (Intrinsics.a(str, c2Var2.getType())) {
                return c2Var2.getColorRes();
            }
            c2 c2Var3 = c2.EMPHASIS;
            if (Intrinsics.a(str, c2Var3.getType())) {
                return c2Var3.getColorRes();
            }
            c2 c2Var4 = c2.WEAK;
            if (Intrinsics.a(str, c2Var4.getType())) {
                return c2Var4.getColorRes();
            }
            return c2Var.getColorRes();
        }
    }

    private static final /* synthetic */ c2[] $values() {
        return new c2[]{NORMAL, CAUTION, EMPHASIS, WEAK};
    }

    static {
        c2[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private c2(String str, int i10, String str2, int i11) {
        this.type = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<c2> getEntries() {
        return $ENTRIES;
    }

    public static c2 valueOf(String str) {
        return (c2) Enum.valueOf(c2.class, str);
    }

    public static c2[] values() {
        return (c2[]) $VALUES.clone();
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
