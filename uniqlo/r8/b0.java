package r8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.Base;
import com.fastretailing.data.product.entity.Currency;
import com.fastretailing.data.product.entity.L2;
import com.fastretailing.data.product.entity.L2Id;
import com.fastretailing.data.product.entity.ProductDetailResult;
import com.fastretailing.data.product.entity.ProductStock;
import com.fastretailing.data.product.entity.SalesPriceSummarySpa;
import com.fastretailing.data.product.entity.SimilarProductsResult;
import com.fastretailing.data.product.entity.local.ProductCache;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Singles.kt */
/* loaded from: classes.dex */
public final class b0<T1, T2, T3, T4, R> implements yq.g<T1, T2, T3, T4, R> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f29141a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29142b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29143c;

    public b0(t tVar, String str, String str2) {
        this.f29141a = tVar;
        this.f29142b = str;
        this.f29143c = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dc  */
    @Override // yq.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit a(Object t1, Object t22, Object t32, Object t42) {
        ProductDetailResult productDetailResult;
        List<L2> l2s;
        L2Id l2Id;
        SalesPriceSummarySpa salesPriceSummarySpa;
        ProductStock productStock;
        Boolean bool;
        Double d5;
        double d10;
        SalesPriceSummarySpa.Price base;
        Base base2;
        long value;
        SalesPriceSummarySpa prices;
        String str;
        SalesPriceSummarySpa.Price base3;
        Currency currency;
        Base base4;
        Currency currency2;
        SalesPriceSummarySpa prices2;
        String str2;
        SalesPriceSummarySpa.Price base5;
        Currency currency3;
        Base base6;
        Currency currency4;
        Base promo;
        Currency currency5;
        String symbol;
        Base promo2;
        Currency currency6;
        Base promo3;
        Intrinsics.checkNotNullExpressionValue(t1, "t1");
        Intrinsics.checkNotNullExpressionValue(t22, "t2");
        Intrinsics.checkNotNullExpressionValue(t32, "t3");
        Intrinsics.checkNotNullExpressionValue(t42, "t4");
        SPAResponseT sPAResponseT = (SPAResponseT) t42;
        SPAResponseT sPAResponseT2 = (SPAResponseT) t32;
        SPAResponseT<ProductDetailResult> sPAResponseT3 = (SPAResponseT) t22;
        SPAResponseT sPAResponseT4 = (SPAResponseT) t1;
        ProductDetailResult result = sPAResponseT3.getResult();
        if (result != null && (l2s = result.getL2s()) != null) {
            for (L2 l22 : l2s) {
                Map map = (Map) sPAResponseT4.getResult();
                if (map != null) {
                    l2Id = (L2Id) map.get(l22.getL2Id());
                } else {
                    l2Id = null;
                }
                SalesPriceSummarySpa prices3 = l22.getPrices();
                if (prices3 != null) {
                    if (l2Id != null && (promo3 = l2Id.getPromo()) != null) {
                        value = promo3.getValue();
                    } else if (l2Id != null && (base2 = l2Id.getBase()) != null) {
                        value = base2.getValue();
                    } else {
                        SalesPriceSummarySpa prices4 = l22.getPrices();
                        if (prices4 != null && (base = prices4.getBase()) != null) {
                            d5 = base.getValue();
                        } else {
                            d5 = null;
                        }
                        if (d5 != null) {
                            d10 = d5.doubleValue();
                        } else {
                            d10 = 0.0d;
                        }
                        String str3 = "";
                        if (l2Id != null || (promo2 = l2Id.getPromo()) == null || (currency6 = promo2.getCurrency()) == null || (str = currency6.getCode()) == null) {
                            if (l2Id == null && (base4 = l2Id.getBase()) != null && (currency2 = base4.getCurrency()) != null) {
                                str = currency2.getCode();
                            } else {
                                prices = l22.getPrices();
                                if (prices == null && (base3 = prices.getBase()) != null && (currency = base3.getCurrency()) != null) {
                                    str = currency.getCode();
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    str = "";
                                }
                            }
                        }
                        if (l2Id == null && (promo = l2Id.getPromo()) != null && (currency5 = promo.getCurrency()) != null && (symbol = currency5.getSymbol()) != null) {
                            str3 = symbol;
                        } else if (l2Id == null && (base6 = l2Id.getBase()) != null && (currency4 = base6.getCurrency()) != null) {
                            str3 = currency4.getSymbol();
                        } else {
                            prices2 = l22.getPrices();
                            if (prices2 == null && (base5 = prices2.getBase()) != null && (currency3 = base5.getCurrency()) != null) {
                                str2 = currency3.getSymbol();
                            } else {
                                str2 = null;
                            }
                            if (str2 != null) {
                                str3 = str2;
                            }
                        }
                        salesPriceSummarySpa = SalesPriceSummarySpa.copy$default(prices3, new SalesPriceSummarySpa.Price(new Currency(str, str3), Double.valueOf(d10)), null, 2, null);
                    }
                    d10 = value;
                    String str32 = "";
                    if (l2Id != null) {
                    }
                    if (l2Id == null) {
                    }
                    prices = l22.getPrices();
                    if (prices == null) {
                    }
                    str = null;
                    if (str == null) {
                    }
                    if (l2Id == null) {
                    }
                    if (l2Id == null) {
                    }
                    prices2 = l22.getPrices();
                    if (prices2 == null) {
                    }
                    str2 = null;
                    if (str2 != null) {
                    }
                    salesPriceSummarySpa = SalesPriceSummarySpa.copy$default(prices3, new SalesPriceSummarySpa.Price(new Currency(str, str32), Double.valueOf(d10)), null, 2, null);
                } else {
                    salesPriceSummarySpa = null;
                }
                l22.setPrices(salesPriceSummarySpa);
                Map map2 = (Map) sPAResponseT2.getResult();
                if (map2 != null) {
                    productStock = (ProductStock) map2.get(l22.getL2Id());
                } else {
                    productStock = null;
                }
                if (productStock != null) {
                    bool = Boolean.valueOf(productStock.getBackInStock());
                } else {
                    bool = Boolean.FALSE;
                }
                l22.setBackInStockAvailable(bool);
            }
        }
        ProductDetailResult result2 = sPAResponseT3.getResult();
        if (result2 != null) {
            productDetailResult = result2.copy((r54 & 1) != 0 ? result2.topCategories : null, (r54 & 2) != 0 ? result2.productId : null, (r54 & 4) != 0 ? result2.productType : null, (r54 & 8) != 0 ? result2.productSync : null, (r54 & 16) != 0 ? result2.breadcrumbs : null, (r54 & 32) != 0 ? result2.careInstruction : null, (r54 & 64) != 0 ? result2.colors : null, (r54 & 128) != 0 ? result2.composition : null, (r54 & 256) != 0 ? result2.designDetail : null, (r54 & 512) != 0 ? result2.freeInformation : null, (r54 & 1024) != 0 ? result2.genderName : null, (r54 & 2048) != 0 ? result2.images : null, (r54 & 4096) != 0 ? result2.l1Ids : null, (r54 & 8192) != 0 ? result2.l2s : sPAResponseT3.getResult().getL2s(), (r54 & 16384) != 0 ? result2.longDescription : null, (r54 & 32768) != 0 ? result2.name : null, (r54 & 65536) != 0 ? result2.plds : null, (r54 & 131072) != 0 ? result2.priceGroup : null, (r54 & 262144) != 0 ? result2.promoConditionText : null, (r54 & 524288) != 0 ? result2.promotionText : null, (r54 & 1048576) != 0 ? result2.promoId : null, (r54 & 2097152) != 0 ? result2.promoType : null, (r54 & 4194304) != 0 ? result2.rating : null, (r54 & 8388608) != 0 ? result2.representative : null, (r54 & 16777216) != 0 ? result2.shortDescription : null, (r54 & 33554432) != 0 ? result2.sizeChartUrl : null, (r54 & 67108864) != 0 ? result2.sizeInformation : null, (r54 & 134217728) != 0 ? result2.sizes : null, (r54 & 268435456) != 0 ? result2.washingInformation : null, (r54 & 536870912) != 0 ? result2.purchaseLimit : null, (r54 & 1073741824) != 0 ? result2.taxPolicy : null, (r54 & Integer.MIN_VALUE) != 0 ? result2.writeReviewAvailable : null, (r55 & 1) != 0 ? result2.nextModelProducts : null, (r55 & 2) != 0 ? result2.tags : null, (r55 & 4) != 0 ? result2.isFlowerProduct : false, (r55 & 8) != 0 ? result2.cmsPromotionalMessage : null);
        } else {
            productDetailResult = null;
        }
        boolean z10 = true;
        SPAResponseT copy$default = SPAResponseT.copy$default(sPAResponseT3, null, productDetailResult, 1, null);
        SimilarProductsResult similarProductsResult = (SimilarProductsResult) sPAResponseT.getResult();
        t tVar = this.f29141a;
        ProductCache M = t.M(tVar, copy$default, this.f29142b, similarProductsResult);
        if (M != null) {
            tVar.f29399a.o(M);
        }
        Object a10 = tVar.f29414q.a(sPAResponseT3);
        ProductDetailResult result3 = sPAResponseT3.getResult();
        if (result3 != null) {
            result3.getNextModelProducts();
        }
        Object a11 = tVar.f29415r.a(sPAResponseT3);
        Object a12 = tVar.f29416s.a(sPAResponseT3);
        String str4 = this.f29143c;
        tVar.H.c(new Pair(str4, a10));
        tVar.I.c(new Pair(str4, a11));
        tVar.J.c(new Pair(str4, a12));
        ProductDetailResult result4 = sPAResponseT3.getResult();
        if (result4 == null || result4.isFlowerProduct()) {
            z10 = false;
        }
        tVar.K.c(Boolean.valueOf(z10));
        return Unit.f21786a;
    }
}
