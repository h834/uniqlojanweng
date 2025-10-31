package com.fastretailing.data.basket.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasketOrderGroup.kt */
@Metadata
/* loaded from: classes.dex */
public final class BasketOrderGroup {

    @b("items")
    private final List<PostBasketOrder> items;

    public BasketOrderGroup(List<PostBasketOrder> list) {
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BasketOrderGroup copy$default(BasketOrderGroup basketOrderGroup, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = basketOrderGroup.items;
        }
        return basketOrderGroup.copy(list);
    }

    public final List<PostBasketOrder> component1() {
        return this.items;
    }

    @NotNull
    public final BasketOrderGroup copy(List<PostBasketOrder> list) {
        return new BasketOrderGroup(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof BasketOrderGroup) && Intrinsics.a(this.items, ((BasketOrderGroup) obj).items)) {
            return true;
        }
        return false;
    }

    public final List<PostBasketOrder> getItems() {
        return this.items;
    }

    public int hashCode() {
        List<PostBasketOrder> list = this.items;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return x.j(new StringBuilder("BasketOrderGroup(items="), this.items, ')');
    }
}
