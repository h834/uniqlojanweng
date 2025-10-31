package nk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteAllBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final List<String> f24460a;

    public a(List<String> list) {
        this.f24460a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && Intrinsics.a(this.f24460a, ((a) obj).f24460a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        List<String> list = this.f24460a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("FavoriteAllBusinessModel(l2Ids="), this.f24460a, ")");
    }
}
