package sk;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class x0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ x0[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int colorRes;

    @NotNull
    private final String key;
    public static final x0 BLACK = new x0("BLACK", 0, "black", R.color.primary_black);
    public static final x0 RED = new x0("RED", 1, "red", R.color.primary_red);
    public static final x0 WHITE = new x0("WHITE", 2, "white", R.color.primary_white);

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static int a(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            x0 x0Var = x0.BLACK;
            if (Intrinsics.a(key, x0Var.getKey())) {
                return x0Var.getColorRes();
            }
            x0 x0Var2 = x0.RED;
            if (Intrinsics.a(key, x0Var2.getKey())) {
                return x0Var2.getColorRes();
            }
            return x0.WHITE.getColorRes();
        }
    }

    private static final /* synthetic */ x0[] $values() {
        return new x0[]{BLACK, RED, WHITE};
    }

    static {
        x0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private x0(String str, int i10, String str2, int i11) {
        this.key = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<x0> getEntries() {
        return $ENTRIES;
    }

    public static x0 valueOf(String str) {
        return (x0) Enum.valueOf(x0.class, str);
    }

    public static x0[] values() {
        return (x0[]) $VALUES.clone();
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
