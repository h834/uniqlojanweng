package com.fastretailing.data.store.entity.local;

import com.fastretailing.data.store.entity.local.a;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* loaded from: classes.dex */
public final class StoreCacheCursor extends Cursor<StoreCache> {

    /* renamed from: a, reason: collision with root package name */
    public static final a.C0102a f8162a = com.fastretailing.data.store.entity.local.a.f8165b;

    /* renamed from: b, reason: collision with root package name */
    public static final int f8163b;

    /* loaded from: classes.dex */
    public static final class a implements vp.a<StoreCache> {
        @Override // vp.a
        public final Cursor<StoreCache> createCursor(Transaction transaction, long j10, BoxStore boxStore) {
            return new StoreCacheCursor(transaction, j10, boxStore);
        }
    }

    static {
        a aVar = com.fastretailing.data.store.entity.local.a.f8164a;
        f8163b = 2;
    }

    public StoreCacheCursor(Transaction transaction, long j10, BoxStore boxStore) {
        super(transaction, j10, com.fastretailing.data.store.entity.local.a.f8166c, boxStore);
    }

    @Override // io.objectbox.Cursor
    public final long getId(StoreCache storeCache) {
        f8162a.getClass();
        return storeCache.b();
    }

    @Override // io.objectbox.Cursor
    public final long put(StoreCache storeCache) {
        int i10;
        StoreCache storeCache2 = storeCache;
        String a10 = storeCache2.a();
        if (a10 != null) {
            i10 = f8163b;
        } else {
            i10 = 0;
        }
        long collect313311 = Cursor.collect313311(this.cursor, storeCache2.b(), 3, i10, a10, 0, null, 0, null, 0, null, 0, 0L, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        storeCache2.c(collect313311);
        return collect313311;
    }
}
