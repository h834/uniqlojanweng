package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LinkedPaymentType.kt */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("appPaymentCode")
    @NotNull
    private final String f20713a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("openId")
    private final String f20714b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("deviceId")
    private final String f20715c;

    public q(@NotNull String code, String str, String str2) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.f20713a = code;
        this.f20714b = str;
        this.f20715c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (Intrinsics.a(this.f20713a, qVar.f20713a) && Intrinsics.a(this.f20714b, qVar.f20714b) && Intrinsics.a(this.f20715c, qVar.f20715c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f20713a.hashCode() * 31;
        String str = this.f20714b;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        String str2 = this.f20715c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LinkedPaymentType(code=");
        sb2.append(this.f20713a);
        sb2.append(", openId=");
        sb2.append(this.f20714b);
        sb2.append(", deviceId=");
        return androidx.activity.b.h(sb2, this.f20715c, ')');
    }
}
