package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final List<e> f35841a;

    /* renamed from: b, reason: collision with root package name */
    public final e f35842b;

    /* renamed from: c, reason: collision with root package name */
    public final List<e> f35843c;

    public d() {
        this(null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f35841a, dVar.f35841a) && Intrinsics.a(this.f35842b, dVar.f35842b) && Intrinsics.a(this.f35843c, dVar.f35843c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        List<e> list = this.f35841a;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        e eVar = this.f35842b;
        if (eVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = eVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<e> list2 = this.f35843c;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CmsPromotionalMessage(cartMessage=");
        sb2.append(this.f35841a);
        sb2.append(", iMark=");
        sb2.append(this.f35842b);
        sb2.append(", modal=");
        return androidx.activity.b.i(sb2, this.f35843c, ")");
    }

    public d(List<e> list, e eVar, List<e> list2) {
        this.f35841a = list;
        this.f35842b = eVar;
        this.f35843c = list2;
    }
}
