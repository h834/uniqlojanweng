package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccessTokenResult.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("customerAccessToken")
    private final String f20657a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("accessTokenExpiryDateTimeInformation")
    private final a f20658b;

    public final String a() {
        return this.f20657a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f20657a, bVar.f20657a) && Intrinsics.a(this.f20658b, bVar.f20658b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f20657a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        a aVar = this.f20658b;
        if (aVar != null) {
            i10 = aVar.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "AccessTokenResult(customerAccessToken=" + this.f20657a + ", accessTokenExpiryDateTimeInformation=" + this.f20658b + ')';
    }
}
