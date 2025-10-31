package ek;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class s0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ s0[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int colorRes;

    @NotNull
    private final String key;
    public static final s0 BLACK = new s0("BLACK", 0, "black", R.color.primary_black);
    public static final s0 RED = new s0("RED", 1, "red", R.color.primary_red);
    public static final s0 WHITE = new s0("WHITE", 2, "white", R.color.primary_white);

    /* compiled from: CmsERLayoutBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static int a(String str) {
            s0 s0Var = s0.BLACK;
            if (Intrinsics.a(str, s0Var.getKey())) {
                return s0Var.getColorRes();
            }
            s0 s0Var2 = s0.RED;
            if (Intrinsics.a(str, s0Var2.getKey())) {
                return s0Var2.getColorRes();
            }
            return s0.WHITE.getColorRes();
        }
    }

    private static final /* synthetic */ s0[] $values() {
        return new s0[]{BLACK, RED, WHITE};
    }

    static {
        s0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private s0(String str, int i10, String str2, int i11) {
        this.key = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<s0> getEntries() {
        return $ENTRIES;
    }

    public static s0 valueOf(String str) {
        return (s0) Enum.valueOf(s0.class, str);
    }

    public static s0[] values() {
        return (s0[]) $VALUES.clone();
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
