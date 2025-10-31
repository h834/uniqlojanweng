package sk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class v0 extends t0 {

    /* renamed from: a, reason: collision with root package name */
    public final List<x> f31103a;

    public v0(List<x> list) {
        this.f31103a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof v0) && Intrinsics.a(this.f31103a, ((v0) obj).f31103a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        List<x> list = this.f31103a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("MediaBannerLinkTextData(linkTextListData="), this.f31103a, ")");
    }

    public v0() {
        this(null);
    }
}
