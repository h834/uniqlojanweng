package com.fastretailing.data.bodygram.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendedSizeResponse.kt */
@Metadata
/* loaded from: classes.dex */
public final class RecommendedSizeResponse {

    @b("recommendation")
    @NotNull
    private final Recommendation recommendation;

    /* compiled from: RecommendedSizeResponse.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Recommendation {

        @b("recommendedSize")
        @NotNull
        private final String recommendedSize;

        public Recommendation(@NotNull String recommendedSize) {
            Intrinsics.checkNotNullParameter(recommendedSize, "recommendedSize");
            this.recommendedSize = recommendedSize;
        }

        public static /* synthetic */ Recommendation copy$default(Recommendation recommendation, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = recommendation.recommendedSize;
            }
            return recommendation.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.recommendedSize;
        }

        @NotNull
        public final Recommendation copy(@NotNull String recommendedSize) {
            Intrinsics.checkNotNullParameter(recommendedSize, "recommendedSize");
            return new Recommendation(recommendedSize);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof Recommendation) && Intrinsics.a(this.recommendedSize, ((Recommendation) obj).recommendedSize)) {
                return true;
            }
            return false;
        }

        @NotNull
        public final String getRecommendedSize() {
            return this.recommendedSize;
        }

        public int hashCode() {
            return this.recommendedSize.hashCode();
        }

        @NotNull
        public String toString() {
            return androidx.activity.b.h(new StringBuilder("Recommendation(recommendedSize="), this.recommendedSize, ')');
        }
    }

    public RecommendedSizeResponse(@NotNull Recommendation recommendation) {
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        this.recommendation = recommendation;
    }

    public static /* synthetic */ RecommendedSizeResponse copy$default(RecommendedSizeResponse recommendedSizeResponse, Recommendation recommendation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            recommendation = recommendedSizeResponse.recommendation;
        }
        return recommendedSizeResponse.copy(recommendation);
    }

    @NotNull
    public final Recommendation component1() {
        return this.recommendation;
    }

    @NotNull
    public final RecommendedSizeResponse copy(@NotNull Recommendation recommendation) {
        Intrinsics.checkNotNullParameter(recommendation, "recommendation");
        return new RecommendedSizeResponse(recommendation);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof RecommendedSizeResponse) && Intrinsics.a(this.recommendation, ((RecommendedSizeResponse) obj).recommendation)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final Recommendation getRecommendation() {
        return this.recommendation;
    }

    public int hashCode() {
        return this.recommendation.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommendedSizeResponse(recommendation=" + this.recommendation + ')';
    }
}
