package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreInfoBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f35976a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f35977b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f35978c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f35979d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f35980e;

    public l1(@NotNull a bannerEnabledStores, boolean z10, @NotNull String campaignName, @NotNull String bannerImageUrl, @NotNull String campaignUrl) {
        Intrinsics.checkNotNullParameter(bannerEnabledStores, "bannerEnabledStores");
        Intrinsics.checkNotNullParameter(campaignName, "campaignName");
        Intrinsics.checkNotNullParameter(bannerImageUrl, "bannerImageUrl");
        Intrinsics.checkNotNullParameter(campaignUrl, "campaignUrl");
        this.f35976a = bannerEnabledStores;
        this.f35977b = z10;
        this.f35978c = campaignName;
        this.f35979d = bannerImageUrl;
        this.f35980e = campaignUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        if (Intrinsics.a(this.f35976a, l1Var.f35976a) && this.f35977b == l1Var.f35977b && Intrinsics.a(this.f35978c, l1Var.f35978c) && Intrinsics.a(this.f35979d, l1Var.f35979d) && Intrinsics.a(this.f35980e, l1Var.f35980e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35980e.hashCode() + a0.a.d(this.f35979d, a0.a.d(this.f35978c, a0.f.d(this.f35977b, this.f35976a.hashCode() * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StoreInfoBannerBusinessModel(bannerEnabledStores=");
        sb2.append(this.f35976a);
        sb2.append(", infoBannerEnabled=");
        sb2.append(this.f35977b);
        sb2.append(", campaignName=");
        sb2.append(this.f35978c);
        sb2.append(", bannerImageUrl=");
        sb2.append(this.f35979d);
        sb2.append(", campaignUrl=");
        return a0.a.n(sb2, this.f35980e, ")");
    }
}
