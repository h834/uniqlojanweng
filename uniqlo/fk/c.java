package fk;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CMSERAnnotationEnum.kt */
/* loaded from: classes2.dex */
public final class c {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final CmsContentVariantType cmsVariant;
    private final int textSize;
    public static final c STANDARD = new c("STANDARD", 0, CmsContentVariantType.STANDARD, R.dimen.textSize_standard);
    public static final c SMALL = new c("SMALL", 1, CmsContentVariantType.SMALL, R.dimen.textSize_small);
    public static final c EXTRA_SMALL = new c("EXTRA_SMALL", 2, CmsContentVariantType.EXTRA_SMALL, R.dimen.textSize_extra_small);

    /* compiled from: CMSERAnnotationEnum.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static c a(CmsContentVariantType cmsContentVariantType) {
            c cVar;
            boolean z10;
            c[] values = c.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    cVar = values[i10];
                    if (cVar.getCmsVariant() == cmsContentVariantType) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    i10++;
                } else {
                    cVar = null;
                    break;
                }
            }
            if (cVar == null) {
                return c.STANDARD;
            }
            return cVar;
        }
    }

    private static final /* synthetic */ c[] $values() {
        return new c[]{STANDARD, SMALL, EXTRA_SMALL};
    }

    static {
        c[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private c(String str, int i10, CmsContentVariantType cmsContentVariantType, int i11) {
        this.cmsVariant = cmsContentVariantType;
        this.textSize = i11;
    }

    @NotNull
    public static fs.a<c> getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    @NotNull
    public final CmsContentVariantType getCmsVariant() {
        return this.cmsVariant;
    }

    public final int getTextSize() {
        return this.textSize;
    }
}
