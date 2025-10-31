package ek;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERBusinessModel.kt */
/* loaded from: classes2.dex */
public final class m extends l {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<Integer, p> f13130a;

    public m(@NotNull HashMap items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f13130a = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof m) && Intrinsics.a(this.f13130a, ((m) obj).f13130a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13130a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "CmsERBusinessModelMap(items=" + this.f13130a + ")";
    }
}
