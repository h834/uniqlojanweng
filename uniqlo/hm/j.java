package hm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewBusinessModel.kt */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Float f16029a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f16030b;

    /* renamed from: c, reason: collision with root package name */
    public final Float f16031c;

    public j(Float f10, Integer num, Float f11) {
        this.f16029a = f10;
        this.f16030b = num;
        this.f16031c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (Intrinsics.a(this.f16029a, jVar.f16029a) && Intrinsics.a(this.f16030b, jVar.f16030b) && Intrinsics.a(this.f16031c, jVar.f16031c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        Float f10 = this.f16029a;
        if (f10 == null) {
            hashCode = 0;
        } else {
            hashCode = f10.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.f16030b;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Float f11 = this.f16031c;
        if (f11 != null) {
            i10 = f11.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        return "ReviewRatingItem(average=" + this.f16029a + ", count=" + this.f16030b + ", fit=" + this.f16031c + ")";
    }
}
