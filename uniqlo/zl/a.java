package zl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f38518a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f38519b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f38520c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f38521d;

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a0.a.t(str, "bannerImageUrl", str2, "url", str3, "categoryName", str4, "labelName");
        this.f38518a = str;
        this.f38519b = str2;
        this.f38520c = str3;
        this.f38521d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f38518a, aVar.f38518a) && Intrinsics.a(this.f38519b, aVar.f38519b) && Intrinsics.a(this.f38520c, aVar.f38520c) && Intrinsics.a(this.f38521d, aVar.f38521d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f38521d.hashCode() + a0.a.d(this.f38520c, a0.a.d(this.f38519b, this.f38518a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CategoryBannerData(bannerImageUrl=");
        sb2.append(this.f38518a);
        sb2.append(", url=");
        sb2.append(this.f38519b);
        sb2.append(", categoryName=");
        sb2.append(this.f38520c);
        sb2.append(", labelName=");
        return a0.a.n(sb2, this.f38521d, ")");
    }
}
