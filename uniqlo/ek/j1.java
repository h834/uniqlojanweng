package ek;

import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class j1 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final int f13118a = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof j1) && this.f13118a == ((j1) obj).f13118a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13118a);
    }

    @NotNull
    public final String toString() {
        return a0.f.k(new StringBuilder("SortLayout(totalCount="), this.f13118a, ")");
    }
}
