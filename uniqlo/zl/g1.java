package zl;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g1<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f38628a;

    public g1(j0 j0Var) {
        this.f38628a = j0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Collection collection;
        am.f it = (am.f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        am.f fVar = this.f38628a.f38693r;
        Intrinsics.checkNotNullParameter(it, "new");
        if (fVar == null || (collection = fVar.f1258a) == null) {
            collection = zr.b0.f39229a;
        }
        return am.f.a(it, zr.z.D(it.f1258a, collection), null, lj.h.c(it.f1258a), 62);
    }
}
