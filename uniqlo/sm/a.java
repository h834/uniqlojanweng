package sm;

import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductResult;
import com.fastretailing.data.product.entity.ProductSalesPrice;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductSku;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.q;
import w7.x;
import xl.d0;
import xl.g0;
import xl.s0;
import xl.w0;
import zr.b0;
import zr.k0;
import zr.q;

/* compiled from: StoreListProductMapper.kt */
/* loaded from: classes2.dex */
public final class a implements x<tm.a, ProductResult> {
    public static LinkedHashMap d(List list) {
        boolean z10;
        if (list == null) {
            list = b0.f39229a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ProductImage productImage = (ProductImage) obj;
            if (productImage.getColorDisplayCode() != null && productImage.getUrl() != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(obj);
            }
        }
        int a10 = k0.a(q.i(arrayList));
        if (a10 < 16) {
            a10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ProductImage productImage2 = (ProductImage) it.next();
            String colorDisplayCode = productImage2.getColorDisplayCode();
            Intrinsics.c(colorDisplayCode);
            String url = productImage2.getUrl();
            Intrinsics.c(url);
            linkedHashMap.put(colorDisplayCode, url);
        }
        return linkedHashMap;
    }

    @Override // w7.x
    public final tm.a a(ProductResult productResult) {
        List<ProductImage> list;
        List<ProductImage> list2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str;
        d0 d0Var;
        double d5;
        Double d10;
        String str2;
        Iterator it;
        w0 w0Var;
        String str3;
        s0 s0Var;
        int a10;
        Double d11;
        boolean z10;
        ProductResult entity = productResult;
        Intrinsics.checkNotNullParameter(entity, "entity");
        String l1Id = entity.getL1Id();
        ProductListImage listImages = entity.getListImages();
        if (listImages != null) {
            list = listImages.getMain();
        } else {
            list = null;
        }
        LinkedHashMap d12 = d(list);
        ProductListImage listImages2 = entity.getListImages();
        if (listImages2 != null) {
            list2 = listImages2.getChip();
        } else {
            list2 = null;
        }
        LinkedHashMap d13 = d(list2);
        String genderName = entity.getGenderName();
        String productId = entity.getProductId();
        List<ProductSku> skus = entity.getSkus();
        if (skus == null) {
            skus = b0.f39229a;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : skus) {
            ProductSalesPrice prices = ((ProductSku) obj).getPrices();
            if (prices != null) {
                d11 = Double.valueOf(prices.getPrice());
            } else {
                d11 = null;
            }
            if (d11 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList(q.i(arrayList4));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            ProductSku productSku = (ProductSku) it2.next();
            ProductSalesPrice prices2 = productSku.getPrices();
            if (prices2 == null || (str = prices2.getCurrency()) == null) {
                str = "";
            }
            String str4 = str;
            ProductColor color = productSku.getColor();
            if (color != null) {
                d0Var = e(color);
            } else {
                d0Var = null;
            }
            String l2Id = productSku.getL2Id();
            ProductSalesPrice prices3 = productSku.getPrices();
            if (prices3 != null) {
                d5 = prices3.getPrice();
            } else {
                d5 = 0.0d;
            }
            double d14 = d5;
            ProductSalesPrice prices4 = productSku.getPrices();
            if (prices4 != null) {
                d10 = Double.valueOf(prices4.getPrice());
            } else {
                d10 = null;
            }
            String skuCode = productSku.getSkuCode();
            ProductSize size = productSku.getSize();
            if (size != null) {
                it = it2;
                str2 = productId;
                w0Var = new w0(size.getCode(), size.getDisplayCode(), size.getName(), size.getHidden());
            } else {
                str2 = productId;
                it = it2;
                w0Var = null;
            }
            List<ProductFlag> flags = productSku.getFlags();
            if (flags == null) {
                flags = b0.f39229a;
            }
            List<ProductFlag> list3 = flags;
            ArrayList arrayList6 = new ArrayList(q.i(list3));
            for (ProductFlag productFlag : list3) {
                int id2 = productFlag.getId();
                String code = productFlag.getCode();
                String name = productFlag.getName();
                String description = productFlag.getDescription();
                String type = productFlag.getType();
                if (productFlag.getFlagColor() == null) {
                    q.a aVar = sk.q.Companion;
                    String type2 = productFlag.getType();
                    aVar.getClass();
                    a10 = q.a.b(type2);
                } else {
                    q.a aVar2 = sk.q.Companion;
                    String flagColor = productFlag.getFlagColor();
                    aVar2.getClass();
                    a10 = q.a.a(flagColor);
                }
                arrayList6.add(new g0(id2, code, name, type, a10, description, productFlag.getRepresentative(), 128));
            }
            gk.x xVar = gk.x.NG_PRODUCT;
            ProductPld pld = productSku.getPld();
            if (pld != null) {
                str3 = genderName;
                s0Var = new s0(pld.getCode(), pld.getDisplayCode(), pld.getName(), pld.getHidden());
            } else {
                str3 = genderName;
                s0Var = null;
            }
            arrayList5.add(new tm.b(str4, d0Var, l2Id, skuCode, d14, d10, w0Var, 0, xVar, arrayList6, s0Var, productSku.getLimitedPurchase()));
            it2 = it;
            productId = str2;
            genderName = str3;
        }
        String str5 = genderName;
        String str6 = productId;
        List<ProductColor> colors = entity.getColors();
        if (colors != null) {
            List<ProductColor> list4 = colors;
            ArrayList arrayList7 = new ArrayList(zr.q.i(list4));
            Iterator<T> it3 = list4.iterator();
            while (it3.hasNext()) {
                arrayList7.add(e((ProductColor) it3.next()));
            }
            arrayList = arrayList7;
        } else {
            arrayList = null;
        }
        List<ProductSize> sizes = entity.getSizes();
        if (sizes != null) {
            List<ProductSize> list5 = sizes;
            ArrayList arrayList8 = new ArrayList(zr.q.i(list5));
            for (ProductSize productSize : list5) {
                arrayList8.add(new w0(productSize.getCode(), productSize.getDisplayCode(), productSize.getName(), productSize.getHidden()));
            }
            arrayList2 = arrayList8;
        } else {
            arrayList2 = null;
        }
        List<ProductPld> plds = entity.getPlds();
        if (plds != null) {
            List<ProductPld> list6 = plds;
            ArrayList arrayList9 = new ArrayList(zr.q.i(list6));
            for (ProductPld productPld : list6) {
                arrayList9.add(new s0(productPld.getCode(), productPld.getDisplayCode(), productPld.getName(), productPld.getHidden()));
            }
            arrayList3 = arrayList9;
        } else {
            arrayList3 = null;
        }
        return new tm.a(l1Id, d12, d13, str5, str6, arrayList5, arrayList, arrayList2, arrayList3);
    }

    @Override // w7.x
    @NotNull
    public final List<tm.a> b(@NotNull List<? extends ProductResult> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        ProductResult entity = (ProductResult) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    public final d0 e(ProductColor productColor) {
        boolean z10;
        String code = productColor.getCode();
        if (code == null) {
            code = "";
        }
        String str = code;
        String displayCode = productColor.getDisplayCode();
        String filterCode = productColor.getFilterCode();
        String name = productColor.getName();
        Boolean isFavorite = productColor.isFavorite();
        if (isFavorite != null) {
            z10 = isFavorite.booleanValue();
        } else {
            z10 = false;
        }
        return new d0(str, displayCode, filterCode, name, z10);
    }
}
