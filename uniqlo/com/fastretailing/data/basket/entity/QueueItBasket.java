package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: QueueItBasket.kt */
@Metadata
/* loaded from: classes.dex */
public final class QueueItBasket {

    @b("result")
    private final String result;

    @b("status")
    private final String status;

    public QueueItBasket(String str, String str2) {
        this.status = str;
        this.result = str2;
    }

    public static /* synthetic */ QueueItBasket copy$default(QueueItBasket queueItBasket, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = queueItBasket.status;
        }
        if ((i10 & 2) != 0) {
            str2 = queueItBasket.result;
        }
        return queueItBasket.copy(str, str2);
    }

    public final String component1() {
        return this.status;
    }

    public final String component2() {
        return this.result;
    }

    @NotNull
    public final QueueItBasket copy(String str, String str2) {
        return new QueueItBasket(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueueItBasket)) {
            return false;
        }
        QueueItBasket queueItBasket = (QueueItBasket) obj;
        if (Intrinsics.a(this.status, queueItBasket.status) && Intrinsics.a(this.result, queueItBasket.result)) {
            return true;
        }
        return false;
    }

    public final String getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.result;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("QueueItBasket(status=");
        sb2.append(this.status);
        sb2.append(", result=");
        return androidx.activity.b.h(sb2, this.result, ')');
    }
}
