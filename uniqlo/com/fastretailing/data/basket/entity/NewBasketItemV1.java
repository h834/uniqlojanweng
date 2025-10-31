package com.fastretailing.data.basket.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewBasketItemV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class NewBasketItemV1 {

    @b("alterationList")
    private final List<AlterationDetailBasket> alterationList;

    @b("basketId")
    private final String basketId;

    @b("l2Id")
    private final String l2Id;

    @b("quantity")
    private final int quantity;

    public NewBasketItemV1(String str, String str2, int i10, List<AlterationDetailBasket> list) {
        this.basketId = str;
        this.l2Id = str2;
        this.quantity = i10;
        this.alterationList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewBasketItemV1 copy$default(NewBasketItemV1 newBasketItemV1, String str, String str2, int i10, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = newBasketItemV1.basketId;
        }
        if ((i11 & 2) != 0) {
            str2 = newBasketItemV1.l2Id;
        }
        if ((i11 & 4) != 0) {
            i10 = newBasketItemV1.quantity;
        }
        if ((i11 & 8) != 0) {
            list = newBasketItemV1.alterationList;
        }
        return newBasketItemV1.copy(str, str2, i10, list);
    }

    public final String component1() {
        return this.basketId;
    }

    public final String component2() {
        return this.l2Id;
    }

    public final int component3() {
        return this.quantity;
    }

    public final List<AlterationDetailBasket> component4() {
        return this.alterationList;
    }

    @NotNull
    public final NewBasketItemV1 copy(String str, String str2, int i10, List<AlterationDetailBasket> list) {
        return new NewBasketItemV1(str, str2, i10, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewBasketItemV1)) {
            return false;
        }
        NewBasketItemV1 newBasketItemV1 = (NewBasketItemV1) obj;
        if (Intrinsics.a(this.basketId, newBasketItemV1.basketId) && Intrinsics.a(this.l2Id, newBasketItemV1.l2Id) && this.quantity == newBasketItemV1.quantity && Intrinsics.a(this.alterationList, newBasketItemV1.alterationList)) {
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

    public final String getL2Id() {
        return this.l2Id;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.basketId;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.l2Id;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int c10 = x.c(this.quantity, (i11 + hashCode2) * 31, 31);
        List<AlterationDetailBasket> list = this.alterationList;
        if (list != null) {
            i10 = list.hashCode();
        }
        return c10 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NewBasketItemV1(basketId=");
        sb2.append(this.basketId);
        sb2.append(", l2Id=");
        sb2.append(this.l2Id);
        sb2.append(", quantity=");
        sb2.append(this.quantity);
        sb2.append(", alterationList=");
        return x.j(sb2, this.alterationList, ')');
    }
}
