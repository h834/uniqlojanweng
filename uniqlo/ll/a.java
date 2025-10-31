package ll;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.m;

/* compiled from: BannerItem.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f22561a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final m f22562b;

    public a(@NotNull String imageUrl, @NotNull m destination) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.f22561a = imageUrl;
        this.f22562b = destination;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f22561a, aVar.f22561a) && Intrinsics.a(this.f22562b, aVar.f22562b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f22562b.hashCode() + (this.f22561a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "BannerItem(imageUrl=" + this.f22561a + ", destination=" + this.f22562b + ")";
    }
}
