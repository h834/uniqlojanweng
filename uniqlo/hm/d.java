package hm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f15997a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final gm.a f15998b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f15999c;

    public d(int i10, @NotNull gm.a feedbackType, @NotNull c reviewCounts) {
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        Intrinsics.checkNotNullParameter(reviewCounts, "reviewCounts");
        this.f15997a = i10;
        this.f15998b = feedbackType;
        this.f15999c = reviewCounts;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f15997a == dVar.f15997a && this.f15998b == dVar.f15998b && Intrinsics.a(this.f15999c, dVar.f15999c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f15999c.hashCode() + ((this.f15998b.hashCode() + (Integer.hashCode(this.f15997a) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "ReviewFeedbackItem(id=" + this.f15997a + ", feedbackType=" + this.f15998b + ", reviewCounts=" + this.f15999c + ")";
    }
}
