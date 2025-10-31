package x8;

import com.fastretailing.data.store.entity.StoreArea;
import com.fastretailing.data.store.entity.StoreAreaResult;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class e<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i<Object, Object> f35183a;

    public e(i<Object, Object> iVar) {
        this.f35183a = iVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        StoreArea it = (StoreArea) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StoreAreaResult result = it.getResult();
        if (result != null) {
            i<Object, Object> iVar = this.f35183a;
            iVar.f35196f.c(iVar.f35193c.a(result));
        }
    }
}
