package hm;

import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f15995a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15996b;

    public c(int i10, int i11) {
        this.f15995a = i10;
        this.f15996b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f15995a == cVar.f15995a && this.f15996b == cVar.f15996b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f15996b) + (Integer.hashCode(this.f15995a) * 31);
    }

    @NotNull
    public final String toString() {
        return "ReviewCounts(helpfulCount=" + this.f15995a + ", reportAbuseCount=" + this.f15996b + ")";
    }
}
