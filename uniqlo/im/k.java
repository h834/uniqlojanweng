package im;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductAggregations;
import com.fastretailing.data.product.entity.ProductColorSpa;
import com.fastretailing.data.product.entity.ProductDetailGrid;
import com.fastretailing.data.product.entity.ProductImageSpa;
import com.fastretailing.data.product.entity.ProductPriceSpa;
import com.fastretailing.data.product.entity.ProductSizeSpa;
import com.fastretailing.data.product.entity.StoreProductsRankingResult;
import im.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.b0;
import zr.q;
import zr.z;

/* compiled from: StoreProductsRankingMapper.kt */
/* loaded from: classes2.dex */
public final class k implements x<am.f, SPAResponseT<StoreProductsRankingResult>>, a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f17094a;

    public k() {
        b delegateTransformable = b.f17083a;
        Intrinsics.checkNotNullParameter(delegateTransformable, "delegateTransformable");
        this.f17094a = delegateTransformable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x00fb, code lost:
    
        r10 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x00f9, code lost:
    
        if (r10 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00da, code lost:
    
        if (r10 == null) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x029f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01fa A[SYNTHETIC] */
    @Override // w7.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final am.f a(SPAResponseT<StoreProductsRankingResult> sPAResponseT) {
        List<ProductDetailGrid> list;
        Integer num;
        ProductAggregations productAggregations;
        String str;
        float f10;
        boolean z10;
        String str2;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        SPAResponseT<StoreProductsRankingResult> entity = sPAResponseT;
        Intrinsics.checkNotNullParameter(entity, "entity");
        StoreProductsRankingResult result = entity.getResult();
        if (result != null) {
            list = result.getItems();
        } else {
            list = null;
        }
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        StoreProductsRankingResult result2 = entity.getResult();
        if (result2 != null) {
            productAggregations = result2.getAggregations();
        } else {
            productAggregations = null;
        }
        am.e d5 = d(productAggregations);
        if (list == null) {
            list = b0.f39229a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ProductDetailGrid productDetailGrid = (ProductDetailGrid) obj;
            if (productDetailGrid.getPrices().getBase() != null) {
                if (productDetailGrid.getL1Id().length() > 0) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (z18) {
                    if (productDetailGrid.getProductId().length() > 0) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    if (z19) {
                        z17 = true;
                        if (!z17) {
                            arrayList.add(obj);
                        }
                    }
                }
            }
            z17 = false;
            if (!z17) {
            }
        }
        ArrayList arrayList2 = new ArrayList(q.i(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ProductDetailGrid productDetailGrid2 = (ProductDetailGrid) it.next();
            String displayCode = productDetailGrid2.getRepresentative().getColor().getDisplayCode();
            String code = productDetailGrid2.getRepresentative().getColor().getCode();
            if (productDetailGrid2.getImages().getMain().containsKey(displayCode)) {
                ProductImageSpa productImageSpa = productDetailGrid2.getImages().getMain().get(displayCode);
                if (productImageSpa != null) {
                    str = productImageSpa.getImage();
                } else {
                    str = null;
                }
            } else {
                ProductImageSpa productImageSpa2 = (ProductImageSpa) z.u(productDetailGrid2.getImages().getMain().values());
                if (productImageSpa2 != null) {
                    str = productImageSpa2.getImage();
                } else {
                    str = null;
                }
            }
            String str3 = str;
            String name = productDetailGrid2.getName();
            Double price = productDetailGrid2.getPrices().getPrice();
            if (price != null) {
                f10 = (float) price.doubleValue();
            } else {
                f10 = 0.0f;
            }
            float f11 = f10;
            if (productDetailGrid2.getPrices().getPromo() != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            ProductPriceSpa.Currency currency = productDetailGrid2.getPrices().getCurrency();
            if (currency != null) {
                str2 = currency.getCode();
            } else {
                str2 = null;
            }
            String productId = productDetailGrid2.getProductId();
            String l1Id = productDetailGrid2.getL1Id();
            String l2Id = productDetailGrid2.getRepresentative().getL2Id();
            List<ProductColorSpa> colors = productDetailGrid2.getColors();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : colors) {
                if (((ProductColorSpa) obj2).getDisplay().getShowFlag()) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                String str4 = productDetailGrid2.getImages().getChip().get(((ProductColorSpa) it2.next()).getDisplayCode());
                if (str4 != null) {
                    arrayList4.add(str4);
                }
            }
            String genderName = productDetailGrid2.getGenderName();
            ArrayList a10 = g.a.a(productDetailGrid2.getRepresentative(), null);
            List<ProductSizeSpa> sizes = productDetailGrid2.getSizes();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : sizes) {
                ProductSizeSpa productSizeSpa = (ProductSizeSpa) obj3;
                if (productSizeSpa.getCode().length() > 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14) {
                    if (productSizeSpa.getName().length() > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16 && productSizeSpa.getDisplay().getShowFlag()) {
                        z15 = true;
                        if (!z15) {
                            arrayList5.add(obj3);
                        }
                    }
                }
                z15 = false;
                if (!z15) {
                }
            }
            ArrayList arrayList6 = new ArrayList(q.i(arrayList5));
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                ProductSizeSpa productSizeSpa2 = (ProductSizeSpa) it3.next();
                arrayList6.add(new am.i(productSizeSpa2.getCode(), productSizeSpa2.getName()));
                it = it;
            }
            Iterator it4 = it;
            Integer num2 = num;
            Float valueOf = Float.valueOf((float) productDetailGrid2.getRating().getAverage());
            Integer valueOf2 = Integer.valueOf(productDetailGrid2.getRating().getCount());
            String priceGroup = productDetailGrid2.getPriceGroup();
            Boolean storeStockOnly = productDetailGrid2.getStoreStockOnly();
            List<ProductSizeSpa> sizes2 = productDetailGrid2.getSizes();
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : sizes2) {
                ProductSizeSpa productSizeSpa3 = (ProductSizeSpa) obj4;
                if (productSizeSpa3.getCode().length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    if (productSizeSpa3.getName().length() > 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13 && productSizeSpa3.getDisplay().getShowFlag()) {
                        z12 = true;
                        if (!z12) {
                            arrayList7.add(obj4);
                        }
                    }
                }
                z12 = false;
                if (!z12) {
                }
            }
            ArrayList arrayList8 = new ArrayList(q.i(arrayList7));
            Iterator it5 = arrayList7.iterator();
            while (it5.hasNext()) {
                ProductSizeSpa productSizeSpa4 = (ProductSizeSpa) it5.next();
                arrayList8.add(new am.d(productSizeSpa4.getCode(), productSizeSpa4.getName()));
            }
            arrayList2.add(new am.c(name, f11, z10, str2, str3, productId, l1Id, l2Id, arrayList4, genderName, displayCode, code, a10, arrayList6, valueOf, valueOf2, false, priceGroup, null, null, storeStockOnly, arrayList8));
            num = num2;
            it = it4;
        }
        return new am.f(arrayList2, num, (String) null, d5, (List) null, (List) null, 116);
    }

    @Override // w7.x
    @NotNull
    public final List<am.f> b(@NotNull List<? extends SPAResponseT<StoreProductsRankingResult>> list) {
        throw a0.a.p(list, "entities", "undefined");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        SPAResponseT entity = (SPAResponseT) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("undefined");
    }

    @Override // im.a
    @NotNull
    public final am.e d(ProductAggregations productAggregations) {
        return this.f17094a.d(productAggregations);
    }
}
