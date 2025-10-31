package rl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.z;

/* compiled from: OrderStatusBusinessModel.kt */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<c> f29920a;

    /* renamed from: b, reason: collision with root package name */
    public final List<c> f29921b;

    /* renamed from: c, reason: collision with root package name */
    public final z f29922c;

    public i(@NotNull ArrayList orders, ArrayList arrayList, z zVar) {
        Intrinsics.checkNotNullParameter(orders, "orders");
        this.f29920a = orders;
        this.f29921b = arrayList;
        this.f29922c = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (Intrinsics.a(this.f29920a, iVar.f29920a) && Intrinsics.a(this.f29921b, iVar.f29921b) && Intrinsics.a(this.f29922c, iVar.f29922c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f29920a.hashCode() * 31;
        int i10 = 0;
        List<c> list = this.f29921b;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        z zVar = this.f29922c;
        if (zVar != null) {
            i10 = zVar.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "OrderStatusBusinessModel(orders=" + this.f29920a + ", previousOrders=" + this.f29921b + ", pagination=" + this.f29922c + ")";
    }
}
