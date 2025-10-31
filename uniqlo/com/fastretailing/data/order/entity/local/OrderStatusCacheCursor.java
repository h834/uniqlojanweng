package com.fastretailing.data.order.entity.local;

import com.fastretailing.data.order.entity.local.a;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import java.util.List;
import o8.j;

/* loaded from: classes.dex */
public final class OrderStatusCacheCursor extends Cursor<OrderStatusCache> {

    /* renamed from: b, reason: collision with root package name */
    public static final a.C0101a f7993b = com.fastretailing.data.order.entity.local.a.f7997b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f7994c;

    /* renamed from: a, reason: collision with root package name */
    public final PreviousOrderStatusCacheConverter f7995a;

    /* loaded from: classes.dex */
    public static final class a implements vp.a<OrderStatusCache> {
        @Override // vp.a
        public final Cursor<OrderStatusCache> createCursor(Transaction transaction, long j10, BoxStore boxStore) {
            return new OrderStatusCacheCursor(transaction, j10, boxStore);
        }
    }

    static {
        a aVar = com.fastretailing.data.order.entity.local.a.f7996a;
        f7994c = 2;
    }

    public OrderStatusCacheCursor(Transaction transaction, long j10, BoxStore boxStore) {
        super(transaction, j10, com.fastretailing.data.order.entity.local.a.f7998c, boxStore);
        this.f7995a = new PreviousOrderStatusCacheConverter();
    }

    @Override // io.objectbox.Cursor
    public final long getId(OrderStatusCache orderStatusCache) {
        f7993b.getClass();
        return orderStatusCache.b();
    }

    @Override // io.objectbox.Cursor
    public final long put(OrderStatusCache orderStatusCache) {
        int i10;
        String str;
        OrderStatusCache orderStatusCache2 = orderStatusCache;
        List<j> c10 = orderStatusCache2.c();
        if (c10 != null) {
            i10 = f7994c;
        } else {
            i10 = 0;
        }
        int i11 = i10;
        long j10 = this.cursor;
        long b9 = orderStatusCache2.b();
        if (i11 != 0) {
            str = this.f7995a.convertToDatabaseValue2(c10);
        } else {
            str = null;
        }
        long collect313311 = Cursor.collect313311(j10, b9, 3, i11, str, 0, null, 0, null, 0, null, 0, 0L, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        orderStatusCache2.d(collect313311);
        return collect313311;
    }
}
