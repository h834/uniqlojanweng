package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DocomoTokenResponse.kt */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("access_token")
    @NotNull
    private final String f20707a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("token_type")
    @NotNull
    private final String f20708b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("expires_in")
    private final Integer f20709c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("scope")
    @NotNull
    private final String f20710d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("id_token")
    @NotNull
    private final String f20711e;

    @NotNull
    public final String a() {
        return this.f20711e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (Intrinsics.a(this.f20707a, oVar.f20707a) && Intrinsics.a(this.f20708b, oVar.f20708b) && Intrinsics.a(this.f20709c, oVar.f20709c) && Intrinsics.a(this.f20710d, oVar.f20710d) && Intrinsics.a(this.f20711e, oVar.f20711e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.a.d(this.f20708b, this.f20707a.hashCode() * 31, 31);
        Integer num = this.f20709c;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return this.f20711e.hashCode() + a0.a.d(this.f20710d, (d5 + hashCode) * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DocomoTokenResponse(accessToken=");
        sb2.append(this.f20707a);
        sb2.append(", tokenType=");
        sb2.append(this.f20708b);
        sb2.append(", expiredIn=");
        sb2.append(this.f20709c);
        sb2.append(", scope=");
        sb2.append(this.f20710d);
        sb2.append(", idToken=");
        return androidx.activity.b.h(sb2, this.f20711e, ')');
    }
}
