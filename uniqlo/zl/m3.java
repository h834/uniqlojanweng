package zl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
/* loaded from: classes2.dex */
public final class m3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f38809a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<g0> f38810b;

    public m3(String str, @NotNull ArrayList productList) {
        Intrinsics.checkNotNullParameter(productList, "productList");
        this.f38809a = str;
        this.f38810b = productList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m3)) {
            return false;
        }
        m3 m3Var = (m3) obj;
        if (Intrinsics.a(this.f38809a, m3Var.f38809a) && Intrinsics.a(this.f38810b, m3Var.f38810b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f38809a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.f38810b.hashCode() + (hashCode * 31);
    }

    @NotNull
    public final String toString() {
        return "QueryRelaxationProductListItem(query=" + this.f38809a + ", productList=" + this.f38810b + ")";
    }
}
