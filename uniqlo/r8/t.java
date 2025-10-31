package r8;

import android.content.SharedPreferences;
import ar.a;
import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.personalcheckout.entity.ScanProduct;
import com.fastretailing.data.product.InvalidProductException;
import com.fastretailing.data.product.entity.KeywordSuggestionResult;
import com.fastretailing.data.product.entity.L2Id;
import com.fastretailing.data.product.entity.ProductBarcodeReaderResultSpa;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductColorSpa;
import com.fastretailing.data.product.entity.ProductDetailResult;
import com.fastretailing.data.product.entity.ProductImageSpa;
import com.fastretailing.data.product.entity.ProductListImageSpa;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductPldSpa;
import com.fastretailing.data.product.entity.ProductRecommendationResult;
import com.fastretailing.data.product.entity.ProductRepresentative;
import com.fastretailing.data.product.entity.ProductResult;
import com.fastretailing.data.product.entity.ProductResultSpa;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductSizeSpa;
import com.fastretailing.data.product.entity.ProductTaxonomy;
import com.fastretailing.data.product.entity.ProductTaxonomyGenderItem;
import com.fastretailing.data.product.entity.ProductTaxonomyItem;
import com.fastretailing.data.product.entity.ProductTaxonomyResult;
import com.fastretailing.data.product.entity.RecommendedResponseV1;
import com.fastretailing.data.product.entity.SalesPriceSummarySpa;
import com.fastretailing.data.product.entity.SimilarProductsResult;
import com.fastretailing.data.product.entity.TaxonomyReaderLocal;
import com.fastretailing.data.product.entity.local.ProductCache;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import jj.oa0;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r8.a;

/* compiled from: ProductDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> implements r8.a<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> {

    @NotNull
    public final w7.y<RecommendationProductListT> A;

    @NotNull
    public final w7.y<RecommendationProductListT> B;

    @NotNull
    public final tr.a<RecommendationProductListT> C;

    @NotNull
    public final tr.a<List<BarcodeReaderT>> D;

    @NotNull
    public final tr.b<BarcodeReaderT> E;

    @NotNull
    public final tr.a<List<StoreModeProductT>> F;

    @NotNull
    public final tr.b<StoreModeProductT> G;

    @NotNull
    public final tr.a<Pair<String, PDPBannerT>> H;

    @NotNull
    public final tr.a<Pair<String, NextModelT>> I;

    @NotNull
    public final tr.a<Pair<String, CollectionModelT>> J;

    @NotNull
    public final tr.a<Boolean> K;

    @NotNull
    public final tr.a<ProductT> L;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final g0 f29399a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final y0 f29400b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final o7.a f29401c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final p8.d f29402d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final w7.x<ProductT, ProductCache> f29403e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final w7.x<ProductDetailT, ProductCache> f29404f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w7.x<StoreListProductT, ProductResult> f29405g;

    @NotNull
    public final w7.x<ProductTaxonomyT, ProductTaxonomyResult> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final w7.x<KeywordSuggestionT, Pair<ProductTaxonomyResult, KeywordSuggestionResult>> f29406i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final w7.x<ProductCategoryDataT, yr.l<ProductTaxonomyGenderItem, ProductTaxonomyItem, ProductTaxonomyItem>> f29407j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final w7.x<ProductPickupT, ProductResultSpa> f29408k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final w7.x<RecommendationProductListT, SPAResponseT<ProductRecommendationResult>> f29409l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final w7.x<RecommendationProductListT, SPAResponseT<ProductRecommendationResult>> f29410m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final w7.x<RecommendationProductListT, SPAResponseT<ProductRecommendationResult>> f29411n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final w7.x<BarcodeReaderT, BarcodeHistory> f29412o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final w7.x<StoreModeProductT, ScanProduct> f29413p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final w7.x<PDPBannerT, SPAResponseT<ProductDetailResult>> f29414q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final w7.x<NextModelT, SPAResponseT<ProductDetailResult>> f29415r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final w7.x<CollectionModelT, SPAResponseT<ProductDetailResult>> f29416s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final TaxonomyReaderLocal f29417t;

    @NotNull
    public final SharedPreferences u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final q8.v f29418v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final q8.a f29419w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final a8.f f29420x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f29421y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.a<Integer> f29422z;

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29423a;

        public a(t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar) {
            this.f29423a = tVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            List<? extends ScanProduct> it = (List) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar = this.f29423a;
            tVar.F.c(tVar.f29413p.b(it));
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class b<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29424a;

        public b(t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar) {
            this.f29424a = tVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            List<RecommendedResponseV1> list;
            List<RecommendedResponseV1> list2;
            t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar;
            boolean z10;
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            ProductRecommendationResult productRecommendationResult = (ProductRecommendationResult) it.getResult();
            if (productRecommendationResult != null) {
                ProductRecommendationResult.ProductItemResult general = productRecommendationResult.getGeneral();
                List<RecommendedResponseV1> list3 = null;
                if (general != null) {
                    list = general.getItems();
                } else {
                    list = null;
                }
                if (list == null) {
                    list = zr.b0.f39229a;
                }
                List<RecommendedResponseV1> list4 = list;
                ProductRecommendationResult.ProductItemResult ranking = productRecommendationResult.getRanking();
                if (ranking != null) {
                    list2 = ranking.getItems();
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    list2 = zr.b0.f39229a;
                }
                ArrayList D = zr.z.D(list2, list4);
                ProductRecommendationResult.ProductItemResult history = productRecommendationResult.getHistory();
                if (history != null) {
                    list3 = history.getItems();
                }
                if (list3 == null) {
                    list3 = zr.b0.f39229a;
                }
                ArrayList D2 = zr.z.D(list3, D);
                ArrayList arrayList = new ArrayList();
                Iterator it2 = D2.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    tVar = this.f29424a;
                    if (!hasNext) {
                        break;
                    }
                    Object next = it2.next();
                    String productId = ((RecommendedResponseV1) next).getProductId();
                    if (productId != null) {
                        z10 = !tVar.f29399a.n(productId);
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(com.fastretailing.data.product.entity.local.g.e((RecommendedResponseV1) it3.next()));
                }
                tVar.f29399a.e(arrayList2);
            }
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class c<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f29425a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29426b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f29427c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f29428d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f29429e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f29430f;

        public c(boolean z10, t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar, String str, boolean z11, String str2, boolean z12) {
            this.f29425a = z10;
            this.f29426b = tVar;
            this.f29427c = str;
            this.f29428d = z11;
            this.f29429e = str2;
            this.f29430f = z12;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            SPAResponseT<ProductRecommendationResult> it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            boolean z10 = this.f29425a;
            String str = "";
            t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar = this.f29426b;
            if (!z10) {
                w7.y<RecommendationProductListT> yVar = tVar.A;
                String str2 = this.f29427c;
                if (str2 == null) {
                    str2 = "";
                }
                yVar.b(tVar.f29409l.a(it), str2);
            }
            if (this.f29428d) {
                w7.y<RecommendationProductListT> yVar2 = tVar.B;
                String str3 = this.f29429e;
                if (str3 != null) {
                    str = str3;
                }
                yVar2.b(tVar.f29410m.a(it), str);
            }
            if (this.f29430f) {
                tVar.C.c(tVar.f29411n.a(it));
            }
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class d<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29431a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f29432b;

        public d(t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar, String str) {
            this.f29431a = tVar;
            this.f29432b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar = this.f29431a;
            w7.y<RecommendationProductListT> yVar = tVar.A;
            String str = this.f29432b;
            if (str == null) {
                str = "";
            }
            yVar.b(tVar.f29409l.a(new SPAResponseT<>("", null)), str);
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class e<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public static final e<T> f29433a = new e<>();

        @Override // yq.e
        public final void accept(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class f<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29434a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f29435b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f29436c;

        public f(t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar, String str, String str2) {
            this.f29434a = tVar;
            this.f29435b = str;
            this.f29436c = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0144  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0167  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0183  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0191  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0175  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0156  */
        @Override // yq.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object apply(Object obj) {
            boolean z10;
            String str;
            String str2;
            ProductSize productSize;
            ProductPld productPld;
            ProductColor productColor;
            String str3;
            String str4;
            ProductColorSpa color;
            t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar;
            List list;
            List list2;
            ProductSizeSpa size;
            List list3;
            ProductPldSpa pld;
            List list4;
            SalesPriceSummarySpa prices;
            Double d5;
            SalesPriceSummarySpa.Price base;
            Double value;
            Map<String, ProductImageSpa> main;
            String str5;
            ProductColorSpa color2;
            ProductPldSpa pld2;
            ProductSizeSpa size2;
            SPAResponseT product = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(product, "product");
            if (product.getResult() != null) {
                String productId = ((ProductBarcodeReaderResultSpa) product.getResult()).getProductId();
                if (productId != null && !kotlin.text.n.k(productId)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    String str6 = this.f29435b;
                    String str7 = this.f29436c;
                    t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar2 = this.f29434a;
                    tVar2.getClass();
                    Object result = product.getResult();
                    Intrinsics.c(result);
                    String productId2 = ((ProductBarcodeReaderResultSpa) result).getProductId();
                    Intrinsics.c(productId2);
                    List<String> l1Ids = ((ProductBarcodeReaderResultSpa) product.getResult()).getL1Ids();
                    if (l1Ids != null) {
                        str = (String) zr.z.t(l1Ids);
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str = "";
                    }
                    String str8 = str;
                    String l2Id = ((ProductBarcodeReaderResultSpa) product.getResult()).getL2Id();
                    ProductRepresentative representative = ((ProductBarcodeReaderResultSpa) product.getResult()).getRepresentative();
                    if (representative != null) {
                        str2 = representative.getL2Id();
                    } else {
                        str2 = null;
                    }
                    ProductRepresentative representative2 = ((ProductBarcodeReaderResultSpa) product.getResult()).getRepresentative();
                    if (representative2 != null && (size2 = representative2.getSize()) != null) {
                        productSize = com.fastretailing.data.product.entity.local.g.m(size2);
                    } else {
                        productSize = null;
                    }
                    ProductRepresentative representative3 = ((ProductBarcodeReaderResultSpa) product.getResult()).getRepresentative();
                    if (representative3 != null && (pld2 = representative3.getPld()) != null) {
                        productPld = com.fastretailing.data.product.entity.local.g.k(pld2);
                    } else {
                        productPld = null;
                    }
                    ProductRepresentative representative4 = ((ProductBarcodeReaderResultSpa) product.getResult()).getRepresentative();
                    if (representative4 != null && (color2 = representative4.getColor()) != null) {
                        productColor = com.fastretailing.data.product.entity.local.g.h(color2, null, false);
                    } else {
                        productColor = null;
                    }
                    String imsL2Id = ((ProductBarcodeReaderResultSpa) product.getResult()).getImsL2Id();
                    String communicationCode = ((ProductBarcodeReaderResultSpa) product.getResult()).getCommunicationCode();
                    String name = ((ProductBarcodeReaderResultSpa) product.getResult()).getName();
                    String genderName = ((ProductBarcodeReaderResultSpa) product.getResult()).getGenderName();
                    ProductColorSpa color3 = ((ProductBarcodeReaderResultSpa) product.getResult()).getColor();
                    if (color3 != null) {
                        str3 = color3.getDisplayCode();
                    } else {
                        str3 = null;
                    }
                    ProductListImageSpa images = ((ProductBarcodeReaderResultSpa) product.getResult()).getImages();
                    if (images != null && (main = images.getMain()) != null) {
                        ProductColorSpa color4 = ((ProductBarcodeReaderResultSpa) product.getResult()).getColor();
                        if (color4 != null) {
                            str5 = color4.getDisplayCode();
                        } else {
                            str5 = null;
                        }
                        ProductImageSpa productImageSpa = main.get(str5);
                        if (productImageSpa != null) {
                            str4 = productImageSpa.getImage();
                            color = ((ProductBarcodeReaderResultSpa) product.getResult()).getColor();
                            if (color == null) {
                                Intrinsics.checkNotNullParameter(color, "<this>");
                                tVar = tVar2;
                                list = null;
                                list2 = zr.o.b(com.fastretailing.data.product.entity.local.g.h(color, null, false));
                            } else {
                                tVar = tVar2;
                                list = null;
                                list2 = null;
                            }
                            size = ((ProductBarcodeReaderResultSpa) product.getResult()).getSize();
                            if (size == null) {
                                Intrinsics.checkNotNullParameter(size, "<this>");
                                list3 = zr.o.b(com.fastretailing.data.product.entity.local.g.m(size));
                            } else {
                                list3 = list;
                            }
                            pld = ((ProductBarcodeReaderResultSpa) product.getResult()).getPld();
                            if (pld == null) {
                                Intrinsics.checkNotNullParameter(pld, "<this>");
                                list4 = zr.o.b(com.fastretailing.data.product.entity.local.g.k(pld));
                            } else {
                                list4 = list;
                            }
                            String priceGroup = ((ProductBarcodeReaderResultSpa) product.getResult()).getPriceGroup();
                            prices = ((ProductBarcodeReaderResultSpa) product.getResult()).getPrices();
                            if (prices == null && (base = prices.getBase()) != null && (value = base.getValue()) != null) {
                                d5 = Double.valueOf(value.doubleValue());
                            } else {
                                d5 = list;
                            }
                            ScanProduct scanProduct = new ScanProduct(productId2, str8, l2Id, str7, str2, productSize, productPld, productColor, imsL2Id, communicationCode, str6, name, genderName, str3, str4, list2, list3, list4, priceGroup, d5);
                            t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar3 = tVar;
                            p8.d dVar = tVar3.f29402d;
                            return new dr.j(new ir.f(dVar.c(scanProduct).d(dVar.b()), new c0(tVar3, scanProduct)));
                        }
                    }
                    str4 = null;
                    color = ((ProductBarcodeReaderResultSpa) product.getResult()).getColor();
                    if (color == null) {
                    }
                    size = ((ProductBarcodeReaderResultSpa) product.getResult()).getSize();
                    if (size == null) {
                    }
                    pld = ((ProductBarcodeReaderResultSpa) product.getResult()).getPld();
                    if (pld == null) {
                    }
                    String priceGroup2 = ((ProductBarcodeReaderResultSpa) product.getResult()).getPriceGroup();
                    prices = ((ProductBarcodeReaderResultSpa) product.getResult()).getPrices();
                    if (prices == null) {
                    }
                    d5 = list;
                    ScanProduct scanProduct2 = new ScanProduct(productId2, str8, l2Id, str7, str2, productSize, productPld, productColor, imsL2Id, communicationCode, str6, name, genderName, str3, str4, list2, list3, list4, priceGroup2, d5);
                    t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar32 = tVar;
                    p8.d dVar2 = tVar32.f29402d;
                    return new dr.j(new ir.f(dVar2.c(scanProduct2).d(dVar2.b()), new c0(tVar32, scanProduct2)));
                }
            }
            return wq.b.i(new InvalidProductException("QR/Barcode Search result is incorrect", 2));
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class g extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29437a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f29438b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar, String str) {
            super(0);
            this.f29437a = tVar;
            this.f29438b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f29437a.m(this.f29438b, false);
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class h<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29439a;

        public h(t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar) {
            this.f29439a = tVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            List<? extends ScanProduct> it = (List) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar = this.f29439a;
            tVar.F.c(tVar.f29413p.b(it));
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class i<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29440a;

        public i(t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar) {
            this.f29440a = tVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ProductTaxonomy taxonomyTree = (ProductTaxonomy) obj;
            Intrinsics.checkNotNullParameter(taxonomyTree, "taxonomyTree");
            ProductTaxonomyResult result = taxonomyTree.getResult();
            t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar = this.f29440a;
            if (result != null) {
                tVar.f29417t.writeTaxonomyTree(result);
            }
            tVar.f29421y.c(Boolean.FALSE);
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class j<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29441a;

        public j(t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar) {
            this.f29441a = tVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            this.f29441a.f29421y.c(Boolean.FALSE);
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class k<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29442a;

        public k(t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar) {
            this.f29442a = tVar;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            t<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> tVar = this.f29442a;
            return tVar.f29406i.a(new Pair<>(tVar.f29417t.readTaxonomyTree(), it.getResult()));
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class l<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final l<T, R> f29443a = new l<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            int intValue = ((Number) obj).intValue();
            if (intValue > 0) {
                intValue--;
            }
            return wq.j.p(Integer.valueOf(intValue));
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class m<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f29444a;

        public m(String str) {
            this.f29444a = str;
        }

        @Override // yq.k
        public final boolean test(Object obj) {
            return Intrinsics.a(((Pair) obj).f21784a, this.f29444a);
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class n<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final n<T, R> f29445a = new n<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            return ((Pair) obj).f21785b;
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class o<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f29446a;

        public o(String str) {
            this.f29446a = str;
        }

        @Override // yq.k
        public final boolean test(Object obj) {
            return Intrinsics.a(((Pair) obj).f21784a, this.f29446a);
        }
    }

    /* compiled from: ProductDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class p<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final p<T, R> f29447a = new p<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            return ((Pair) obj).f21785b;
        }
    }

    public t(@NotNull g0 productLocal, @NotNull y0 productRemote, @NotNull o7.a barcodeReaderLocal, @NotNull com.fastretailing.data.product.entity.local.j productIqSharedPrefLocal, @NotNull p8.d storeModeLocal, @NotNull y8.b storeSelectionLocal, @NotNull w7.x<ProductT, ProductCache> productDetailsMapper, @NotNull w7.x<ProductDetailT, ProductCache> productMaterialsMapper, @NotNull w7.x<StoreListProductT, ProductResult> storeListProductMapper, @NotNull w7.x<ProductTaxonomyT, ProductTaxonomyResult> taxonomyMapper, @NotNull w7.x<KeywordSuggestionT, Pair<ProductTaxonomyResult, KeywordSuggestionResult>> keywordSuggestionMapper, @NotNull w7.x<ProductCategoryDataT, yr.l<ProductTaxonomyGenderItem, ProductTaxonomyItem, ProductTaxonomyItem>> productCategoryDataMapper, @NotNull w7.x<ProductPickupT, ProductResultSpa> pickupMapper, @NotNull w7.x<RecommendationProductListT, SPAResponseT<ProductRecommendationResult>> recommendationMapper, @NotNull w7.x<RecommendationProductListT, SPAResponseT<ProductRecommendationResult>> rankingMapper, @NotNull w7.x<RecommendationProductListT, SPAResponseT<ProductRecommendationResult>> recentlyViewedMapper, @NotNull w7.x<BarcodeReaderT, BarcodeHistory> barcodeHistoryMapper, @NotNull w7.x<StoreModeProductT, ScanProduct> storeModeMapper, @NotNull w7.x<PDPBannerT, SPAResponseT<ProductDetailResult>> pdpBannerMapper, @NotNull w7.x<NextModelT, SPAResponseT<ProductDetailResult>> nextModelMapper, @NotNull w7.x<CollectionModelT, SPAResponseT<ProductDetailResult>> collectionModelMapper, @NotNull TaxonomyReaderLocal localTaxonomy, @NotNull SharedPreferences sharedPreferences, @NotNull q8.v commonPreferences, @NotNull q8.a accountPreferences, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(productLocal, "productLocal");
        Intrinsics.checkNotNullParameter(productRemote, "productRemote");
        Intrinsics.checkNotNullParameter(barcodeReaderLocal, "barcodeReaderLocal");
        Intrinsics.checkNotNullParameter(productIqSharedPrefLocal, "productIqSharedPrefLocal");
        Intrinsics.checkNotNullParameter(storeModeLocal, "storeModeLocal");
        Intrinsics.checkNotNullParameter(storeSelectionLocal, "storeSelectionLocal");
        Intrinsics.checkNotNullParameter(productDetailsMapper, "productDetailsMapper");
        Intrinsics.checkNotNullParameter(productMaterialsMapper, "productMaterialsMapper");
        Intrinsics.checkNotNullParameter(storeListProductMapper, "storeListProductMapper");
        Intrinsics.checkNotNullParameter(taxonomyMapper, "taxonomyMapper");
        Intrinsics.checkNotNullParameter(keywordSuggestionMapper, "keywordSuggestionMapper");
        Intrinsics.checkNotNullParameter(productCategoryDataMapper, "productCategoryDataMapper");
        Intrinsics.checkNotNullParameter(pickupMapper, "pickupMapper");
        Intrinsics.checkNotNullParameter(recommendationMapper, "recommendationMapper");
        Intrinsics.checkNotNullParameter(rankingMapper, "rankingMapper");
        Intrinsics.checkNotNullParameter(recentlyViewedMapper, "recentlyViewedMapper");
        Intrinsics.checkNotNullParameter(barcodeHistoryMapper, "barcodeHistoryMapper");
        Intrinsics.checkNotNullParameter(storeModeMapper, "storeModeMapper");
        Intrinsics.checkNotNullParameter(pdpBannerMapper, "pdpBannerMapper");
        Intrinsics.checkNotNullParameter(nextModelMapper, "nextModelMapper");
        Intrinsics.checkNotNullParameter(collectionModelMapper, "collectionModelMapper");
        Intrinsics.checkNotNullParameter(localTaxonomy, "localTaxonomy");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(commonPreferences, "commonPreferences");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f29399a = productLocal;
        this.f29400b = productRemote;
        this.f29401c = barcodeReaderLocal;
        this.f29402d = storeModeLocal;
        this.f29403e = productDetailsMapper;
        this.f29404f = productMaterialsMapper;
        this.f29405g = storeListProductMapper;
        this.h = taxonomyMapper;
        this.f29406i = keywordSuggestionMapper;
        this.f29407j = productCategoryDataMapper;
        this.f29408k = pickupMapper;
        this.f29409l = recommendationMapper;
        this.f29410m = rankingMapper;
        this.f29411n = recentlyViewedMapper;
        this.f29412o = barcodeHistoryMapper;
        this.f29413p = storeModeMapper;
        this.f29414q = pdpBannerMapper;
        this.f29415r = nextModelMapper;
        this.f29416s = collectionModelMapper;
        this.f29417t = localTaxonomy;
        this.u = sharedPreferences;
        this.f29418v = commonPreferences;
        this.f29419w = accountPreferences;
        this.f29420x = devicesDataManager;
        tr.a<Boolean> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f29421y = D;
        tr.a<Integer> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f29422z = D2;
        Intrinsics.checkNotNullExpressionValue(tr.a.D(), "create(...)");
        this.A = new w7.y<>(0);
        this.B = new w7.y<>(0);
        tr.a<RecommendationProductListT> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.C = D3;
        tr.a<List<BarcodeReaderT>> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.D = D4;
        this.E = androidx.activity.b.l("create(...)");
        tr.a<List<StoreModeProductT>> D5 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D5, "create(...)");
        this.F = D5;
        this.G = androidx.activity.b.l("create(...)");
        tr.a<Pair<String, PDPBannerT>> D6 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D6, "create(...)");
        this.H = D6;
        tr.a<Pair<String, NextModelT>> D7 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D7, "create(...)");
        this.I = D7;
        tr.a<Pair<String, CollectionModelT>> D8 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D8, "create(...)");
        this.J = D8;
        tr.a<Boolean> D9 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D9, "create(...)");
        this.K = D9;
        tr.a<ProductT> D10 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D10, "create(...)");
        this.L = D10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if ((!r2.isEmpty()) == true) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ProductCache M(t tVar, SPAResponseT sPAResponseT, String str, SimilarProductsResult similarProductsResult) {
        boolean z10;
        tVar.getClass();
        ProductDetailResult productDetailResult = (ProductDetailResult) sPAResponseT.getResult();
        if (productDetailResult != null && (r2 = productDetailResult.getL1Ids()) != null) {
            z10 = true;
        }
        z10 = false;
        if (!z10) {
            return null;
        }
        return com.fastretailing.data.product.entity.local.g.b(productDetailResult, str, similarProductsResult);
    }

    @Override // r8.a
    @NotNull
    public final wq.p<SPAResponseT<com.fastretailing.data.product.entity.local.o>> A() {
        y0 y0Var = this.f29400b;
        w7.b bVar = y0Var.f29477b;
        return w7.s.f(y0Var.f29476a.j(bVar.B0(), bVar.getLocale()), y0Var.f29478c);
    }

    @Override // r8.a
    @NotNull
    public final dr.h B(final int i10) {
        dr.h hVar = new dr.h(new yq.a() { // from class: r8.r
            @Override // yq.a
            public final void run() {
                t this$0 = t.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.u.edit().putInt("product_gender", i10).apply();
            }
        });
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // r8.a
    @NotNull
    public final wq.b C() {
        dr.q f10 = this.f29402d.a().f(new l7.b(this, 4));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        return f10;
    }

    @Override // r8.a
    @NotNull
    public final ir.k D() {
        ir.k kVar = new ir.k(new l7.l(this, 2));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // r8.a
    @NotNull
    public final hr.f0 E(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        hr.f0 f10 = this.f29399a.f(productId, str);
        d0 d0Var = new d0(this);
        f10.getClass();
        hr.f0 f0Var = new hr.f0(f10, d0Var);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.a
    @NotNull
    public final wq.b F(@NotNull String productId, String priceGroupSequence, @NotNull String imageRatio, boolean z10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        if (priceGroupSequence != null) {
            y0 y0Var = this.f29400b;
            y0Var.getClass();
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(priceGroupSequence, "priceGroupSequence");
            z0 z0Var = y0Var.f29476a;
            w7.b bVar = y0Var.f29477b;
            wq.p<st.d<SPAResponseT<Map<String, L2Id>>>> c10 = z0Var.c(bVar.B0(), bVar.getLocale(), productId, priceGroupSequence, true);
            w7.a aVar = y0Var.f29478c;
            ir.r rVar = new ir.r(w7.s.f(c10, aVar), new i2.x(0), null);
            Intrinsics.checkNotNullExpressionValue(rVar, "onErrorReturn(...)");
            ir.h a10 = y0Var.a(productId, priceGroupSequence);
            ir.r rVar2 = new ir.r(y0Var.c(productId, priceGroupSequence, null), new androidx.activity.b(), null);
            Intrinsics.checkNotNullExpressionValue(rVar2, "onErrorReturn(...)");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(priceGroupSequence, "priceGroupSequence");
            ir.r rVar3 = new ir.r(w7.s.f(y0Var.f29476a.b(bVar.B0(), bVar.getLocale(), productId, priceGroupSequence), aVar), new ag.v(0), null);
            Intrinsics.checkNotNullExpressionValue(rVar3, "onErrorReturn(...)");
            wq.p n10 = wq.p.n(new a.c(new b0(this, priceGroupSequence, productId)), rVar, a10, rVar2, rVar3);
            Intrinsics.checkNotNullExpressionValue(n10, "Single.zip(s1, s2, s3, s…invoke(t1, t2, t3, t4) })");
            return new dr.j(n10);
        }
        return wq.b.i(new IllegalArgumentException("priceGroupSequence is null"));
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 G() {
        tr.a<Boolean> aVar = this.f29421y;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final dr.r H(@NotNull String l3Id, @NotNull String imageRatio, boolean z10) {
        Intrinsics.checkNotNullParameter(l3Id, "l3Id");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        ir.i iVar = new ir.i(new ir.f(this.f29400b.b(l3Id), v.f29458a), new x(this, l3Id));
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return w7.s.a(iVar, this.f29420x, z10, new y(this, l3Id));
    }

    @Override // r8.a
    @NotNull
    public final wq.b I(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10) {
        ag.x.l(str, "productId", str2, "priceGroupSequence", str3, "imageRatio");
        dr.j jVar = new dr.j(new ir.n(this.f29400b.a(str, str2), new a0(this, str2)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return jVar;
    }

    @Override // r8.a
    @NotNull
    public final wq.b J(Boolean bool, boolean z10) {
        this.f29421y.c(Boolean.TRUE);
        y0 y0Var = this.f29400b;
        w7.b bVar = y0Var.f29477b;
        ir.h hVar = new ir.h(w7.s.f(y0Var.f29476a.n(bVar.B0(), bVar.getLocale(), bool), y0Var.f29478c), oa0.f19266a);
        Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
        dr.j jVar = new dr.j(new ir.d(new ir.f(hVar, new i(this)), new j(this)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return jVar;
    }

    @Override // r8.a
    @NotNull
    public final wq.b K(@NotNull String l2Id) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        p8.d dVar = this.f29402d;
        return ag.x.d(new ir.f(dVar.d(l2Id).d(dVar.b()), new a(this)), "ignoreElement(...)");
    }

    @Override // r8.a
    @NotNull
    public final wq.j<PDPBannerT> L(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        o oVar = new o(productId);
        tr.a<Pair<String, PDPBannerT>> aVar = this.H;
        aVar.getClass();
        hr.a0 a0Var = new hr.a0(new hr.f0(new hr.s(aVar, oVar), p.f29447a));
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }

    @Override // r8.a
    @NotNull
    public final tr.d a(String str) {
        if (str == null) {
            str = "";
        }
        return this.A.a(str);
    }

    @Override // r8.a
    @NotNull
    public final hr.k b() {
        hr.k j10 = this.f29422z.t(Integer.valueOf(this.u.getInt("product_home_spinner_gender", 0))).j();
        Intrinsics.checkNotNullExpressionValue(j10, "distinctUntilChanged(...)");
        return j10;
    }

    @Override // r8.a
    @NotNull
    public final wq.b c() {
        ir.m b9 = this.f29402d.b();
        h hVar = new h(this);
        b9.getClass();
        return ag.x.d(new ir.f(b9, hVar), "ignoreElement(...)");
    }

    @Override // r8.a
    @NotNull
    public final wq.b d(@NotNull String trackingId, @NotNull String sub, @NotNull String gender, Boolean bool, @NotNull String screenType, @NotNull String imageRatio, Boolean bool2, Boolean bool3) {
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        return a.C0406a.b(this, "home", trackingId, sub, null, "apphome_rr", null, gender, null, 30, true, false, false, bool, "", bool3, null, bool2, 34816);
    }

    @Override // r8.a
    @NotNull
    public final wq.b e(@NotNull String screen, @NotNull String trackingId, @NotNull String sub, String str, @NotNull String scheme, String str2, String str3, String str4, Integer num, boolean z10, boolean z11, boolean z12, Boolean bool, @NotNull String screenType, Boolean bool2, @NotNull String imageRatio, Boolean bool3) {
        String E;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        if (!kotlin.text.n.k(sub)) {
            E = sub;
        } else {
            E = this.f29419w.E();
        }
        y0 y0Var = this.f29400b;
        y0Var.getClass();
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        z0 z0Var = y0Var.f29476a;
        w7.b bVar = y0Var.f29477b;
        dr.j jVar = new dr.j(new ir.d(new ir.f(new ir.f(w7.s.f(z0Var.l(bVar.B0(), bVar.getLocale(), screen, trackingId, E, str, scheme, str2, str3, bVar.getLocale(), num, z10, z11, true), y0Var.f29478c), new b(this)), new c(z12, this, str2, z10, str3, z11)), new d(this, str2)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return jVar;
    }

    @Override // r8.a
    @NotNull
    public final dr.j f() {
        ir.m b9 = this.f29401c.b();
        z zVar = new z(this);
        b9.getClass();
        return ag.x.d(new ir.f(b9, zVar), "ignoreElement(...)");
    }

    @Override // r8.a
    @NotNull
    public final dr.h g(int i10) {
        dr.h hVar = new dr.h(new c8.s(this, i10, 2));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // r8.a
    @NotNull
    public final wq.j<Integer> g0() {
        wq.j m4 = b().m(l.f29443a);
        Intrinsics.checkNotNullExpressionValue(m4, "flatMap(...)");
        return m4;
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 h(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        b3.k kVar = new b3.k(productId);
        tr.a<Pair<String, CollectionModelT>> aVar = this.J;
        aVar.getClass();
        hr.a0 a0Var = new hr.a0(new hr.f0(new hr.s(aVar, kVar), u.f29454a));
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }

    @Override // r8.a
    @NotNull
    public final wq.j<Boolean> i() {
        return this.K;
    }

    @Override // r8.a
    @NotNull
    public final Pair<Boolean, Integer> j(@NotNull List<Pair<Integer, String>> genderList, @NotNull List<String> genders) {
        boolean z10;
        Intrinsics.checkNotNullParameter(genderList, "genderList");
        Intrinsics.checkNotNullParameter(genders, "genders");
        SharedPreferences sharedPreferences = this.u;
        int i10 = -1;
        int i11 = sharedPreferences.getInt("product_gender", -1);
        int i12 = sharedPreferences.getInt("product_home_spinner_gender", 0);
        q8.v vVar = this.f29418v;
        if (vVar.b() >= 0) {
            return new Pair<>(Boolean.FALSE, Integer.valueOf(i12));
        }
        int size = (genders.size() - genderList.size()) + i12;
        if (size != i12 && size >= 0 && size < genders.size()) {
            Iterator<Pair<Integer, String>> it = genderList.iterator();
            int i13 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().f21784a.intValue() == i11) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i10 = i13;
                    break;
                }
                i13++;
            }
            if (i12 == i10) {
                sharedPreferences.edit().putInt("product_home_spinner_gender", size).apply();
                this.f29422z.c(Integer.valueOf(size));
                vVar.g(size);
                return new Pair<>(Boolean.TRUE, Integer.valueOf(size));
            }
        }
        return new Pair<>(Boolean.FALSE, Integer.valueOf(i12));
    }

    @Override // r8.a
    @NotNull
    public final tr.d k(@NotNull String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        return this.B.a(gender);
    }

    @Override // r8.a
    @NotNull
    public final wq.j<StoreModeProductT> l() {
        tr.b<StoreModeProductT> bVar = this.G;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final wq.b m(@NotNull String epc, boolean z10) {
        String str;
        int numericValue;
        Intrinsics.checkNotNullParameter(epc, "epc");
        Intrinsics.checkNotNullParameter(epc, "<this>");
        if (epc.length() < 24) {
            str = "";
        } else {
            Intrinsics.checkNotNullParameter(epc, "<this>");
            String bigInteger = new BigInteger(epc, 16).toString(2);
            Intrinsics.checkNotNullExpressionValue(bigInteger, "toString(...)");
            String D = kotlin.text.r.D(bigInteger, 96);
            String substring = D.substring(14, 38);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            String valueOf = String.valueOf(Integer.parseInt(substring, 2));
            String substring2 = D.substring(38, 58);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            String n10 = a0.f.n(new Object[]{Integer.valueOf(Integer.parseInt(substring2, 2))}, 1, "%05d", "format(...)");
            char[] charArray = (valueOf + n10).toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            int length = charArray.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (i11 % 2 == 0) {
                    numericValue = Character.getNumericValue(charArray[i11]);
                } else {
                    numericValue = Character.getNumericValue(charArray[i11]) * 3;
                }
                i10 += numericValue;
            }
            str = valueOf + n10 + ((10 - (i10 % 10)) % 10);
        }
        ir.i iVar = new ir.i(new ir.f(this.f29400b.b(str), e.f29433a), new f(this, epc, str));
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return w7.s.a(iVar, this.f29420x, z10, new g(this, str));
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 n() {
        tr.a<RecommendationProductListT> aVar = this.C;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final wq.j<NextModelT> o(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        m mVar = new m(productId);
        tr.a<Pair<String, NextModelT>> aVar = this.I;
        aVar.getClass();
        hr.a0 a0Var = new hr.a0(new hr.f0(new hr.s(aVar, mVar), n.f29445a));
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 p() {
        tr.a<List<BarcodeReaderT>> aVar = this.D;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 q() {
        tr.a<ProductT> aVar = this.L;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final wq.j<List<StoreModeProductT>> r() {
        tr.a<List<StoreModeProductT>> aVar = this.F;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 s() {
        tr.b<BarcodeReaderT> bVar = this.E;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final hr.f0 t(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        hr.f0 f10 = this.f29399a.f(productId, str);
        f0 f0Var = new f0(this);
        f10.getClass();
        hr.f0 f0Var2 = new hr.f0(f10, f0Var);
        Intrinsics.checkNotNullExpressionValue(f0Var2, "map(...)");
        return f0Var2;
    }

    @Override // r8.a
    @NotNull
    public final ir.m u() {
        ir.m f10 = wq.p.f(Integer.valueOf(this.u.getInt("product_gender", -1)));
        Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
        return f10;
    }

    @Override // r8.a
    @NotNull
    public final hr.f0 v(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        hr.f0 f10 = this.f29399a.f(productId, str);
        e0 e0Var = new e0(this);
        f10.getClass();
        hr.f0 f0Var = new hr.f0(f10, e0Var);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.a
    @NotNull
    public final ir.k w(final Integer num, final Integer num2, final Integer num3) {
        ir.k kVar = new ir.k(new Callable() { // from class: r8.s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ProductTaxonomyGenderItem productTaxonomyGenderItem;
                ProductTaxonomyItem productTaxonomyItem;
                boolean z10;
                Object obj;
                boolean z11;
                Object obj2;
                boolean z12;
                t this$0 = t.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                ProductTaxonomyResult readTaxonomyTree = this$0.f29417t.readTaxonomyTree();
                List<ProductTaxonomyGenderItem> genders = readTaxonomyTree.getGenders();
                Object obj3 = null;
                if (genders != null) {
                    Iterator<T> it = genders.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj2 = it.next();
                            int id2 = ((ProductTaxonomyGenderItem) obj2).getId();
                            Integer num4 = num;
                            if (num4 != null && id2 == num4.intValue()) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    productTaxonomyGenderItem = (ProductTaxonomyGenderItem) obj2;
                } else {
                    productTaxonomyGenderItem = null;
                }
                List<ProductTaxonomyItem> classes = readTaxonomyTree.getClasses();
                if (classes != null) {
                    Iterator<T> it2 = classes.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = it2.next();
                            int id3 = ((ProductTaxonomyItem) obj).getId();
                            Integer num5 = num2;
                            if (num5 != null && id3 == num5.intValue()) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    productTaxonomyItem = (ProductTaxonomyItem) obj;
                } else {
                    productTaxonomyItem = null;
                }
                List<ProductTaxonomyItem> categories = readTaxonomyTree.getCategories();
                if (categories != null) {
                    Iterator<T> it3 = categories.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next = it3.next();
                        int id4 = ((ProductTaxonomyItem) next).getId();
                        Integer num6 = num3;
                        if (num6 != null && id4 == num6.intValue()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            obj3 = next;
                            break;
                        }
                    }
                    obj3 = (ProductTaxonomyItem) obj3;
                }
                return this$0.f29407j.a(new yr.l<>(productTaxonomyGenderItem, productTaxonomyItem, obj3));
            }
        });
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // r8.a
    @NotNull
    public final wq.p<KeywordSuggestionT> x(@NotNull String keyword, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        y0 y0Var = this.f29400b;
        y0Var.getClass();
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        z0 z0Var = y0Var.f29476a;
        w7.b bVar = y0Var.f29477b;
        ir.n nVar = new ir.n(w7.s.f(z0Var.i(bVar.B0(), bVar.getLocale(), keyword, i10, i11, i12), y0Var.f29478c), new k(this));
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return nVar;
    }

    @Override // r8.a
    @NotNull
    public final wq.b y(@NotNull String trackingId, @NotNull String sub, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        return a.C0406a.b(this, "home", trackingId, sub, null, "apphome_rr", null, null, null, 30, false, true, true, null, "", null, null, null, 32768);
    }

    @Override // r8.a
    @NotNull
    public final dr.q z() {
        dr.q f10 = this.f29401c.c().f(new o7.b(this, 3));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        return f10;
    }
}
