package fk;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ButtonVariant.kt */
/* loaded from: classes2.dex */
public final class f {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final f DISABLED_PRIMARY;
    public static final f DISABLED_SECONDARY;
    public static final f DISABLED_TRANSACTIONAL;
    public static final f PRIMARY;
    public static final f SECONDARY;
    public static final f SMALL_SECONDARY;
    public static final f TRANSACTIONAL;
    private final int background;
    private final boolean buttonEnabled;
    private final int textColor;

    @NotNull
    private final CmsContentVariantType variantType;

    /* compiled from: ButtonVariant.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* compiled from: ButtonVariant.kt */
        /* renamed from: fk.f$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public /* synthetic */ class C0188a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14005a;

            static {
                int[] iArr = new int[CmsContentVariantType.values().length];
                try {
                    iArr[CmsContentVariantType.PRIMARY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CmsContentVariantType.TRANSACTIONAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CmsContentVariantType.SECONDARY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14005a = iArr;
            }
        }

        @NotNull
        public static f a(Boolean bool, CmsContentVariantType cmsContentVariantType, Boolean bool2) {
            f fVar;
            int i10 = -1;
            if (Intrinsics.a(bool, Boolean.TRUE)) {
                if (cmsContentVariantType != null) {
                    i10 = C0188a.f14005a[cmsContentVariantType.ordinal()];
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            return f.PRIMARY;
                        }
                        return f.DISABLED_SECONDARY;
                    }
                    return f.DISABLED_TRANSACTIONAL;
                }
                return f.DISABLED_PRIMARY;
            }
            if (cmsContentVariantType != null) {
                i10 = C0188a.f14005a[cmsContentVariantType.ordinal()];
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return f.PRIMARY;
                    }
                    if (bool2 != null) {
                        if (bool2.booleanValue()) {
                            fVar = f.SMALL_SECONDARY;
                        } else {
                            fVar = f.SECONDARY;
                        }
                        if (fVar != null) {
                            return fVar;
                        }
                    }
                    return f.SECONDARY;
                }
                return f.TRANSACTIONAL;
            }
            return f.PRIMARY;
        }
    }

    private static final /* synthetic */ f[] $values() {
        return new f[]{PRIMARY, TRANSACTIONAL, SECONDARY, SMALL_SECONDARY, DISABLED_PRIMARY, DISABLED_TRANSACTIONAL, DISABLED_SECONDARY};
    }

    static {
        CmsContentVariantType cmsContentVariantType = CmsContentVariantType.PRIMARY;
        PRIMARY = new f("PRIMARY", 0, cmsContentVariantType, R.color.primary_white, R.drawable.cms_er_primary_button_background, true);
        CmsContentVariantType cmsContentVariantType2 = CmsContentVariantType.TRANSACTIONAL;
        TRANSACTIONAL = new f("TRANSACTIONAL", 1, cmsContentVariantType2, R.color.primary_white, R.drawable.cms_er_transactional_button_background, true);
        CmsContentVariantType cmsContentVariantType3 = CmsContentVariantType.SECONDARY;
        SECONDARY = new f("SECONDARY", 2, cmsContentVariantType3, R.color.text_primary_dark, R.drawable.cms_er_secondary_button_background, true);
        SMALL_SECONDARY = new f("SMALL_SECONDARY", 3, cmsContentVariantType3, R.color.text_primary_dark, R.drawable.cms_er_secondary_button_disabled_background, true);
        DISABLED_PRIMARY = new f("DISABLED_PRIMARY", 4, cmsContentVariantType, R.color.primary_white, R.drawable.cms_er_primary_button_disabled_background, false);
        DISABLED_TRANSACTIONAL = new f("DISABLED_TRANSACTIONAL", 5, cmsContentVariantType2, R.color.primary_white, R.drawable.cms_er_primary_button_disabled_background, false);
        DISABLED_SECONDARY = new f("DISABLED_SECONDARY", 6, cmsContentVariantType3, R.color.text_disabled, R.drawable.cms_er_secondary_button_disabled_background, false);
        f[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private f(String str, int i10, CmsContentVariantType cmsContentVariantType, int i11, int i12, boolean z10) {
        this.variantType = cmsContentVariantType;
        this.textColor = i11;
        this.background = i12;
        this.buttonEnabled = z10;
    }

    @NotNull
    public static fs.a<f> getEntries() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public final int getBackground() {
        return this.background;
    }

    public final boolean getButtonEnabled() {
        return this.buttonEnabled;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final CmsContentVariantType getVariantType() {
        return this.variantType;
    }
}
