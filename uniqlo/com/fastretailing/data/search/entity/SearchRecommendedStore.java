package com.fastretailing.data.search.entity;

import a0.a;
import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchRecommendedStore.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchRecommendedStore {

    @b("businessStatus")
    @NotNull
    private final String businessStatus;

    @b("businessStatusComment")
    private final String businessStatusComment;

    @b("g1ImsStoreId6")
    @NotNull
    private final String g1ImsStoreId6;

    @b("irregularOpenTimeComment")
    private final String irregularOpenTimeComment;

    @b("isAlsoRecommendedStore")
    private final boolean isAlsoRecommendedStore;

    @b("orderAndPickFlag")
    private final boolean orderAndPickFlag;

    @b("storeId")
    @NotNull
    private final String storeId;

    @b("storeName")
    @NotNull
    private final String storeName;

    public SearchRecommendedStore(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z10, String str5, String str6, boolean z11) {
        a.t(str, "storeId", str2, "storeName", str3, "g1ImsStoreId6", str4, "businessStatus");
        this.storeId = str;
        this.storeName = str2;
        this.g1ImsStoreId6 = str3;
        this.businessStatus = str4;
        this.orderAndPickFlag = z10;
        this.businessStatusComment = str5;
        this.irregularOpenTimeComment = str6;
        this.isAlsoRecommendedStore = z11;
    }

    public static /* synthetic */ SearchRecommendedStore copy$default(SearchRecommendedStore searchRecommendedStore, String str, String str2, String str3, String str4, boolean z10, String str5, String str6, boolean z11, int i10, Object obj) {
        String str7;
        String str8;
        String str9;
        String str10;
        boolean z12;
        String str11;
        String str12;
        boolean z13;
        if ((i10 & 1) != 0) {
            str7 = searchRecommendedStore.storeId;
        } else {
            str7 = str;
        }
        if ((i10 & 2) != 0) {
            str8 = searchRecommendedStore.storeName;
        } else {
            str8 = str2;
        }
        if ((i10 & 4) != 0) {
            str9 = searchRecommendedStore.g1ImsStoreId6;
        } else {
            str9 = str3;
        }
        if ((i10 & 8) != 0) {
            str10 = searchRecommendedStore.businessStatus;
        } else {
            str10 = str4;
        }
        if ((i10 & 16) != 0) {
            z12 = searchRecommendedStore.orderAndPickFlag;
        } else {
            z12 = z10;
        }
        if ((i10 & 32) != 0) {
            str11 = searchRecommendedStore.businessStatusComment;
        } else {
            str11 = str5;
        }
        if ((i10 & 64) != 0) {
            str12 = searchRecommendedStore.irregularOpenTimeComment;
        } else {
            str12 = str6;
        }
        if ((i10 & 128) != 0) {
            z13 = searchRecommendedStore.isAlsoRecommendedStore;
        } else {
            z13 = z11;
        }
        return searchRecommendedStore.copy(str7, str8, str9, str10, z12, str11, str12, z13);
    }

    @NotNull
    public final String component1() {
        return this.storeId;
    }

    @NotNull
    public final String component2() {
        return this.storeName;
    }

    @NotNull
    public final String component3() {
        return this.g1ImsStoreId6;
    }

    @NotNull
    public final String component4() {
        return this.businessStatus;
    }

    public final boolean component5() {
        return this.orderAndPickFlag;
    }

    public final String component6() {
        return this.businessStatusComment;
    }

    public final String component7() {
        return this.irregularOpenTimeComment;
    }

    public final boolean component8() {
        return this.isAlsoRecommendedStore;
    }

    @NotNull
    public final SearchRecommendedStore copy(@NotNull String storeId, @NotNull String storeName, @NotNull String g1ImsStoreId6, @NotNull String businessStatus, boolean z10, String str, String str2, boolean z11) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        Intrinsics.checkNotNullParameter(businessStatus, "businessStatus");
        return new SearchRecommendedStore(storeId, storeName, g1ImsStoreId6, businessStatus, z10, str, str2, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchRecommendedStore)) {
            return false;
        }
        SearchRecommendedStore searchRecommendedStore = (SearchRecommendedStore) obj;
        if (Intrinsics.a(this.storeId, searchRecommendedStore.storeId) && Intrinsics.a(this.storeName, searchRecommendedStore.storeName) && Intrinsics.a(this.g1ImsStoreId6, searchRecommendedStore.g1ImsStoreId6) && Intrinsics.a(this.businessStatus, searchRecommendedStore.businessStatus) && this.orderAndPickFlag == searchRecommendedStore.orderAndPickFlag && Intrinsics.a(this.businessStatusComment, searchRecommendedStore.businessStatusComment) && Intrinsics.a(this.irregularOpenTimeComment, searchRecommendedStore.irregularOpenTimeComment) && this.isAlsoRecommendedStore == searchRecommendedStore.isAlsoRecommendedStore) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getBusinessStatus() {
        return this.businessStatus;
    }

    public final String getBusinessStatusComment() {
        return this.businessStatusComment;
    }

    @NotNull
    public final String getG1ImsStoreId6() {
        return this.g1ImsStoreId6;
    }

    public final String getIrregularOpenTimeComment() {
        return this.irregularOpenTimeComment;
    }

    public final boolean getOrderAndPickFlag() {
        return this.orderAndPickFlag;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    public final String getStoreName() {
        return this.storeName;
    }

    public int hashCode() {
        int hashCode;
        int d5 = f.d(this.orderAndPickFlag, a.d(this.businessStatus, a.d(this.g1ImsStoreId6, a.d(this.storeName, this.storeId.hashCode() * 31, 31), 31), 31), 31);
        String str = this.businessStatusComment;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str2 = this.irregularOpenTimeComment;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return Boolean.hashCode(this.isAlsoRecommendedStore) + ((i11 + i10) * 31);
    }

    public final boolean isAlsoRecommendedStore() {
        return this.isAlsoRecommendedStore;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchRecommendedStore(storeId=");
        sb2.append(this.storeId);
        sb2.append(", storeName=");
        sb2.append(this.storeName);
        sb2.append(", g1ImsStoreId6=");
        sb2.append(this.g1ImsStoreId6);
        sb2.append(", businessStatus=");
        sb2.append(this.businessStatus);
        sb2.append(", orderAndPickFlag=");
        sb2.append(this.orderAndPickFlag);
        sb2.append(", businessStatusComment=");
        sb2.append(this.businessStatusComment);
        sb2.append(", irregularOpenTimeComment=");
        sb2.append(this.irregularOpenTimeComment);
        sb2.append(", isAlsoRecommendedStore=");
        return f.l(sb2, this.isAlsoRecommendedStore, ')');
    }
}
