package ek;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsEREnum.kt */
/* loaded from: classes2.dex */
public final class l1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ l1[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final l1 SPACING_01 = new l1("SPACING_01", 0, CmsContentVariantType.SPACE_VARIANT_01, R.dimen.xxs_spacer);
    public static final l1 SPACING_02 = new l1("SPACING_02", 1, CmsContentVariantType.SPACE_VARIANT_02, R.dimen.xs_spacer);
    public static final l1 SPACING_03 = new l1("SPACING_03", 2, CmsContentVariantType.SPACE_VARIANT_03, R.dimen.s_spacer);
    public static final l1 SPACING_04 = new l1("SPACING_04", 3, CmsContentVariantType.SPACE_VARIANT_04, R.dimen.m_spacer);
    public static final l1 SPACING_05 = new l1("SPACING_05", 4, CmsContentVariantType.SPACE_VARIANT_05, R.dimen.l_spacer);
    public static final l1 SPACING_06 = new l1("SPACING_06", 5, CmsContentVariantType.SPACE_VARIANT_06, R.dimen.xl_spacer);
    public static final l1 SPACING_07 = new l1("SPACING_07", 6, CmsContentVariantType.SPACE_VARIANT_07, R.dimen.xxl_spacer);
    public static final l1 SPACING_08 = new l1("SPACING_08", 7, CmsContentVariantType.SPACE_VARIANT_08, R.dimen.xxxl_spacer);
    private final int dimen;

    @NotNull
    private final CmsContentVariantType key;

    /* compiled from: CmsEREnum.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* compiled from: CmsEREnum.kt */
        /* renamed from: ek.l1$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public /* synthetic */ class C0178a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f13129a;

            static {
                int[] iArr = new int[CmsContentVariantType.values().length];
                try {
                    iArr[CmsContentVariantType.SPACE_VARIANT_01.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CmsContentVariantType.SPACE_VARIANT_02.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CmsContentVariantType.SPACE_VARIANT_03.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CmsContentVariantType.SPACE_VARIANT_04.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CmsContentVariantType.SPACE_VARIANT_05.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[CmsContentVariantType.SPACE_VARIANT_06.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[CmsContentVariantType.SPACE_VARIANT_07.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[CmsContentVariantType.SPACE_VARIANT_08.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                f13129a = iArr;
            }
        }

        @NotNull
        public static l1 a(CmsContentVariantType cmsContentVariantType) {
            int i10;
            if (cmsContentVariantType == null) {
                i10 = -1;
            } else {
                i10 = C0178a.f13129a[cmsContentVariantType.ordinal()];
            }
            switch (i10) {
                case 1:
                    return l1.SPACING_01;
                case 2:
                    return l1.SPACING_02;
                case 3:
                    return l1.SPACING_03;
                case 4:
                    return l1.SPACING_04;
                case 5:
                    return l1.SPACING_05;
                case 6:
                    return l1.SPACING_06;
                case 7:
                    return l1.SPACING_07;
                case 8:
                    return l1.SPACING_08;
                default:
                    return l1.SPACING_04;
            }
        }
    }

    private static final /* synthetic */ l1[] $values() {
        return new l1[]{SPACING_01, SPACING_02, SPACING_03, SPACING_04, SPACING_05, SPACING_06, SPACING_07, SPACING_08};
    }

    static {
        l1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private l1(String str, int i10, CmsContentVariantType cmsContentVariantType, int i11) {
        this.key = cmsContentVariantType;
        this.dimen = i11;
    }

    @NotNull
    public static fs.a<l1> getEntries() {
        return $ENTRIES;
    }

    public static l1 valueOf(String str) {
        return (l1) Enum.valueOf(l1.class, str);
    }

    public static l1[] values() {
        return (l1[]) $VALUES.clone();
    }

    public final int getDimen() {
        return this.dimen;
    }

    @NotNull
    public final CmsContentVariantType getKey() {
        return this.key;
    }
}
