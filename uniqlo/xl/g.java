package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35880a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f35881b;

    public g(@NotNull String id2, @NotNull String priceGroup) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        this.f35880a = id2;
        this.f35881b = priceGroup;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Intrinsics.a(this.f35880a, gVar.f35880a) && Intrinsics.a(this.f35881b, gVar.f35881b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35881b.hashCode() + (this.f35880a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionProductModel(id=");
        sb2.append(this.f35880a);
        sb2.append(", priceGroup=");
        return a0.a.n(sb2, this.f35881b, ")");
    }
}
