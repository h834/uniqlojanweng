package hm;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<g> f15992a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f15993b;

    /* renamed from: c, reason: collision with root package name */
    public final i f15994c;

    public b(@NotNull List<g> reviewItems, Integer num, i iVar) {
        Intrinsics.checkNotNullParameter(reviewItems, "reviewItems");
        this.f15992a = reviewItems;
        this.f15993b = num;
        this.f15994c = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f15992a, bVar.f15992a) && Intrinsics.a(this.f15993b, bVar.f15993b) && Intrinsics.a(this.f15994c, bVar.f15994c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f15992a.hashCode() * 31;
        int i10 = 0;
        Integer num = this.f15993b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        i iVar = this.f15994c;
        if (iVar != null) {
            i10 = iVar.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "ReviewBusinessModel(reviewItems=" + this.f15992a + ", total=" + this.f15993b + ", reviewRating=" + this.f15994c + ")";
    }
}
