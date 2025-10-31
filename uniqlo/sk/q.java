package sk;

import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class q {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int colorRes;

    @NotNull
    private final List<String> keys;

    @NotNull
    private final String type;
    public static final q NORMAL = new q("NORMAL", 0, zr.p.e("normalFlagColor", "normal"), "product", R.color.tertiary_gray_500);
    public static final q DISCOUNT = new q("DISCOUNT", 1, zr.p.e("discountFlagColor", "discount", "limited"), "price", R.color.primary_red);

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static int a(String str) {
            q qVar = q.DISCOUNT;
            if (zr.z.p(qVar.getKeys(), str)) {
                return qVar.getColorRes();
            }
            return q.NORMAL.getColorRes();
        }

        public static int b(String str) {
            q qVar = q.NORMAL;
            if (Intrinsics.a(str, qVar.getType())) {
                return qVar.getColorRes();
            }
            q qVar2 = q.DISCOUNT;
            if (Intrinsics.a(str, qVar2.getType())) {
                return qVar2.getColorRes();
            }
            return qVar.getColorRes();
        }
    }

    private static final /* synthetic */ q[] $values() {
        return new q[]{NORMAL, DISCOUNT};
    }

    static {
        q[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private q(String str, int i10, List list, String str2, int i11) {
        this.keys = list;
        this.type = str2;
        this.colorRes = i11;
    }

    @NotNull
    public static fs.a<q> getEntries() {
        return $ENTRIES;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }

    public final int getColorRes() {
        return this.colorRes;
    }

    @NotNull
    public final List<String> getKeys() {
        return this.keys;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
