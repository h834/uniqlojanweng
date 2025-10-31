package vl;

import a0.f;
import a2.p;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersonalizedStoreBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f33500a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f33501b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<String> f33502c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f33503d;

    public a(@NotNull String storeId, @NotNull List floorMapEnabledStores, boolean z10) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(floorMapEnabledStores, "floorMapEnabledStores");
        Intrinsics.checkNotNullParameter("", "gender");
        this.f33500a = storeId;
        this.f33501b = z10;
        this.f33502c = floorMapEnabledStores;
        this.f33503d = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f33500a, aVar.f33500a) && this.f33501b == aVar.f33501b && Intrinsics.a(this.f33502c, aVar.f33502c) && Intrinsics.a(this.f33503d, aVar.f33503d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f33503d.hashCode() + p.c(this.f33502c, f.d(this.f33501b, this.f33500a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        return "InitialData(storeId=" + this.f33500a + ", floorMapEnabled=" + this.f33501b + ", floorMapEnabledStores=" + this.f33502c + ", gender=" + this.f33503d + ")";
    }
}
