package wj;

import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.d0;
import xl.s0;
import xl.w0;

/* compiled from: BarcodeHistoryMapper.kt */
/* loaded from: classes2.dex */
public final class b implements w7.x<xj.a, BarcodeHistory> {
    @Override // w7.x
    @NotNull
    public final List<xj.a> b(@NotNull List<? extends BarcodeHistory> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends BarcodeHistory> list = entities;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((BarcodeHistory) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        BarcodeHistory entity = (BarcodeHistory) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("undefined");
    }

    @Override // w7.x
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final xj.a a(@NotNull BarcodeHistory entity) {
        w0 w0Var;
        s0 s0Var;
        d0 d0Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        Double d5;
        Intrinsics.checkNotNullParameter(entity, "entity");
        String productId = entity.getProductId();
        String l1Id = entity.getL1Id();
        String l2Id = entity.getL2Id();
        String repL2Id = entity.getRepL2Id();
        ProductSize repSize = entity.getRepSize();
        String str = "";
        if (repSize != null) {
            String code = repSize.getCode();
            if (code == null) {
                code = "";
            }
            w0Var = new w0(code, repSize.getDisplayCode(), repSize.getName(), repSize.getHidden());
        } else {
            w0Var = null;
        }
        ProductPld repPld = entity.getRepPld();
        if (repPld != null) {
            s0Var = new s0(repPld.getCode(), repPld.getDisplayCode(), repPld.getName(), repPld.getHidden());
        } else {
            s0Var = null;
        }
        ProductColor repColor = entity.getRepColor();
        if (repColor != null) {
            d0Var = e(repColor);
        } else {
            d0Var = null;
        }
        String name = entity.getName();
        String repColorDisplayCode = entity.getRepColorDisplayCode();
        String imageUrl = entity.getImageUrl();
        List<ProductColor> colors = entity.getColors();
        if (colors != null) {
            List<ProductColor> list = colors;
            arrayList = new ArrayList(zr.q.i(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(e((ProductColor) it.next()));
            }
        } else {
            arrayList = null;
        }
        List<ProductSize> sizes = entity.getSizes();
        if (sizes != null) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : sizes) {
                String str2 = str;
                if (!Intrinsics.a(((ProductSize) obj).getHidden(), Boolean.TRUE)) {
                    arrayList6.add(obj);
                }
                str = str2;
            }
            String str3 = str;
            ArrayList arrayList7 = new ArrayList(zr.q.i(arrayList6));
            Iterator it2 = arrayList6.iterator();
            while (it2.hasNext()) {
                ProductSize productSize = (ProductSize) it2.next();
                String code2 = productSize.getCode();
                Iterator it3 = it2;
                if (code2 == null) {
                    code2 = str3;
                }
                arrayList7.add(new w0(code2, productSize.getDisplayCode(), productSize.getName(), productSize.getHidden()));
                it2 = it3;
                arrayList = arrayList;
            }
            arrayList2 = arrayList;
            arrayList3 = arrayList7;
        } else {
            arrayList2 = arrayList;
            arrayList3 = null;
        }
        List<ProductPld> plds = entity.getPlds();
        if (plds != null) {
            ArrayList arrayList8 = new ArrayList();
            for (Object obj2 : plds) {
                if (!Intrinsics.a(((ProductPld) obj2).getHidden(), Boolean.TRUE)) {
                    arrayList8.add(obj2);
                }
            }
            ArrayList arrayList9 = new ArrayList(zr.q.i(arrayList8));
            Iterator it4 = arrayList8.iterator();
            while (it4.hasNext()) {
                ProductPld productPld = (ProductPld) it4.next();
                arrayList9.add(new s0(productPld.getCode(), productPld.getDisplayCode(), productPld.getName(), productPld.getHidden()));
                it4 = it4;
                arrayList3 = arrayList3;
            }
            arrayList4 = arrayList3;
            arrayList5 = arrayList9;
        } else {
            arrayList4 = arrayList3;
            arrayList5 = null;
        }
        String priceGroupSequence = entity.getPriceGroupSequence();
        if (entity.getPrices() != null) {
            d5 = Double.valueOf(r2.floatValue());
        } else {
            d5 = null;
        }
        return new xj.a(productId, l1Id, l2Id, repL2Id, w0Var, s0Var, d0Var, name, repColorDisplayCode, imageUrl, arrayList2, arrayList4, arrayList5, priceGroupSequence, d5);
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
