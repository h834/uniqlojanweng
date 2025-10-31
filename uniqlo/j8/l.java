package j8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MappingSection.kt */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("genderKey")
    @NotNull
    private final String f17861a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("classKey")
    @NotNull
    private final String f17862b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("categoryKey")
    @NotNull
    private final String f17863c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("className")
    @NotNull
    private final String f17864d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("categoryName")
    @NotNull
    private final String f17865e;

    @NotNull
    public final String a() {
        return this.f17863c;
    }

    @NotNull
    public final String b() {
        return this.f17865e;
    }

    @NotNull
    public final String c() {
        return this.f17862b;
    }

    @NotNull
    public final String d() {
        return this.f17864d;
    }

    @NotNull
    public final String e() {
        return this.f17861a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (Intrinsics.a(this.f17861a, lVar.f17861a) && Intrinsics.a(this.f17862b, lVar.f17862b) && Intrinsics.a(this.f17863c, lVar.f17863c) && Intrinsics.a(this.f17864d, lVar.f17864d) && Intrinsics.a(this.f17865e, lVar.f17865e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f17865e.hashCode() + a0.a.d(this.f17864d, a0.a.d(this.f17863c, a0.a.d(this.f17862b, this.f17861a.hashCode() * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MappingSection(genderKey=");
        sb2.append(this.f17861a);
        sb2.append(", classKey=");
        sb2.append(this.f17862b);
        sb2.append(", categoryKey=");
        sb2.append(this.f17863c);
        sb2.append(", className=");
        sb2.append(this.f17864d);
        sb2.append(", categoryName=");
        return androidx.activity.b.h(sb2, this.f17865e, ')');
    }
}
