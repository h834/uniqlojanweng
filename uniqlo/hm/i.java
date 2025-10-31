package hm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewBusinessModel.kt */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Float f16025a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f16026b;

    /* renamed from: c, reason: collision with root package name */
    public final Float f16027c;

    /* renamed from: d, reason: collision with root package name */
    public final h f16028d;

    public i(Float f10, Integer num, Float f11, h hVar) {
        this.f16025a = f10;
        this.f16026b = num;
        this.f16027c = f11;
        this.f16028d = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (Intrinsics.a(this.f16025a, iVar.f16025a) && Intrinsics.a(this.f16026b, iVar.f16026b) && Intrinsics.a(this.f16027c, iVar.f16027c) && Intrinsics.a(this.f16028d, iVar.f16028d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        Float f10 = this.f16025a;
        if (f10 == null) {
            hashCode = 0;
        } else {
            hashCode = f10.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.f16026b;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Float f11 = this.f16027c;
        if (f11 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = f11.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        h hVar = this.f16028d;
        if (hVar != null) {
            i10 = hVar.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        return "ReviewRating(average=" + this.f16025a + ", count=" + this.f16026b + ", fit=" + this.f16027c + ", rateCount=" + this.f16028d + ")";
    }
}
