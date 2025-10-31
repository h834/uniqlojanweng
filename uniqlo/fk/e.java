package fk;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ButtonVariant.kt */
/* loaded from: classes2.dex */
public final class e {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final e LARGE = new e("LARGE", 0, false, R.dimen.m_spacing, R.dimen.m_spacing, R.dimen.btn_large_er);
    public static final e SMALL = new e("SMALL", 1, true, R.dimen.xs_spacing, R.dimen.m_spacing, R.dimen.btn_small_er);
    private final int horizontalPadding;
    private final boolean isSmall;
    private final int textSize;
    private final int verticalPadding;

    /* compiled from: ButtonVariant.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static e a(Boolean bool) {
            e eVar;
            e[] values = e.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    eVar = values[i10];
                    if (Intrinsics.a(Boolean.valueOf(eVar.isSmall()), bool)) {
                        break;
                    }
                    i10++;
                } else {
                    eVar = null;
                    break;
                }
            }
            if (eVar == null) {
                return e.SMALL;
            }
            return eVar;
        }
    }

    private static final /* synthetic */ e[] $values() {
        return new e[]{LARGE, SMALL};
    }

    static {
        e[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private e(String str, int i10, boolean z10, int i11, int i12, int i13) {
        this.isSmall = z10;
        this.verticalPadding = i11;
        this.horizontalPadding = i12;
        this.textSize = i13;
    }

    @NotNull
    public static fs.a<e> getEntries() {
        return $ENTRIES;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    public final int getHorizontalPadding() {
        return this.horizontalPadding;
    }

    public final int getTextSize() {
        return this.textSize;
    }

    public final int getVerticalPadding() {
        return this.verticalPadding;
    }

    public final boolean isSmall() {
        return this.isSmall;
    }

    public /* synthetic */ e(String str, int i10, boolean z10, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, (i14 & 1) != 0 ? true : z10, i11, i12, i13);
    }
}
