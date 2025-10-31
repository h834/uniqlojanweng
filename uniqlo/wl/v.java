package wl;

import com.fastretailing.data.product.entity.DualDisplayOriginalPrice;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductPickup;
import com.fastretailing.data.product.entity.ProductPickupResult;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.q;

/* compiled from: ProductPickupMapperV1.kt */
/* loaded from: classes2.dex */
public final class v implements w7.x<xl.q0, ProductPickup> {
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0184, code lost:
    
        if (r0 != null) goto L70;
     */
    @Override // w7.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xl.q0 a(ProductPickup productPickup) {
        String str;
        Float f10;
        String str2;
        Boolean bool;
        Iterator it;
        String str3;
        String str4;
        Float f11;
        String str5;
        DualDisplayOriginalPrice dualDisplayOriginPrice;
        DualDisplayOriginalPrice dualDisplayOriginPrice2;
        Object obj;
        int a10;
        boolean z10;
        List<ProductImage> main;
        ProductImage productImage;
        ProductPickup entity = productPickup;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Map<String, List<ProductPickupResult>> result = entity.getResult();
        if (result == null) {
            result = zr.l0.d();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(zr.k0.a(result.size()));
        Iterator it2 = result.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Object key = entry.getKey();
            Iterable<ProductPickupResult> iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(zr.q.i(iterable));
            for (ProductPickupResult productPickupResult : iterable) {
                String name = productPickupResult.getName();
                ProductListImage listImages = productPickupResult.getListImages();
                if (listImages != null && (main = listImages.getMain()) != null && (productImage = (ProductImage) zr.z.v(main)) != null) {
                    str = productImage.getUrl();
                } else {
                    str = null;
                }
                SalesPriceSummary prices = productPickupResult.getPrices();
                if (prices != null) {
                    f10 = Float.valueOf(prices.getPrice());
                } else {
                    f10 = null;
                }
                SalesPriceSummary prices2 = productPickupResult.getPrices();
                if (prices2 != null) {
                    str2 = prices2.getCurrency();
                } else {
                    str2 = null;
                }
                String productId = productPickupResult.getProductId();
                List<ProductFlag> flags = productPickupResult.getFlags();
                if (flags == null) {
                    flags = zr.b0.f39229a;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : flags) {
                    ProductFlag productFlag = (ProductFlag) obj2;
                    if (productFlag.getCode() != null && productFlag.getName() != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(zr.q.i(arrayList2));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    ProductFlag productFlag2 = (ProductFlag) it3.next();
                    int id2 = productFlag2.getId();
                    String code = productFlag2.getCode();
                    Intrinsics.c(code);
                    String name2 = productFlag2.getName();
                    Intrinsics.c(name2);
                    String type = productFlag2.getType();
                    if (productFlag2.getFlagColor() == null) {
                        q.a aVar = sk.q.Companion;
                        String type2 = productFlag2.getType();
                        aVar.getClass();
                        a10 = q.a.b(type2);
                    } else {
                        q.a aVar2 = sk.q.Companion;
                        String flagColor = productFlag2.getFlagColor();
                        aVar2.getClass();
                        a10 = q.a.a(flagColor);
                    }
                    arrayList3.add(new xl.g0(id2, code, name2, type, a10, productFlag2.getDescription(), productFlag2.getRepresentative(), 128));
                }
                SalesPriceSummary prices3 = productPickupResult.getPrices();
                if (prices3 != null) {
                    bool = Boolean.valueOf(prices3.getDiscountFlag());
                } else {
                    bool = null;
                }
                Boolean isFavorite = productPickupResult.isFavorite();
                String l1Id = productPickupResult.getL1Id();
                List<ProductColor> colors = productPickupResult.getColors();
                if (colors != null) {
                    Iterator<T> it4 = colors.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            obj = it4.next();
                            it = it2;
                            if (Intrinsics.a(((ProductColor) obj).getDisplayCode(), productPickupResult.getRepColorDisplayCode())) {
                                break;
                            }
                            it2 = it;
                        } else {
                            it = it2;
                            obj = null;
                            break;
                        }
                    }
                    ProductColor productColor = (ProductColor) obj;
                    if (productColor != null) {
                        str3 = productColor.getCode();
                    }
                } else {
                    it = it2;
                }
                str3 = "";
                ProductBaseSku repSku = productPickupResult.getRepSku();
                if (repSku != null) {
                    str4 = repSku.getL2Id();
                } else {
                    str4 = null;
                }
                String priceGroupSequence = productPickupResult.getPriceGroupSequence();
                SalesPriceSummary prices4 = productPickupResult.getPrices();
                if (prices4 != null && (dualDisplayOriginPrice2 = prices4.getDualDisplayOriginPrice()) != null) {
                    f11 = dualDisplayOriginPrice2.displayedPrice();
                } else {
                    f11 = null;
                }
                SalesPriceSummary prices5 = productPickupResult.getPrices();
                if (prices5 != null && (dualDisplayOriginPrice = prices5.getDualDisplayOriginPrice()) != null) {
                    str5 = dualDisplayOriginPrice.displayedCurrency();
                } else {
                    str5 = null;
                }
                arrayList.add(new xl.r0(name, str, str2, f10, productId, arrayList3, bool, isFavorite, l1Id, str3, str4, priceGroupSequence, f11, str5));
                it2 = it;
            }
            linkedHashMap.put(key, arrayList);
        }
        return new xl.q0(linkedHashMap);
    }

    @Override // w7.x
    @NotNull
    public final List<xl.q0> b(@NotNull List<? extends ProductPickup> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        ProductPickup entity = (ProductPickup) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
