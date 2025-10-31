package wl;

import com.fastretailing.data.product.entity.ProductColorSpa;
import com.fastretailing.data.product.entity.ProductFlags;
import com.fastretailing.data.product.entity.ProductImageSpa;
import com.fastretailing.data.product.entity.ProductItem;
import com.fastretailing.data.product.entity.ProductPriceSpa;
import com.fastretailing.data.product.entity.ProductResultSpa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.q;

/* compiled from: ProductPickupMapperV2.kt */
/* loaded from: classes2.dex */
public final class w implements w7.x<xl.q0, ProductResultSpa> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    @Override // w7.x
    public final xl.q0 a(ProductResultSpa productResultSpa) {
        Object obj;
        String str;
        Float f10;
        String str2;
        boolean z10;
        Object obj2;
        String str3;
        ProductPriceSpa.Currency currency;
        ProductResultSpa entity = productResultSpa;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<ProductItem> items = entity.getItems();
        if (items != null) {
            List<ProductItem> list = items;
            obj = new ArrayList(zr.q.i(list));
            for (ProductItem productItem : list) {
                String name = productItem.getName();
                ProductImageSpa productImageSpa = (ProductImageSpa) zr.z.u(productItem.getImages().getMain().values());
                if (productImageSpa != null) {
                    str = productImageSpa.getImage();
                } else {
                    str = null;
                }
                ProductPriceSpa.Price base = productItem.getPrices().getBase();
                if (base != null) {
                    f10 = Float.valueOf((float) base.getValue());
                } else {
                    f10 = null;
                }
                ProductPriceSpa.Price base2 = productItem.getPrices().getBase();
                if (base2 != null && (currency = base2.getCurrency()) != null) {
                    str2 = currency.getCode();
                } else {
                    str2 = null;
                }
                String productId = productItem.getProductId();
                List<ProductFlags.FlagContents> priceFlags = productItem.getRepresentative().getFlags().getPriceFlags();
                ArrayList arrayList = new ArrayList(zr.q.i(priceFlags));
                for (ProductFlags.FlagContents flagContents : priceFlags) {
                    q.a aVar = sk.q.Companion;
                    String flagColor = flagContents.getFlagColor();
                    aVar.getClass();
                    arrayList.add(new xl.g0(flagContents.getId(), flagContents.getCode(), flagContents.getName(), "price_flag", q.a.a(flagColor), (String) null, true, 160));
                }
                if (productItem.getPrices().getPromo() != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                String l1Id = productItem.getL1Id();
                Iterator<T> it = productItem.getColors().iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (Intrinsics.a(((ProductColorSpa) obj2).getDisplayCode(), productItem.getRepresentative().getColor().getDisplayCode())) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                ProductColorSpa productColorSpa = (ProductColorSpa) obj2;
                if (productColorSpa != null) {
                    str3 = productColorSpa.getCode();
                } else {
                    str3 = null;
                }
                obj.add(new xl.r0(name, str, str2, f10, productId, arrayList, Boolean.valueOf(z10), null, l1Id, str3, productItem.getRepresentative().getL2Id(), "00", null, null));
            }
        } else {
            obj = zr.b0.f39229a;
        }
        return new xl.q0(zr.k0.b(new Pair("", obj)));
    }

    @Override // w7.x
    @NotNull
    public final List<xl.q0> b(@NotNull List<? extends ProductResultSpa> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        ProductResultSpa entity = (ProductResultSpa) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
