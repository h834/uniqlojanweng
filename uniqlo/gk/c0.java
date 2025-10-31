package gk;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TaxonomyDepth.kt */
/* loaded from: classes2.dex */
public final class c0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c0[] $VALUES;
    public static final c0 GENDER = new c0("GENDER", 0);
    public static final c0 CLASS = new c0("CLASS", 1);
    public static final c0 CATEGORY = new c0("CATEGORY", 2);
    public static final c0 SUBCATEGORY = new c0("SUBCATEGORY", 3);

    /* compiled from: TaxonomyDepth.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14813a;

        static {
            int[] iArr = new int[c0.values().length];
            try {
                iArr[c0.SUBCATEGORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c0.GENDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c0.CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c0.CATEGORY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14813a = iArr;
        }
    }

    private static final /* synthetic */ c0[] $values() {
        return new c0[]{GENDER, CLASS, CATEGORY, SUBCATEGORY};
    }

    static {
        c0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private c0(String str, int i10) {
    }

    @NotNull
    public static fs.a<c0> getEntries() {
        return $ENTRIES;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) $VALUES.clone();
    }

    @NotNull
    public final c0 childTaxonomy() {
        int i10 = a.f14813a[ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return SUBCATEGORY;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return CATEGORY;
            }
            return CLASS;
        }
        throw new UnsupportedOperationException(this + " is bottom.");
    }

    public final boolean hasChildTaxonomy() {
        if (a.f14813a[ordinal()] != 1) {
            return true;
        }
        return false;
    }
}
