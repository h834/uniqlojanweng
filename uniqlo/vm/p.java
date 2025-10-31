package vm;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import xl.a1;
import zr.b0;
import zr.z;

/* compiled from: StylingListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class p<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f33549a;

    public p(m mVar) {
        this.f33549a = mVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        a1 it = (a1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer valueOf = Integer.valueOf(it.f35805a.size());
        m mVar = this.f33549a;
        mVar.f33544n = valueOf;
        Collection collection = mVar.f33543m;
        if (collection == null) {
            collection = b0.f39229a;
        }
        List items = z.q(z.D(it.f35805a, collection));
        Intrinsics.checkNotNullParameter(items, "items");
        return new a1(items);
    }
}
