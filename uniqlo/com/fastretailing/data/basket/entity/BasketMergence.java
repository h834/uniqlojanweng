package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasketMergence.kt */
@Metadata
/* loaded from: classes.dex */
public final class BasketMergence {

    @b("baseBasketId")
    private final String baseBasketId;

    @b("extraBasketId")
    private final String extraBasketId;

    public BasketMergence(String str, String str2) {
        this.baseBasketId = str;
        this.extraBasketId = str2;
    }

    public static /* synthetic */ BasketMergence copy$default(BasketMergence basketMergence, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = basketMergence.baseBasketId;
        }
        if ((i10 & 2) != 0) {
            str2 = basketMergence.extraBasketId;
        }
        return basketMergence.copy(str, str2);
    }

    public final String component1() {
        return this.baseBasketId;
    }

    public final String component2() {
        return this.extraBasketId;
    }

    @NotNull
    public final BasketMergence copy(String str, String str2) {
        return new BasketMergence(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasketMergence)) {
            return false;
        }
        BasketMergence basketMergence = (BasketMergence) obj;
        if (Intrinsics.a(this.baseBasketId, basketMergence.baseBasketId) && Intrinsics.a(this.extraBasketId, basketMergence.extraBasketId)) {
            return true;
        }
        return false;
    }

    public final String getBaseBasketId() {
        return this.baseBasketId;
    }

    public final String getExtraBasketId() {
        return this.extraBasketId;
    }

    public int hashCode() {
        int hashCode;
        String str = this.baseBasketId;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.extraBasketId;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BasketMergence(baseBasketId=");
        sb2.append(this.baseBasketId);
        sb2.append(", extraBasketId=");
        return androidx.activity.b.h(sb2, this.extraBasketId, ')');
    }
}
