package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public final t1 f35907a;

    /* renamed from: b, reason: collision with root package name */
    public final List<i1> f35908b;

    public h1(t1 t1Var, as.b bVar) {
        this.f35907a = t1Var;
        this.f35908b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        if (Intrinsics.a(this.f35907a, h1Var.f35907a) && Intrinsics.a(this.f35908b, h1Var.f35908b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        t1 t1Var = this.f35907a;
        if (t1Var == null) {
            hashCode = 0;
        } else {
            hashCode = t1Var.hashCode();
        }
        int i11 = hashCode * 31;
        List<i1> list = this.f35908b;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "SimilarProductBusinessModel(viewingProduct=" + this.f35907a + ", similarProductItems=" + this.f35908b + ")";
    }
}
