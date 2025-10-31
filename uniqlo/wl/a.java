package wl;

import com.fastretailing.data.basket.entity.Basket;
import com.fastretailing.data.basket.entity.BasketOrderGroup;
import com.fastretailing.data.basket.entity.BasketOrderSummary;
import com.fastretailing.data.basket.entity.BasketOrderType;
import com.fastretailing.data.basket.entity.BasketResult;
import com.fastretailing.data.basket.entity.PostBasketOrder;
import com.fastretailing.data.basket.entity.PostBasketPriceSummary;
import com.fastretailing.data.bodygram.entity.GarmentSupport;
import com.fastretailing.data.bodygram.entity.GarmentSupportResponse;
import com.fastretailing.data.bodygram.entity.SupportedProduct;
import com.fastretailing.data.product.entity.ProductStyleHintResult;
import com.fastretailing.data.product.entity.UserInfo;
import com.fastretailing.data.product.entity.UserStyleItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddBasketMapperV1.kt */
/* loaded from: classes2.dex */
public final class a implements w7.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34374a;

    /* JADX WARN: Removed duplicated region for block: B:102:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0124  */
    @Override // w7.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj) {
        String str;
        String str2;
        String str3;
        int i10;
        String str4;
        float f10;
        float f11;
        boolean z10;
        float f12;
        BasketOrderSummary orderSummary;
        PostBasketOrder total;
        PostBasketPriceSummary price;
        BasketOrderSummary orderSummary2;
        BasketOrderGroup additions;
        List<PostBasketOrder> items;
        Iterator<T> it;
        boolean z11;
        BasketOrderSummary orderSummary3;
        BasketOrderGroup additions2;
        List<PostBasketOrder> items2;
        Object obj2;
        PostBasketPriceSummary price2;
        boolean z12;
        BasketOrderSummary orderSummary4;
        PostBasketOrder subtotal;
        PostBasketPriceSummary price3;
        BasketOrderSummary orderSummary5;
        PostBasketOrder subtotal2;
        PostBasketPriceSummary price4;
        String currency;
        BasketOrderSummary orderSummary6;
        String basketId;
        String str5;
        String str6;
        String str7;
        String sessionId;
        SupportedProduct supportedProduct;
        SupportedProduct supportedProduct2;
        String str8 = "";
        switch (this.f34374a) {
            case 0:
                Basket entity = (Basket) obj;
                Intrinsics.checkNotNullParameter(entity, "entity");
                BasketResult result = entity.getResult();
                if (result == null || (basketId = result.getBasketId()) == null) {
                    str3 = "";
                } else {
                    str3 = basketId;
                }
                if (result != null && (orderSummary6 = result.getOrderSummary()) != null) {
                    i10 = orderSummary6.getProductsCount();
                } else {
                    i10 = 0;
                }
                if (result == null || (orderSummary5 = result.getOrderSummary()) == null || (subtotal2 = orderSummary5.getSubtotal()) == null || (price4 = subtotal2.getPrice()) == null || (currency = price4.getCurrency()) == null) {
                    str4 = "";
                } else {
                    str4 = currency;
                }
                if (result != null && (orderSummary4 = result.getOrderSummary()) != null && (subtotal = orderSummary4.getSubtotal()) != null && (price3 = subtotal.getPrice()) != null) {
                    f10 = price3.getPrice();
                } else {
                    f10 = 0.0f;
                }
                Object obj3 = null;
                if (result != null && (orderSummary3 = result.getOrderSummary()) != null && (additions2 = orderSummary3.getAdditions()) != null && (items2 = additions2.getItems()) != null) {
                    Iterator<T> it2 = items2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj2 = it2.next();
                            if (((PostBasketOrder) obj2).getType() == BasketOrderType.ALTERATION) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    PostBasketOrder postBasketOrder = (PostBasketOrder) obj2;
                    if (postBasketOrder != null && (price2 = postBasketOrder.getPrice()) != null) {
                        f11 = price2.getPrice();
                        if (result != null && (orderSummary2 = result.getOrderSummary()) != null && (additions = orderSummary2.getAdditions()) != null && (items = additions.getItems()) != null) {
                            it = items.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    Object next = it.next();
                                    if (((PostBasketOrder) next).getType() == BasketOrderType.ALTERATION) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        obj3 = next;
                                    }
                                }
                            }
                            obj3 = (PostBasketOrder) obj3;
                        }
                        if (obj3 == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (result == null && (orderSummary = result.getOrderSummary()) != null && (total = orderSummary.getTotal()) != null && (price = total.getPrice()) != null) {
                            f12 = price.getPrice();
                        } else {
                            f12 = 0.0f;
                        }
                        return new xl.b(str3, i10, str4, f10, f11, z10, f12);
                    }
                }
                f11 = 0.0f;
                if (result != null) {
                    it = items.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                        }
                    }
                    obj3 = (PostBasketOrder) obj3;
                }
                if (obj3 == null) {
                }
                if (result == null) {
                }
                f12 = 0.0f;
                return new xl.b(str3, i10, str4, f10, f11, z10, f12);
            case 1:
                GarmentSupportResponse entity2 = (GarmentSupportResponse) obj;
                Intrinsics.checkNotNullParameter(entity2, "entity");
                GarmentSupport support = entity2.getSupport();
                if (support == null || (supportedProduct2 = support.getSupportedProduct()) == null || (str5 = supportedProduct2.getBrandId()) == null) {
                    str5 = "";
                }
                GarmentSupport support2 = entity2.getSupport();
                if (support2 == null || (supportedProduct = support2.getSupportedProduct()) == null || (str6 = supportedProduct.getProductSku()) == null) {
                    str6 = "";
                }
                GarmentSupport support3 = entity2.getSupport();
                if (support3 == null || (str7 = support3.getSupportType()) == null) {
                    str7 = "";
                }
                GarmentSupport support4 = entity2.getSupport();
                if (support4 != null && (sessionId = support4.getSessionId()) != null) {
                    str8 = sessionId;
                }
                return new xl.l(str5, str6, str7, str8);
            default:
                ProductStyleHintResult entity3 = (ProductStyleHintResult) obj;
                Intrinsics.checkNotNullParameter(entity3, "entity");
                List<UserStyleItem> userStyles = entity3.getUserStyles();
                ArrayList arrayList = new ArrayList(zr.q.i(userStyles));
                for (UserStyleItem userStyleItem : userStyles) {
                    String styleId = userStyleItem.getStyleId();
                    String imageUrl = userStyleItem.getImageUrl();
                    if (kotlin.text.n.p(imageUrl, "//")) {
                        imageUrl = "https:".concat(imageUrl);
                    }
                    UserInfo userInfo = userStyleItem.getUserInfo();
                    String image = userStyleItem.getUserInfo().getImage();
                    if (kotlin.text.n.p(image, "//")) {
                        str = "https:".concat(image);
                    } else {
                        str = image;
                    }
                    if (!kotlin.text.n.k(userStyleItem.getUserInfo().getSize())) {
                        str2 = userStyleItem.getUserInfo().getSize();
                    } else {
                        str2 = "-";
                    }
                    arrayList.add(new xl.r1(styleId, imageUrl, UserInfo.copy$default(userInfo, str, null, userStyleItem.getModelHeight(), str2, 2, null)));
                }
                return new xl.a1(arrayList);
        }
    }

    @Override // w7.x
    public final List b(List list) {
        switch (this.f34374a) {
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
        switch (this.f34374a) {
            case 0:
                Basket entity = (Basket) aVar;
                Intrinsics.checkNotNullParameter(entity, "entity");
                throw new UnsupportedOperationException("The operation is not supported.");
            case 1:
                GarmentSupportResponse entity2 = (GarmentSupportResponse) aVar;
                Intrinsics.checkNotNullParameter(entity2, "entity");
                throw new UnsupportedOperationException("The operation is not supported.");
            default:
                ProductStyleHintResult entity3 = (ProductStyleHintResult) aVar;
                Intrinsics.checkNotNullParameter(entity3, "entity");
                throw new UnsupportedOperationException("The operation is not supported.");
        }
    }
}
