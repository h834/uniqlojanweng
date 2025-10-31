package u7;

import ag.x;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsResultER.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("properties")
    private final h f32241a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("body")
    private final List<e> f32242b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("categoryPath")
    private final List<String> f32243c;

    public final List<e> a() {
        return this.f32242b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f32241a, bVar.f32241a) && Intrinsics.a(this.f32242b, bVar.f32242b) && Intrinsics.a(this.f32243c, bVar.f32243c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        h hVar = this.f32241a;
        int i10 = 0;
        if (hVar == null) {
            hashCode = 0;
        } else {
            hashCode = hVar.hashCode();
        }
        int i11 = hashCode * 31;
        List<e> list = this.f32242b;
        if (list == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<String> list2 = this.f32243c;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CmsResultER(properties=");
        sb2.append(this.f32241a);
        sb2.append(", body=");
        sb2.append(this.f32242b);
        sb2.append(", categoryPath=");
        return x.j(sb2, this.f32243c, ')');
    }
}
