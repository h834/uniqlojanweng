package com.fastretailing.data.review.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReviewAgeRange.kt */
@Metadata
/* loaded from: classes.dex */
public final class ReviewAgeRange {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ReviewAgeRange[] $VALUES;

    @b("-1")
    public static final ReviewAgeRange UNHANDLED = new ReviewAgeRange("UNHANDLED", 0);

    @b("0")
    public static final ReviewAgeRange AGE_0_TO_6_MONTHS = new ReviewAgeRange("AGE_0_TO_6_MONTHS", 1);

    @b("1")
    public static final ReviewAgeRange AGE_7_TO_12_MONTHS = new ReviewAgeRange("AGE_7_TO_12_MONTHS", 2);

    @b("2")
    public static final ReviewAgeRange AGE_1_TO_2 = new ReviewAgeRange("AGE_1_TO_2", 3);

    @b("3")
    public static final ReviewAgeRange AGE_2_TO_3 = new ReviewAgeRange("AGE_2_TO_3", 4);

    @b("4")
    public static final ReviewAgeRange AGE_4_TO_6 = new ReviewAgeRange("AGE_4_TO_6", 5);

    @b("5")
    public static final ReviewAgeRange AGE_7_TO_9 = new ReviewAgeRange("AGE_7_TO_9", 6);

    @b("6")
    public static final ReviewAgeRange AGE_10_TO_14 = new ReviewAgeRange("AGE_10_TO_14", 7);

    @b("7")
    public static final ReviewAgeRange AGE_15_TO_19 = new ReviewAgeRange("AGE_15_TO_19", 8);

    @b("8")
    public static final ReviewAgeRange AGE_20_TO_24 = new ReviewAgeRange("AGE_20_TO_24", 9);

    @b("9")
    public static final ReviewAgeRange AGE_25_TO_34 = new ReviewAgeRange("AGE_25_TO_34", 10);

    @b("10")
    public static final ReviewAgeRange AGE_35_TO_44 = new ReviewAgeRange("AGE_35_TO_44", 11);

    @b("11")
    public static final ReviewAgeRange AGE_45_TO_54 = new ReviewAgeRange("AGE_45_TO_54", 12);

    @b("12")
    public static final ReviewAgeRange AGE_55_TO_64 = new ReviewAgeRange("AGE_55_TO_64", 13);

    @b("13")
    public static final ReviewAgeRange AGE_65_OR_OVER = new ReviewAgeRange("AGE_65_OR_OVER", 14);

    private static final /* synthetic */ ReviewAgeRange[] $values() {
        return new ReviewAgeRange[]{UNHANDLED, AGE_0_TO_6_MONTHS, AGE_7_TO_12_MONTHS, AGE_1_TO_2, AGE_2_TO_3, AGE_4_TO_6, AGE_7_TO_9, AGE_10_TO_14, AGE_15_TO_19, AGE_20_TO_24, AGE_25_TO_34, AGE_35_TO_44, AGE_45_TO_54, AGE_55_TO_64, AGE_65_OR_OVER};
    }

    static {
        ReviewAgeRange[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private ReviewAgeRange(String str, int i10) {
    }

    @NotNull
    public static a<ReviewAgeRange> getEntries() {
        return $ENTRIES;
    }

    public static ReviewAgeRange valueOf(String str) {
        return (ReviewAgeRange) Enum.valueOf(ReviewAgeRange.class, str);
    }

    public static ReviewAgeRange[] values() {
        return (ReviewAgeRange[]) $VALUES.clone();
    }
}
