package z8;

import com.fastretailing.data.storebasket.entity.BasketProductCount;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreBasketDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class g<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<T, Object, Object, Object> f38161a;

    public g(k<T, Object, Object, Object> kVar) {
        this.f38161a = kVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        BasketProductCount it = (BasketProductCount) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        k<T, Object, Object, Object> kVar = this.f38161a;
        kVar.f38173i.c(kVar.f38169d.a(it));
    }
}
