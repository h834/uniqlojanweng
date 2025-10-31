package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardRegistrationResult.kt */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f20699a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f20700b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f20701c;

    public l(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ag.x.l(str, "maskedNumber", str2, "limitType", str3, "paymentMethodId");
        this.f20699a = str;
        this.f20700b = str2;
        this.f20701c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (Intrinsics.a(this.f20699a, lVar.f20699a) && Intrinsics.a(this.f20700b, lVar.f20700b) && Intrinsics.a(this.f20701c, lVar.f20701c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20701c.hashCode() + a0.a.d(this.f20700b, this.f20699a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreditCardRegistrationResult(maskedNumber=");
        sb2.append(this.f20699a);
        sb2.append(", limitType=");
        sb2.append(this.f20700b);
        sb2.append(", paymentMethodId=");
        return androidx.activity.b.h(sb2, this.f20701c, ')');
    }
}
