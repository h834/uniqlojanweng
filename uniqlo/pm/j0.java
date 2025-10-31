package pm;

import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class j0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StoreListUseCaseImpl f27635a;

    public j0(StoreListUseCaseImpl storeListUseCaseImpl) {
        this.f27635a = storeListUseCaseImpl;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List<jm.d> list;
        jm.c it = (jm.c) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StoreListUseCaseImpl storeListUseCaseImpl = this.f27635a;
        jm.c cVar = storeListUseCaseImpl.f10675o;
        Intrinsics.checkNotNullParameter(it, "new");
        if (cVar != null && (list = cVar.f20433b) != null) {
            List allStores = zr.z.q(zr.z.D(it.f20433b, list));
            Intrinsics.checkNotNullParameter(allStores, "allStores");
            it = new jm.c(it.f20432a, allStores);
        }
        storeListUseCaseImpl.f10675o = it;
        return it;
    }
}
