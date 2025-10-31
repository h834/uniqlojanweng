package tj;

import a0.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountSettingBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f31709a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f31710b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f31711c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f31712d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f31713e;

    /* renamed from: f, reason: collision with root package name */
    public final String f31714f;

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, String str5, boolean z10) {
        a0.a.t(str, "ecMemberId", str2, "email", str3, "sub", str4, "deviceId");
        this.f31709a = str;
        this.f31710b = str2;
        this.f31711c = z10;
        this.f31712d = str3;
        this.f31713e = str4;
        this.f31714f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f31709a, aVar.f31709a) && Intrinsics.a(this.f31710b, aVar.f31710b) && this.f31711c == aVar.f31711c && Intrinsics.a(this.f31712d, aVar.f31712d) && Intrinsics.a(this.f31713e, aVar.f31713e) && Intrinsics.a(this.f31714f, aVar.f31714f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.a.d(this.f31713e, a0.a.d(this.f31712d, f.d(this.f31711c, a0.a.d(this.f31710b, this.f31709a.hashCode() * 31, 31), 31), 31), 31);
        String str = this.f31714f;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return d5 + hashCode;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AccountSettingBusinessModel(ecMemberId=");
        sb2.append(this.f31709a);
        sb2.append(", email=");
        sb2.append(this.f31710b);
        sb2.append(", hasLinkage=");
        sb2.append(this.f31711c);
        sb2.append(", sub=");
        sb2.append(this.f31712d);
        sb2.append(", deviceId=");
        sb2.append(this.f31713e);
        sb2.append(", payStatus=");
        return a0.a.n(sb2, this.f31714f, ")");
    }
}
