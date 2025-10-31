package n8;

import com.fastretailing.data.order.entity.OrderStatusResult;
import com.fastretailing.data.order.entity.local.OrderStatusCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import w7.x;
import yq.j;

/* compiled from: OrderStatusDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class e<T, R> implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f<Object> f24288a;

    public e(f<Object> fVar) {
        this.f24288a = fVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Pair<OrderStatusResult, OrderStatusCache> pair = (Pair) obj;
        x<Object, Pair<OrderStatusResult, OrderStatusCache>> xVar = this.f24288a.f24292d;
        Intrinsics.c(pair);
        return xVar.a(pair);
    }
}
