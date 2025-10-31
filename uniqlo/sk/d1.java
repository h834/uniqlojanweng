package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d1 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30895a;

    public d1(@NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.f30895a = imageUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof d1) && Intrinsics.a(this.f30895a, ((d1) obj).f30895a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f30895a.hashCode();
    }

    @NotNull
    public final String toString() {
        return a0.a.n(new StringBuilder("NewBannerData(imageUrl="), this.f30895a, ")");
    }
}
