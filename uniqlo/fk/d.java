package fk;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MediaCarouselArrowVariant.kt */
/* loaded from: classes2.dex */
public final class d {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int arrowLeft;
    private final int arrowRight;
    private final int iconHeight;
    private final int iconWidth;

    @NotNull
    private final String variantName;
    public static final d LONG_WHITE = new d("LONG_WHITE", 0, "longWhite", R.drawable.ic_arrow_back, R.drawable.ic_arrow_next, R.dimen.longWhite_width, R.dimen.longWhite_height);
    public static final d BOXED_GRAY = new d("BOXED_GRAY", 1, "boxedGrey", R.drawable.boxed_gray_left_arrow, R.drawable.boxed_gray_right_arrow, R.dimen.boxed_gary_width, R.dimen.boxed_gary_height);

    /* compiled from: MediaCarouselArrowVariant.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static d a(String str) {
            d dVar;
            d[] values = d.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    dVar = values[i10];
                    if (Intrinsics.a(dVar.getVariantName(), str)) {
                        break;
                    }
                    i10++;
                } else {
                    dVar = null;
                    break;
                }
            }
            if (dVar == null) {
                return d.LONG_WHITE;
            }
            return dVar;
        }
    }

    private static final /* synthetic */ d[] $values() {
        return new d[]{LONG_WHITE, BOXED_GRAY};
    }

    static {
        d[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private d(String str, int i10, String str2, int i11, int i12, int i13, int i14) {
        this.variantName = str2;
        this.arrowLeft = i11;
        this.arrowRight = i12;
        this.iconWidth = i13;
        this.iconHeight = i14;
    }

    @NotNull
    public static fs.a<d> getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final int getArrowLeft() {
        return this.arrowLeft;
    }

    public final int getArrowRight() {
        return this.arrowRight;
    }

    public final int getIconHeight() {
        return this.iconHeight;
    }

    public final int getIconWidth() {
        return this.iconWidth;
    }

    @NotNull
    public final String getVariantName() {
        return this.variantName;
    }
}
