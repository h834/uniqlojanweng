package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasketMergeV2Ids.kt */
@Metadata
/* loaded from: classes.dex */
public final class BasketMergeV2Ids {

    @b("appBasketId")
    private final String appBasketId;

    @b("conciergeBasketId")
    @NotNull
    private final String conciergeBasketId;

    public BasketMergeV2Ids(String str, @NotNull String conciergeBasketId) {
        Intrinsics.checkNotNullParameter(conciergeBasketId, "conciergeBasketId");
        this.appBasketId = str;
        this.conciergeBasketId = conciergeBasketId;
    }

    public static /* synthetic */ BasketMergeV2Ids copy$default(BasketMergeV2Ids basketMergeV2Ids, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = basketMergeV2Ids.appBasketId;
        }
        if ((i10 & 2) != 0) {
            str2 = basketMergeV2Ids.conciergeBasketId;
        }
        return basketMergeV2Ids.copy(str, str2);
    }

    public final String component1() {
        return this.appBasketId;
    }

    @NotNull
    public final String component2() {
        return this.conciergeBasketId;
    }

    @NotNull
    public final BasketMergeV2Ids copy(String str, @NotNull String conciergeBasketId) {
        Intrinsics.checkNotNullParameter(conciergeBasketId, "conciergeBasketId");
        return new BasketMergeV2Ids(str, conciergeBasketId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasketMergeV2Ids)) {
            return false;
        }
        BasketMergeV2Ids basketMergeV2Ids = (BasketMergeV2Ids) obj;
        if (Intrinsics.a(this.appBasketId, basketMergeV2Ids.appBasketId) && Intrinsics.a(this.conciergeBasketId, basketMergeV2Ids.conciergeBasketId)) {
            return true;
        }
        return false;
    }

    public final String getAppBasketId() {
        return this.appBasketId;
    }

    @NotNull
    public final String getConciergeBasketId() {
        return this.conciergeBasketId;
    }

    public int hashCode() {
        int hashCode;
        String str = this.appBasketId;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.conciergeBasketId.hashCode() + (hashCode * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BasketMergeV2Ids(appBasketId=");
        sb2.append(this.appBasketId);
        sb2.append(", conciergeBasketId=");
        return androidx.activity.b.h(sb2, this.conciergeBasketId, ')');
    }
}
