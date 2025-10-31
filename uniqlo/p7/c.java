package p7;

import com.fastretailing.data.basket.entity.Basket;
import com.fastretailing.data.basket.entity.BasketResult;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BasketDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class c<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b<T> f27162a;

    public c(b<T> bVar) {
        this.f27162a = bVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        String str;
        Basket it = (Basket) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BasketResult result = it.getResult();
        if (result != null) {
            str = result.getBasketId();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        b.a(this.f27162a, it, str);
    }
}
