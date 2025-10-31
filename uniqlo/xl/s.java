package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36069a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<String> f36070b;

    public s(@NotNull String id2, @NotNull List<String> priceGroups) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(priceGroups, "priceGroups");
        this.f36069a = id2;
        this.f36070b = priceGroups;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (Intrinsics.a(this.f36069a, sVar.f36069a) && Intrinsics.a(this.f36070b, sVar.f36070b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36070b.hashCode() + (this.f36069a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "NextProductModel(id=" + this.f36069a + ", priceGroups=" + this.f36070b + ")";
    }
}
