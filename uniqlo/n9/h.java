package n9;

import ag.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultPaymentMethod.kt */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("defaultPaymentMethodCode")
    @NotNull
    private final String f24328a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("defaultPaymentMethod")
    @NotNull
    private final String f24329b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("paymentMethodId")
    @NotNull
    private final String f24330c;

    public h(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        x.l(str, "defaultPaymentMethodCode", str2, "defaultPaymentMethod", str3, "paymentMethodId");
        this.f24328a = str;
        this.f24329b = str2;
        this.f24330c = str3;
    }

    @NotNull
    public final String a() {
        return this.f24329b;
    }

    @NotNull
    public final String b() {
        return this.f24328a;
    }

    @NotNull
    public final String c() {
        return this.f24330c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.a(this.f24328a, hVar.f24328a) && Intrinsics.a(this.f24329b, hVar.f24329b) && Intrinsics.a(this.f24330c, hVar.f24330c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f24330c.hashCode() + a0.a.d(this.f24329b, this.f24328a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DefaultPaymentMethod(defaultPaymentMethodCode=");
        sb2.append(this.f24328a);
        sb2.append(", defaultPaymentMethod=");
        sb2.append(this.f24329b);
        sb2.append(", paymentMethodId=");
        return androidx.activity.b.h(sb2, this.f24330c, ')');
    }
}
