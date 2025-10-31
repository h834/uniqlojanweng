package z8;

import com.fastretailing.data.storebasket.entity.L2StoreBasket;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreBasketDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<T, Object, Object, Object> f38145a;

    public c(k<T, Object, Object, Object> kVar) {
        this.f38145a = kVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        L2StoreBasket it = (L2StoreBasket) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        k<T, Object, Object, Object> kVar = this.f38145a;
        kVar.f38172g.c(kVar.f38170e.a(it));
    }
}
