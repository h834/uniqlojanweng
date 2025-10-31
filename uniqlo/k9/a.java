package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccessTokenExpirationInfo.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("effectiveTime")
    private final Integer f20652a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("processingDateTime")
    private final String f20653b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("expiryDateTime")
    private final String f20654c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f20652a, aVar.f20652a) && Intrinsics.a(this.f20653b, aVar.f20653b) && Intrinsics.a(this.f20654c, aVar.f20654c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        Integer num = this.f20652a;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f20653b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f20654c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AccessTokenExpirationInfo(status=");
        sb2.append(this.f20652a);
        sb2.append(", processingDateTime=");
        sb2.append(this.f20653b);
        sb2.append(", expiryDateTime=");
        return androidx.activity.b.h(sb2, this.f20654c, ')');
    }
}
