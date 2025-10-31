package com.fastretailing.data.bodygram.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GetRecommendedSizeRequest.kt */
@Metadata
/* loaded from: classes.dex */
public final class GetRecommendedSizeRequest {

    @b("clientKey")
    @NotNull
    private final String clientKey;

    @b("estimation_token")
    @NotNull
    private final EstimationToken estimationToken;

    @b("productInfo")
    @NotNull
    private final BodyGramProductInfo productInfo;

    public GetRecommendedSizeRequest(@NotNull String clientKey, @NotNull EstimationToken estimationToken, @NotNull BodyGramProductInfo productInfo) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(estimationToken, "estimationToken");
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        this.clientKey = clientKey;
        this.estimationToken = estimationToken;
        this.productInfo = productInfo;
    }

    public static /* synthetic */ GetRecommendedSizeRequest copy$default(GetRecommendedSizeRequest getRecommendedSizeRequest, String str, EstimationToken estimationToken, BodyGramProductInfo bodyGramProductInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = getRecommendedSizeRequest.clientKey;
        }
        if ((i10 & 2) != 0) {
            estimationToken = getRecommendedSizeRequest.estimationToken;
        }
        if ((i10 & 4) != 0) {
            bodyGramProductInfo = getRecommendedSizeRequest.productInfo;
        }
        return getRecommendedSizeRequest.copy(str, estimationToken, bodyGramProductInfo);
    }

    @NotNull
    public final String component1() {
        return this.clientKey;
    }

    @NotNull
    public final EstimationToken component2() {
        return this.estimationToken;
    }

    @NotNull
    public final BodyGramProductInfo component3() {
        return this.productInfo;
    }

    @NotNull
    public final GetRecommendedSizeRequest copy(@NotNull String clientKey, @NotNull EstimationToken estimationToken, @NotNull BodyGramProductInfo productInfo) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(estimationToken, "estimationToken");
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        return new GetRecommendedSizeRequest(clientKey, estimationToken, productInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetRecommendedSizeRequest)) {
            return false;
        }
        GetRecommendedSizeRequest getRecommendedSizeRequest = (GetRecommendedSizeRequest) obj;
        if (Intrinsics.a(this.clientKey, getRecommendedSizeRequest.clientKey) && Intrinsics.a(this.estimationToken, getRecommendedSizeRequest.estimationToken) && Intrinsics.a(this.productInfo, getRecommendedSizeRequest.productInfo)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getClientKey() {
        return this.clientKey;
    }

    @NotNull
    public final EstimationToken getEstimationToken() {
        return this.estimationToken;
    }

    @NotNull
    public final BodyGramProductInfo getProductInfo() {
        return this.productInfo;
    }

    public int hashCode() {
        return this.productInfo.hashCode() + ((this.estimationToken.hashCode() + (this.clientKey.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "GetRecommendedSizeRequest(clientKey=" + this.clientKey + ", estimationToken=" + this.estimationToken + ", productInfo=" + this.productInfo + ')';
    }
}
