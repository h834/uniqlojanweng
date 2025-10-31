package am;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CategoryBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1204a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f1205b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f1206c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f1207d;

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a0.a.t(str, "imageUrl", str2, "bannerUrl", str3, "categoryName", str4, "labelName");
        this.f1204a = str;
        this.f1205b = str2;
        this.f1206c = str3;
        this.f1207d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f1204a, aVar.f1204a) && Intrinsics.a(this.f1205b, aVar.f1205b) && Intrinsics.a(this.f1206c, aVar.f1206c) && Intrinsics.a(this.f1207d, aVar.f1207d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1207d.hashCode() + a0.a.d(this.f1206c, a0.a.d(this.f1205b, this.f1204a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BannerItem(imageUrl=");
        sb2.append(this.f1204a);
        sb2.append(", bannerUrl=");
        sb2.append(this.f1205b);
        sb2.append(", categoryName=");
        sb2.append(this.f1206c);
        sb2.append(", labelName=");
        return a0.a.n(sb2, this.f1207d, ")");
    }
}
