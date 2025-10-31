package sk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class j extends t0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<k> f30967a;

    public j(@NotNull as.b banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.f30967a = banner;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof j) && Intrinsics.a(this.f30967a, ((j) obj).f30967a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f30967a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("CmsBannerCollectionData(banner="), this.f30967a, ")");
    }
}
