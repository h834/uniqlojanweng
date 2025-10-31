package com.fastretailing.data.review.entity;

import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewCountsResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ReviewCountsResult {

    @b("helpfulCount")
    private final int helpfulCount;

    @b("reportAbuseCount")
    private final int reportAbuseCount;

    public ReviewCountsResult(int i10, int i11) {
        this.helpfulCount = i10;
        this.reportAbuseCount = i11;
    }

    public static /* synthetic */ ReviewCountsResult copy$default(ReviewCountsResult reviewCountsResult, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = reviewCountsResult.helpfulCount;
        }
        if ((i12 & 2) != 0) {
            i11 = reviewCountsResult.reportAbuseCount;
        }
        return reviewCountsResult.copy(i10, i11);
    }

    public final int component1() {
        return this.helpfulCount;
    }

    public final int component2() {
        return this.reportAbuseCount;
    }

    @NotNull
    public final ReviewCountsResult copy(int i10, int i11) {
        return new ReviewCountsResult(i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReviewCountsResult)) {
            return false;
        }
        ReviewCountsResult reviewCountsResult = (ReviewCountsResult) obj;
        if (this.helpfulCount == reviewCountsResult.helpfulCount && this.reportAbuseCount == reviewCountsResult.reportAbuseCount) {
            return true;
        }
        return false;
    }

    public final int getHelpfulCount() {
        return this.helpfulCount;
    }

    public final int getReportAbuseCount() {
        return this.reportAbuseCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.reportAbuseCount) + (Integer.hashCode(this.helpfulCount) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReviewCountsResult(helpfulCount=");
        sb2.append(this.helpfulCount);
        sb2.append(", reportAbuseCount=");
        return androidx.activity.b.g(sb2, this.reportAbuseCount, ')');
    }
}
