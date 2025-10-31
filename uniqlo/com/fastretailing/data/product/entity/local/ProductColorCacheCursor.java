package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.product.entity.local.i;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;
import java.io.Closeable;

/* loaded from: classes.dex */
public final class ProductColorCacheCursor extends Cursor<ProductColorCache> {

    /* renamed from: a, reason: collision with root package name */
    public static final i.b f8058a = i.f8112b;

    /* renamed from: b, reason: collision with root package name */
    public static final int f8059b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f8060c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f8061d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f8062e;

    /* renamed from: f, reason: collision with root package name */
    public static final int f8063f;

    /* renamed from: i, reason: collision with root package name */
    public static final int f8064i;

    /* renamed from: p, reason: collision with root package name */
    public static final int f8065p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f8066q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f8067r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f8068s;

    /* loaded from: classes.dex */
    public static final class a implements vp.a<ProductColorCache> {
        @Override // vp.a
        public final Cursor<ProductColorCache> createCursor(Transaction transaction, long j10, BoxStore boxStore) {
            return new ProductColorCacheCursor(transaction, j10, boxStore);
        }
    }

    static {
        a aVar = i.f8111a;
        f8059b = 2;
        a aVar2 = i.f8111a;
        f8060c = 3;
        a aVar3 = i.f8111a;
        f8061d = 12;
        a aVar4 = i.f8111a;
        f8062e = 4;
        a aVar5 = i.f8111a;
        f8063f = 5;
        a aVar6 = i.f8111a;
        f8064i = 6;
        a aVar7 = i.f8111a;
        f8065p = 7;
        a aVar8 = i.f8111a;
        f8066q = 11;
        a aVar9 = i.f8111a;
        f8067r = 8;
        a aVar10 = i.f8111a;
        f8068s = 9;
    }

    public ProductColorCacheCursor(Transaction transaction, long j10, BoxStore boxStore) {
        super(transaction, j10, i.f8113c, boxStore);
    }

    public final void a(ProductColorCache productColorCache) {
        productColorCache.__boxStore = this.boxStoreForEntities;
    }

    @Override // io.objectbox.Cursor
    public final long getId(ProductColorCache productColorCache) {
        f8058a.getClass();
        return productColorCache.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.objectbox.Cursor
    public final long put(ProductColorCache productColorCache) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long j10;
        int i19;
        int i20;
        int i21;
        boolean z10;
        ProductColorCache productColorCache2 = productColorCache;
        ToOne<ProductCache> toOne = productColorCache2.product;
        long j11 = 0;
        if (toOne != 0) {
            if (toOne.f17440i && toOne.f17438e != 0 && toOne.a() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                Closeable relationTargetCursor = getRelationTargetCursor(ProductCache.class);
                try {
                    toOne.b(relationTargetCursor);
                } finally {
                    relationTargetCursor.close();
                }
            }
        }
        String a10 = productColorCache2.a();
        if (a10 != null) {
            i10 = f8059b;
        } else {
            i10 = 0;
        }
        String b9 = productColorCache2.b();
        if (b9 != null) {
            i11 = f8060c;
        } else {
            i11 = 0;
        }
        String c10 = productColorCache2.c();
        if (c10 != null) {
            i12 = f8061d;
        } else {
            i12 = 0;
        }
        String f10 = productColorCache2.f();
        if (f10 != null) {
            i13 = f8062e;
        } else {
            i13 = 0;
        }
        Cursor.collect400000(this.cursor, 0L, 1, i10, a10, i11, b9, i12, c10, i13, f10);
        Integer h = productColorCache2.h();
        if (h != null) {
            i14 = f8066q;
        } else {
            i14 = 0;
        }
        Integer g4 = productColorCache2.g();
        if (g4 != null) {
            i15 = f8067r;
        } else {
            i15 = 0;
        }
        Boolean d5 = productColorCache2.d();
        if (d5 != null) {
            i16 = f8063f;
        } else {
            i16 = 0;
        }
        Boolean i22 = productColorCache2.i();
        if (i22 != null) {
            i17 = f8064i;
        } else {
            i17 = 0;
        }
        Boolean j12 = productColorCache2.j();
        if (j12 != null) {
            i18 = f8065p;
        } else {
            i18 = 0;
        }
        long j13 = this.cursor;
        long e10 = productColorCache2.e();
        int i23 = f8068s;
        long a11 = productColorCache2.product.a();
        if (i14 != 0) {
            j10 = h.intValue();
        } else {
            j10 = 0;
        }
        if (i15 != 0) {
            j11 = g4.intValue();
        }
        if (i16 != 0 && d5.booleanValue()) {
            i19 = 1;
        } else {
            i19 = 0;
        }
        if (i17 != 0 && i22.booleanValue()) {
            i20 = 1;
        } else {
            i20 = 0;
        }
        if (i18 != 0 && j12.booleanValue()) {
            i21 = 1;
        } else {
            i21 = 0;
        }
        long collect313311 = Cursor.collect313311(j13, e10, 2, 0, null, 0, null, 0, null, 0, null, i23, a11, i14, j10, i15, j11, i16, i19, i17, i20, i18, i21, 0, 0.0f, 0, 0.0d);
        productColorCache2.n(collect313311);
        a(productColorCache2);
        return collect313311;
    }
}
