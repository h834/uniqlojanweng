package z8;

import com.fastretailing.data.storebasket.entity.L2StoreBaskets;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreBasketDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class e<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<T, Object, Object, Object> f38159a;

    public e(k<T, Object, Object, Object> kVar) {
        this.f38159a = kVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        L2StoreBaskets it = (L2StoreBaskets) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        k<T, Object, Object, Object> kVar = this.f38159a;
        kVar.h.c(kVar.f38171f.a(it));
    }
}
