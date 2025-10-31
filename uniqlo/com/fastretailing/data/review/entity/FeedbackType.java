package com.fastretailing.data.review.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FeedbackType.kt */
@Metadata
/* loaded from: classes.dex */
public final class FeedbackType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FeedbackType[] $VALUES;

    @b("like")
    public static final FeedbackType LIKE = new FeedbackType("LIKE", 0);

    @b("report_abuse")
    public static final FeedbackType REPORT_ABUSE = new FeedbackType("REPORT_ABUSE", 1);

    private static final /* synthetic */ FeedbackType[] $values() {
        return new FeedbackType[]{LIKE, REPORT_ABUSE};
    }

    static {
        FeedbackType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private FeedbackType(String str, int i10) {
    }

    @NotNull
    public static a<FeedbackType> getEntries() {
        return $ENTRIES;
    }

    public static FeedbackType valueOf(String str) {
        return (FeedbackType) Enum.valueOf(FeedbackType.class, str);
    }

    public static FeedbackType[] values() {
        return (FeedbackType[]) $VALUES.clone();
    }
}
