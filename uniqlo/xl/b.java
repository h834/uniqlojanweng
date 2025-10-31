package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasketOrderDetailBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35806a;

    /* renamed from: b, reason: collision with root package name */
    public final int f35807b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f35808c;

    /* renamed from: d, reason: collision with root package name */
    public final float f35809d;

    /* renamed from: e, reason: collision with root package name */
    public final float f35810e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f35811f;

    /* renamed from: g, reason: collision with root package name */
    public final float f35812g;

    public b(@NotNull String basketId, int i10, @NotNull String currency, float f10, float f11, boolean z10, float f12) {
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.f35806a = basketId;
        this.f35807b = i10;
        this.f35808c = currency;
        this.f35809d = f10;
        this.f35810e = f11;
        this.f35811f = z10;
        this.f35812g = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f35806a, bVar.f35806a) && this.f35807b == bVar.f35807b && Intrinsics.a(this.f35808c, bVar.f35808c) && Float.compare(this.f35809d, bVar.f35809d) == 0 && Float.compare(this.f35810e, bVar.f35810e) == 0 && this.f35811f == bVar.f35811f && Float.compare(this.f35812g, bVar.f35812g) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f35812g) + a0.f.d(this.f35811f, ag.x.b(this.f35810e, ag.x.b(this.f35809d, a0.a.d(this.f35808c, ag.x.c(this.f35807b, this.f35806a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        return "BasketOrderDetailBusinessModel(basketId=" + this.f35806a + ", count=" + this.f35807b + ", currency=" + this.f35808c + ", subtotalPrice=" + this.f35809d + ", alterationTotalPrice=" + this.f35810e + ", hasAlteration=" + this.f35811f + ", totalPrice=" + this.f35812g + ")";
    }
}
