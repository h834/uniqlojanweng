package com.fastretailing.data.order.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderStatusSubtitutions {

    @b("max")
    private final String max;

    @b("mini")
    private final String mini;

    @b("month")
    private final String month;

    public OrderStatusSubtitutions(String str, String str2, String str3) {
        this.month = str;
        this.mini = str2;
        this.max = str3;
    }

    public static /* synthetic */ OrderStatusSubtitutions copy$default(OrderStatusSubtitutions orderStatusSubtitutions, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = orderStatusSubtitutions.month;
        }
        if ((i10 & 2) != 0) {
            str2 = orderStatusSubtitutions.mini;
        }
        if ((i10 & 4) != 0) {
            str3 = orderStatusSubtitutions.max;
        }
        return orderStatusSubtitutions.copy(str, str2, str3);
    }

    public final String component1() {
        return this.month;
    }

    public final String component2() {
        return this.mini;
    }

    public final String component3() {
        return this.max;
    }

    @NotNull
    public final OrderStatusSubtitutions copy(String str, String str2, String str3) {
        return new OrderStatusSubtitutions(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusSubtitutions)) {
            return false;
        }
        OrderStatusSubtitutions orderStatusSubtitutions = (OrderStatusSubtitutions) obj;
        if (Intrinsics.a(this.month, orderStatusSubtitutions.month) && Intrinsics.a(this.mini, orderStatusSubtitutions.mini) && Intrinsics.a(this.max, orderStatusSubtitutions.max)) {
            return true;
        }
        return false;
    }

    public final String getMax() {
        return this.max;
    }

    public final String getMini() {
        return this.mini;
    }

    public final String getMonth() {
        return this.month;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.month;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.mini;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.max;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("OrderStatusSubtitutions(month=");
        sb2.append(this.month);
        sb2.append(", mini=");
        sb2.append(this.mini);
        sb2.append(", max=");
        return androidx.activity.b.h(sb2, this.max, ')');
    }
}
