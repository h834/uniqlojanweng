package com.fastretailing.data.collection.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionProductsIdsV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionProductsIdsV1 {

    @b("colorCode")
    @NotNull
    private final String colorCode;

    @b("l1Id")
    @NotNull
    private final String l1Id;

    @b("pldCode")
    private final String pldCode;

    @b("sizeCode")
    private final String sizeCode;

    public CollectionProductsIdsV1(@NotNull String l1Id, @NotNull String colorCode, String str, String str2) {
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(colorCode, "colorCode");
        this.l1Id = l1Id;
        this.colorCode = colorCode;
        this.sizeCode = str;
        this.pldCode = str2;
    }

    public static /* synthetic */ CollectionProductsIdsV1 copy$default(CollectionProductsIdsV1 collectionProductsIdsV1, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = collectionProductsIdsV1.l1Id;
        }
        if ((i10 & 2) != 0) {
            str2 = collectionProductsIdsV1.colorCode;
        }
        if ((i10 & 4) != 0) {
            str3 = collectionProductsIdsV1.sizeCode;
        }
        if ((i10 & 8) != 0) {
            str4 = collectionProductsIdsV1.pldCode;
        }
        return collectionProductsIdsV1.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.l1Id;
    }

    @NotNull
    public final String component2() {
        return this.colorCode;
    }

    public final String component3() {
        return this.sizeCode;
    }

    public final String component4() {
        return this.pldCode;
    }

    @NotNull
    public final CollectionProductsIdsV1 copy(@NotNull String l1Id, @NotNull String colorCode, String str, String str2) {
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(colorCode, "colorCode");
        return new CollectionProductsIdsV1(l1Id, colorCode, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionProductsIdsV1)) {
            return false;
        }
        CollectionProductsIdsV1 collectionProductsIdsV1 = (CollectionProductsIdsV1) obj;
        if (Intrinsics.a(this.l1Id, collectionProductsIdsV1.l1Id) && Intrinsics.a(this.colorCode, collectionProductsIdsV1.colorCode) && Intrinsics.a(this.sizeCode, collectionProductsIdsV1.sizeCode) && Intrinsics.a(this.pldCode, collectionProductsIdsV1.pldCode)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getColorCode() {
        return this.colorCode;
    }

    @NotNull
    public final String getL1Id() {
        return this.l1Id;
    }

    public final String getPldCode() {
        return this.pldCode;
    }

    public final String getSizeCode() {
        return this.sizeCode;
    }

    public int hashCode() {
        int hashCode;
        int d5 = a.d(this.colorCode, this.l1Id.hashCode() * 31, 31);
        String str = this.sizeCode;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str2 = this.pldCode;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionProductsIdsV1(l1Id=");
        sb2.append(this.l1Id);
        sb2.append(", colorCode=");
        sb2.append(this.colorCode);
        sb2.append(", sizeCode=");
        sb2.append(this.sizeCode);
        sb2.append(", pldCode=");
        return androidx.activity.b.h(sb2, this.pldCode, ')');
    }
}
