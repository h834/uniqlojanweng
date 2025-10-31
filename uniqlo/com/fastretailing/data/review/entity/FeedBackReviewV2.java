package com.fastretailing.data.review.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FeedBackReviewV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class FeedBackReviewV2 {

    @b("bvId")
    private final int bvId;

    @b("feedback")
    @NotNull
    private final FeedbackType feedbackType;

    public FeedBackReviewV2(int i10, @NotNull FeedbackType feedbackType) {
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        this.bvId = i10;
        this.feedbackType = feedbackType;
    }

    public static /* synthetic */ FeedBackReviewV2 copy$default(FeedBackReviewV2 feedBackReviewV2, int i10, FeedbackType feedbackType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = feedBackReviewV2.bvId;
        }
        if ((i11 & 2) != 0) {
            feedbackType = feedBackReviewV2.feedbackType;
        }
        return feedBackReviewV2.copy(i10, feedbackType);
    }

    public final int component1() {
        return this.bvId;
    }

    @NotNull
    public final FeedbackType component2() {
        return this.feedbackType;
    }

    @NotNull
    public final FeedBackReviewV2 copy(int i10, @NotNull FeedbackType feedbackType) {
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        return new FeedBackReviewV2(i10, feedbackType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedBackReviewV2)) {
            return false;
        }
        FeedBackReviewV2 feedBackReviewV2 = (FeedBackReviewV2) obj;
        if (this.bvId == feedBackReviewV2.bvId && this.feedbackType == feedBackReviewV2.feedbackType) {
            return true;
        }
        return false;
    }

    public final int getBvId() {
        return this.bvId;
    }

    @NotNull
    public final FeedbackType getFeedbackType() {
        return this.feedbackType;
    }

    public int hashCode() {
        return this.feedbackType.hashCode() + (Integer.hashCode(this.bvId) * 31);
    }

    @NotNull
    public String toString() {
        return "FeedBackReviewV2(bvId=" + this.bvId + ", feedbackType=" + this.feedbackType + ')';
    }
}
