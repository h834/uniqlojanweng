package nl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NativeLoginBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f24513a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f24514b;

    public a(@NotNull String memberId, @NotNull String basketId) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        this.f24513a = memberId;
        this.f24514b = basketId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f24513a, aVar.f24513a) && Intrinsics.a(this.f24514b, aVar.f24514b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f24514b.hashCode() + (this.f24513a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NativeLoginBusinessModel(memberId=");
        sb2.append(this.f24513a);
        sb2.append(", basketId=");
        return a0.a.n(sb2, this.f24514b, ")");
    }
}
