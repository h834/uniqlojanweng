package zl;

import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
/* loaded from: classes2.dex */
public final class y3 extends f0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f39040a;

    public y3(int i10) {
        this.f39040a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof y3) && this.f39040a == ((y3) obj).f39040a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f39040a);
    }

    @NotNull
    public final String toString() {
        return a0.f.k(new StringBuilder("SortData(totalCount="), this.f39040a, ")");
    }
}
