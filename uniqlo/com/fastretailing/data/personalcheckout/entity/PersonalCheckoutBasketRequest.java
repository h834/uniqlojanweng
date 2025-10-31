package com.fastretailing.data.personalcheckout.entity;

import a0.a;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersonalCheckoutBasketRequest.kt */
@Metadata
/* loaded from: classes.dex */
public final class PersonalCheckoutBasketRequest {

    @b("items")
    @NotNull
    private final List<Item> items;

    @b("storeId")
    @NotNull
    private final String storeId;

    @b("storeName")
    @NotNull
    private final String storeName;

    /* compiled from: PersonalCheckoutBasketRequest.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Item {

        @b("colorName")
        @NotNull
        private final String colorName;

        @b("communicationCode")
        @NotNull
        private final String communicationCode;

        @b("imsL2Id")
        @NotNull
        private final String imsL2Id;

        @b("itemName")
        @NotNull
        private final String itemName;

        @b("pldName")
        @NotNull
        private final String pldName;

        @b("pluInfo")
        @NotNull
        private final List<PluInfo> pluInfo;

        @b("quantity")
        private final int quantity;

        @b("sizeName")
        @NotNull
        private final String sizeName;

        /* compiled from: PersonalCheckoutBasketRequest.kt */
        @Metadata
        /* loaded from: classes.dex */
        public static final class PluInfo {

            @b("epc")
            @NotNull
            private final String epc;

            @b("l3Id")
            @NotNull
            private final String l3Id;

            public PluInfo(@NotNull String l3Id, @NotNull String epc) {
                Intrinsics.checkNotNullParameter(l3Id, "l3Id");
                Intrinsics.checkNotNullParameter(epc, "epc");
                this.l3Id = l3Id;
                this.epc = epc;
            }

            public static /* synthetic */ PluInfo copy$default(PluInfo pluInfo, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = pluInfo.l3Id;
                }
                if ((i10 & 2) != 0) {
                    str2 = pluInfo.epc;
                }
                return pluInfo.copy(str, str2);
            }

            @NotNull
            public final String component1() {
                return this.l3Id;
            }

            @NotNull
            public final String component2() {
                return this.epc;
            }

            @NotNull
            public final PluInfo copy(@NotNull String l3Id, @NotNull String epc) {
                Intrinsics.checkNotNullParameter(l3Id, "l3Id");
                Intrinsics.checkNotNullParameter(epc, "epc");
                return new PluInfo(l3Id, epc);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PluInfo)) {
                    return false;
                }
                PluInfo pluInfo = (PluInfo) obj;
                if (Intrinsics.a(this.l3Id, pluInfo.l3Id) && Intrinsics.a(this.epc, pluInfo.epc)) {
                    return true;
                }
                return false;
            }

            @NotNull
            public final String getEpc() {
                return this.epc;
            }

            @NotNull
            public final String getL3Id() {
                return this.l3Id;
            }

            public int hashCode() {
                return this.epc.hashCode() + (this.l3Id.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                StringBuilder sb2 = new StringBuilder("PluInfo(l3Id=");
                sb2.append(this.l3Id);
                sb2.append(", epc=");
                return androidx.activity.b.h(sb2, this.epc, ')');
            }
        }

        public Item(@NotNull String imsL2Id, @NotNull String communicationCode, int i10, @NotNull String itemName, @NotNull String colorName, @NotNull String sizeName, @NotNull String pldName, @NotNull List<PluInfo> pluInfo) {
            Intrinsics.checkNotNullParameter(imsL2Id, "imsL2Id");
            Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
            Intrinsics.checkNotNullParameter(itemName, "itemName");
            Intrinsics.checkNotNullParameter(colorName, "colorName");
            Intrinsics.checkNotNullParameter(sizeName, "sizeName");
            Intrinsics.checkNotNullParameter(pldName, "pldName");
            Intrinsics.checkNotNullParameter(pluInfo, "pluInfo");
            this.imsL2Id = imsL2Id;
            this.communicationCode = communicationCode;
            this.quantity = i10;
            this.itemName = itemName;
            this.colorName = colorName;
            this.sizeName = sizeName;
            this.pldName = pldName;
            this.pluInfo = pluInfo;
        }

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, int i10, String str3, String str4, String str5, String str6, List list, int i11, Object obj) {
            String str7;
            String str8;
            int i12;
            String str9;
            String str10;
            String str11;
            String str12;
            List list2;
            if ((i11 & 1) != 0) {
                str7 = item.imsL2Id;
            } else {
                str7 = str;
            }
            if ((i11 & 2) != 0) {
                str8 = item.communicationCode;
            } else {
                str8 = str2;
            }
            if ((i11 & 4) != 0) {
                i12 = item.quantity;
            } else {
                i12 = i10;
            }
            if ((i11 & 8) != 0) {
                str9 = item.itemName;
            } else {
                str9 = str3;
            }
            if ((i11 & 16) != 0) {
                str10 = item.colorName;
            } else {
                str10 = str4;
            }
            if ((i11 & 32) != 0) {
                str11 = item.sizeName;
            } else {
                str11 = str5;
            }
            if ((i11 & 64) != 0) {
                str12 = item.pldName;
            } else {
                str12 = str6;
            }
            if ((i11 & 128) != 0) {
                list2 = item.pluInfo;
            } else {
                list2 = list;
            }
            return item.copy(str7, str8, i12, str9, str10, str11, str12, list2);
        }

        @NotNull
        public final String component1() {
            return this.imsL2Id;
        }

        @NotNull
        public final String component2() {
            return this.communicationCode;
        }

        public final int component3() {
            return this.quantity;
        }

        @NotNull
        public final String component4() {
            return this.itemName;
        }

        @NotNull
        public final String component5() {
            return this.colorName;
        }

        @NotNull
        public final String component6() {
            return this.sizeName;
        }

        @NotNull
        public final String component7() {
            return this.pldName;
        }

        @NotNull
        public final List<PluInfo> component8() {
            return this.pluInfo;
        }

        @NotNull
        public final Item copy(@NotNull String imsL2Id, @NotNull String communicationCode, int i10, @NotNull String itemName, @NotNull String colorName, @NotNull String sizeName, @NotNull String pldName, @NotNull List<PluInfo> pluInfo) {
            Intrinsics.checkNotNullParameter(imsL2Id, "imsL2Id");
            Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
            Intrinsics.checkNotNullParameter(itemName, "itemName");
            Intrinsics.checkNotNullParameter(colorName, "colorName");
            Intrinsics.checkNotNullParameter(sizeName, "sizeName");
            Intrinsics.checkNotNullParameter(pldName, "pldName");
            Intrinsics.checkNotNullParameter(pluInfo, "pluInfo");
            return new Item(imsL2Id, communicationCode, i10, itemName, colorName, sizeName, pldName, pluInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Item)) {
                return false;
            }
            Item item = (Item) obj;
            if (Intrinsics.a(this.imsL2Id, item.imsL2Id) && Intrinsics.a(this.communicationCode, item.communicationCode) && this.quantity == item.quantity && Intrinsics.a(this.itemName, item.itemName) && Intrinsics.a(this.colorName, item.colorName) && Intrinsics.a(this.sizeName, item.sizeName) && Intrinsics.a(this.pldName, item.pldName) && Intrinsics.a(this.pluInfo, item.pluInfo)) {
                return true;
            }
            return false;
        }

        @NotNull
        public final String getColorName() {
            return this.colorName;
        }

        @NotNull
        public final String getCommunicationCode() {
            return this.communicationCode;
        }

        @NotNull
        public final String getImsL2Id() {
            return this.imsL2Id;
        }

        @NotNull
        public final String getItemName() {
            return this.itemName;
        }

        @NotNull
        public final String getPldName() {
            return this.pldName;
        }

        @NotNull
        public final List<PluInfo> getPluInfo() {
            return this.pluInfo;
        }

        public final int getQuantity() {
            return this.quantity;
        }

        @NotNull
        public final String getSizeName() {
            return this.sizeName;
        }

        public int hashCode() {
            return this.pluInfo.hashCode() + a.d(this.pldName, a.d(this.sizeName, a.d(this.colorName, a.d(this.itemName, x.c(this.quantity, a.d(this.communicationCode, this.imsL2Id.hashCode() * 31, 31), 31), 31), 31), 31), 31);
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Item(imsL2Id=");
            sb2.append(this.imsL2Id);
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
            sb2.append(", pluInfo=");
            return x.j(sb2, this.pluInfo, ')');
        }
    }

    public PersonalCheckoutBasketRequest(@NotNull String storeId, @NotNull String storeName, @NotNull List<Item> items) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        Intrinsics.checkNotNullParameter(items, "items");
        this.storeId = storeId;
        this.storeName = storeName;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonalCheckoutBasketRequest copy$default(PersonalCheckoutBasketRequest personalCheckoutBasketRequest, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = personalCheckoutBasketRequest.storeId;
        }
        if ((i10 & 2) != 0) {
            str2 = personalCheckoutBasketRequest.storeName;
        }
        if ((i10 & 4) != 0) {
            list = personalCheckoutBasketRequest.items;
        }
        return personalCheckoutBasketRequest.copy(str, str2, list);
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
    public final List<Item> component3() {
        return this.items;
    }

    @NotNull
    public final PersonalCheckoutBasketRequest copy(@NotNull String storeId, @NotNull String storeName, @NotNull List<Item> items) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        Intrinsics.checkNotNullParameter(items, "items");
        return new PersonalCheckoutBasketRequest(storeId, storeName, items);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonalCheckoutBasketRequest)) {
            return false;
        }
        PersonalCheckoutBasketRequest personalCheckoutBasketRequest = (PersonalCheckoutBasketRequest) obj;
        if (Intrinsics.a(this.storeId, personalCheckoutBasketRequest.storeId) && Intrinsics.a(this.storeName, personalCheckoutBasketRequest.storeName) && Intrinsics.a(this.items, personalCheckoutBasketRequest.items)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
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
        return this.items.hashCode() + a.d(this.storeName, this.storeId.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PersonalCheckoutBasketRequest(storeId=");
        sb2.append(this.storeId);
        sb2.append(", storeName=");
        sb2.append(this.storeName);
        sb2.append(", items=");
        return x.j(sb2, this.items, ')');
    }
}
