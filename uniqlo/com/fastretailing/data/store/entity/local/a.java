package com.fastretailing.data.store.entity.local;

import com.fastretailing.data.store.entity.local.StoreCacheCursor;
import io.objectbox.c;
import io.objectbox.f;
import vp.b;

/* compiled from: StoreCache_.java */
/* loaded from: classes.dex */
public final class a implements c<StoreCache> {

    /* renamed from: a, reason: collision with root package name */
    public static final StoreCacheCursor.a f8164a = new StoreCacheCursor.a();

    /* renamed from: b, reason: collision with root package name */
    public static final C0102a f8165b = new C0102a();

    /* renamed from: c, reason: collision with root package name */
    public static final a f8166c;

    /* renamed from: d, reason: collision with root package name */
    public static final f<StoreCache> f8167d;

    /* renamed from: e, reason: collision with root package name */
    public static final f<StoreCache>[] f8168e;

    /* compiled from: StoreCache_.java */
    /* renamed from: com.fastretailing.data.store.entity.local.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0102a implements b<StoreCache> {
        @Override // vp.b
        public final long getId(StoreCache storeCache) {
            return storeCache.b();
        }
    }

    static {
        a aVar = new a();
        f8166c = aVar;
        f<StoreCache> fVar = new f<>(aVar, 1, "id", "id");
        f8167d = fVar;
        f8168e = new f[]{fVar, new f<>(aVar, 1, 2, "data")};
    }

    @Override // io.objectbox.c
    public final f<StoreCache>[] getAllProperties() {
        return f8168e;
    }

    @Override // io.objectbox.c
    public final vp.a<StoreCache> getCursorFactory() {
        return f8164a;
    }

    @Override // io.objectbox.c
    public final String getDbName() {
        return "StoreCache";
    }

    @Override // io.objectbox.c
    public final Class<StoreCache> getEntityClass() {
        return StoreCache.class;
    }

    @Override // io.objectbox.c
    public final int getEntityId() {
        return 8;
    }

    @Override // io.objectbox.c
    public final String getEntityName() {
        return "StoreCache";
    }

    @Override // io.objectbox.c
    public final b<StoreCache> getIdGetter() {
        return f8165b;
    }
}
