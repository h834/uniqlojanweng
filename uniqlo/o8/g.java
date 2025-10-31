package o8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusCache.kt */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f25664a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25665b;

    /* renamed from: c, reason: collision with root package name */
    public final i f25666c;

    public g(String str, String str2, i iVar) {
        this.f25664a = str;
        this.f25665b = str2;
        this.f25666c = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Intrinsics.a(this.f25664a, gVar.f25664a) && Intrinsics.a(this.f25665b, gVar.f25665b) && Intrinsics.a(this.f25666c, gVar.f25666c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        String str = this.f25664a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f25665b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        i iVar = this.f25666c;
        if (iVar != null) {
            i10 = iVar.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        return "OrderStatusPreOrderDeliveryTimeCache(fromDate=" + this.f25664a + ", format=" + this.f25665b + ", substitutions=" + this.f25666c + ')';
    }
}
