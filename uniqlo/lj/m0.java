package lj;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ImageViewExt.kt */
/* loaded from: classes2.dex */
public final class m0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ m0[] $VALUES;
    public static final m0 THUMBNAIL = new m0("THUMBNAIL", 0);
    public static final m0 THUMBNAIL_SMALL = new m0("THUMBNAIL_SMALL", 1);
    public static final m0 MAIN = new m0("MAIN", 2);
    public static final m0 PRODUCT_LIST_CHIP = new m0("PRODUCT_LIST_CHIP", 3);
    public static final m0 PRODUCT_DETAIL_CHIP = new m0("PRODUCT_DETAIL_CHIP", 4);
    public static final m0 CHANGE_SKU_CHIP = new m0("CHANGE_SKU_CHIP", 5);
    public static final m0 CERTONA_SMALL = new m0("CERTONA_SMALL", 6);
    public static final m0 CERTONA_BIG = new m0("CERTONA_BIG", 7);

    private static final /* synthetic */ m0[] $values() {
        return new m0[]{THUMBNAIL, THUMBNAIL_SMALL, MAIN, PRODUCT_LIST_CHIP, PRODUCT_DETAIL_CHIP, CHANGE_SKU_CHIP, CERTONA_SMALL, CERTONA_BIG};
    }

    static {
        m0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private m0(String str, int i10) {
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
}
