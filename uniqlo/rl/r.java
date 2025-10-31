package rl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedOrderStatusData.kt */
/* loaded from: classes2.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final String f30008a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30009b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30010c;

    public r(String str, String str2, String str3) {
        this.f30008a = str;
        this.f30009b = str2;
        this.f30010c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (!Intrinsics.a(this.f30008a, rVar.f30008a) || !Intrinsics.a(this.f30009b, rVar.f30009b) || !Intrinsics.a(this.f30010c, rVar.f30010c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        String str = this.f30008a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f30009b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f30010c;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OrderStatusSubtitutionsData(month=");
        sb2.append(this.f30008a);
        sb2.append(", mini=");
        sb2.append(this.f30009b);
        sb2.append(", max=");
        return a0.a.n(sb2, this.f30010c, ")");
    }
}
