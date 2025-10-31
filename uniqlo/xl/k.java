package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylingBusinessModel.kt */
/* loaded from: classes2.dex */
public final class k implements c1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35958a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f35959b;

    public k(@NotNull String styleId, @NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.f35958a = styleId;
        this.f35959b = imageUrl;
    }

    @Override // xl.c1
    @NotNull
    public final String a() {
        return this.f35959b;
    }

    @Override // xl.c1
    @NotNull
    public final String b() {
        return this.f35958a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (Intrinsics.a(this.f35958a, kVar.f35958a) && Intrinsics.a(this.f35959b, kVar.f35959b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35959b.hashCode() + (this.f35958a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DefaultStyleItem(styleId=");
        sb2.append(this.f35958a);
        sb2.append(", imageUrl=");
        return a0.a.n(sb2, this.f35959b, ")");
    }
}
