package zl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
/* loaded from: classes2.dex */
public final class b extends f0 {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final b f38525b = new b(zr.b0.f39229a);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<a> f38526a;

    public b(@NotNull List<a> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f38526a = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b) && Intrinsics.a(this.f38526a, ((b) obj).f38526a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f38526a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("CategoryBannerItem(data="), this.f38526a, ")");
    }
}
