package com.fastretailing.data.bodygram.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GetGarmentSupportRequest.kt */
@Metadata
/* loaded from: classes.dex */
public final class GetGarmentSupportRequest {

    @b("clientKey")
    @NotNull
    private final String clientKey;

    @b("productInfo")
    @NotNull
    private final BodyGramProductInfo productInfo;

    public GetGarmentSupportRequest(@NotNull String clientKey, @NotNull BodyGramProductInfo productInfo) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        this.clientKey = clientKey;
        this.productInfo = productInfo;
    }

    public static /* synthetic */ GetGarmentSupportRequest copy$default(GetGarmentSupportRequest getGarmentSupportRequest, String str, BodyGramProductInfo bodyGramProductInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = getGarmentSupportRequest.clientKey;
        }
        if ((i10 & 2) != 0) {
            bodyGramProductInfo = getGarmentSupportRequest.productInfo;
        }
        return getGarmentSupportRequest.copy(str, bodyGramProductInfo);
    }

    @NotNull
    public final String component1() {
        return this.clientKey;
    }

    @NotNull
    public final BodyGramProductInfo component2() {
        return this.productInfo;
    }

    @NotNull
    public final GetGarmentSupportRequest copy(@NotNull String clientKey, @NotNull BodyGramProductInfo productInfo) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        return new GetGarmentSupportRequest(clientKey, productInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetGarmentSupportRequest)) {
            return false;
        }
        GetGarmentSupportRequest getGarmentSupportRequest = (GetGarmentSupportRequest) obj;
        if (Intrinsics.a(this.clientKey, getGarmentSupportRequest.clientKey) && Intrinsics.a(this.productInfo, getGarmentSupportRequest.productInfo)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getClientKey() {
        return this.clientKey;
    }

    @NotNull
    public final BodyGramProductInfo getProductInfo() {
        return this.productInfo;
    }

    public int hashCode() {
        return this.productInfo.hashCode() + (this.clientKey.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "GetGarmentSupportRequest(clientKey=" + this.clientKey + ", productInfo=" + this.productInfo + ')';
    }
}
