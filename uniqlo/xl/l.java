package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GarmentSupportBusinessModel.kt */
/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35961a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f35962b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f35963c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f35964d;

    public l(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a0.a.t(str, "brandId", str2, "productSku", str3, "supportType", str4, "sessionId");
        this.f35961a = str;
        this.f35962b = str2;
        this.f35963c = str3;
        this.f35964d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (Intrinsics.a(this.f35961a, lVar.f35961a) && Intrinsics.a(this.f35962b, lVar.f35962b) && Intrinsics.a(this.f35963c, lVar.f35963c) && Intrinsics.a(this.f35964d, lVar.f35964d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35964d.hashCode() + a0.a.d(this.f35963c, a0.a.d(this.f35962b, this.f35961a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GarmentSupportBusinessModel(brandId=");
        sb2.append(this.f35961a);
        sb2.append(", productSku=");
        sb2.append(this.f35962b);
        sb2.append(", supportType=");
        sb2.append(this.f35963c);
        sb2.append(", sessionId=");
        return a0.a.n(sb2, this.f35964d, ")");
    }
}
