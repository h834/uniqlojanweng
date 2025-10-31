package em;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListTargetBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f13315a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f13316b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f13317c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f13318d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f13319e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f13320f;

    public f(@NotNull String genderName, @NotNull String genderKey, @NotNull String className, @NotNull String classKey, @NotNull String categoryName, @NotNull String categoryKey) {
        Intrinsics.checkNotNullParameter(genderName, "genderName");
        Intrinsics.checkNotNullParameter(genderKey, "genderKey");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(classKey, "classKey");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        this.f13315a = genderName;
        this.f13316b = genderKey;
        this.f13317c = className;
        this.f13318d = classKey;
        this.f13319e = categoryName;
        this.f13320f = categoryKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (Intrinsics.a(this.f13315a, fVar.f13315a) && Intrinsics.a(this.f13316b, fVar.f13316b) && Intrinsics.a(this.f13317c, fVar.f13317c) && Intrinsics.a(this.f13318d, fVar.f13318d) && Intrinsics.a(this.f13319e, fVar.f13319e) && Intrinsics.a(this.f13320f, fVar.f13320f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13320f.hashCode() + a0.a.d(this.f13319e, a0.a.d(this.f13318d, a0.a.d(this.f13317c, a0.a.d(this.f13316b, this.f13315a.hashCode() * 31, 31), 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductListTargetBusinessModel(genderName=");
        sb2.append(this.f13315a);
        sb2.append(", genderKey=");
        sb2.append(this.f13316b);
        sb2.append(", className=");
        sb2.append(this.f13317c);
        sb2.append(", classKey=");
        sb2.append(this.f13318d);
        sb2.append(", categoryName=");
        sb2.append(this.f13319e);
        sb2.append(", categoryKey=");
        return a0.a.n(sb2, this.f13320f, ")");
    }
}
