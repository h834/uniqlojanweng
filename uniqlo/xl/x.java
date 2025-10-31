package xl;

import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final float f36164a;

    /* renamed from: b, reason: collision with root package name */
    public final float f36165b;

    public x(float f10, float f11) {
        this.f36164a = f10;
        this.f36165b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (Float.compare(this.f36164a, xVar.f36164a) == 0 && Float.compare(this.f36165b, xVar.f36165b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f36165b) + (Float.hashCode(this.f36164a) * 31);
    }

    @NotNull
    public final String toString() {
        return "ProductAlterationRebateInfo(rebateThreshold=" + this.f36164a + ", priceWithRebate=" + this.f36165b + ")";
    }
}
