package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.inventory.entity.InventoryStockStatus;
import com.fastretailing.data.product.entity.LimitedPurchase;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSalesPrice;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.local.l;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;
import java.io.Closeable;
import java.util.List;

/* loaded from: classes.dex */
public final class ProductSkuCacheCursor extends Cursor<ProductSkuCache> {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;
    public static final int J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;

    /* renamed from: p, reason: collision with root package name */
    public static final l.b f8070p = l.f8124b;

    /* renamed from: q, reason: collision with root package name */
    public static final int f8071q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f8072r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f8073s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f8074t;
    public static final int u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f8075v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f8076w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f8077x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f8078y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f8079z;

    /* renamed from: a, reason: collision with root package name */
    public final ProductSalesPriceConverter f8080a;

    /* renamed from: b, reason: collision with root package name */
    public final ProductColorConverter f8081b;

    /* renamed from: c, reason: collision with root package name */
    public final ProductSizeConverter f8082c;

    /* renamed from: d, reason: collision with root package name */
    public final ProductPldConverter f8083d;

    /* renamed from: e, reason: collision with root package name */
    public final ProductFragListConverter f8084e;

    /* renamed from: f, reason: collision with root package name */
    public final LimitedPurchaseConverter f8085f;

    /* renamed from: i, reason: collision with root package name */
    public final InventoryStockStatus.Converter f8086i;

    /* loaded from: classes.dex */
    public static final class a implements vp.a<ProductSkuCache> {
        @Override // vp.a
        public final Cursor<ProductSkuCache> createCursor(Transaction transaction, long j10, BoxStore boxStore) {
            return new ProductSkuCacheCursor(transaction, j10, boxStore);
        }
    }

    static {
        a aVar = l.f8123a;
        f8071q = 2;
        a aVar2 = l.f8123a;
        f8072r = 25;
        a aVar3 = l.f8123a;
        f8073s = 4;
        a aVar4 = l.f8123a;
        f8074t = 20;
        a aVar5 = l.f8123a;
        u = 24;
        a aVar6 = l.f8123a;
        f8075v = 5;
        a aVar7 = l.f8123a;
        f8076w = 8;
        a aVar8 = l.f8123a;
        f8077x = 9;
        a aVar9 = l.f8123a;
        f8078y = 10;
        a aVar10 = l.f8123a;
        f8079z = 11;
        a aVar11 = l.f8123a;
        A = 12;
        a aVar12 = l.f8123a;
        B = 13;
        a aVar13 = l.f8123a;
        C = 14;
        a aVar14 = l.f8123a;
        D = 15;
        a aVar15 = l.f8123a;
        E = 16;
        a aVar16 = l.f8123a;
        F = 17;
        a aVar17 = l.f8123a;
        G = 22;
        a aVar18 = l.f8123a;
        H = 21;
        a aVar19 = l.f8123a;
        I = 23;
        a aVar20 = l.f8123a;
        J = 28;
        a aVar21 = l.f8123a;
        K = 29;
        a aVar22 = l.f8123a;
        L = 30;
        a aVar23 = l.f8123a;
        M = 31;
        a aVar24 = l.f8123a;
        N = 19;
    }

    public ProductSkuCacheCursor(Transaction transaction, long j10, BoxStore boxStore) {
        super(transaction, j10, l.f8125c, boxStore);
        this.f8080a = new ProductSalesPriceConverter();
        this.f8081b = new ProductColorConverter();
        this.f8082c = new ProductSizeConverter();
        this.f8083d = new ProductPldConverter();
        this.f8084e = new ProductFragListConverter();
        this.f8085f = new LimitedPurchaseConverter();
        this.f8086i = new InventoryStockStatus.Converter();
    }

    public final void a(ProductSkuCache productSkuCache) {
        productSkuCache.__boxStore = this.boxStoreForEntities;
    }

    @Override // io.objectbox.Cursor
    public final long getId(ProductSkuCache productSkuCache) {
        f8070p.getClass();
        return productSkuCache.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.objectbox.Cursor
    public final long put(ProductSkuCache productSkuCache) {
        int i10;
        int i11;
        int i12;
        int i13;
        String str;
        int i14;
        int i15;
        int i16;
        int i17;
        String str2;
        String str3;
        String str4;
        String str5;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        long j10;
        long j11;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        long j12;
        long j13;
        long j14;
        long j15;
        int i30;
        long j16;
        long j17;
        long j18;
        long j19;
        boolean z10;
        ProductSkuCache productSkuCache2 = productSkuCache;
        ToOne<ProductCache> toOne = productSkuCache2.product;
        int i31 = 0;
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
        String i32 = productSkuCache2.i();
        if (i32 != null) {
            i10 = f8071q;
        } else {
            i10 = 0;
        }
        String a10 = productSkuCache2.a();
        if (a10 != null) {
            i11 = f8072r;
        } else {
            i11 = 0;
        }
        String r10 = productSkuCache2.r();
        if (r10 != null) {
            i12 = f8073s;
        } else {
            i12 = 0;
        }
        ProductSalesPrice m4 = productSkuCache2.m();
        if (m4 != null) {
            i13 = f8075v;
        } else {
            i13 = 0;
        }
        long j20 = this.cursor;
        String str6 = null;
        if (i13 != 0) {
            str = this.f8080a.convertToDatabaseValue(m4);
        } else {
            str = null;
        }
        Cursor.collect400000(j20, 0L, 1, i10, i32, i11, a10, i12, r10, i13, str);
        ProductColor d5 = productSkuCache2.d();
        if (d5 != null) {
            i14 = f8076w;
        } else {
            i14 = 0;
        }
        ProductSize q10 = productSkuCache2.q();
        if (q10 != null) {
            i15 = f8077x;
        } else {
            i15 = 0;
        }
        ProductPld l10 = productSkuCache2.l();
        if (l10 != null) {
            i16 = f8078y;
        } else {
            i16 = 0;
        }
        List<ProductFlag> g4 = productSkuCache2.g();
        if (g4 != null) {
            i17 = f8079z;
        } else {
            i17 = 0;
        }
        long j21 = this.cursor;
        if (i14 != 0) {
            str2 = this.f8081b.convertToDatabaseValue(d5);
        } else {
            str2 = null;
        }
        if (i15 != 0) {
            str3 = this.f8082c.convertToDatabaseValue(q10);
        } else {
            str3 = null;
        }
        if (i16 != 0) {
            str4 = this.f8083d.convertToDatabaseValue(l10);
        } else {
            str4 = null;
        }
        if (i17 != 0) {
            str5 = this.f8084e.convertToDatabaseValue2(g4);
        } else {
            str5 = null;
        }
        Cursor.collect400000(j21, 0L, 0, i14, str2, i15, str3, i16, str4, i17, str5);
        LimitedPurchase j22 = productSkuCache2.j();
        if (j22 != null) {
            i18 = G;
        } else {
            i18 = 0;
        }
        String b9 = productSkuCache2.b();
        if (b9 != null) {
            i19 = J;
        } else {
            i19 = 0;
        }
        Long f10 = productSkuCache2.f();
        if (f10 != null) {
            i20 = K;
        } else {
            i20 = 0;
        }
        Integer t7 = productSkuCache2.t();
        if (t7 != null) {
            i21 = E;
        } else {
            i21 = 0;
        }
        Integer s10 = productSkuCache2.s();
        if (s10 != null) {
            i22 = F;
        } else {
            i22 = 0;
        }
        InventoryStockStatus k10 = productSkuCache2.k();
        if (k10 != null) {
            i23 = I;
        } else {
            i23 = 0;
        }
        Integer n10 = productSkuCache2.n();
        if (n10 != null) {
            i24 = L;
        } else {
            i24 = 0;
        }
        long j23 = this.cursor;
        if (i18 != 0) {
            str6 = this.f8085f.convertToDatabaseValue(j22);
        }
        String str7 = str6;
        if (i20 != 0) {
            j10 = f10.longValue();
        } else {
            j10 = 0;
        }
        int i33 = N;
        long a11 = productSkuCache2.product.a();
        if (i21 != 0) {
            j11 = t7.intValue();
        } else {
            j11 = 0;
        }
        if (i22 != 0) {
            i25 = s10.intValue();
        } else {
            i25 = 0;
        }
        if (i23 != 0) {
            i26 = this.f8086i.convertToDatabaseValue(k10).intValue();
        } else {
            i26 = 0;
        }
        if (i24 != 0) {
            i27 = n10.intValue();
        } else {
            i27 = 0;
        }
        Cursor.collect313311(j23, 0L, 0, i18, str7, i19, b9, 0, null, 0, null, i20, j10, i33, a11, i21, j11, i22, i25, i23, i26, i24, i27, 0, 0.0f, 0, 0.0d);
        Boolean c10 = productSkuCache2.c();
        if (c10 != null) {
            i28 = f8074t;
        } else {
            i28 = 0;
        }
        Boolean p10 = productSkuCache2.p();
        if (p10 != null) {
            i29 = u;
        } else {
            i29 = 0;
        }
        long j24 = this.cursor;
        if (i28 != 0 && c10.booleanValue()) {
            j12 = 1;
        } else {
            j12 = 0;
        }
        if (i29 != 0 && p10.booleanValue()) {
            j13 = 1;
        } else {
            j13 = 0;
        }
        int i34 = A;
        if (productSkuCache2.o()) {
            j14 = 1;
        } else {
            j14 = 0;
        }
        int i35 = B;
        if (productSkuCache2.e()) {
            j15 = 1;
        } else {
            j15 = 0;
        }
        Cursor.collect004000(j24, 0L, 0, i28, j12, i29, j13, i34, j14, i35, j15);
        Boolean x10 = productSkuCache2.x();
        if (x10 != null) {
            i30 = D;
        } else {
            i30 = 0;
        }
        Boolean v4 = productSkuCache2.v();
        if (v4 != null) {
            i31 = M;
        }
        int i36 = i31;
        long j25 = this.cursor;
        long h = productSkuCache2.h();
        int i37 = C;
        if (productSkuCache2.u()) {
            j16 = 1;
        } else {
            j16 = 0;
        }
        if (i30 != 0 && x10.booleanValue()) {
            j17 = 1;
        } else {
            j17 = 0;
        }
        int i38 = H;
        if (productSkuCache2.w()) {
            j18 = 1;
        } else {
            j18 = 0;
        }
        if (i36 != 0 && v4.booleanValue()) {
            j19 = 1;
        } else {
            j19 = 0;
        }
        long collect004000 = Cursor.collect004000(j25, h, 2, i37, j16, i30, j17, i38, j18, i36, j19);
        productSkuCache2.F(collect004000);
        a(productSkuCache2);
        return collect004000;
    }
}
