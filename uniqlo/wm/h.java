package wm;

import ag.x;
import gk.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterState.kt */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f34815a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f34816b;

    /* renamed from: c, reason: collision with root package name */
    public final int f34817c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final g f34818d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m f34819e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f34820f;

    public h(Integer num, Integer num2, int i10, @NotNull g gender, @NotNull m unit) {
        boolean z10;
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.f34815a = num;
        this.f34816b = num2;
        this.f34817c = i10;
        this.f34818d = gender;
        this.f34819e = unit;
        if (num == null && num2 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f34820f = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.a(this.f34815a, hVar.f34815a) && Intrinsics.a(this.f34816b, hVar.f34816b) && this.f34817c == hVar.f34817c && this.f34818d == hVar.f34818d && this.f34819e == hVar.f34819e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        Integer num = this.f34815a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num2 = this.f34816b;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return this.f34819e.hashCode() + ((this.f34818d.hashCode() + x.c(this.f34817c, (i11 + i10) * 31, 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "ModelHeightFilterOption(minHeight=" + this.f34815a + ", maxHeight=" + this.f34816b + ", titleResId=" + this.f34817c + ", gender=" + this.f34818d + ", unit=" + this.f34819e + ")";
    }
}
