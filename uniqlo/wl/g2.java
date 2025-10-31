package wl;

import com.fastretailing.data.product.entity.DualDisplayOriginalPrice;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.Rating;
import com.fastretailing.data.product.entity.RecommendedResponseV1;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.q;

/* compiled from: RecommendedResponseV1MapperExtension.kt */
/* loaded from: classes2.dex */
public final class g2 {
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ed, code lost:
    
        if (r3 != null) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0012 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018f  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList a(@NotNull List list) {
        String str;
        String str2;
        float f10;
        boolean z10;
        String str3;
        String str4;
        List<ProductImage> main;
        ProductImage productImage;
        String url;
        ProductListImage listImages;
        List<ProductImage> list2;
        Iterator<T> it;
        String repColorDisplayCode;
        String str5;
        List<ProductColor> colors;
        String str6;
        List<ProductFlag> flags;
        Iterator it2;
        List<ProductSize> sizes;
        Iterator it3;
        Iterator it4;
        Rating rating;
        Float f11;
        Rating rating2;
        Integer num;
        List<ProductColor> colors2;
        boolean z11;
        SalesPriceSummary prices;
        Float f12;
        SalesPriceSummary prices2;
        String str7;
        List<ProductPld> plds;
        Iterator it5;
        Iterator it6;
        String str8;
        DualDisplayOriginalPrice dualDisplayOriginPrice;
        DualDisplayOriginalPrice dualDisplayOriginPrice2;
        Object obj;
        Boolean isFavorite;
        String str9;
        int a10;
        boolean z12;
        Object obj2;
        String code;
        List<ProductImage> main2;
        Object obj3;
        Float f13;
        boolean z13;
        boolean z14;
        boolean z15;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : list) {
            RecommendedResponseV1 recommendedResponseV1 = (RecommendedResponseV1) obj4;
            SalesPriceSummary prices3 = recommendedResponseV1.getPrices();
            if (prices3 != null) {
                f13 = Float.valueOf(prices3.getPrice());
            } else {
                f13 = null;
            }
            if (f13 != null) {
                String l1Id = recommendedResponseV1.getL1Id();
                if (l1Id != null && l1Id.length() != 0) {
                    z14 = false;
                } else {
                    z14 = true;
                }
                if (!z14) {
                    String productId = recommendedResponseV1.getProductId();
                    if (productId != null && productId.length() != 0) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if (!z15) {
                        z13 = true;
                        if (!z13) {
                            arrayList.add(obj4);
                        }
                    }
                }
            }
            z13 = false;
            if (!z13) {
            }
        }
        ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            RecommendedResponseV1 recommendedResponseV12 = (RecommendedResponseV1) it7.next();
            String productId2 = recommendedResponseV12.getProductId();
            if (productId2 == null) {
                str = "";
            } else {
                str = productId2;
            }
            String l1Id2 = recommendedResponseV12.getL1Id();
            if (l1Id2 == null) {
                str2 = "";
            } else {
                str2 = l1Id2;
            }
            String name = recommendedResponseV12.getName();
            SalesPriceSummary prices4 = recommendedResponseV12.getPrices();
            if (prices4 != null) {
                f10 = prices4.getPrice();
            } else {
                f10 = 0.0f;
            }
            float f14 = f10;
            SalesPriceSummary prices5 = recommendedResponseV12.getPrices();
            if (prices5 != null) {
                z10 = prices5.getDiscountFlag();
            } else {
                z10 = false;
            }
            SalesPriceSummary prices6 = recommendedResponseV12.getPrices();
            if (prices6 != null) {
                str3 = prices6.getCurrency();
            } else {
                str3 = null;
            }
            ProductListImage listImages2 = recommendedResponseV12.getListImages();
            if (listImages2 != null && (main2 = listImages2.getMain()) != null) {
                Iterator<T> it8 = main2.iterator();
                while (true) {
                    if (it8.hasNext()) {
                        obj3 = it8.next();
                        if (Intrinsics.a(((ProductImage) obj3).getColorDisplayCode(), recommendedResponseV12.getRepColorDisplayCode())) {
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
            ProductListImage listImages3 = recommendedResponseV12.getListImages();
            if (listImages3 != null && (main = listImages3.getMain()) != null && (productImage = (ProductImage) zr.z.v(main)) != null) {
                url = productImage.getUrl();
                str4 = url;
                listImages = recommendedResponseV12.getListImages();
                if (listImages == null) {
                }
                if (list2 == null) {
                }
                List<ProductImage> list3 = list2;
                ArrayList arrayList3 = new ArrayList(zr.q.i(list3));
                it = list3.iterator();
                while (it.hasNext()) {
                }
                String genderName = recommendedResponseV12.getGenderName();
                repColorDisplayCode = recommendedResponseV12.getRepColorDisplayCode();
                if (repColorDisplayCode != null) {
                }
                colors = recommendedResponseV12.getColors();
                if (colors != null) {
                }
                str6 = "";
                flags = recommendedResponseV12.getFlags();
                if (flags == null) {
                }
                ArrayList arrayList4 = new ArrayList();
                while (r3.hasNext()) {
                }
                ArrayList arrayList5 = new ArrayList(zr.q.i(arrayList4));
                it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                }
                sizes = recommendedResponseV12.getSizes();
                if (sizes == null) {
                }
                ArrayList arrayList6 = new ArrayList();
                it3 = sizes.iterator();
                while (it3.hasNext()) {
                }
                Iterator it9 = it7;
                ArrayList arrayList7 = new ArrayList(zr.q.i(arrayList6));
                it4 = arrayList6.iterator();
                while (it4.hasNext()) {
                }
                rating = recommendedResponseV12.getRating();
                if (rating != null) {
                }
                rating2 = recommendedResponseV12.getRating();
                if (rating2 != null) {
                }
                colors2 = recommendedResponseV12.getColors();
                if (colors2 != null) {
                }
                z11 = false;
                prices = recommendedResponseV12.getPrices();
                if (prices == null) {
                }
                f12 = null;
                prices2 = recommendedResponseV12.getPrices();
                if (prices2 == null) {
                }
                str7 = null;
                plds = recommendedResponseV12.getPlds();
                if (plds == null) {
                }
                ArrayList arrayList8 = new ArrayList();
                it5 = plds.iterator();
                while (it5.hasNext()) {
                }
                ArrayList arrayList9 = new ArrayList(zr.q.i(arrayList8));
                it6 = arrayList8.iterator();
                while (it6.hasNext()) {
                }
                arrayList2.add(new am.c(name, f14, z10, str3, str4, str, str2, "", arrayList3, genderName, str5, str6, arrayList5, arrayList7, f11, num, z11, null, f12, str7, null, arrayList9));
                it7 = it9;
            } else {
                str4 = null;
                listImages = recommendedResponseV12.getListImages();
                if (listImages == null) {
                    list2 = listImages.getChip();
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    list2 = zr.b0.f39229a;
                }
                List<ProductImage> list32 = list2;
                ArrayList arrayList32 = new ArrayList(zr.q.i(list32));
                it = list32.iterator();
                while (it.hasNext()) {
                    String url2 = ((ProductImage) it.next()).getUrl();
                    if (url2 == null) {
                        url2 = "";
                    }
                    arrayList32.add(url2);
                }
                String genderName2 = recommendedResponseV12.getGenderName();
                repColorDisplayCode = recommendedResponseV12.getRepColorDisplayCode();
                if (repColorDisplayCode != null) {
                    str5 = "";
                } else {
                    str5 = repColorDisplayCode;
                }
                colors = recommendedResponseV12.getColors();
                if (colors != null) {
                    Iterator<T> it10 = colors.iterator();
                    while (true) {
                        if (it10.hasNext()) {
                            obj2 = it10.next();
                            if (Intrinsics.a(((ProductColor) obj2).getDisplayCode(), recommendedResponseV12.getRepColorDisplayCode())) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    ProductColor productColor = (ProductColor) obj2;
                    if (productColor != null && (code = productColor.getCode()) != null) {
                        str6 = code;
                        flags = recommendedResponseV12.getFlags();
                        if (flags == null) {
                            flags = zr.b0.f39229a;
                        }
                        ArrayList arrayList42 = new ArrayList();
                        for (Object obj5 : flags) {
                            ProductFlag productFlag = (ProductFlag) obj5;
                            if (productFlag.getCode() != null && productFlag.getName() != null) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                arrayList42.add(obj5);
                            }
                        }
                        ArrayList arrayList52 = new ArrayList(zr.q.i(arrayList42));
                        it2 = arrayList42.iterator();
                        while (it2.hasNext()) {
                            ProductFlag productFlag2 = (ProductFlag) it2.next();
                            int id2 = productFlag2.getId();
                            String code2 = productFlag2.getCode();
                            String name2 = productFlag2.getName();
                            String type = productFlag2.getType();
                            if (productFlag2.getCode() != null) {
                                q.a aVar = sk.q.Companion;
                                String type2 = productFlag2.getType();
                                aVar.getClass();
                                a10 = q.a.b(type2);
                            } else {
                                q.a aVar2 = sk.q.Companion;
                                String code3 = productFlag2.getCode();
                                aVar2.getClass();
                                a10 = q.a.a(code3);
                            }
                            arrayList52.add(new xl.g0(id2, code2, name2, type, a10, productFlag2.getDescription(), productFlag2.getRepresentative(), 128));
                        }
                        sizes = recommendedResponseV12.getSizes();
                        if (sizes == null) {
                            sizes = zr.b0.f39229a;
                        }
                        ArrayList arrayList62 = new ArrayList();
                        it3 = sizes.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            Iterator it11 = it7;
                            Iterator it12 = it3;
                            if (Intrinsics.a(((ProductSize) next).getHidden(), Boolean.FALSE)) {
                                arrayList62.add(next);
                            }
                            it3 = it12;
                            it7 = it11;
                        }
                        Iterator it92 = it7;
                        ArrayList arrayList72 = new ArrayList(zr.q.i(arrayList62));
                        it4 = arrayList62.iterator();
                        while (it4.hasNext()) {
                            ProductSize productSize = (ProductSize) it4.next();
                            String code4 = productSize.getCode();
                            Iterator it13 = it4;
                            if (code4 == null) {
                                str9 = "";
                            } else {
                                str9 = code4;
                            }
                            String name3 = productSize.getName();
                            if (name3 == null) {
                                name3 = "";
                            }
                            arrayList72.add(new am.i(str9, name3));
                            it4 = it13;
                        }
                        rating = recommendedResponseV12.getRating();
                        if (rating != null) {
                            f11 = Float.valueOf((float) rating.getAverage());
                        } else {
                            f11 = null;
                        }
                        rating2 = recommendedResponseV12.getRating();
                        if (rating2 != null) {
                            num = Integer.valueOf(rating2.getCount());
                        } else {
                            num = null;
                        }
                        colors2 = recommendedResponseV12.getColors();
                        if (colors2 != null) {
                            Iterator it14 = colors2.iterator();
                            while (true) {
                                if (it14.hasNext()) {
                                    obj = it14.next();
                                    Iterator it15 = it14;
                                    if (Intrinsics.a(((ProductColor) obj).getDisplayCode(), recommendedResponseV12.getRepColorDisplayCode())) {
                                        break;
                                    }
                                    it14 = it15;
                                } else {
                                    obj = null;
                                    break;
                                }
                            }
                            ProductColor productColor2 = (ProductColor) obj;
                            if (productColor2 != null && (isFavorite = productColor2.isFavorite()) != null) {
                                z11 = isFavorite.booleanValue();
                                prices = recommendedResponseV12.getPrices();
                                if (prices == null && (dualDisplayOriginPrice2 = prices.getDualDisplayOriginPrice()) != null) {
                                    f12 = dualDisplayOriginPrice2.displayedPrice();
                                } else {
                                    f12 = null;
                                }
                                prices2 = recommendedResponseV12.getPrices();
                                if (prices2 == null && (dualDisplayOriginPrice = prices2.getDualDisplayOriginPrice()) != null) {
                                    str7 = dualDisplayOriginPrice.displayedCurrency();
                                } else {
                                    str7 = null;
                                }
                                plds = recommendedResponseV12.getPlds();
                                if (plds == null) {
                                    plds = zr.b0.f39229a;
                                }
                                ArrayList arrayList82 = new ArrayList();
                                it5 = plds.iterator();
                                while (it5.hasNext()) {
                                    Object next2 = it5.next();
                                    Iterator it16 = it5;
                                    if (Intrinsics.a(((ProductPld) next2).getHidden(), Boolean.FALSE)) {
                                        arrayList82.add(next2);
                                    }
                                    it5 = it16;
                                }
                                ArrayList arrayList92 = new ArrayList(zr.q.i(arrayList82));
                                it6 = arrayList82.iterator();
                                while (it6.hasNext()) {
                                    ProductPld productPld = (ProductPld) it6.next();
                                    String code5 = productPld.getCode();
                                    Iterator it17 = it6;
                                    if (code5 == null) {
                                        str8 = "";
                                    } else {
                                        str8 = code5;
                                    }
                                    String name4 = productPld.getName();
                                    if (name4 == null) {
                                        name4 = "";
                                    }
                                    arrayList92.add(new am.d(str8, name4));
                                    it6 = it17;
                                }
                                arrayList2.add(new am.c(name, f14, z10, str3, str4, str, str2, "", arrayList32, genderName2, str5, str6, arrayList52, arrayList72, f11, num, z11, null, f12, str7, null, arrayList92));
                                it7 = it92;
                            }
                        }
                        z11 = false;
                        prices = recommendedResponseV12.getPrices();
                        if (prices == null) {
                        }
                        f12 = null;
                        prices2 = recommendedResponseV12.getPrices();
                        if (prices2 == null) {
                        }
                        str7 = null;
                        plds = recommendedResponseV12.getPlds();
                        if (plds == null) {
                        }
                        ArrayList arrayList822 = new ArrayList();
                        it5 = plds.iterator();
                        while (it5.hasNext()) {
                        }
                        ArrayList arrayList922 = new ArrayList(zr.q.i(arrayList822));
                        it6 = arrayList822.iterator();
                        while (it6.hasNext()) {
                        }
                        arrayList2.add(new am.c(name, f14, z10, str3, str4, str, str2, "", arrayList32, genderName2, str5, str6, arrayList52, arrayList72, f11, num, z11, null, f12, str7, null, arrayList922));
                        it7 = it92;
                    }
                }
                str6 = "";
                flags = recommendedResponseV12.getFlags();
                if (flags == null) {
                }
                ArrayList arrayList422 = new ArrayList();
                while (r3.hasNext()) {
                }
                ArrayList arrayList522 = new ArrayList(zr.q.i(arrayList422));
                it2 = arrayList422.iterator();
                while (it2.hasNext()) {
                }
                sizes = recommendedResponseV12.getSizes();
                if (sizes == null) {
                }
                ArrayList arrayList622 = new ArrayList();
                it3 = sizes.iterator();
                while (it3.hasNext()) {
                }
                Iterator it922 = it7;
                ArrayList arrayList722 = new ArrayList(zr.q.i(arrayList622));
                it4 = arrayList622.iterator();
                while (it4.hasNext()) {
                }
                rating = recommendedResponseV12.getRating();
                if (rating != null) {
                }
                rating2 = recommendedResponseV12.getRating();
                if (rating2 != null) {
                }
                colors2 = recommendedResponseV12.getColors();
                if (colors2 != null) {
                }
                z11 = false;
                prices = recommendedResponseV12.getPrices();
                if (prices == null) {
                }
                f12 = null;
                prices2 = recommendedResponseV12.getPrices();
                if (prices2 == null) {
                }
                str7 = null;
                plds = recommendedResponseV12.getPlds();
                if (plds == null) {
                }
                ArrayList arrayList8222 = new ArrayList();
                it5 = plds.iterator();
                while (it5.hasNext()) {
                }
                ArrayList arrayList9222 = new ArrayList(zr.q.i(arrayList8222));
                it6 = arrayList8222.iterator();
                while (it6.hasNext()) {
                }
                arrayList2.add(new am.c(name, f14, z10, str3, str4, str, str2, "", arrayList32, genderName2, str5, str6, arrayList522, arrayList722, f11, num, z11, null, f12, str7, null, arrayList9222));
                it7 = it922;
            }
        }
        return arrayList2;
    }
}
