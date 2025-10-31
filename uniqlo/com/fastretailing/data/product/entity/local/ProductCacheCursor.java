package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.StringListConverter;
import com.fastretailing.data.product.entity.Breadcrumbs;
import com.fastretailing.data.product.entity.CmsPromotionalMessage;
import com.fastretailing.data.product.entity.CollectionModelProduct;
import com.fastretailing.data.product.entity.NextModelProduct;
import com.fastretailing.data.product.entity.ProductAlteration;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductKingPromotion;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductMaterial;
import com.fastretailing.data.product.entity.ProductMultiBuy;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductRating;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductSubImage;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.local.h;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ProductCacheCursor extends Cursor<ProductCache> {
    public static final h.e E = h.f8101b;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;
    public static final int J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int O;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final int U;
    public static final int V;
    public static final int W;
    public static final int X;
    public static final int Y;
    public static final int Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final int f8019a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final int f8020b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final int f8021c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final int f8022d0;
    public static final int e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final int f8023f0;
    public static final int g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final int f8024h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final int f8025i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final int f8026j0;

    /* renamed from: k0, reason: collision with root package name */
    public static final int f8027k0;

    /* renamed from: l0, reason: collision with root package name */
    public static final int f8028l0;

    /* renamed from: m0, reason: collision with root package name */
    public static final int f8029m0;

    /* renamed from: n0, reason: collision with root package name */
    public static final int f8030n0;

    /* renamed from: o0, reason: collision with root package name */
    public static final int f8031o0;

    /* renamed from: p0, reason: collision with root package name */
    public static final int f8032p0;

    /* renamed from: q0, reason: collision with root package name */
    public static final int f8033q0;

    /* renamed from: r0, reason: collision with root package name */
    public static final int f8034r0;

    /* renamed from: s0, reason: collision with root package name */
    public static final int f8035s0;

    /* renamed from: t0, reason: collision with root package name */
    public static final int f8036t0;

    /* renamed from: u0, reason: collision with root package name */
    public static final int f8037u0;

    /* renamed from: v0, reason: collision with root package name */
    public static final int f8038v0;

    /* renamed from: w0, reason: collision with root package name */
    public static final int f8039w0;
    public final ViewingProductTagConverter A;
    public final SimilarProductItemConverter B;
    public final BreadCrumbsConverter C;
    public final CmsPromotionalMessageConverter D;

    /* renamed from: a, reason: collision with root package name */
    public final ProductSubImagesConverter f8040a;

    /* renamed from: b, reason: collision with root package name */
    public final ProductRatingConverter f8041b;

    /* renamed from: c, reason: collision with root package name */
    public final ProductMultiBuyConverter f8042c;

    /* renamed from: d, reason: collision with root package name */
    public final ProductKingPromotionConverter f8043d;

    /* renamed from: e, reason: collision with root package name */
    public final ProductFragListConverter f8044e;

    /* renamed from: f, reason: collision with root package name */
    public final ProductMaterialConverter f8045f;

    /* renamed from: i, reason: collision with root package name */
    public final ProductAlterationConverter f8046i;

    /* renamed from: p, reason: collision with root package name */
    public final StringListConverter f8047p;

    /* renamed from: q, reason: collision with root package name */
    public final SalesPriceSummaryConverter f8048q;

    /* renamed from: r, reason: collision with root package name */
    public final ProductSizeConverter f8049r;

    /* renamed from: s, reason: collision with root package name */
    public final ProductPldConverter f8050s;

    /* renamed from: t, reason: collision with root package name */
    public final StringListConverter f8051t;
    public final ProductSkuConverter u;

    /* renamed from: v, reason: collision with root package name */
    public final ProductListImageConverter f8052v;

    /* renamed from: w, reason: collision with root package name */
    public final ProductSizeListConverter f8053w;

    /* renamed from: x, reason: collision with root package name */
    public final ProductPldListConverter f8054x;

    /* renamed from: y, reason: collision with root package name */
    public final NextModelProductConverter f8055y;

    /* renamed from: z, reason: collision with root package name */
    public final CollectionModelProductConverter f8056z;

    /* loaded from: classes.dex */
    public static final class a implements vp.a<ProductCache> {
        @Override // vp.a
        public final Cursor<ProductCache> createCursor(Transaction transaction, long j10, BoxStore boxStore) {
            return new ProductCacheCursor(transaction, j10, boxStore);
        }
    }

    static {
        a aVar = h.f8100a;
        F = 24;
        a aVar2 = h.f8100a;
        G = 10;
        a aVar3 = h.f8100a;
        H = 11;
        a aVar4 = h.f8100a;
        I = 12;
        a aVar5 = h.f8100a;
        J = 43;
        a aVar6 = h.f8100a;
        K = 25;
        a aVar7 = h.f8100a;
        L = 13;
        a aVar8 = h.f8100a;
        M = 14;
        a aVar9 = h.f8100a;
        N = 36;
        a aVar10 = h.f8100a;
        O = 37;
        a aVar11 = h.f8100a;
        P = 26;
        a aVar12 = h.f8100a;
        Q = 27;
        a aVar13 = h.f8100a;
        R = 34;
        a aVar14 = h.f8100a;
        S = 39;
        a aVar15 = h.f8100a;
        T = 44;
        a aVar16 = h.f8100a;
        U = 52;
        a aVar17 = h.f8100a;
        V = 29;
        a aVar18 = h.f8100a;
        W = 31;
        a aVar19 = h.f8100a;
        X = 32;
        a aVar20 = h.f8100a;
        Y = 40;
        a aVar21 = h.f8100a;
        Z = 19;
        a aVar22 = h.f8100a;
        f8019a0 = 33;
        a aVar23 = h.f8100a;
        f8020b0 = 1;
        a aVar24 = h.f8100a;
        f8021c0 = 47;
        a aVar25 = h.f8100a;
        f8022d0 = 38;
        a aVar26 = h.f8100a;
        e0 = 2;
        a aVar27 = h.f8100a;
        f8023f0 = 3;
        a aVar28 = h.f8100a;
        g0 = 4;
        a aVar29 = h.f8100a;
        f8024h0 = 53;
        a aVar30 = h.f8100a;
        f8025i0 = 5;
        a aVar31 = h.f8100a;
        f8026j0 = 35;
        a aVar32 = h.f8100a;
        f8027k0 = 20;
        a aVar33 = h.f8100a;
        f8028l0 = 8;
        a aVar34 = h.f8100a;
        f8029m0 = 16;
        a aVar35 = h.f8100a;
        f8030n0 = 22;
        a aVar36 = h.f8100a;
        f8031o0 = 23;
        a aVar37 = h.f8100a;
        f8032p0 = 46;
        a aVar38 = h.f8100a;
        f8033q0 = 51;
        a aVar39 = h.f8100a;
        f8034r0 = 48;
        a aVar40 = h.f8100a;
        f8035s0 = 49;
        a aVar41 = h.f8100a;
        f8036t0 = 50;
        a aVar42 = h.f8100a;
        f8037u0 = 54;
        a aVar43 = h.f8100a;
        f8038v0 = 57;
        a aVar44 = h.f8100a;
        f8039w0 = 58;
    }

    public ProductCacheCursor(Transaction transaction, long j10, BoxStore boxStore) {
        super(transaction, j10, h.f8102c, boxStore);
        this.f8040a = new ProductSubImagesConverter();
        this.f8041b = new ProductRatingConverter();
        this.f8042c = new ProductMultiBuyConverter();
        this.f8043d = new ProductKingPromotionConverter();
        this.f8044e = new ProductFragListConverter();
        this.f8045f = new ProductMaterialConverter();
        this.f8046i = new ProductAlterationConverter();
        this.f8047p = new StringListConverter();
        this.f8048q = new SalesPriceSummaryConverter();
        this.f8049r = new ProductSizeConverter();
        this.f8050s = new ProductPldConverter();
        this.f8051t = new StringListConverter();
        this.u = new ProductSkuConverter();
        this.f8052v = new ProductListImageConverter();
        this.f8053w = new ProductSizeListConverter();
        this.f8054x = new ProductPldListConverter();
        this.f8055y = new NextModelProductConverter();
        this.f8056z = new CollectionModelProductConverter();
        this.A = new ViewingProductTagConverter();
        this.B = new SimilarProductItemConverter();
        this.C = new BreadCrumbsConverter();
        this.D = new CmsPromotionalMessageConverter();
    }

    public final void a(ProductCache productCache) {
        productCache.__boxStore = this.boxStoreForEntities;
    }

    @Override // io.objectbox.Cursor
    public final long getId(ProductCache productCache) {
        E.getClass();
        return productCache.m();
    }

    @Override // io.objectbox.Cursor
    public final long put(ProductCache productCache) {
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
        int i18;
        int i19;
        int i20;
        int i21;
        String str3;
        String str4;
        String str5;
        String str6;
        int i22;
        int i23;
        int i24;
        int i25;
        String str7;
        String str8;
        String str9;
        int i26;
        int i27;
        int i28;
        int i29;
        String str10;
        String str11;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        String str12;
        String str13;
        int i38;
        int i39;
        int i40;
        int i41;
        String str14;
        String str15;
        String str16;
        String str17;
        int i42;
        int i43;
        int i44;
        int i45;
        String str18;
        String str19;
        String str20;
        String str21;
        int i46;
        int i47;
        long j10;
        long j11;
        ProductCache productCache2 = productCache;
        List<ProductSubImage> Q2 = productCache2.Q();
        int i48 = 0;
        if (Q2 != null) {
            i10 = F;
        } else {
            i10 = 0;
        }
        String e10 = productCache2.e();
        if (e10 != null) {
            i11 = G;
        } else {
            i11 = 0;
        }
        String L2 = productCache2.L();
        if (L2 != null) {
            i12 = H;
        } else {
            i12 = 0;
        }
        String s10 = productCache2.s();
        if (s10 != null) {
            i13 = I;
        } else {
            i13 = 0;
        }
        long j12 = this.cursor;
        String str22 = null;
        if (i10 != 0) {
            str = this.f8040a.convertToDatabaseValue2(Q2);
        } else {
            str = null;
        }
        Cursor.collect400000(j12, 0L, 1, i10, str, i11, e10, i12, L2, i13, s10);
        String h = productCache2.h();
        if (h != null) {
            i14 = J;
        } else {
            i14 = 0;
        }
        ProductRating E2 = productCache2.E();
        if (E2 != null) {
            i15 = K;
        } else {
            i15 = 0;
        }
        String O2 = productCache2.O();
        if (O2 != null) {
            i16 = L;
        } else {
            i16 = 0;
        }
        String N2 = productCache2.N();
        if (N2 != null) {
            i17 = M;
        } else {
            i17 = 0;
        }
        long j13 = this.cursor;
        if (i15 != 0) {
            str2 = this.f8041b.convertToDatabaseValue(E2);
        } else {
            str2 = null;
        }
        Cursor.collect400000(j13, 0L, 0, i14, h, i15, str2, i16, O2, i17, N2);
        ProductMultiBuy u = productCache2.u();
        if (u != null) {
            i18 = N;
        } else {
            i18 = 0;
        }
        ProductKingPromotion n10 = productCache2.n();
        if (n10 != null) {
            i19 = O;
        } else {
            i19 = 0;
        }
        List<ProductFlag> k10 = productCache2.k();
        if (k10 != null) {
            i20 = P;
        } else {
            i20 = 0;
        }
        ProductMaterial t7 = productCache2.t();
        if (t7 != null) {
            i21 = Q;
        } else {
            i21 = 0;
        }
        long j14 = this.cursor;
        if (i18 != 0) {
            str3 = this.f8042c.convertToDatabaseValue(u);
        } else {
            str3 = null;
        }
        if (i19 != 0) {
            str4 = this.f8043d.convertToDatabaseValue(n10);
        } else {
            str4 = null;
        }
        if (i20 != 0) {
            str5 = this.f8044e.convertToDatabaseValue2(k10);
        } else {
            str5 = null;
        }
        if (i21 != 0) {
            str6 = this.f8045f.convertToDatabaseValue(t7);
        } else {
            str6 = null;
        }
        Cursor.collect400000(j14, 0L, 0, i18, str3, i19, str4, i20, str5, i21, str6);
        Map<String, ProductAlteration> c10 = productCache2.c();
        if (c10 != null) {
            i22 = R;
        } else {
            i22 = 0;
        }
        List<String> p10 = productCache2.p();
        if (p10 != null) {
            i23 = S;
        } else {
            i23 = 0;
        }
        String C = productCache2.C();
        if (C != null) {
            i24 = U;
        } else {
            i24 = 0;
        }
        SalesPriceSummary z10 = productCache2.z();
        if (z10 != null) {
            i25 = V;
        } else {
            i25 = 0;
        }
        long j15 = this.cursor;
        if (i22 != 0) {
            str7 = this.f8046i.convertToDatabaseValue2(c10);
        } else {
            str7 = null;
        }
        if (i23 != 0) {
            str8 = this.f8047p.convertToDatabaseValue2(p10);
        } else {
            str8 = null;
        }
        if (i25 != 0) {
            str9 = this.f8048q.convertToDatabaseValue(z10);
        } else {
            str9 = null;
        }
        Cursor.collect400000(j15, 0L, 0, i22, str7, i23, str8, i24, C, i25, str9);
        ProductSize K2 = productCache2.K();
        if (K2 != null) {
            i26 = W;
        } else {
            i26 = 0;
        }
        ProductPld J2 = productCache2.J();
        if (J2 != null) {
            i27 = X;
        } else {
            i27 = 0;
        }
        String q10 = productCache2.q();
        if (q10 != null) {
            i28 = Y;
        } else {
            i28 = 0;
        }
        String A = productCache2.A();
        if (A != null) {
            i29 = f8020b0;
        } else {
            i29 = 0;
        }
        long j16 = this.cursor;
        if (i26 != 0) {
            str10 = this.f8049r.convertToDatabaseValue(K2);
        } else {
            str10 = null;
        }
        if (i27 != 0) {
            str11 = this.f8050s.convertToDatabaseValue(J2);
        } else {
            str11 = null;
        }
        Cursor.collect400000(j16, 0L, 0, i26, str10, i27, str11, i28, q10, i29, A);
        String B = productCache2.B();
        if (B != null) {
            i30 = f8021c0;
        } else {
            i30 = 0;
        }
        String y10 = productCache2.y();
        if (y10 != null) {
            i31 = f8022d0;
        } else {
            i31 = 0;
        }
        String o10 = productCache2.o();
        if (o10 != null) {
            i32 = e0;
        } else {
            i32 = 0;
        }
        String v4 = productCache2.v();
        if (v4 != null) {
            i33 = f8023f0;
        } else {
            i33 = 0;
        }
        Cursor.collect400000(this.cursor, 0L, 0, i30, B, i31, y10, i32, o10, i33, v4);
        String l10 = productCache2.l();
        if (l10 != null) {
            i34 = g0;
        } else {
            i34 = 0;
        }
        List<String> R2 = productCache2.R();
        if (R2 != null) {
            i35 = f8024h0;
        } else {
            i35 = 0;
        }
        String G2 = productCache2.G();
        if (G2 != null) {
            i36 = f8025i0;
        } else {
            i36 = 0;
        }
        ProductBaseSku H2 = productCache2.H();
        if (H2 != null) {
            i37 = f8026j0;
        } else {
            i37 = 0;
        }
        long j17 = this.cursor;
        if (i35 != 0) {
            str12 = this.f8051t.convertToDatabaseValue2(R2);
        } else {
            str12 = null;
        }
        if (i37 != 0) {
            str13 = this.u.convertToDatabaseValue(H2);
        } else {
            str13 = null;
        }
        Cursor.collect400000(j17, 0L, 0, i34, l10, i35, str12, i36, G2, i37, str13);
        ProductListImage r10 = productCache2.r();
        if (r10 != null) {
            i38 = f8027k0;
        } else {
            i38 = 0;
        }
        List<ProductSize> P2 = productCache2.P();
        if (P2 != null) {
            i39 = f8030n0;
        } else {
            i39 = 0;
        }
        List<ProductPld> x10 = productCache2.x();
        if (x10 != null) {
            i40 = f8031o0;
        } else {
            i40 = 0;
        }
        List<NextModelProduct> w10 = productCache2.w();
        if (w10 != null) {
            i41 = f8032p0;
        } else {
            i41 = 0;
        }
        long j18 = this.cursor;
        if (i38 != 0) {
            str14 = this.f8052v.convertToDatabaseValue(r10);
        } else {
            str14 = null;
        }
        if (i39 != 0) {
            str15 = this.f8053w.convertToDatabaseValue2(P2);
        } else {
            str15 = null;
        }
        if (i40 != 0) {
            str16 = this.f8054x.convertToDatabaseValue2(x10);
        } else {
            str16 = null;
        }
        if (i41 != 0) {
            str17 = this.f8055y.convertToDatabaseValue2(w10);
        } else {
            str17 = null;
        }
        Cursor.collect400000(j18, 0L, 0, i38, str14, i39, str15, i40, str16, i41, str17);
        List<CollectionModelProduct> g4 = productCache2.g();
        if (g4 != null) {
            i42 = f8033q0;
        } else {
            i42 = 0;
        }
        List<m> S2 = productCache2.S();
        if (S2 != null) {
            i43 = f8034r0;
        } else {
            i43 = 0;
        }
        List<n> M2 = productCache2.M();
        if (M2 != null) {
            i44 = f8035s0;
        } else {
            i44 = 0;
        }
        Breadcrumbs d5 = productCache2.d();
        if (d5 != null) {
            i45 = f8036t0;
        } else {
            i45 = 0;
        }
        long j19 = this.cursor;
        if (i42 != 0) {
            str18 = this.f8056z.convertToDatabaseValue2(g4);
        } else {
            str18 = null;
        }
        if (i43 != 0) {
            str19 = this.A.convertToDatabaseValue2(S2);
        } else {
            str19 = null;
        }
        if (i44 != 0) {
            str20 = this.B.convertToDatabaseValue2(M2);
        } else {
            str20 = null;
        }
        if (i45 != 0) {
            str21 = this.C.convertToDatabaseValue(d5);
        } else {
            str21 = null;
        }
        Cursor.collect400000(j19, 0L, 0, i42, str18, i43, str19, i44, str20, i45, str21);
        String D = productCache2.D();
        if (D != null) {
            i46 = f8037u0;
        } else {
            i46 = 0;
        }
        CmsPromotionalMessage f10 = productCache2.f();
        if (f10 != null) {
            i47 = f8038v0;
        } else {
            i47 = 0;
        }
        String i49 = productCache2.i();
        if (i49 != null) {
            i48 = f8039w0;
        }
        int i50 = i48;
        long j20 = this.cursor;
        long m4 = productCache2.m();
        if (i47 != 0) {
            str22 = this.D.convertToDatabaseValue(f10);
        }
        String str23 = str22;
        int i51 = f8019a0;
        long F2 = productCache2.F();
        int i52 = T;
        if (productCache2.T()) {
            j10 = 1;
        } else {
            j10 = 0;
        }
        int i53 = Z;
        if (productCache2.U()) {
            j11 = 1;
        } else {
            j11 = 0;
        }
        long collect313311 = Cursor.collect313311(j20, m4, 2, i46, D, i47, str23, i50, i49, 0, null, i51, F2, i52, j10, i53, j11, f8028l0, productCache2.I() ? 1 : 0, f8029m0, productCache2.j() ? 1 : 0, 0, 0, 0, 0.0f, 0, 0.0d);
        productCache2.e0(collect313311);
        a(productCache2);
        checkApplyToManyToDb(productCache2.colors, ProductColorCache.class);
        checkApplyToManyToDb(productCache2.skus, ProductSkuCache.class);
        return collect313311;
    }
}
