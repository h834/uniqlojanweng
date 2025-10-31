package ek;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsEREnum.kt */
/* loaded from: classes2.dex */
public final class y {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ y[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int dimen;

    @NotNull
    private final CmsContentVariantType key;
    public static final y NAVIGATION_FULLSCREEN = new y("NAVIGATION_FULLSCREEN", 0, CmsContentVariantType.NAVIGATION_FULLSCREEN, R.dimen.no_space);
    public static final y NAVIGATION_CONTAINED = new y("NAVIGATION_CONTAINED", 1, CmsContentVariantType.NAVIGATION_CONTAINED, R.dimen.xm_spacing);
    public static final y PLP_CENTERED = new y("PLP_CENTERED", 2, CmsContentVariantType.PLP_CENTERED, R.dimen.no_space);
    public static final y PLP_CONTAINED = new y("PLP_CONTAINED", 3, CmsContentVariantType.PLP_CONTAINED, R.dimen.xm_spacing);
    public static final y PLP_FULLSCREEN = new y("PLP_FULLSCREEN", 4, CmsContentVariantType.PLP_FULLSCREEN, R.dimen.no_space);
    public static final y DEFAULT_SCREEN = new y("DEFAULT_SCREEN", 5, CmsContentVariantType.DEFAULT, R.dimen.m_spacing);

    /* compiled from: CmsEREnum.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* compiled from: CmsEREnum.kt */
        /* renamed from: ek.y$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public /* synthetic */ class C0179a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f13280a;

            static {
                int[] iArr = new int[CmsContentVariantType.values().length];
                try {
                    iArr[CmsContentVariantType.NAVIGATION_FULLSCREEN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CmsContentVariantType.NAVIGATION_CONTAINED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CmsContentVariantType.PLP_CENTERED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CmsContentVariantType.PLP_CONTAINED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CmsContentVariantType.PLP_FULLSCREEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f13280a = iArr;
            }
        }

        @NotNull
        public static y a(CmsContentVariantType cmsContentVariantType) {
            int i10;
            if (cmsContentVariantType == null) {
                i10 = -1;
            } else {
                i10 = C0179a.f13280a[cmsContentVariantType.ordinal()];
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return y.DEFAULT_SCREEN;
                            }
                            return y.PLP_FULLSCREEN;
                        }
                        return y.PLP_CONTAINED;
                    }
                    return y.PLP_CENTERED;
                }
                return y.NAVIGATION_CONTAINED;
            }
            return y.NAVIGATION_FULLSCREEN;
        }
    }

    private static final /* synthetic */ y[] $values() {
        return new y[]{NAVIGATION_FULLSCREEN, NAVIGATION_CONTAINED, PLP_CENTERED, PLP_CONTAINED, PLP_FULLSCREEN, DEFAULT_SCREEN};
    }

    static {
        y[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private y(String str, int i10, CmsContentVariantType cmsContentVariantType, int i11) {
        this.key = cmsContentVariantType;
        this.dimen = i11;
    }

    @NotNull
    public static fs.a<y> getEntries() {
        return $ENTRIES;
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) $VALUES.clone();
    }

    public final int getDimen() {
        return this.dimen;
    }

    @NotNull
    public final CmsContentVariantType getKey() {
        return this.key;
    }
}
