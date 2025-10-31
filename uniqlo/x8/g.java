package x8;

import com.fastretailing.data.store.entity.Store;
import com.fastretailing.data.store.entity.StoreDetail;
import com.fastretailing.data.store.entity.StoreDetailResult;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class g<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i<Object, Object> f35186a;

    public g(i<Object, Object> iVar) {
        this.f35186a = iVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List<Store> items;
        StoreDetail it = (StoreDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StoreDetailResult result = it.getResult();
        if (result != null && (items = result.getItems()) != null) {
            Iterator<T> it2 = items.iterator();
            while (it2.hasNext()) {
                this.f35186a.f35192b.d((Store) it2.next());
            }
        }
    }
}
