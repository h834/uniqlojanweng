package im;

import com.fastretailing.data.product.entity.ProductAggregations;
import com.fastretailing.data.product.entity.ProductColorSpa;
import com.fastretailing.data.product.entity.ProductFlags;
import com.fastretailing.data.product.entity.ProductImageSpa;
import com.fastretailing.data.product.entity.ProductItem;
import com.fastretailing.data.product.entity.ProductPldSpa;
import com.fastretailing.data.product.entity.ProductPriceSpa;
import com.fastretailing.data.product.entity.ProductRepresentative;
import com.fastretailing.data.product.entity.ProductResultSpa;
import com.fastretailing.data.product.entity.ProductSearchResult;
import com.fastretailing.data.product.entity.ProductSizeSpa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import sk.q;
import w7.x;
import xl.g0;
import zr.b0;
import zr.f0;
import zr.q;
import zr.z;

/* compiled from: SearchProductMapperV2.kt */
/* loaded from: classes2.dex */
public final class g implements x<am.f, ProductSearchResult>, im.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ im.a f17084a;

    /* compiled from: SearchProductMapperV2.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static ArrayList a(@NotNull ProductRepresentative productRepresentative, String str) {
            String name;
            Intrinsics.checkNotNullParameter(productRepresentative, "<this>");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(productRepresentative.getFlags().getProductFlags());
            arrayList.addAll(productRepresentative.getFlags().getPriceFlags());
            ArrayList arrayList2 = new ArrayList(q.i(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ProductFlags.FlagContents flagContents = (ProductFlags.FlagContents) it.next();
                String code = flagContents.getCode();
                int id2 = flagContents.getId();
                if (o0.f(str) && Intrinsics.a(flagContents.getType(), "price_flag")) {
                    name = str;
                } else {
                    name = flagContents.getName();
                }
                String type = flagContents.getType();
                q.a aVar = sk.q.Companion;
                String flagColor = flagContents.getFlagColor();
                aVar.getClass();
                arrayList2.add(new g0(id2, code, name, type, q.a.a(flagColor), flagContents.getDetail(), true, flagContents.getNameWording()));
            }
            return arrayList2;
        }
    }

    public g() {
        b transformableToProductAggregations = b.f17083a;
        Intrinsics.checkNotNullParameter(transformableToProductAggregations, "transformableToProductAggregations");
        this.f17084a = transformableToProductAggregations;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0148, code lost:
    
        r7 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0146, code lost:
    
        if (r7 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r6 != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0127, code lost:
    
        if (r7 == null) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ee A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x024c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList e(List list, List list2) {
        List list3;
        boolean z10;
        boolean z11;
        String str;
        boolean z12;
        String str2;
        float f10;
        boolean z13;
        String str3;
        ArrayList arrayList;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        if (list == null) {
            list3 = b0.f39229a;
        } else {
            list3 = list;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list3.iterator();
        while (true) {
            z10 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ProductItem productItem = (ProductItem) next;
            if (productItem.getPrices().getBase() != null) {
                if (productItem.getL1Id().length() > 0) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                if (z20) {
                    if (productItem.getProductId().length() > 0) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                }
            }
            z10 = false;
            if (z10) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(zr.q.i(arrayList2));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ProductItem productItem2 = (ProductItem) it2.next();
            List list4 = list2;
            if (list4 != null && !list4.isEmpty()) {
                z11 = false;
            } else {
                z11 = z10;
            }
            if (z11) {
                str = productItem2.getRepresentative().getColor().getDisplayCode();
            } else {
                List<ProductColorSpa> colors = productItem2.getColors();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : colors) {
                    ProductColorSpa productColorSpa = (ProductColorSpa) obj;
                    if (list2 != null && list2.contains(productColorSpa.getCode()) == z10) {
                        z12 = z10;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        arrayList4.add(obj);
                    }
                }
                f0 f0Var = (f0) z.S(arrayList4).iterator();
                if (f0Var.hasNext()) {
                    String displayCode = ((ProductColorSpa) ((IndexedValue) f0Var.next()).f21788b).getDisplayCode();
                    while (f0Var.hasNext()) {
                        String displayCode2 = ((ProductColorSpa) ((IndexedValue) f0Var.next()).f21788b).getDisplayCode();
                        if (displayCode.compareTo(displayCode2) > 0) {
                            displayCode = displayCode2;
                        }
                    }
                    str = displayCode;
                } else {
                    throw new NoSuchElementException();
                }
            }
            String code = productItem2.getRepresentative().getColor().getCode();
            if (productItem2.getImages().getMain().containsKey(str)) {
                ProductImageSpa productImageSpa = productItem2.getImages().getMain().get(str);
                if (productImageSpa != null) {
                    str2 = productImageSpa.getImage();
                } else {
                    str2 = null;
                }
            } else {
                ProductImageSpa productImageSpa2 = (ProductImageSpa) z.u(productItem2.getImages().getMain().values());
                if (productImageSpa2 != null) {
                    str2 = productImageSpa2.getImage();
                } else {
                    str2 = null;
                }
            }
            String str4 = str2;
            String name = productItem2.getName();
            Double price = productItem2.getPrices().getPrice();
            if (price != null) {
                f10 = (float) price.doubleValue();
            } else {
                f10 = 0.0f;
            }
            float f11 = f10;
            if (productItem2.getPrices().getPromo() != null) {
                z13 = z10;
            } else {
                z13 = false;
            }
            ProductPriceSpa.Currency currency = productItem2.getPrices().getCurrency();
            if (currency != null) {
                str3 = currency.getCode();
            } else {
                str3 = null;
            }
            String productId = productItem2.getProductId();
            String l1Id = productItem2.getL1Id();
            String l2Id = productItem2.getRepresentative().getL2Id();
            List<ProductColorSpa> colors2 = productItem2.getColors();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : colors2) {
                if (((ProductColorSpa) obj2).getDisplay().getShowFlag()) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                String str5 = productItem2.getImages().getChip().get(((ProductColorSpa) it3.next()).getDisplayCode());
                if (str5 != null) {
                    arrayList6.add(str5);
                }
            }
            String genderName = productItem2.getGenderName();
            ProductRepresentative representative = productItem2.getRepresentative();
            if (representative != null) {
                arrayList = a.a(representative, productItem2.getPromotionText());
            } else {
                arrayList = null;
            }
            List<ProductSizeSpa> sizes = productItem2.getSizes();
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : sizes) {
                ProductSizeSpa productSizeSpa = (ProductSizeSpa) obj3;
                if (productSizeSpa.getCode().length() > 0) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (z17) {
                    if (productSizeSpa.getName().length() > 0) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    if (z19 && productSizeSpa.getDisplay().getShowFlag()) {
                        z18 = true;
                        if (!z18) {
                            arrayList7.add(obj3);
                        }
                    }
                }
                z18 = false;
                if (!z18) {
                }
            }
            ArrayList arrayList8 = new ArrayList(zr.q.i(arrayList7));
            Iterator it4 = arrayList7.iterator();
            while (it4.hasNext()) {
                ProductSizeSpa productSizeSpa2 = (ProductSizeSpa) it4.next();
                arrayList8.add(new am.i(productSizeSpa2.getCode(), productSizeSpa2.getName()));
            }
            Float valueOf = Float.valueOf((float) productItem2.getRating().getAverage());
            Integer valueOf2 = Integer.valueOf(productItem2.getRating().getCount());
            String priceGroup = productItem2.getPriceGroup();
            Boolean valueOf3 = Boolean.valueOf(productItem2.getStoreStockOnly());
            List<ProductPldSpa> plds = productItem2.getPlds();
            ArrayList arrayList9 = new ArrayList();
            for (Object obj4 : plds) {
                ProductPldSpa productPldSpa = (ProductPldSpa) obj4;
                if (productPldSpa.getCode().length() > 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14) {
                    if (productPldSpa.getName().length() > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16 && productPldSpa.getDisplay().getShowFlag()) {
                        z15 = true;
                        if (!z15) {
                            arrayList9.add(obj4);
                        }
                    }
                }
                z15 = false;
                if (!z15) {
                }
            }
            ArrayList arrayList10 = new ArrayList(zr.q.i(arrayList9));
            Iterator it5 = arrayList9.iterator();
            while (it5.hasNext()) {
                ProductPldSpa productPldSpa2 = (ProductPldSpa) it5.next();
                arrayList10.add(new am.d(productPldSpa2.getCode(), productPldSpa2.getName()));
            }
            arrayList3.add(new am.c(name, f11, z13, str3, str4, productId, l1Id, l2Id, arrayList6, genderName, str, code, arrayList, arrayList8, valueOf, valueOf2, false, priceGroup, null, null, valueOf3, arrayList10));
            z10 = true;
        }
        return arrayList3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final am.f a(ProductSearchResult productSearchResult) {
        Integer num;
        List<String> list;
        b0 b0Var;
        ProductSearchResult entity = productSearchResult;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<ProductItem> items = entity.getResult().getItems();
        w7.z pagination = entity.getResult().getPagination();
        if (pagination != null) {
            num = pagination.d();
        } else {
            num = null;
        }
        am.e d5 = d(entity.getResult().getAggregations());
        ArrayList e10 = e(items, entity.getSearchColorCondition());
        if (entity.getResult().getRelaxedQueries().size() > 1) {
            list = entity.getResult().getRelaxedQueries();
        } else {
            list = b0.f39229a;
        }
        List<String> list2 = list;
        if (entity.getResult().getRelaxedQueries().size() > 1) {
            List<ProductResultSpa.RelaxedQueryItems> relaxedQueryItems = entity.getResult().getRelaxedQueryItems();
            if (relaxedQueryItems == null) {
                relaxedQueryItems = b0.f39229a;
            }
            List<ProductResultSpa.RelaxedQueryItems> list3 = relaxedQueryItems;
            ArrayList arrayList = new ArrayList(zr.q.i(list3));
            for (ProductResultSpa.RelaxedQueryItems relaxedQueryItems2 : list3) {
                arrayList.add(new am.h(relaxedQueryItems2.getQuery(), e(relaxedQueryItems2.getItems(), null)));
            }
            b0Var = arrayList;
        } else {
            b0Var = b0.f39229a;
        }
        return new am.f(e10, num, (String) null, d5, list2, b0Var, 68);
    }

    @Override // w7.x
    @NotNull
    public final List<am.f> b(@NotNull List<? extends ProductSearchResult> list) {
        throw a0.a.p(list, "entities", "undefined");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        ProductSearchResult entity = (ProductSearchResult) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("undefined");
    }

    @Override // im.a
    @NotNull
    public final am.e d(ProductAggregations productAggregations) {
        return this.f17084a.d(productAggregations);
    }
}
