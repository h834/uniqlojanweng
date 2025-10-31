package im;

import am.e;
import com.fastretailing.data.product.entity.DualDisplayOriginalPrice;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductRating;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.search.entity.SearchProductAggregation;
import com.fastretailing.data.search.entity.SearchProductColor;
import com.fastretailing.data.search.entity.SearchProductItem;
import com.fastretailing.data.search.entity.SearchProductPriceRange;
import com.fastretailing.data.search.entity.SearchProductResult;
import com.fastretailing.data.search.entity.SearchProductTree;
import com.fastretailing.data.search.entity.SearchProductTreeCategory;
import com.fastretailing.data.search.entity.SearchProductTreeClass;
import com.fastretailing.data.search.entity.SearchProductTreeGender;
import com.fastretailing.data.search.entity.SearchProducts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.q;
import w7.x;
import xl.g0;
import zr.b0;
import zr.p;
import zr.q;
import zr.z;

/* compiled from: SearchProductMapperV1.kt */
/* loaded from: classes2.dex */
public final class f implements x<am.f, SearchProducts> {
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0434, code lost:
    
        if (r1 != null) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x04c7, code lost:
    
        if (r0 != null) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0663, code lost:
    
        if (r6 != null) goto L359;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x05d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x05f3 A[LOOP:21: B:346:0x05ed->B:348:0x05f3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0707 A[LOOP:24: B:401:0x0701->B:403:0x0707, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x045c  */
    @Override // w7.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final am.f a(SearchProducts searchProducts) {
        Integer num;
        SearchProductAggregation searchProductAggregation;
        List<ProductSize> list;
        String str;
        List<SearchProductColor> list2;
        List<ProductFlag> list3;
        List<SearchProductPriceRange> list4;
        boolean z10;
        ArrayList arrayList;
        List<SearchProductTreeGender> list5;
        List<SearchProductTreeClass> list6;
        List<SearchProductTreeCategory> list7;
        List<SearchProductItem> list8;
        String repColorDisplayCode;
        String str2;
        Float f10;
        boolean z11;
        String str3;
        String str4;
        List<ProductImage> main;
        ProductImage productImage;
        String url;
        ProductListImage listImages;
        List<ProductImage> list9;
        Iterator<T> it;
        String str5;
        List<ProductColor> colors;
        Iterator it2;
        List<ProductColor> colors2;
        String str6;
        String str7;
        ProductColor productColor;
        List<ProductFlag> flags;
        Iterator it3;
        List<ProductSize> sizes;
        Iterator it4;
        Iterator it5;
        ProductRating rating;
        Float f11;
        ProductRating rating2;
        Integer num2;
        List<ProductColor> colors3;
        List<ProductColor> colors4;
        Boolean bool;
        boolean z12;
        ProductColor productColor2;
        SalesPriceSummary prices;
        Float f12;
        SalesPriceSummary prices2;
        String str8;
        List<ProductPld> plds;
        Iterator it6;
        boolean z13;
        DualDisplayOriginalPrice dualDisplayOriginPrice;
        DualDisplayOriginalPrice dualDisplayOriginPrice2;
        Object obj;
        Iterator it7;
        ArrayList arrayList2;
        boolean z14;
        int a10;
        boolean z15;
        Object obj2;
        List<ProductImage> main2;
        Object obj3;
        ProductColor color;
        Float f13;
        boolean z16;
        SearchProductTree tree;
        SearchProductTree tree2;
        SearchProductTree tree3;
        boolean z17;
        boolean z18;
        String str9;
        String str10;
        String str11;
        String str12;
        boolean z19;
        SearchProducts entity = searchProducts;
        Intrinsics.checkNotNullParameter(entity, "entity");
        SearchProductResult result = entity.getResult();
        String str13 = null;
        if (result != null) {
            num = Integer.valueOf(result.getTotal());
        } else {
            num = null;
        }
        if (result != null) {
            searchProductAggregation = result.getAggregation();
        } else {
            searchProductAggregation = null;
        }
        if (searchProductAggregation != null) {
            list = searchProductAggregation.getSizes();
        } else {
            list = null;
        }
        if (list == null) {
            list = b0.f39229a;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it8 = list.iterator();
        while (true) {
            boolean z20 = true;
            if (!it8.hasNext()) {
                break;
            }
            Object next = it8.next();
            ProductSize productSize = (ProductSize) next;
            if (productSize.getCode() == null || Intrinsics.a(productSize.getHidden(), Boolean.TRUE)) {
                z20 = false;
            }
            if (z20) {
                arrayList3.add(next);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it9 = arrayList3.iterator();
        while (it9.hasNext()) {
            Object next2 = it9.next();
            String name = ((ProductSize) next2).getName();
            Object obj4 = linkedHashMap.get(name);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap.put(name, obj4);
            }
            ((List) obj4).add(next2);
        }
        ArrayList arrayList4 = new ArrayList(linkedHashMap.size());
        Iterator it10 = linkedHashMap.entrySet().iterator();
        while (true) {
            str = "";
            if (!it10.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it10.next();
            String str14 = (String) entry.getKey();
            List list10 = (List) entry.getValue();
            ArrayList arrayList5 = new ArrayList(q.i(list10));
            Iterator it11 = list10.iterator();
            while (it11.hasNext()) {
                String code = ((ProductSize) it11.next()).getCode();
                Intrinsics.c(code);
                arrayList5.add(code);
            }
            Set R = z.R(arrayList5);
            if (str14 != null) {
                str = str14;
            }
            arrayList4.add(new e.f(str, R));
        }
        if (searchProductAggregation != null) {
            list2 = searchProductAggregation.getColors();
        } else {
            list2 = null;
        }
        if (list2 == null) {
            list2 = b0.f39229a;
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : list2) {
            if (((SearchProductColor) obj5).getFilterCode() != null) {
                z19 = true;
            } else {
                z19 = false;
            }
            if (z19) {
                arrayList6.add(obj5);
            }
        }
        ArrayList arrayList7 = new ArrayList(q.i(arrayList6));
        Iterator it12 = arrayList6.iterator();
        while (it12.hasNext()) {
            SearchProductColor searchProductColor = (SearchProductColor) it12.next();
            String filterCode = searchProductColor.getFilterCode();
            Intrinsics.c(filterCode);
            String name2 = searchProductColor.getName();
            if (name2 == null) {
                str9 = "";
            } else {
                str9 = name2;
            }
            String hexTextColor = searchProductColor.getHexTextColor();
            if (hexTextColor == null) {
                str10 = "";
            } else {
                str10 = hexTextColor;
            }
            String hexBackgroundColor = searchProductColor.getHexBackgroundColor();
            if (hexBackgroundColor == null) {
                str11 = "";
            } else {
                str11 = hexBackgroundColor;
            }
            String code2 = searchProductColor.getCode();
            if (code2 == null) {
                str12 = "";
            } else {
                str12 = code2;
            }
            arrayList7.add(new e.a(filterCode, str10, str11, str9, str12));
        }
        if (searchProductAggregation != null) {
            list3 = searchProductAggregation.getFlags();
        } else {
            list3 = null;
        }
        if (list3 == null) {
            list3 = b0.f39229a;
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj6 : list3) {
            if (((ProductFlag) obj6).getCode() != null) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (z18) {
                arrayList8.add(obj6);
            }
        }
        ArrayList arrayList9 = new ArrayList(q.i(arrayList8));
        Iterator it13 = arrayList8.iterator();
        while (it13.hasNext()) {
            ProductFlag productFlag = (ProductFlag) it13.next();
            String code3 = productFlag.getCode();
            Intrinsics.c(code3);
            String name3 = productFlag.getName();
            if (name3 == null) {
                name3 = "";
            }
            arrayList9.add(new e.b(code3, name3));
        }
        if (searchProductAggregation != null) {
            list4 = searchProductAggregation.getPriceRange();
        } else {
            list4 = null;
        }
        if (list4 == null) {
            list4 = b0.f39229a;
        }
        List<SearchProductPriceRange> list11 = list4;
        ArrayList arrayList10 = new ArrayList(q.i(list11));
        int i10 = 0;
        for (Object obj7 : list11) {
            int i11 = i10 + 1;
            if (i10 >= 0) {
                SearchProductPriceRange searchProductPriceRange = (SearchProductPriceRange) obj7;
                float from = searchProductPriceRange.getFrom();
                if (searchProductPriceRange.getTo() == 0.0f) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                arrayList10.add(new e.d(from, i10, z17));
                i10 = i11;
            } else {
                p.h();
                throw null;
            }
        }
        if (!arrayList10.isEmpty()) {
            Iterator it14 = arrayList10.iterator();
            while (it14.hasNext()) {
                if (((e.d) it14.next()).f1250c) {
                    z10 = true;
                    break;
                }
            }
        }
        z10 = false;
        if (z10) {
            arrayList = z.E(new e.d(Float.MAX_VALUE, arrayList10.size(), true), arrayList10);
        } else {
            arrayList = arrayList10;
        }
        if (searchProductAggregation != null && (tree3 = searchProductAggregation.getTree()) != null) {
            list5 = tree3.getGenders();
        } else {
            list5 = null;
        }
        if (list5 == null) {
            list5 = b0.f39229a;
        }
        List<SearchProductTreeGender> list12 = list5;
        ArrayList arrayList11 = new ArrayList(q.i(list12));
        for (SearchProductTreeGender searchProductTreeGender : list12) {
            int id2 = searchProductTreeGender.getId();
            String name4 = searchProductTreeGender.getName();
            if (name4 == null) {
                name4 = "";
            }
            arrayList11.add(new e.h(id2, name4));
        }
        if (searchProductAggregation != null && (tree2 = searchProductAggregation.getTree()) != null) {
            list6 = tree2.getClasses();
        } else {
            list6 = null;
        }
        if (list6 == null) {
            list6 = b0.f39229a;
        }
        List<SearchProductTreeClass> list13 = list6;
        ArrayList arrayList12 = new ArrayList(q.i(list13));
        for (SearchProductTreeClass searchProductTreeClass : list13) {
            int id3 = searchProductTreeClass.getId();
            String name5 = searchProductTreeClass.getName();
            if (name5 == null) {
                name5 = "";
            }
            arrayList12.add(new e.h(id3, name5));
        }
        if (searchProductAggregation != null && (tree = searchProductAggregation.getTree()) != null) {
            list7 = tree.getCategories();
        } else {
            list7 = null;
        }
        if (list7 == null) {
            list7 = b0.f39229a;
        }
        List<SearchProductTreeCategory> list14 = list7;
        ArrayList arrayList13 = new ArrayList(q.i(list14));
        for (SearchProductTreeCategory searchProductTreeCategory : list14) {
            int id4 = searchProductTreeCategory.getId();
            String name6 = searchProductTreeCategory.getName();
            if (name6 == null) {
                name6 = "";
            }
            arrayList13.add(new e.h(id4, name6));
        }
        am.e eVar = new am.e(null, null, arrayList4, arrayList7, arrayList, arrayList9, arrayList11, arrayList12, arrayList13);
        if (result != null) {
            list8 = result.getItems();
        } else {
            list8 = null;
        }
        if (list8 == null) {
            list8 = b0.f39229a;
        }
        ArrayList arrayList14 = new ArrayList();
        for (Object obj8 : list8) {
            SearchProductItem searchProductItem = (SearchProductItem) obj8;
            SalesPriceSummary prices3 = searchProductItem.getPrices();
            if (prices3 != null) {
                f13 = Float.valueOf(prices3.getPrice());
            } else {
                f13 = null;
            }
            if (f13 != null && searchProductItem.getL1Id() != null && searchProductItem.getProductId() != null) {
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                arrayList14.add(obj8);
            }
        }
        ArrayList arrayList15 = new ArrayList(q.i(arrayList14));
        Iterator it15 = arrayList14.iterator();
        while (it15.hasNext()) {
            SearchProductItem searchProductItem2 = (SearchProductItem) it15.next();
            ProductBaseSku repSku = searchProductItem2.getRepSku();
            if (repSku == null || (color = repSku.getColor()) == null || (repColorDisplayCode = color.getDisplayCode()) == null) {
                repColorDisplayCode = searchProductItem2.getRepColorDisplayCode();
            }
            String productId = searchProductItem2.getProductId();
            Intrinsics.c(productId);
            String l1Id = searchProductItem2.getL1Id();
            Intrinsics.c(l1Id);
            ProductBaseSku repSku2 = searchProductItem2.getRepSku();
            if (repSku2 != null) {
                str2 = repSku2.getL2Id();
            } else {
                str2 = str13;
            }
            String name7 = searchProductItem2.getName();
            SalesPriceSummary prices4 = searchProductItem2.getPrices();
            if (prices4 != null) {
                f10 = Float.valueOf(prices4.getPrice());
            } else {
                f10 = str13;
            }
            Intrinsics.c(f10);
            float floatValue = f10.floatValue();
            SalesPriceSummary prices5 = searchProductItem2.getPrices();
            if (prices5 != null) {
                z11 = prices5.getDiscountFlag();
            } else {
                z11 = false;
            }
            SalesPriceSummary prices6 = searchProductItem2.getPrices();
            if (prices6 != null) {
                str3 = prices6.getCurrency();
            } else {
                str3 = str13;
            }
            ProductListImage listImages2 = searchProductItem2.getListImages();
            if (listImages2 != null && (main2 = listImages2.getMain()) != null) {
                Iterator<T> it16 = main2.iterator();
                while (true) {
                    if (it16.hasNext()) {
                        obj3 = it16.next();
                        if (Intrinsics.a(((ProductImage) obj3).getColorDisplayCode(), repColorDisplayCode)) {
                            break;
                        }
                    } else {
                        obj3 = null;
                        break;
                    }
                }
                ProductImage productImage2 = (ProductImage) obj3;
                if (productImage2 != null) {
                    url = productImage2.getUrl();
                }
            }
            ProductListImage listImages3 = searchProductItem2.getListImages();
            if (listImages3 != null && (main = listImages3.getMain()) != null && (productImage = (ProductImage) z.v(main)) != null) {
                url = productImage.getUrl();
                str4 = url;
                listImages = searchProductItem2.getListImages();
                if (listImages == null) {
                }
                if (list9 == null) {
                }
                List<ProductImage> list15 = list9;
                ArrayList arrayList16 = new ArrayList(q.i(list15));
                it = list15.iterator();
                while (it.hasNext()) {
                }
                String genderName = searchProductItem2.getGenderName();
                if (repColorDisplayCode != null) {
                }
                colors = searchProductItem2.getColors();
                if (colors == null) {
                }
                colors2 = searchProductItem2.getColors();
                if (colors2 == null) {
                }
                str6 = null;
                if (str6 == null) {
                }
                str7 = str6;
                flags = searchProductItem2.getFlags();
                if (flags == null) {
                }
                ArrayList arrayList17 = new ArrayList();
                while (r0.hasNext()) {
                }
                ArrayList arrayList18 = new ArrayList(q.i(arrayList17));
                it3 = arrayList17.iterator();
                while (it3.hasNext()) {
                }
                sizes = searchProductItem2.getSizes();
                if (sizes == null) {
                }
                ArrayList arrayList19 = new ArrayList();
                it4 = sizes.iterator();
                while (it4.hasNext()) {
                }
                String str15 = str;
                ArrayList arrayList20 = arrayList16;
                ArrayList arrayList21 = new ArrayList(q.i(arrayList19));
                it5 = arrayList19.iterator();
                while (it5.hasNext()) {
                }
                rating = searchProductItem2.getRating();
                if (rating != null) {
                }
                rating2 = searchProductItem2.getRating();
                if (rating2 != null) {
                }
                colors3 = searchProductItem2.getColors();
                if (colors3 != null) {
                }
                colors4 = searchProductItem2.getColors();
                if (colors4 == null) {
                }
                bool = null;
                if (bool == null) {
                }
                z12 = bool.booleanValue();
                String priceGroupSequence = searchProductItem2.getPriceGroupSequence();
                prices = searchProductItem2.getPrices();
                if (prices == null) {
                }
                f12 = null;
                prices2 = searchProductItem2.getPrices();
                if (prices2 == null) {
                }
                str8 = null;
                plds = searchProductItem2.getPlds();
                if (plds == null) {
                }
                ArrayList arrayList22 = new ArrayList();
                while (r3.hasNext()) {
                }
                ArrayList arrayList23 = new ArrayList(q.i(arrayList22));
                it6 = arrayList22.iterator();
                while (it6.hasNext()) {
                }
                arrayList15.add(new am.c(name7, floatValue, z11, str3, str4, productId, l1Id, str2, arrayList20, genderName, str5, str7, arrayList18, arrayList21, f11, num2, z12, priceGroupSequence, f12, str8, Boolean.FALSE, arrayList23));
                it15 = it2;
                str = str15;
                str13 = null;
            } else {
                str4 = null;
                listImages = searchProductItem2.getListImages();
                if (listImages == null) {
                    list9 = listImages.getChip();
                } else {
                    list9 = null;
                }
                if (list9 == null) {
                    list9 = b0.f39229a;
                }
                List<ProductImage> list152 = list9;
                ArrayList arrayList162 = new ArrayList(q.i(list152));
                it = list152.iterator();
                while (it.hasNext()) {
                    String url2 = ((ProductImage) it.next()).getUrl();
                    if (url2 == null) {
                        url2 = str;
                    }
                    arrayList162.add(url2);
                }
                String genderName2 = searchProductItem2.getGenderName();
                if (repColorDisplayCode != null) {
                    str5 = str;
                } else {
                    str5 = repColorDisplayCode;
                }
                colors = searchProductItem2.getColors();
                if (colors == null) {
                    Iterator<T> it17 = colors.iterator();
                    while (true) {
                        if (it17.hasNext()) {
                            obj2 = it17.next();
                            it2 = it15;
                            if (Intrinsics.a(((ProductColor) obj2).getDisplayCode(), repColorDisplayCode)) {
                                break;
                            }
                            it15 = it2;
                        } else {
                            it2 = it15;
                            obj2 = null;
                            break;
                        }
                    }
                    ProductColor productColor3 = (ProductColor) obj2;
                    if (productColor3 != null) {
                        str6 = productColor3.getCode();
                    }
                } else {
                    it2 = it15;
                }
                colors2 = searchProductItem2.getColors();
                if (colors2 == null && (productColor = (ProductColor) z.t(colors2)) != null) {
                    str6 = productColor.getCode();
                } else {
                    str6 = null;
                }
                if (str6 == null) {
                    str7 = str;
                    flags = searchProductItem2.getFlags();
                    if (flags == null) {
                        flags = b0.f39229a;
                    }
                    ArrayList arrayList172 = new ArrayList();
                    for (Object obj9 : flags) {
                        ProductFlag productFlag2 = (ProductFlag) obj9;
                        if (productFlag2.getCode() != null && productFlag2.getName() != null) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            arrayList172.add(obj9);
                        }
                    }
                    ArrayList arrayList182 = new ArrayList(q.i(arrayList172));
                    it3 = arrayList172.iterator();
                    while (it3.hasNext()) {
                        ProductFlag productFlag3 = (ProductFlag) it3.next();
                        Iterator it18 = it3;
                        int id5 = productFlag3.getId();
                        String code4 = productFlag3.getCode();
                        Intrinsics.c(code4);
                        String name8 = productFlag3.getName();
                        Intrinsics.c(name8);
                        String type = productFlag3.getType();
                        if (productFlag3.getFlagColor() == null) {
                            q.a aVar = sk.q.Companion;
                            String type2 = productFlag3.getType();
                            aVar.getClass();
                            a10 = q.a.b(type2);
                        } else {
                            q.a aVar2 = sk.q.Companion;
                            String flagColor = productFlag3.getFlagColor();
                            aVar2.getClass();
                            a10 = q.a.a(flagColor);
                        }
                        arrayList182.add(new g0(id5, code4, name8, type, a10, productFlag3.getDescription(), productFlag3.getRepresentative(), 128));
                        it3 = it18;
                    }
                    sizes = searchProductItem2.getSizes();
                    if (sizes == null) {
                        sizes = b0.f39229a;
                    }
                    ArrayList arrayList192 = new ArrayList();
                    it4 = sizes.iterator();
                    while (it4.hasNext()) {
                        String str16 = str;
                        Object next3 = it4.next();
                        ProductSize productSize2 = (ProductSize) next3;
                        if (productSize2.getCode() != null && productSize2.getName() != null) {
                            it7 = it4;
                            Boolean hidden = productSize2.getHidden();
                            arrayList2 = arrayList162;
                            if (!Intrinsics.a(hidden, Boolean.TRUE)) {
                                z14 = true;
                                if (!z14) {
                                    arrayList192.add(next3);
                                }
                                arrayList162 = arrayList2;
                                it4 = it7;
                                str = str16;
                            }
                        } else {
                            it7 = it4;
                            arrayList2 = arrayList162;
                        }
                        z14 = false;
                        if (!z14) {
                        }
                        arrayList162 = arrayList2;
                        it4 = it7;
                        str = str16;
                    }
                    String str152 = str;
                    ArrayList arrayList202 = arrayList162;
                    ArrayList arrayList212 = new ArrayList(zr.q.i(arrayList192));
                    it5 = arrayList192.iterator();
                    while (it5.hasNext()) {
                        ProductSize productSize3 = (ProductSize) it5.next();
                        Iterator it19 = it5;
                        String code5 = productSize3.getCode();
                        Intrinsics.c(code5);
                        String name9 = productSize3.getName();
                        Intrinsics.c(name9);
                        arrayList212.add(new am.i(code5, name9));
                        it5 = it19;
                    }
                    rating = searchProductItem2.getRating();
                    if (rating != null) {
                        f11 = Float.valueOf(rating.getAverage());
                    } else {
                        f11 = null;
                    }
                    rating2 = searchProductItem2.getRating();
                    if (rating2 != null) {
                        num2 = rating2.getCount();
                    } else {
                        num2 = null;
                    }
                    colors3 = searchProductItem2.getColors();
                    if (colors3 != null) {
                        Iterator<T> it20 = colors3.iterator();
                        while (true) {
                            if (it20.hasNext()) {
                                obj = it20.next();
                                if (Intrinsics.a(((ProductColor) obj).getDisplayCode(), repColorDisplayCode)) {
                                    break;
                                }
                            } else {
                                obj = null;
                                break;
                            }
                        }
                        ProductColor productColor4 = (ProductColor) obj;
                        if (productColor4 != null) {
                            bool = productColor4.isFavorite();
                        }
                    }
                    colors4 = searchProductItem2.getColors();
                    if (colors4 == null && (productColor2 = (ProductColor) z.t(colors4)) != null) {
                        bool = productColor2.isFavorite();
                    } else {
                        bool = null;
                    }
                    if (bool == null) {
                        z12 = false;
                        String priceGroupSequence2 = searchProductItem2.getPriceGroupSequence();
                        prices = searchProductItem2.getPrices();
                        if (prices == null && (dualDisplayOriginPrice2 = prices.getDualDisplayOriginPrice()) != null) {
                            f12 = dualDisplayOriginPrice2.displayedPrice();
                        } else {
                            f12 = null;
                        }
                        prices2 = searchProductItem2.getPrices();
                        if (prices2 == null && (dualDisplayOriginPrice = prices2.getDualDisplayOriginPrice()) != null) {
                            str8 = dualDisplayOriginPrice.displayedCurrency();
                        } else {
                            str8 = null;
                        }
                        plds = searchProductItem2.getPlds();
                        if (plds == null) {
                            plds = b0.f39229a;
                        }
                        ArrayList arrayList222 = new ArrayList();
                        for (Object obj10 : plds) {
                            ProductPld productPld = (ProductPld) obj10;
                            if (productPld.getCode() != null && productPld.getName() != null && !Intrinsics.a(productPld.getHidden(), Boolean.TRUE)) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                arrayList222.add(obj10);
                            }
                        }
                        ArrayList arrayList232 = new ArrayList(zr.q.i(arrayList222));
                        it6 = arrayList222.iterator();
                        while (it6.hasNext()) {
                            ProductPld productPld2 = (ProductPld) it6.next();
                            String code6 = productPld2.getCode();
                            Intrinsics.c(code6);
                            String name10 = productPld2.getName();
                            Intrinsics.c(name10);
                            arrayList232.add(new am.d(code6, name10));
                        }
                        arrayList15.add(new am.c(name7, floatValue, z11, str3, str4, productId, l1Id, str2, arrayList202, genderName2, str5, str7, arrayList182, arrayList212, f11, num2, z12, priceGroupSequence2, f12, str8, Boolean.FALSE, arrayList232));
                        it15 = it2;
                        str = str152;
                        str13 = null;
                    }
                    z12 = bool.booleanValue();
                    String priceGroupSequence22 = searchProductItem2.getPriceGroupSequence();
                    prices = searchProductItem2.getPrices();
                    if (prices == null) {
                    }
                    f12 = null;
                    prices2 = searchProductItem2.getPrices();
                    if (prices2 == null) {
                    }
                    str8 = null;
                    plds = searchProductItem2.getPlds();
                    if (plds == null) {
                    }
                    ArrayList arrayList2222 = new ArrayList();
                    while (r3.hasNext()) {
                    }
                    ArrayList arrayList2322 = new ArrayList(zr.q.i(arrayList2222));
                    it6 = arrayList2222.iterator();
                    while (it6.hasNext()) {
                    }
                    arrayList15.add(new am.c(name7, floatValue, z11, str3, str4, productId, l1Id, str2, arrayList202, genderName2, str5, str7, arrayList182, arrayList212, f11, num2, z12, priceGroupSequence22, f12, str8, Boolean.FALSE, arrayList2322));
                    it15 = it2;
                    str = str152;
                    str13 = null;
                }
                str7 = str6;
                flags = searchProductItem2.getFlags();
                if (flags == null) {
                }
                ArrayList arrayList1722 = new ArrayList();
                while (r0.hasNext()) {
                }
                ArrayList arrayList1822 = new ArrayList(zr.q.i(arrayList1722));
                it3 = arrayList1722.iterator();
                while (it3.hasNext()) {
                }
                sizes = searchProductItem2.getSizes();
                if (sizes == null) {
                }
                ArrayList arrayList1922 = new ArrayList();
                it4 = sizes.iterator();
                while (it4.hasNext()) {
                }
                String str1522 = str;
                ArrayList arrayList2022 = arrayList162;
                ArrayList arrayList2122 = new ArrayList(zr.q.i(arrayList1922));
                it5 = arrayList1922.iterator();
                while (it5.hasNext()) {
                }
                rating = searchProductItem2.getRating();
                if (rating != null) {
                }
                rating2 = searchProductItem2.getRating();
                if (rating2 != null) {
                }
                colors3 = searchProductItem2.getColors();
                if (colors3 != null) {
                }
                colors4 = searchProductItem2.getColors();
                if (colors4 == null) {
                }
                bool = null;
                if (bool == null) {
                }
                z12 = bool.booleanValue();
                String priceGroupSequence222 = searchProductItem2.getPriceGroupSequence();
                prices = searchProductItem2.getPrices();
                if (prices == null) {
                }
                f12 = null;
                prices2 = searchProductItem2.getPrices();
                if (prices2 == null) {
                }
                str8 = null;
                plds = searchProductItem2.getPlds();
                if (plds == null) {
                }
                ArrayList arrayList22222 = new ArrayList();
                while (r3.hasNext()) {
                }
                ArrayList arrayList23222 = new ArrayList(zr.q.i(arrayList22222));
                it6 = arrayList22222.iterator();
                while (it6.hasNext()) {
                }
                arrayList15.add(new am.c(name7, floatValue, z11, str3, str4, productId, l1Id, str2, arrayList2022, genderName2, str5, str7, arrayList1822, arrayList2122, f11, num2, z12, priceGroupSequence222, f12, str8, Boolean.FALSE, arrayList23222));
                it15 = it2;
                str = str1522;
                str13 = null;
            }
        }
        return new am.f(arrayList15, num, (String) null, eVar, (List) null, (List) null, 116);
    }

    @Override // w7.x
    @NotNull
    public final List<am.f> b(@NotNull List<? extends SearchProducts> list) {
        throw a0.a.p(list, "entities", "undefined");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        SearchProducts entity = (SearchProducts) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("undefined");
    }
}
