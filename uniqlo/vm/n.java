package vm;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import xl.z0;
import zr.b0;
import zr.z;

/* compiled from: StylingListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class n<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f33547a;

    public n(m mVar) {
        this.f33547a = mVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        z0 it = (z0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer valueOf = Integer.valueOf(it.f36225a.size());
        m mVar = this.f33547a;
        mVar.f33542l = valueOf;
        Collection collection = mVar.f33541k;
        if (collection == null) {
            collection = b0.f39229a;
        }
        List items = z.q(z.D(it.f36225a, collection));
        Intrinsics.checkNotNullParameter(items, "items");
        return new z0(items);
    }
}
