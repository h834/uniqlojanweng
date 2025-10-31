package em;

import gk.c0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: TaxonomyBusinessModel.kt */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<c0, List<a>> f13337a;

    /* JADX WARN: Multi-variable type inference failed */
    public j(@NotNull Map<c0, ? extends List<? extends a>> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.f13337a = categories;
    }

    @NotNull
    public final ArrayList a(@NotNull c0 taxonomyDepth, Integer num) {
        boolean z10;
        Intrinsics.checkNotNullParameter(taxonomyDepth, "taxonomyDepth");
        List<a> list = this.f13337a.get(taxonomyDepth);
        if (list == null) {
            list = b0.f39229a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            a aVar = (a) obj;
            if (num != null && !aVar.f13287d.contains(num)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof j) && Intrinsics.a(this.f13337a, ((j) obj).f13337a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13337a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "TaxonomyBusinessModel(categories=" + this.f13337a + ")";
    }
}
