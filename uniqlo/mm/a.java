package mm;

import ag.x;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasketProductCountBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f23322a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23323b;

    /* renamed from: c, reason: collision with root package name */
    public final int f23324c;

    /* renamed from: d, reason: collision with root package name */
    public final int f23325d;

    public a(int i10, int i11, int i12, int i13) {
        this.f23322a = i10;
        this.f23323b = i11;
        this.f23324c = i12;
        this.f23325d = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f23322a == aVar.f23322a && this.f23323b == aVar.f23323b && this.f23324c == aVar.f23324c && this.f23325d == aVar.f23325d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f23325d) + x.c(this.f23324c, x.c(this.f23323b, Integer.hashCode(this.f23322a) * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BasketProductCountBusinessModel(ec=");
        sb2.append(this.f23322a);
        sb2.append(", store=");
        sb2.append(this.f23323b);
        sb2.append(", guest=");
        sb2.append(this.f23324c);
        sb2.append(", productsCount=");
        return a0.f.k(sb2, this.f23325d, ")");
    }
}
