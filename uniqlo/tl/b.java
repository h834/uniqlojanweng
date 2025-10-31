package tl;

import com.fastretailing.data.personalcheckout.entity.ScanProduct;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ul.b;
import xl.d0;
import xl.s0;
import xl.w0;
import zr.z;

/* compiled from: StoreModeScanProductMapper.kt */
/* loaded from: classes2.dex */
public final class b implements w7.x<ul.b, ScanProduct> {
    @Override // w7.x
    @NotNull
    public final List<ul.b> b(@NotNull List<? extends ScanProduct> entities) {
        int i10;
        Intrinsics.checkNotNullParameter(entities, "entities");
        ArrayList arrayList = new ArrayList();
        for (ScanProduct scanProduct : entities) {
            Iterator it = arrayList.iterator();
            int i11 = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.a(((ul.b) it.next()).f32674c, scanProduct.getL2Id())) {
                        break;
                    }
                    i11++;
                } else {
                    i11 = -1;
                    break;
                }
            }
            ul.b a10 = a(scanProduct);
            if (i11 != -1) {
                ul.b bVar = (ul.b) arrayList.get(i11);
                i10 = bVar.f32687q;
                a10 = ul.b.a(a10, 0, z.D(bVar.f32690t, a10.f32690t), 524287);
                arrayList.remove(i11);
            } else {
                arrayList.size();
                i10 = 0;
            }
            arrayList.add(0, ul.b.a(a10, i10 + 1, null, 983039));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        ScanProduct entity = (ScanProduct) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("undefined");
    }

    @Override // w7.x
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final ul.b a(@NotNull ScanProduct entity) {
        w0 w0Var;
        s0 s0Var;
        d0 d0Var;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        String str2;
        Intrinsics.checkNotNullParameter(entity, "entity");
        String productId = entity.getProductId();
        String l1Id = entity.getL1Id();
        String l2Id = entity.getL2Id();
        String repL2Id = entity.getRepL2Id();
        ProductSize repSize = entity.getRepSize();
        String str3 = "";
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
        String genderName = entity.getGenderName();
        String repColorDisplayCode = entity.getRepColorDisplayCode();
        String imageUrl = entity.getImageUrl();
        List<ProductColor> colors = entity.getColors();
        if (colors != null) {
            List<ProductColor> list = colors;
            ArrayList arrayList6 = new ArrayList(zr.q.i(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList6.add(e((ProductColor) it.next()));
            }
            arrayList = arrayList6;
        } else {
            arrayList = null;
        }
        List<ProductSize> sizes = entity.getSizes();
        if (sizes != null) {
            ArrayList arrayList7 = new ArrayList();
            Iterator it2 = sizes.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Iterator it3 = it2;
                String str4 = str3;
                if (!Intrinsics.a(((ProductSize) next).getHidden(), Boolean.TRUE)) {
                    arrayList7.add(next);
                }
                str3 = str4;
                it2 = it3;
            }
            String str5 = str3;
            arrayList3 = new ArrayList(zr.q.i(arrayList7));
            Iterator it4 = arrayList7.iterator();
            while (it4.hasNext()) {
                ProductSize productSize = (ProductSize) it4.next();
                String code2 = productSize.getCode();
                Iterator it5 = it4;
                ArrayList arrayList8 = arrayList;
                if (code2 == null) {
                    str2 = str5;
                } else {
                    str2 = code2;
                }
                arrayList3.add(new w0(str2, productSize.getDisplayCode(), productSize.getName(), productSize.getHidden()));
                it4 = it5;
                arrayList = arrayList8;
                imageUrl = imageUrl;
            }
            str = imageUrl;
            arrayList2 = arrayList;
        } else {
            str = imageUrl;
            arrayList2 = arrayList;
            arrayList3 = null;
        }
        List<ProductPld> plds = entity.getPlds();
        if (plds != null) {
            List<ProductPld> list2 = plds;
            ArrayList arrayList9 = new ArrayList(zr.q.i(list2));
            Iterator it6 = list2.iterator();
            while (it6.hasNext()) {
                ProductPld productPld = (ProductPld) it6.next();
                arrayList9.add(new s0(productPld.getCode(), productPld.getDisplayCode(), productPld.getName(), productPld.getHidden()));
                it6 = it6;
                arrayList3 = arrayList3;
            }
            arrayList4 = arrayList3;
            arrayList5 = arrayList9;
        } else {
            arrayList4 = arrayList3;
            arrayList5 = null;
        }
        return new ul.b(productId, l1Id, l2Id, repL2Id, w0Var, s0Var, d0Var, name, genderName, repColorDisplayCode, str, arrayList2, arrayList4, arrayList5, entity.getPriceGroupSequence(), entity.getPrice(), 1, entity.getImsL2Id(), entity.getCommunicationCode(), zr.o.b(new b.a(entity.getL3Id(), entity.getEpc())));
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
