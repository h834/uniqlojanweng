package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylingBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f35850a;

    /* renamed from: b, reason: collision with root package name */
    public final int f35851b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<c1> f35852c;

    /* renamed from: d, reason: collision with root package name */
    public final int f35853d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f35854e;

    /* JADX WARN: Multi-variable type inference failed */
    public d1(int i10, int i11, @NotNull List<? extends c1> items) {
        boolean z10;
        Intrinsics.checkNotNullParameter(items, "items");
        this.f35850a = i10;
        this.f35851b = i11;
        this.f35852c = items;
        int size = items.size();
        this.f35853d = size;
        if (size > 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f35854e = z10;
    }

    public static d1 a(d1 d1Var, List items) {
        int i10 = d1Var.f35850a;
        int i11 = d1Var.f35851b;
        d1Var.getClass();
        Intrinsics.checkNotNullParameter(items, "items");
        return new d1(i10, i11, items);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        if (this.f35850a == d1Var.f35850a && this.f35851b == d1Var.f35851b && Intrinsics.a(this.f35852c, d1Var.f35852c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35852c.hashCode() + ag.x.c(this.f35851b, Integer.hashCode(this.f35850a) * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductStylingList(titleRes=");
        sb2.append(this.f35850a);
        sb2.append(", moreTitleRes=");
        sb2.append(this.f35851b);
        sb2.append(", items=");
        return androidx.activity.b.i(sb2, this.f35852c, ")");
    }
}
