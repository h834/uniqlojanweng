package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeStylingListBusinessModel.kt */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36010a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f36011b;

    public n(@NotNull String styleId, @NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.f36010a = styleId;
        this.f36011b = imageUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (Intrinsics.a(this.f36010a, nVar.f36010a) && Intrinsics.a(this.f36011b, nVar.f36011b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36011b.hashCode() + (this.f36010a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HomeStylingItem(styleId=");
        sb2.append(this.f36010a);
        sb2.append(", imageUrl=");
        return a0.a.n(sb2, this.f36011b, ")");
    }
}
