package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30908a;

    public f(@NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.f30908a = imageUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof f) && Intrinsics.a(this.f30908a, ((f) obj).f30908a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f30908a.hashCode();
    }

    @NotNull
    public final String toString() {
        return a0.a.n(new StringBuilder("BannerData(imageUrl="), this.f30908a, ")");
    }
}
