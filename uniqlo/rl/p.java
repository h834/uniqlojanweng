package rl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedOrderStatusData.kt */
/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f29973a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29974b;

    /* renamed from: c, reason: collision with root package name */
    public final r f29975c;

    public p(String str, String str2, r rVar) {
        this.f29973a = str;
        this.f29974b = str2;
        this.f29975c = rVar;
    }

    public final boolean equals(Object obj) {
        boolean z10;
        boolean equals;
        if (obj == null || !(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (Intrinsics.a(this.f29973a, pVar.f29973a) && Intrinsics.a(this.f29974b, pVar.f29974b)) {
            z10 = true;
        } else {
            z10 = false;
        }
        r rVar = pVar.f29975c;
        r rVar2 = this.f29975c;
        if (rVar2 == null) {
            if (rVar == null) {
                equals = true;
            }
            equals = false;
        } else {
            if (rVar != null) {
                equals = rVar2.equals(rVar);
            }
            equals = false;
        }
        if (!z10 || !equals) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        String str = this.f29973a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f29974b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        r rVar = this.f29975c;
        if (rVar != null) {
            i10 = rVar.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        return "OrderStatusPreOrderDeliveryTimeData(fromDate=" + this.f29973a + ", format=" + this.f29974b + ", substitutions=" + this.f29975c + ")";
    }
}
