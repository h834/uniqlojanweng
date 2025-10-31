package fl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCategoryKeyBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f14006a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f14007b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f14008c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f14009d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f14010e;

    public a(@NotNull String genderKey, @NotNull String classKey, @NotNull String categoryKey, @NotNull String className, @NotNull String categoryName) {
        Intrinsics.checkNotNullParameter(genderKey, "genderKey");
        Intrinsics.checkNotNullParameter(classKey, "classKey");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        this.f14006a = genderKey;
        this.f14007b = classKey;
        this.f14008c = categoryKey;
        this.f14009d = className;
        this.f14010e = categoryName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f14006a, aVar.f14006a) && Intrinsics.a(this.f14007b, aVar.f14007b) && Intrinsics.a(this.f14008c, aVar.f14008c) && Intrinsics.a(this.f14009d, aVar.f14009d) && Intrinsics.a(this.f14010e, aVar.f14010e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f14010e.hashCode() + a0.a.d(this.f14009d, a0.a.d(this.f14008c, a0.a.d(this.f14007b, this.f14006a.hashCode() * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductCategoryKeyBusinessModel(genderKey=");
        sb2.append(this.f14006a);
        sb2.append(", classKey=");
        sb2.append(this.f14007b);
        sb2.append(", categoryKey=");
        sb2.append(this.f14008c);
        sb2.append(", className=");
        sb2.append(this.f14009d);
        sb2.append(", categoryName=");
        return a0.a.n(sb2, this.f14010e, ")");
    }
}
