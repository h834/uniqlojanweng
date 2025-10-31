package com.fastretailing.data.storebasket.entity;

import a0.a;
import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class L2StoreBasketItem {

    @b("basketId")
    @NotNull
    private final String basketId;

    @b("colorName")
    private final String colorName;

    @b("communicationCode")
    @NotNull
    private final String communicationCode;

    @b("itemName")
    private final String itemName;

    @b("l2Id")
    private final String l2Id;

    @b("pldName")
    private final String pldName;

    @b("priceGroup")
    @NotNull
    private final String priceGroup;

    @b("quantity")
    private final int quantity;

    @b("sizeName")
    private final String sizeName;

    @b("storeId")
    @NotNull
    private final String storeId;

    public L2StoreBasketItem(String str, @NotNull String str2, @NotNull String str3, int i10, String str4, String str5, String str6, String str7, @NotNull String str8, @NotNull String str9) {
        a.t(str2, "priceGroup", str3, "communicationCode", str8, "storeId", str9, "basketId");
        this.l2Id = str;
        this.priceGroup = str2;
        this.communicationCode = str3;
        this.quantity = i10;
        this.itemName = str4;
        this.colorName = str5;
        this.sizeName = str6;
        this.pldName = str7;
        this.storeId = str8;
        this.basketId = str9;
    }

    public static /* synthetic */ L2StoreBasketItem copy$default(L2StoreBasketItem l2StoreBasketItem, String str, String str2, String str3, int i10, String str4, String str5, String str6, String str7, String str8, String str9, int i11, Object obj) {
        String str10;
        String str11;
        String str12;
        int i12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        if ((i11 & 1) != 0) {
            str10 = l2StoreBasketItem.l2Id;
        } else {
            str10 = str;
        }
        if ((i11 & 2) != 0) {
            str11 = l2StoreBasketItem.priceGroup;
        } else {
            str11 = str2;
        }
        if ((i11 & 4) != 0) {
            str12 = l2StoreBasketItem.communicationCode;
        } else {
            str12 = str3;
        }
        if ((i11 & 8) != 0) {
            i12 = l2StoreBasketItem.quantity;
        } else {
            i12 = i10;
        }
        if ((i11 & 16) != 0) {
            str13 = l2StoreBasketItem.itemName;
        } else {
            str13 = str4;
        }
        if ((i11 & 32) != 0) {
            str14 = l2StoreBasketItem.colorName;
        } else {
            str14 = str5;
        }
        if ((i11 & 64) != 0) {
            str15 = l2StoreBasketItem.sizeName;
        } else {
            str15 = str6;
        }
        if ((i11 & 128) != 0) {
            str16 = l2StoreBasketItem.pldName;
        } else {
            str16 = str7;
        }
        if ((i11 & 256) != 0) {
            str17 = l2StoreBasketItem.storeId;
        } else {
            str17 = str8;
        }
        if ((i11 & 512) != 0) {
            str18 = l2StoreBasketItem.basketId;
        } else {
            str18 = str9;
        }
        return l2StoreBasketItem.copy(str10, str11, str12, i12, str13, str14, str15, str16, str17, str18);
    }

    public final String component1() {
        return this.l2Id;
    }

    @NotNull
    public final String component10() {
        return this.basketId;
    }

    @NotNull
    public final String component2() {
        return this.priceGroup;
    }

    @NotNull
    public final String component3() {
        return this.communicationCode;
    }

    public final int component4() {
        return this.quantity;
    }

    public final String component5() {
        return this.itemName;
    }

    public final String component6() {
        return this.colorName;
    }

    public final String component7() {
        return this.sizeName;
    }

    public final String component8() {
        return this.pldName;
    }

    @NotNull
    public final String component9() {
        return this.storeId;
    }

    @NotNull
    public final L2StoreBasketItem copy(String str, @NotNull String priceGroup, @NotNull String communicationCode, int i10, String str2, String str3, String str4, String str5, @NotNull String storeId, @NotNull String basketId) {
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        return new L2StoreBasketItem(str, priceGroup, communicationCode, i10, str2, str3, str4, str5, storeId, basketId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L2StoreBasketItem)) {
            return false;
        }
        L2StoreBasketItem l2StoreBasketItem = (L2StoreBasketItem) obj;
        if (Intrinsics.a(this.l2Id, l2StoreBasketItem.l2Id) && Intrinsics.a(this.priceGroup, l2StoreBasketItem.priceGroup) && Intrinsics.a(this.communicationCode, l2StoreBasketItem.communicationCode) && this.quantity == l2StoreBasketItem.quantity && Intrinsics.a(this.itemName, l2StoreBasketItem.itemName) && Intrinsics.a(this.colorName, l2StoreBasketItem.colorName) && Intrinsics.a(this.sizeName, l2StoreBasketItem.sizeName) && Intrinsics.a(this.pldName, l2StoreBasketItem.pldName) && Intrinsics.a(this.storeId, l2StoreBasketItem.storeId) && Intrinsics.a(this.basketId, l2StoreBasketItem.basketId)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getBasketId() {
        return this.basketId;
    }

    public final String getColorName() {
        return this.colorName;
    }

    @NotNull
    public final String getCommunicationCode() {
        return this.communicationCode;
    }

    public final String getItemName() {
        return this.itemName;
    }

    public final String getL2Id() {
        return this.l2Id;
    }

    public final String getPldName() {
        return this.pldName;
    }

    @NotNull
    public final String getPriceGroup() {
        return this.priceGroup;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getSizeName() {
        return this.sizeName;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String str = this.l2Id;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = x.c(this.quantity, a.d(this.communicationCode, a.d(this.priceGroup, hashCode * 31, 31), 31), 31);
        String str2 = this.itemName;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (c10 + hashCode2) * 31;
        String str3 = this.colorName;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        String str4 = this.sizeName;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        String str5 = this.pldName;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return this.basketId.hashCode() + a.d(this.storeId, (i13 + i10) * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("L2StoreBasketItem(l2Id=");
        sb2.append(this.l2Id);
        sb2.append(", priceGroup=");
        sb2.append(this.priceGroup);
        sb2.append(", communicationCode=");
        sb2.append(this.communicationCode);
        sb2.append(", quantity=");
        sb2.append(this.quantity);
        sb2.append(", itemName=");
        sb2.append(this.itemName);
        sb2.append(", colorName=");
        sb2.append(this.colorName);
        sb2.append(", sizeName=");
        sb2.append(this.sizeName);
        sb2.append(", pldName=");
        sb2.append(this.pldName);
        sb2.append(", storeId=");
        sb2.append(this.storeId);
        sb2.append(", basketId=");
        return androidx.activity.b.h(sb2, this.basketId, ')');
    }
}
