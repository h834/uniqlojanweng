package x8;

import com.fastretailing.data.store.entity.Store;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class d<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i<Object, Object> f35182a;

    public d(i<Object, Object> iVar) {
        this.f35182a = iVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Store it = (Store) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f35182a.f35194d.a(it);
    }
}
