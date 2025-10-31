package mm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketResultBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f23344a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f23345b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f23346c;

    public h(int i10, @NotNull String name, @NotNull String g1ImsStoreId6) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        this.f23344a = i10;
        this.f23345b = name;
        this.f23346c = g1ImsStoreId6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f23344a == hVar.f23344a && Intrinsics.a(this.f23345b, hVar.f23345b) && Intrinsics.a(this.f23346c, hVar.f23346c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f23346c.hashCode() + a0.a.d(this.f23345b, Integer.hashCode(this.f23344a) * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StoreInfo(id=");
        sb2.append(this.f23344a);
        sb2.append(", name=");
        sb2.append(this.f23345b);
        sb2.append(", g1ImsStoreId6=");
        return a0.a.n(sb2, this.f23346c, ")");
    }
}
