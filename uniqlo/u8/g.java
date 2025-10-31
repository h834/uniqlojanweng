package u8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TaxonomyObjectBreadcrumbResult.kt */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("gender")
    private final f f32350a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("class")
    private final f f32351b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("category")
    private final f f32352c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("subcategory")
    private final f f32353d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Intrinsics.a(this.f32350a, gVar.f32350a) && Intrinsics.a(this.f32351b, gVar.f32351b) && Intrinsics.a(this.f32352c, gVar.f32352c) && Intrinsics.a(this.f32353d, gVar.f32353d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        f fVar = this.f32350a;
        int i10 = 0;
        if (fVar == null) {
            hashCode = 0;
        } else {
            hashCode = fVar.hashCode();
        }
        int i11 = hashCode * 31;
        f fVar2 = this.f32351b;
        if (fVar2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = fVar2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        f fVar3 = this.f32352c;
        if (fVar3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = fVar3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        f fVar4 = this.f32353d;
        if (fVar4 != null) {
            i10 = fVar4.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        return "TaxonomyObjectBreadcrumbResult(gender=" + this.f32350a + ", taxonomyClass=" + this.f32351b + ", category=" + this.f32352c + ", subcategory=" + this.f32353d + ')';
    }
}
