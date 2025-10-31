package um;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import zr.b0;

/* compiled from: StoreSelectionUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f32735a;

    public h(b bVar) {
        this.f32735a = bVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Collection collection;
        List<qm.h> list;
        qm.f it = (qm.f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        b bVar = this.f32735a;
        qm.f fVar = bVar.f32697j;
        Intrinsics.checkNotNullParameter(it, "new");
        if (fVar == null || (collection = fVar.f28565d) == null) {
            collection = b0.f39229a;
        }
        Collection collection2 = collection;
        List<qm.h> list2 = it.f28565d;
        if (list2 != null) {
            list = list2;
        } else {
            list = b0.f39229a;
        }
        qm.f fVar2 = new qm.f(it.f28562a, it.f28563b, it.f28564c, zr.z.D(list, collection2));
        bVar.f32697j = fVar2;
        return fVar2;
    }
}
