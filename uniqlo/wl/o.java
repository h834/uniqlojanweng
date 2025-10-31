package wl;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.CmsItem;
import com.fastretailing.data.product.entity.CmsProductCollectionItem;
import com.fastretailing.data.product.entity.DefaultStyleItem;
import com.fastretailing.data.product.entity.ProductDetailResult;
import com.fastretailing.data.product.entity.ProductIds;
import com.fastretailing.data.product.entity.ProductStyleBookResult;
import com.fastretailing.data.product.entity.ProductSync;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollectionModelMapper.kt */
/* loaded from: classes2.dex */
public final class o implements w7.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34753a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // w7.x
    public final Object a(Object obj) {
        ProductSync productSync;
        List<CmsItem> content;
        ?? r32;
        List<String> list;
        switch (this.f34753a) {
            case 0:
                SPAResponseT entity = (SPAResponseT) obj;
                Intrinsics.checkNotNullParameter(entity, "entity");
                ProductDetailResult productDetailResult = (ProductDetailResult) entity.getResult();
                if (productDetailResult != null && (productSync = productDetailResult.getProductSync()) != null && (content = productSync.getContent()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : content) {
                        if (obj2 instanceof CmsProductCollectionItem) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ProductIds productIds = ((CmsProductCollectionItem) it.next()).getProductIds();
                        if (productIds != null && (list = productIds.getDefault()) != null) {
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it2 = list.iterator();
                            while (true) {
                                boolean z10 = true;
                                if (it2.hasNext()) {
                                    Object next = it2.next();
                                    String str = (String) next;
                                    if (kotlin.text.r.x(str, "-", 0, false, 6) == kotlin.text.r.A(str, "-", 6)) {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        arrayList3.add(next);
                                    }
                                } else {
                                    r32 = new ArrayList(zr.q.i(arrayList3));
                                    Iterator it3 = arrayList3.iterator();
                                    while (it3.hasNext()) {
                                        String str2 = (String) it3.next();
                                        r32.add(new xl.g(kotlin.text.r.N(str2, kotlin.ranges.f.c(0, kotlin.text.r.A(str2, "-", 6))), kotlin.text.r.N(str2, kotlin.ranges.f.c(kotlin.text.r.A(str2, "-", 6) + 1, str2.length()))));
                                    }
                                }
                            }
                        } else {
                            r32 = zr.b0.f39229a;
                        }
                        zr.u.l((Iterable) r32, arrayList2);
                    }
                    return new xl.f(arrayList2);
                }
                return new xl.f(0);
            default:
                ProductStyleBookResult entity2 = (ProductStyleBookResult) obj;
                Intrinsics.checkNotNullParameter(entity2, "entity");
                List<DefaultStyleItem> defaultStyles = entity2.getDefaultStyles();
                ArrayList arrayList4 = new ArrayList(zr.q.i(defaultStyles));
                for (DefaultStyleItem defaultStyleItem : defaultStyles) {
                    String styleId = defaultStyleItem.getStyleId();
                    String imageUrl = defaultStyleItem.getImageUrl();
                    if (kotlin.text.n.p(imageUrl, "//")) {
                        imageUrl = "https:".concat(imageUrl);
                    }
                    arrayList4.add(new xl.k(styleId, imageUrl));
                }
                return new xl.z0(arrayList4);
        }
    }

    @Override // w7.x
    public final List b(List list) {
        switch (this.f34753a) {
            case 0:
                throw a0.a.p(list, "entities", "The operation is not supported.");
            default:
                throw a0.a.p(list, "entities", "The operation is not supported.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        switch (this.f34753a) {
            case 0:
                SPAResponseT entity = (SPAResponseT) aVar;
                Intrinsics.checkNotNullParameter(entity, "entity");
                throw new UnsupportedOperationException("The operation is not supported.");
            default:
                ProductStyleBookResult entity2 = (ProductStyleBookResult) aVar;
                Intrinsics.checkNotNullParameter(entity2, "entity");
                throw new UnsupportedOperationException("The operation is not supported.");
        }
    }
}
