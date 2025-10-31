package v8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.store.entity.StoreStockDetailList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class o<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Object, Object, Object, Object> f33180a;

    public o(l<Object, Object, Object, Object> lVar) {
        this.f33180a = lVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        SPAResponseT<StoreStockDetailList> it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        l<Object, Object, Object, Object> lVar = this.f33180a;
        lVar.u.c(lVar.f33132j.a(it));
    }
}
