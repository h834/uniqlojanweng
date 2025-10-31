package sk;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class n1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ n1[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int colorRes;

    @NotNull
    private final String key;
    public static final n1 RED = new n1("RED", 0, "red", R.color.primary_red);
    public static final n1 WHITE = new n1("WHITE", 1, "white", R.color.primary_white);
    public static final n1 BLACK = new n1("BLACK", 2, "black", R.color.primary_black);
    public static final n1 NORMAL = new n1("NORMAL", 3, "normalPriceColor", R.color.primary_black);
    public static final n1 DISCOUNT = new n1("DISCOUNT", 4, "discountPriceColor", R.color.primary_red);

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static int a(@NotNull String key) {
            boolean a10;
            Intrinsics.checkNotNullParameter(key, "key");
            n1 n1Var = n1.NORMAL;
            boolean z10 = true;
            if (Intrinsics.a(key, n1Var.getKey())) {
                a10 = true;
            } else {
                a10 = Intrinsics.a(key, n1.BLACK.getKey());
            }
            if (a10) {
                return n1Var.getColorRes();
            }
            n1 n1Var2 = n1.DISCOUNT;
            if (!Intrinsics.a(key, n1Var2.getKey())) {
                z10 = Intrinsics.a(key, n1.RED.getKey());
            }
            if (z10) {
                return n1Var2.getColorRes();
            }
            n1 n1Var3 = n1.WHITE;
            if (Intrinsics.a(key, n1Var3.getKey())) {
                return n1Var3.getColorRes();
            }
            return n1Var.getColorRes();
        }
    }

    private static final /* synthetic */ n1[] $values() {
        return new n1[]{RED, WHITE, BLACK, NORMAL, DISCOUNT};
    }

    static {
        n1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private n1(String str, int i10, String str2, int i11) {
        this.key = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<n1> getEntries() {
        return $ENTRIES;
    }

    public static n1 valueOf(String str) {
        return (n1) Enum.valueOf(n1.class, str);
    }

    public static n1[] values() {
        return (n1[]) $VALUES.clone();
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
