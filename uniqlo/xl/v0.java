package xl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRecommendationBusinessModel.kt */
/* loaded from: classes2.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f36153a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36154b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<p> f36155c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f36156d;

    public v0(int i10, String str, @NotNull ArrayList items, Boolean bool) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f36153a = i10;
        this.f36154b = str;
        this.f36155c = items;
        this.f36156d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        if (this.f36153a == v0Var.f36153a && Intrinsics.a(this.f36154b, v0Var.f36154b) && Intrinsics.a(this.f36155c, v0Var.f36155c) && Intrinsics.a(this.f36156d, v0Var.f36156d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f36153a) * 31;
        int i10 = 0;
        String str = this.f36154b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = a2.p.c(this.f36155c, (hashCode2 + hashCode) * 31, 31);
        Boolean bool = this.f36156d;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return c10 + i10;
    }

    @NotNull
    public final String toString() {
        return "ProductRecommendationBusinessModel(totalCount=" + this.f36153a + ", title=" + this.f36154b + ", items=" + this.f36155c + ", isPeopleBoughtRecommendationItem=" + this.f36156d + ")";
    }

    public /* synthetic */ v0(int i10, String str, ArrayList arrayList) {
        this(i10, str, arrayList, Boolean.FALSE);
    }
}
