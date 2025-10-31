package com.fastretailing.data.bodygram.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GarmentSupportResponse.kt */
@Metadata
/* loaded from: classes.dex */
public final class GarmentSupport {

    @b("sessionId")
    @NotNull
    private final String sessionId;

    @b("supported")
    @NotNull
    private String supportType;

    @b("productId")
    private final SupportedProduct supportedProduct;

    public GarmentSupport(SupportedProduct supportedProduct, @NotNull String supportType, @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(supportType, "supportType");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.supportedProduct = supportedProduct;
        this.supportType = supportType;
        this.sessionId = sessionId;
    }

    public static /* synthetic */ GarmentSupport copy$default(GarmentSupport garmentSupport, SupportedProduct supportedProduct, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            supportedProduct = garmentSupport.supportedProduct;
        }
        if ((i10 & 2) != 0) {
            str = garmentSupport.supportType;
        }
        if ((i10 & 4) != 0) {
            str2 = garmentSupport.sessionId;
        }
        return garmentSupport.copy(supportedProduct, str, str2);
    }

    public final SupportedProduct component1() {
        return this.supportedProduct;
    }

    @NotNull
    public final String component2() {
        return this.supportType;
    }

    @NotNull
    public final String component3() {
        return this.sessionId;
    }

    @NotNull
    public final GarmentSupport copy(SupportedProduct supportedProduct, @NotNull String supportType, @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(supportType, "supportType");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new GarmentSupport(supportedProduct, supportType, sessionId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GarmentSupport)) {
            return false;
        }
        GarmentSupport garmentSupport = (GarmentSupport) obj;
        if (Intrinsics.a(this.supportedProduct, garmentSupport.supportedProduct) && Intrinsics.a(this.supportType, garmentSupport.supportType) && Intrinsics.a(this.sessionId, garmentSupport.sessionId)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final String getSupportType() {
        return this.supportType;
    }

    public final SupportedProduct getSupportedProduct() {
        return this.supportedProduct;
    }

    public int hashCode() {
        int hashCode;
        SupportedProduct supportedProduct = this.supportedProduct;
        if (supportedProduct == null) {
            hashCode = 0;
        } else {
            hashCode = supportedProduct.hashCode();
        }
        return this.sessionId.hashCode() + a.d(this.supportType, hashCode * 31, 31);
    }

    public final void setSupportType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.supportType = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("GarmentSupport(supportedProduct=");
        sb2.append(this.supportedProduct);
        sb2.append(", supportType=");
        sb2.append(this.supportType);
        sb2.append(", sessionId=");
        return androidx.activity.b.h(sb2, this.sessionId, ')');
    }
}
