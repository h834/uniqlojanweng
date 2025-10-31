package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ek.h1 f35855a;

    /* renamed from: b, reason: collision with root package name */
    public final ek.n f35856b;

    public e(@NotNull ek.h1 components, ek.n nVar) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.f35855a = components;
        this.f35856b = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Intrinsics.a(this.f35855a, eVar.f35855a) && Intrinsics.a(this.f35856b, eVar.f35856b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f35855a.hashCode() * 31;
        ek.n nVar = this.f35856b;
        if (nVar == null) {
            hashCode = 0;
        } else {
            hashCode = nVar.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public final String toString() {
        return "CmsPromotionalMessageBody(components=" + this.f35855a + ", content=" + this.f35856b + ")";
    }
}
