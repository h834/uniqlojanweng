package am;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.h0;

/* compiled from: ProductListItemData.kt */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f1265a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<h0> f1266b;

    public g(int i10, @NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f1265a = i10;
        this.f1266b = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f1265a == gVar.f1265a && Intrinsics.a(this.f1266b, gVar.f1266b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1266b.hashCode() + (Integer.hashCode(this.f1265a) * 31);
    }

    @NotNull
    public final String toString() {
        return "ProductListItemData(totalCount=" + this.f1265a + ", items=" + this.f1266b + ")";
    }
}
