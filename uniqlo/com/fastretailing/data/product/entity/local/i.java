package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.product.entity.local.ProductColorCacheCursor;
import io.objectbox.relation.ToOne;

/* compiled from: ProductColorCache_.java */
/* loaded from: classes.dex */
public final class i implements io.objectbox.c<ProductColorCache> {

    /* renamed from: a, reason: collision with root package name */
    public static final ProductColorCacheCursor.a f8111a = new ProductColorCacheCursor.a();

    /* renamed from: b, reason: collision with root package name */
    public static final b f8112b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final i f8113c;

    /* renamed from: d, reason: collision with root package name */
    public static final io.objectbox.f<ProductColorCache> f8114d;

    /* renamed from: e, reason: collision with root package name */
    public static final io.objectbox.f<ProductColorCache> f8115e;

    /* renamed from: f, reason: collision with root package name */
    public static final io.objectbox.f<ProductColorCache> f8116f;

    /* renamed from: i, reason: collision with root package name */
    public static final io.objectbox.f<ProductColorCache> f8117i;

    /* renamed from: p, reason: collision with root package name */
    public static final io.objectbox.f<ProductColorCache>[] f8118p;

    /* renamed from: q, reason: collision with root package name */
    public static final yp.b<ProductColorCache, ProductCache> f8119q;

    /* compiled from: ProductColorCache_.java */
    /* loaded from: classes.dex */
    public class a implements vp.g<ProductColorCache, ProductCache> {
        @Override // vp.g
        public final ToOne<ProductCache> B(ProductColorCache productColorCache) {
            return productColorCache.product;
        }
    }

    /* compiled from: ProductColorCache_.java */
    /* loaded from: classes.dex */
    public static final class b implements vp.b<ProductColorCache> {
        @Override // vp.b
        public final long getId(ProductColorCache productColorCache) {
            return productColorCache.e();
        }
    }

    static {
        i iVar = new i();
        f8113c = iVar;
        io.objectbox.f<ProductColorCache> fVar = new io.objectbox.f<>(iVar, 1, "id", "id");
        io.objectbox.f<ProductColorCache> fVar2 = new io.objectbox.f<>(iVar, 1, 2, "code");
        io.objectbox.f<ProductColorCache> fVar3 = new io.objectbox.f<>(iVar, 2, 3, "displayCode");
        io.objectbox.f<ProductColorCache> fVar4 = new io.objectbox.f<>(iVar, 3, 12, "filterCode");
        io.objectbox.f<ProductColorCache> fVar5 = new io.objectbox.f<>(iVar, 4, 4, "name");
        io.objectbox.f<ProductColorCache> fVar6 = new io.objectbox.f<>(iVar, 5, 5, "hidden");
        io.objectbox.f<ProductColorCache> fVar7 = new io.objectbox.f<>(iVar, 6, 6, "isFavorite");
        f8114d = fVar7;
        io.objectbox.f<ProductColorCache> fVar8 = new io.objectbox.f<>(iVar, 7, 7, "isSynced");
        f8115e = fVar8;
        io.objectbox.f<ProductColorCache> fVar9 = new io.objectbox.f<>(iVar, 8, 11, "unsyncedCount");
        f8116f = fVar9;
        io.objectbox.f<ProductColorCache> fVar10 = new io.objectbox.f<>(iVar, 9, 8, "sortIndex");
        io.objectbox.f<ProductColorCache> fVar11 = new io.objectbox.f<>(iVar, 10, 9);
        f8117i = fVar11;
        f8118p = new io.objectbox.f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11};
        f8119q = new yp.b<>(iVar, h.f8102c, fVar11, new a());
    }

    @Override // io.objectbox.c
    public final io.objectbox.f<ProductColorCache>[] getAllProperties() {
        return f8118p;
    }

    @Override // io.objectbox.c
    public final vp.a<ProductColorCache> getCursorFactory() {
        return f8111a;
    }

    @Override // io.objectbox.c
    public final String getDbName() {
        return "ProductColorCache";
    }

    @Override // io.objectbox.c
    public final Class<ProductColorCache> getEntityClass() {
        return ProductColorCache.class;
    }

    @Override // io.objectbox.c
    public final int getEntityId() {
        return 11;
    }

    @Override // io.objectbox.c
    public final String getEntityName() {
        return "ProductColorCache";
    }

    @Override // io.objectbox.c
    public final vp.b<ProductColorCache> getIdGetter() {
        return f8112b;
    }
}
