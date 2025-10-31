package com.fastretailing.data.order.entity.local;

import com.fastretailing.data.order.entity.local.OrderStatusCacheCursor;
import io.objectbox.c;
import io.objectbox.f;
import java.util.List;
import vp.b;

/* compiled from: OrderStatusCache_.java */
/* loaded from: classes.dex */
public final class a implements c<OrderStatusCache> {

    /* renamed from: a, reason: collision with root package name */
    public static final OrderStatusCacheCursor.a f7996a = new OrderStatusCacheCursor.a();

    /* renamed from: b, reason: collision with root package name */
    public static final C0101a f7997b = new C0101a();

    /* renamed from: c, reason: collision with root package name */
    public static final a f7998c;

    /* renamed from: d, reason: collision with root package name */
    public static final f<OrderStatusCache>[] f7999d;

    /* compiled from: OrderStatusCache_.java */
    /* renamed from: com.fastretailing.data.order.entity.local.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0101a implements b<OrderStatusCache> {
        @Override // vp.b
        public final long getId(OrderStatusCache orderStatusCache) {
            return orderStatusCache.b();
        }
    }

    static {
        a aVar = new a();
        f7998c = aVar;
        f7999d = new f[]{new f<>(aVar, 1, "id", "id"), new f<>(aVar, 1, 2, "orders", false, "orders", PreviousOrderStatusCacheConverter.class, List.class)};
    }

    @Override // io.objectbox.c
    public final f<OrderStatusCache>[] getAllProperties() {
        return f7999d;
    }

    @Override // io.objectbox.c
    public final vp.a<OrderStatusCache> getCursorFactory() {
        return f7996a;
    }

    @Override // io.objectbox.c
    public final String getDbName() {
        return "OrderStatusCache";
    }

    @Override // io.objectbox.c
    public final Class<OrderStatusCache> getEntityClass() {
        return OrderStatusCache.class;
    }

    @Override // io.objectbox.c
    public final int getEntityId() {
        return 13;
    }

    @Override // io.objectbox.c
    public final String getEntityName() {
        return "OrderStatusCache";
    }

    @Override // io.objectbox.c
    public final b<OrderStatusCache> getIdGetter() {
        return f7997b;
    }
}
