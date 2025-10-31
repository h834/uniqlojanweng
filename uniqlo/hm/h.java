package hm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f16020a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f16021b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f16022c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f16023d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f16024e;

    public h(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.f16020a = num;
        this.f16021b = num2;
        this.f16022c = num3;
        this.f16023d = num4;
        this.f16024e = num5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.a(this.f16020a, hVar.f16020a) && Intrinsics.a(this.f16021b, hVar.f16021b) && Intrinsics.a(this.f16022c, hVar.f16022c) && Intrinsics.a(this.f16023d, hVar.f16023d) && Intrinsics.a(this.f16024e, hVar.f16024e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i10 = 0;
        Integer num = this.f16020a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num2 = this.f16021b;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num3 = this.f16022c;
        if (num3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num4 = this.f16023d;
        if (num4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Integer num5 = this.f16024e;
        if (num5 != null) {
            i10 = num5.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        return "ReviewRateCount(one=" + this.f16020a + ", two=" + this.f16021b + ", three=" + this.f16022c + ", four=" + this.f16023d + ", five=" + this.f16024e + ")";
    }
}
