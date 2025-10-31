package com.fastretailing.data.collection.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BackInStock.kt */
@Metadata
/* loaded from: classes.dex */
public final class BackInStock {

    @b("colorCode")
    @NotNull
    private final String colorCode;

    @b("l2Id")
    @NotNull
    private final String l2Id;

    @b("pldCode")
    @NotNull
    private final String pldCode;

    @b("productId")
    @NotNull
    private final String productId;

    @b("sizeCode")
    @NotNull
    private final String sizeCode;

    public BackInStock(@NotNull String l2Id, @NotNull String productId, @NotNull String colorCode, @NotNull String sizeCode, @NotNull String pldCode) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(colorCode, "colorCode");
        Intrinsics.checkNotNullParameter(sizeCode, "sizeCode");
        Intrinsics.checkNotNullParameter(pldCode, "pldCode");
        this.l2Id = l2Id;
        this.productId = productId;
        this.colorCode = colorCode;
        this.sizeCode = sizeCode;
        this.pldCode = pldCode;
    }

    public static /* synthetic */ BackInStock copy$default(BackInStock backInStock, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = backInStock.l2Id;
        }
        if ((i10 & 2) != 0) {
            str2 = backInStock.productId;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = backInStock.colorCode;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = backInStock.sizeCode;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = backInStock.pldCode;
        }
        return backInStock.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.l2Id;
    }

    @NotNull
    public final String component2() {
        return this.productId;
    }

    @NotNull
    public final String component3() {
        return this.colorCode;
    }

    @NotNull
    public final String component4() {
        return this.sizeCode;
    }

    @NotNull
    public final String component5() {
        return this.pldCode;
    }

    @NotNull
    public final BackInStock copy(@NotNull String l2Id, @NotNull String productId, @NotNull String colorCode, @NotNull String sizeCode, @NotNull String pldCode) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(colorCode, "colorCode");
        Intrinsics.checkNotNullParameter(sizeCode, "sizeCode");
        Intrinsics.checkNotNullParameter(pldCode, "pldCode");
        return new BackInStock(l2Id, productId, colorCode, sizeCode, pldCode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackInStock)) {
            return false;
        }
        BackInStock backInStock = (BackInStock) obj;
        if (Intrinsics.a(this.l2Id, backInStock.l2Id) && Intrinsics.a(this.productId, backInStock.productId) && Intrinsics.a(this.colorCode, backInStock.colorCode) && Intrinsics.a(this.sizeCode, backInStock.sizeCode) && Intrinsics.a(this.pldCode, backInStock.pldCode)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getColorCode() {
        return this.colorCode;
    }

    @NotNull
    public final String getL2Id() {
        return this.l2Id;
    }

    @NotNull
    public final String getPldCode() {
        return this.pldCode;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getSizeCode() {
        return this.sizeCode;
    }

    public int hashCode() {
        return this.pldCode.hashCode() + a.d(this.sizeCode, a.d(this.colorCode, a.d(this.productId, this.l2Id.hashCode() * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BackInStock(l2Id=");
        sb2.append(this.l2Id);
        sb2.append(", productId=");
        sb2.append(this.productId);
        sb2.append(", colorCode=");
        sb2.append(this.colorCode);
        sb2.append(", sizeCode=");
        sb2.append(this.sizeCode);
        sb2.append(", pldCode=");
        return androidx.activity.b.h(sb2, this.pldCode, ')');
    }
}
