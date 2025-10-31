package x9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentMemberModel.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35211a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f35212b;

    public b(@NotNull String memberId, @NotNull String basketId) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        this.f35211a = memberId;
        this.f35212b = basketId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f35211a, bVar.f35211a) && Intrinsics.a(this.f35212b, bVar.f35212b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35212b.hashCode() + (this.f35211a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PaymentMemberModel(memberId=");
        sb2.append(this.f35211a);
        sb2.append(", basketId=");
        return androidx.activity.b.h(sb2, this.f35212b, ')');
    }
}
