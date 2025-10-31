package com.fastretailing.data.product.entity;

import fs.a;
import fs.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StyleHintGender.kt */
@Metadata
/* loaded from: classes.dex */
public final class StyleHintGender {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ StyleHintGender[] $VALUES;

    @NotNull
    private final String apiRequestVal;
    public static final StyleHintGender ALL = new StyleHintGender("ALL", 0, "");
    public static final StyleHintGender WOMEN = new StyleHintGender("WOMEN", 1, "women");
    public static final StyleHintGender MEN = new StyleHintGender("MEN", 2, "men");
    public static final StyleHintGender KIDS_BABY = new StyleHintGender("KIDS_BABY", 3, "kids,baby");

    private static final /* synthetic */ StyleHintGender[] $values() {
        return new StyleHintGender[]{ALL, WOMEN, MEN, KIDS_BABY};
    }

    static {
        StyleHintGender[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
    }

    private StyleHintGender(String str, int i10, String str2) {
        this.apiRequestVal = str2;
    }

    @NotNull
    public static a<StyleHintGender> getEntries() {
        return $ENTRIES;
    }

    public static StyleHintGender valueOf(String str) {
        return (StyleHintGender) Enum.valueOf(StyleHintGender.class, str);
    }

    public static StyleHintGender[] values() {
        return (StyleHintGender[]) $VALUES.clone();
    }

    @NotNull
    public final String getApiRequestVal() {
        return this.apiRequestVal;
    }
}
