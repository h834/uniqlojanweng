package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreInfoBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("storeInfomationPromotionBannerEnabledStoreId")
    @NotNull
    private List<String> f35803a;

    public a() {
        zr.b0 storeList = zr.b0.f39229a;
        Intrinsics.checkNotNullParameter(storeList, "storeList");
        this.f35803a = storeList;
    }

    @NotNull
    public final List<String> a() {
        return this.f35803a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && Intrinsics.a(this.f35803a, ((a) obj).f35803a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35803a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "BannerEnabledStores(storeList=" + this.f35803a + ")";
    }
}
