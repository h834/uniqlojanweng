package com.fastretailing.data.storebasket.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasketProductCountResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class BasketProductCountItem {

    /* renamed from: ec, reason: collision with root package name */
    @b("ec")
    private final int f8169ec;

    @b("guest")
    private final int guest;

    @b("store")
    private final int store;

    public BasketProductCountItem(int i10, int i11, int i12) {
        this.f8169ec = i10;
        this.store = i11;
        this.guest = i12;
    }

    public static /* synthetic */ BasketProductCountItem copy$default(BasketProductCountItem basketProductCountItem, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = basketProductCountItem.f8169ec;
        }
        if ((i13 & 2) != 0) {
            i11 = basketProductCountItem.store;
        }
        if ((i13 & 4) != 0) {
            i12 = basketProductCountItem.guest;
        }
        return basketProductCountItem.copy(i10, i11, i12);
    }

    public final int component1() {
        return this.f8169ec;
    }

    public final int component2() {
        return this.store;
    }

    public final int component3() {
        return this.guest;
    }

    @NotNull
    public final BasketProductCountItem copy(int i10, int i11, int i12) {
        return new BasketProductCountItem(i10, i11, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasketProductCountItem)) {
            return false;
        }
        BasketProductCountItem basketProductCountItem = (BasketProductCountItem) obj;
        if (this.f8169ec == basketProductCountItem.f8169ec && this.store == basketProductCountItem.store && this.guest == basketProductCountItem.guest) {
            return true;
        }
        return false;
    }

    public final int getEc() {
        return this.f8169ec;
    }

    public final int getGuest() {
        return this.guest;
    }

    public final int getStore() {
        return this.store;
    }

    public int hashCode() {
        return Integer.hashCode(this.guest) + x.c(this.store, Integer.hashCode(this.f8169ec) * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BasketProductCountItem(ec=");
        sb2.append(this.f8169ec);
        sb2.append(", store=");
        sb2.append(this.store);
        sb2.append(", guest=");
        return androidx.activity.b.g(sb2, this.guest, ')');
    }
}
