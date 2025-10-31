package com.fastretailing.data.product.entity;

import fs.a;
import fs.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StyleHintUnit.kt */
@Metadata
/* loaded from: classes.dex */
public final class StyleHintUnit {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ StyleHintUnit[] $VALUES;
    public static final StyleHintUnit CM = new StyleHintUnit("CM", 0, "cm");
    public static final StyleHintUnit INCH = new StyleHintUnit("INCH", 1, "inch");

    @NotNull
    private final String apiRequestVal;

    private static final /* synthetic */ StyleHintUnit[] $values() {
        return new StyleHintUnit[]{CM, INCH};
    }

    static {
        StyleHintUnit[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
    }

    private StyleHintUnit(String str, int i10, String str2) {
        this.apiRequestVal = str2;
    }

    @NotNull
    public static a<StyleHintUnit> getEntries() {
        return $ENTRIES;
    }

    public static StyleHintUnit valueOf(String str) {
        return (StyleHintUnit) Enum.valueOf(StyleHintUnit.class, str);
    }

    public static StyleHintUnit[] values() {
        return (StyleHintUnit[]) $VALUES.clone();
    }

    @NotNull
    public final String getApiRequestVal() {
        return this.apiRequestVal;
    }
}
