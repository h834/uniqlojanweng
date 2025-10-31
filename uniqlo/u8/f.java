package u8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TaxonomyObjectBreadcrumb.kt */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("level")
    private final Integer f32347a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("name")
    private final String f32348b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("locale")
    private final String f32349c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (Intrinsics.a(this.f32347a, fVar.f32347a) && Intrinsics.a(this.f32348b, fVar.f32348b) && Intrinsics.a(this.f32349c, fVar.f32349c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        Integer num = this.f32347a;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f32348b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f32349c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TaxonomyObjectBreadcrumb(level=");
        sb2.append(this.f32347a);
        sb2.append(", name=");
        sb2.append(this.f32348b);
        sb2.append(", locale=");
        return androidx.activity.b.h(sb2, this.f32349c, ')');
    }
}
