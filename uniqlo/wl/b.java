package wl;

import com.fastretailing.data.basket.entity.BasketResultV2;
import com.fastretailing.data.basket.entity.Currency;
import com.fastretailing.data.basket.entity.OrderSummary;
import com.fastretailing.data.basket.entity.OrderSummaryEntry;
import com.fastretailing.data.basket.entity.Price;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.DefaultStyleItem;
import com.fastretailing.data.product.entity.NextModelProductsSpa;
import com.fastretailing.data.product.entity.ProductDetailResult;
import com.fastretailing.data.product.entity.ProductStyleResultV1;
import com.fastretailing.data.product.entity.UserStyleItemV1;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddBasketMapperV2.kt */
/* loaded from: classes2.dex */
public final class b implements w7.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34376a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    @Override // w7.x
    public final Object a(Object obj) {
        ?? r1;
        ?? r12;
        String str;
        int i10;
        String str2;
        float f10;
        float f11;
        OrderSummaryEntry orderSummaryEntry;
        float f12;
        OrderSummary orderSummary;
        OrderSummaryEntry total;
        Price price;
        OrderSummary orderSummary2;
        OrderSummary orderSummary3;
        OrderSummaryEntry alteration;
        Price price2;
        OrderSummary orderSummary4;
        OrderSummaryEntry subtotal;
        Price price3;
        OrderSummary orderSummary5;
        OrderSummaryEntry itemsSubtotal;
        Price price4;
        Currency currency;
        OrderSummary orderSummary6;
        List<NextModelProductsSpa> nextModelProducts;
        boolean z10 = false;
        switch (this.f34376a) {
            case 0:
                SPAResponseT entity = (SPAResponseT) obj;
                Intrinsics.checkNotNullParameter(entity, "entity");
                BasketResultV2 basketResultV2 = (BasketResultV2) entity.getResult();
                if (basketResultV2 == null || (str = basketResultV2.getBasketId()) == null) {
                    str = "";
                }
                if (basketResultV2 != null && (orderSummary6 = basketResultV2.getOrderSummary()) != null) {
                    i10 = orderSummary6.getProductsCount();
                } else {
                    i10 = 0;
                }
                if (basketResultV2 == null || (orderSummary5 = basketResultV2.getOrderSummary()) == null || (itemsSubtotal = orderSummary5.getItemsSubtotal()) == null || (price4 = itemsSubtotal.getPrice()) == null || (currency = price4.getCurrency()) == null || (str2 = currency.getCode()) == null) {
                    str2 = "";
                }
                if (basketResultV2 != null && (orderSummary4 = basketResultV2.getOrderSummary()) != null && (subtotal = orderSummary4.getSubtotal()) != null && (price3 = subtotal.getPrice()) != null) {
                    f10 = price3.getValue();
                } else {
                    f10 = 0.0f;
                }
                if (basketResultV2 != null && (orderSummary3 = basketResultV2.getOrderSummary()) != null && (alteration = orderSummary3.getAlteration()) != null && (price2 = alteration.getPrice()) != null) {
                    f11 = price2.getValue();
                } else {
                    f11 = 0.0f;
                }
                if (basketResultV2 != null && (orderSummary2 = basketResultV2.getOrderSummary()) != null) {
                    orderSummaryEntry = orderSummary2.getAlteration();
                } else {
                    orderSummaryEntry = null;
                }
                if (orderSummaryEntry != null) {
                    z10 = true;
                }
                boolean z11 = z10;
                if (basketResultV2 != null && (orderSummary = basketResultV2.getOrderSummary()) != null && (total = orderSummary.getTotal()) != null && (price = total.getPrice()) != null) {
                    f12 = price.getValue();
                } else {
                    f12 = 0.0f;
                }
                return new xl.b(str, i10, str2, f10, f11, z11, f12);
            case 1:
                SPAResponseT entity2 = (SPAResponseT) obj;
                Intrinsics.checkNotNullParameter(entity2, "entity");
                ProductDetailResult productDetailResult = (ProductDetailResult) entity2.getResult();
                if (productDetailResult != null && (nextModelProducts = productDetailResult.getNextModelProducts()) != null) {
                    List<NextModelProductsSpa> list = nextModelProducts;
                    ArrayList arrayList = new ArrayList(zr.q.i(list));
                    for (NextModelProductsSpa nextModelProductsSpa : list) {
                        String id2 = nextModelProductsSpa.getId();
                        Intrinsics.c(id2);
                        arrayList.add(new xl.s(id2, nextModelProductsSpa.getPriceGroup()));
                    }
                    return new xl.r(arrayList);
                }
                return new xl.r(0);
            default:
                ProductStyleResultV1 entity3 = (ProductStyleResultV1) obj;
                Intrinsics.checkNotNullParameter(entity3, "entity");
                List<DefaultStyleItem> defaultStyles = entity3.getDefaultStyles();
                if (defaultStyles != null) {
                    List<DefaultStyleItem> list2 = defaultStyles;
                    r1 = new ArrayList(zr.q.i(list2));
                    for (DefaultStyleItem defaultStyleItem : list2) {
                        r1.add(new xl.k(defaultStyleItem.getStyleId(), d(defaultStyleItem.getImageUrl())));
                    }
                } else {
                    r1 = zr.b0.f39229a;
                }
                xl.d1 d1Var = new xl.d1(R.string.text_official_outfit, R.string.text_stylehint_view_more_officialstyling_button, r1);
                List<UserStyleItemV1> userStyles = entity3.getUserStyles();
                if (userStyles != null) {
                    List<UserStyleItemV1> list3 = userStyles;
                    r12 = new ArrayList(zr.q.i(list3));
                    for (UserStyleItemV1 userStyleItemV1 : list3) {
                        String styleId = userStyleItemV1.getStyleId();
                        String d5 = d(userStyleItemV1.getImageUrl());
                        String d10 = d(userStyleItemV1.getUserInfo().getImage());
                        String name = userStyleItemV1.getUserInfo().getName();
                        String height = userStyleItemV1.getUserInfo().getHeight();
                        String size = userStyleItemV1.getUserInfo().getSize();
                        if (kotlin.text.n.k(size)) {
                            size = "-";
                        }
                        r12.add(new xl.s1(styleId, d5, new xl.q1(d10, name, height, size, Boolean.valueOf(userStyleItemV1.getUserInfo().isFromInstagram()), userStyleItemV1.getUserInfo().getUserType())));
                    }
                } else {
                    r12 = zr.b0.f39229a;
                }
                return new xl.b1(d1Var, new xl.d1(R.string.text_stylehint_posted_outfit, R.string.text_stylehint_view_more_postedstyling_button, r12));
        }
    }

    @Override // w7.x
    public final List b(List list) {
        switch (this.f34376a) {
            case 0:
                throw a0.a.p(list, "entities", "The operation is not supported.");
            case 1:
                throw a0.a.p(list, "entities", "The operation is not supported.");
            default:
                throw a0.a.p(list, "entities", "The operation is not supported.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        switch (this.f34376a) {
            case 0:
                e((SPAResponseT) aVar);
                throw null;
            case 1:
                e((SPAResponseT) aVar);
                throw null;
            default:
                ProductStyleResultV1 entity = (ProductStyleResultV1) aVar;
                Intrinsics.checkNotNullParameter(entity, "entity");
                throw new UnsupportedOperationException("The operation is not supported.");
        }
    }

    public final String d(String str) {
        if (kotlin.text.n.p(str, "//")) {
            return "https:".concat(str);
        }
        return str;
    }

    public final List e(SPAResponseT entity) {
        switch (this.f34376a) {
            case 0:
                Intrinsics.checkNotNullParameter(entity, "entity");
                throw new UnsupportedOperationException("The operation is not supported.");
            default:
                Intrinsics.checkNotNullParameter(entity, "entity");
                throw new UnsupportedOperationException("The operation is not supported.");
        }
    }
}
