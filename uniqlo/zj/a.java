package zj;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CartBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f38493a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f38494b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f38495c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f38496d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f38497e;

    /* renamed from: f, reason: collision with root package name */
    public final double f38498f;

    public a(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter("ウルトラストレッチジーンズ（ケミカルウォッシュ）", "name");
        Intrinsics.checkNotNullParameter("405622", "productNumber");
        Intrinsics.checkNotNullParameter("67 BLUE", "color");
        Intrinsics.checkNotNullParameter("WOMEN 24", "size");
        this.f38493a = id2;
        this.f38494b = "ウルトラストレッチジーンズ（ケミカルウォッシュ）";
        this.f38495c = "405622";
        this.f38496d = "67 BLUE";
        this.f38497e = "WOMEN 24";
        this.f38498f = 3990.0d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f38493a, aVar.f38493a) && Intrinsics.a(this.f38494b, aVar.f38494b) && Intrinsics.a(this.f38495c, aVar.f38495c) && Intrinsics.a(this.f38496d, aVar.f38496d) && Intrinsics.a(this.f38497e, aVar.f38497e) && Double.compare(this.f38498f, aVar.f38498f) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f38498f) + a0.a.d(this.f38497e, a0.a.d(this.f38496d, a0.a.d(this.f38495c, a0.a.d(this.f38494b, this.f38493a.hashCode() * 31, 31), 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        return "CartBusinessModel(id=" + this.f38493a + ", name=" + this.f38494b + ", productNumber=" + this.f38495c + ", color=" + this.f38496d + ", size=" + this.f38497e + ", price=" + this.f38498f + ")";
    }
}
