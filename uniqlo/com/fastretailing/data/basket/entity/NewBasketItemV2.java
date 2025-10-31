package com.fastretailing.data.basket.entity;

import a0.a;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewBasketItemV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class NewBasketItemV2 {

    @b("alterationList")
    private final List<AlterationDetailBasket> alterationList;

    @b("basketId")
    private final String basketId;

    @b("colorName")
    private final String colorName;

    @b("communicationCode")
    @NotNull
    private final String communicationCode;

    @b("itemName")
    private final String itemName;

    @b("l2Id")
    @NotNull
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

    public NewBasketItemV2(String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i10, String str5, String str6, String str7, String str8, List<AlterationDetailBasket> list) {
        x.l(str2, "l2Id", str3, "priceGroup", str4, "communicationCode");
        this.basketId = str;
        this.l2Id = str2;
        this.priceGroup = str3;
        this.communicationCode = str4;
        this.quantity = i10;
        this.itemName = str5;
        this.colorName = str6;
        this.sizeName = str7;
        this.pldName = str8;
        this.alterationList = list;
    }

    public static /* synthetic */ NewBasketItemV2 copy$default(NewBasketItemV2 newBasketItemV2, String str, String str2, String str3, String str4, int i10, String str5, String str6, String str7, String str8, List list, int i11, Object obj) {
        String str9;
        String str10;
        String str11;
        String str12;
        int i12;
        String str13;
        String str14;
        String str15;
        String str16;
        List list2;
        if ((i11 & 1) != 0) {
            str9 = newBasketItemV2.basketId;
        } else {
            str9 = str;
        }
        if ((i11 & 2) != 0) {
            str10 = newBasketItemV2.l2Id;
        } else {
            str10 = str2;
        }
        if ((i11 & 4) != 0) {
            str11 = newBasketItemV2.priceGroup;
        } else {
            str11 = str3;
        }
        if ((i11 & 8) != 0) {
            str12 = newBasketItemV2.communicationCode;
        } else {
            str12 = str4;
        }
        if ((i11 & 16) != 0) {
            i12 = newBasketItemV2.quantity;
        } else {
            i12 = i10;
        }
        if ((i11 & 32) != 0) {
            str13 = newBasketItemV2.itemName;
        } else {
            str13 = str5;
        }
        if ((i11 & 64) != 0) {
            str14 = newBasketItemV2.colorName;
        } else {
            str14 = str6;
        }
        if ((i11 & 128) != 0) {
            str15 = newBasketItemV2.sizeName;
        } else {
            str15 = str7;
        }
        if ((i11 & 256) != 0) {
            str16 = newBasketItemV2.pldName;
        } else {
            str16 = str8;
        }
        if ((i11 & 512) != 0) {
            list2 = newBasketItemV2.alterationList;
        } else {
            list2 = list;
        }
        return newBasketItemV2.copy(str9, str10, str11, str12, i12, str13, str14, str15, str16, list2);
    }

    public final String component1() {
        return this.basketId;
    }

    public final List<AlterationDetailBasket> component10() {
        return this.alterationList;
    }

    @NotNull
    public final String component2() {
        return this.l2Id;
    }

    @NotNull
    public final String component3() {
        return this.priceGroup;
    }

    @NotNull
    public final String component4() {
        return this.communicationCode;
    }

    public final int component5() {
        return this.quantity;
    }

    public final String component6() {
        return this.itemName;
    }

    public final String component7() {
        return this.colorName;
    }

    public final String component8() {
        return this.sizeName;
    }

    public final String component9() {
        return this.pldName;
    }

    @NotNull
    public final NewBasketItemV2 copy(String str, @NotNull String l2Id, @NotNull String priceGroup, @NotNull String communicationCode, int i10, String str2, String str3, String str4, String str5, List<AlterationDetailBasket> list) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        return new NewBasketItemV2(str, l2Id, priceGroup, communicationCode, i10, str2, str3, str4, str5, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewBasketItemV2)) {
            return false;
        }
        NewBasketItemV2 newBasketItemV2 = (NewBasketItemV2) obj;
        if (Intrinsics.a(this.basketId, newBasketItemV2.basketId) && Intrinsics.a(this.l2Id, newBasketItemV2.l2Id) && Intrinsics.a(this.priceGroup, newBasketItemV2.priceGroup) && Intrinsics.a(this.communicationCode, newBasketItemV2.communicationCode) && this.quantity == newBasketItemV2.quantity && Intrinsics.a(this.itemName, newBasketItemV2.itemName) && Intrinsics.a(this.colorName, newBasketItemV2.colorName) && Intrinsics.a(this.sizeName, newBasketItemV2.sizeName) && Intrinsics.a(this.pldName, newBasketItemV2.pldName) && Intrinsics.a(this.alterationList, newBasketItemV2.alterationList)) {
            return true;
        }
        return false;
    }

    public final List<AlterationDetailBasket> getAlterationList() {
        return this.alterationList;
    }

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

    @NotNull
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

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        String str = this.basketId;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = x.c(this.quantity, a.d(this.communicationCode, a.d(this.priceGroup, a.d(this.l2Id, hashCode * 31, 31), 31), 31), 31);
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
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        List<AlterationDetailBasket> list = this.alterationList;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NewBasketItemV2(basketId=");
        sb2.append(this.basketId);
        sb2.append(", l2Id=");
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
        sb2.append(", alterationList=");
        return x.j(sb2, this.alterationList, ')');
    }
}
