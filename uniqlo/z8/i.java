package z8;

import com.fastretailing.data.storebasket.entity.BasketProductCount;
import kotlin.jvm.internal.Intrinsics;
import wq.p;

/* compiled from: StoreBasketDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class i<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<T, Object, Object, Object> f38163a;

    public i(k<T, Object, Object, Object> kVar) {
        this.f38163a = kVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        BasketProductCount it = (BasketProductCount) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return p.f(this.f38163a.f38169d.a(it));
    }
}
