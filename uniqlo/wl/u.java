package wl;

import com.fastretailing.data.product.entity.CollectionModelProduct;
import com.fastretailing.data.product.entity.DualDisplayOriginalPrice;
import com.fastretailing.data.product.entity.FeatureImage;
import com.fastretailing.data.product.entity.LimitedPurchase;
import com.fastretailing.data.product.entity.Model;
import com.fastretailing.data.product.entity.ModelProduct;
import com.fastretailing.data.product.entity.ModelSize;
import com.fastretailing.data.product.entity.NextModelProduct;
import com.fastretailing.data.product.entity.PriceCurrency;
import com.fastretailing.data.product.entity.ProductAlteration;
import com.fastretailing.data.product.entity.ProductAlterationMethod;
import com.fastretailing.data.product.entity.ProductAlterationPrice;
import com.fastretailing.data.product.entity.ProductAlterationRebateInfo;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductColorSpa;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductImageSpa;
import com.fastretailing.data.product.entity.ProductKingPromotion;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductListImageSpa;
import com.fastretailing.data.product.entity.ProductMaterial;
import com.fastretailing.data.product.entity.ProductMultiBuy;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductRateCount;
import com.fastretailing.data.product.entity.ProductRating;
import com.fastretailing.data.product.entity.ProductRepresentative;
import com.fastretailing.data.product.entity.ProductSalesPrice;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductSubImage;
import com.fastretailing.data.product.entity.ProductTag;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.SimilarProductColor;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import com.uniqlo.sg.catalogue.R;
import gk.s;
import io.objectbox.relation.ToMany;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.q;

/* compiled from: ProductMapperV2.kt */
/* loaded from: classes2.dex */
public final class u implements w7.x<xl.y, ProductCache> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final an.a0 f34791a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final gk.t f34792b;

    public u(@NotNull an.a0 featureFlagsConfiguration, @NotNull gk.t resourceProvider) {
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.f34791a = featureFlagsConfiguration;
        this.f34792b = resourceProvider;
    }

    public static String d(String str, List list) {
        Object obj;
        String name;
        String i10;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (Intrinsics.a(((ProductSize) obj).getCode(), str)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            ProductSize productSize = (ProductSize) obj;
            if (productSize != null && (name = productSize.getName()) != null && (i10 = lj.o0.i(name)) != null) {
                return i10;
            }
        }
        return "-";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01cf A[LOOP:5: B:109:0x01c9->B:111:0x01cf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0296 A[LOOP:8: B:147:0x0290->B:149:0x0296, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x081a  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0a8f  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0aec  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0b29  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0ae4  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0a3c  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0b3a  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010c A[EDGE_INSN: B:61:0x010c->B:62:0x010c BREAK  A[LOOP:2: B:44:0x00b1->B:56:0x00fb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0198  */
    /* JADX WARN: Type inference failed for: r4v0, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v54, types: [java.util.ArrayList] */
    @Override // w7.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xl.y a(ProductCache productCache) {
        boolean z10;
        xl.y0 y0Var;
        ProductListImage r10;
        List<ProductImage> list;
        int a10;
        LinkedHashMap linkedHashMap;
        Iterator it;
        boolean hasNext;
        an.a0 a0Var;
        String str;
        List<ProductSubImage> Q;
        ProductListImage r11;
        List<ProductImage> list2;
        int a11;
        Iterator it2;
        ProductListImage r12;
        List<FeatureImage> list3;
        Iterator it3;
        Iterable iterable;
        String s10;
        String str2;
        String h;
        String str3;
        ProductMaterial t7;
        String str4;
        ToMany<ProductColorCache> toMany;
        ArrayList arrayList;
        ?? r42;
        ProductBaseSku H;
        String str5;
        List<ProductSize> P;
        List list4;
        String str6;
        String str7;
        ArrayList arrayList2;
        ProductRating E;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        xl.u0 u0Var;
        ProductMaterial t10;
        String str8;
        List<ProductFlag> k10;
        ArrayList arrayList3;
        List<ProductPld> x10;
        ArrayList arrayList4;
        Map<String, ProductAlteration> c10;
        ArrayList arrayList5;
        ProductCache productCache2;
        String str9;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList6;
        ArrayList arrayList7;
        String str10;
        xl.y0 y0Var2;
        LinkedHashMap linkedHashMap3;
        Map map;
        SalesPriceSummary z11;
        Float f10;
        SalesPriceSummary z12;
        String str11;
        SalesPriceSummary z13;
        Float f11;
        SalesPriceSummary z14;
        String str12;
        ProductMultiBuy u;
        xl.o0 o0Var;
        ProductKingPromotion n10;
        xl.n0 n0Var;
        List<NextModelProduct> w10;
        ArrayList arrayList8;
        List list5;
        List<CollectionModelProduct> g4;
        ArrayList arrayList9;
        List list6;
        List<com.fastretailing.data.product.entity.local.n> M;
        Map map2;
        Float f12;
        String str13;
        List list7;
        ArrayList arrayList10;
        ProductCache productCache3;
        xl.h1 h1Var;
        String str14;
        ProductBaseSku H2;
        String str15;
        List<ProductSize> P2;
        ArrayList arrayList11;
        List<ProductFlag> k11;
        ArrayList arrayList12;
        List<com.fastretailing.data.product.entity.local.m> S;
        ArrayList arrayList13;
        ProductListImage r13;
        List<ProductImage> main;
        Object obj;
        Boolean bool;
        String str16;
        String str17;
        String str18;
        List<SimilarProductColor> list8;
        List list9;
        Iterator it4;
        ArrayList arrayList14;
        String str19;
        List<ProductSize> list10;
        Float f13;
        String str20;
        ArrayList arrayList15;
        List<ProductFlag> list11;
        Map map3;
        String str21;
        ArrayList arrayList16;
        ArrayList arrayList17;
        ProductColorSpa color;
        String str22;
        ProductColorSpa color2;
        ProductColorSpa color3;
        DualDisplayOriginalPrice dualDisplayOriginPrice;
        DualDisplayOriginalPrice dualDisplayOriginPrice2;
        String str23;
        String str24;
        String str25;
        boolean z15;
        int i16;
        String str26;
        String str27;
        ProductCache productCache4;
        String str28;
        LinkedHashMap linkedHashMap4;
        Iterator it5;
        ArrayList arrayList18;
        String str29;
        xl.y0 y0Var3;
        LinkedHashMap linkedHashMap5;
        xl.w wVar;
        String str30;
        String str31;
        float f14;
        xl.x xVar;
        ProductColor color4;
        String str32;
        boolean z16;
        String str33;
        boolean z17;
        boolean z18;
        String str34;
        String str35;
        String str36;
        String str37;
        String str38;
        String str39;
        boolean z19;
        ProductSkuCache productSkuCache;
        String str40;
        ProductCache entity = productCache;
        String str41 = "entity";
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (System.currentTimeMillis() - entity.F() < 3600000) {
            z10 = true;
        } else {
            z10 = false;
        }
        String o10 = entity.o();
        ToMany<ProductSkuCache> toMany2 = entity.skus;
        if (toMany2 != null) {
            Iterator<ProductSkuCache> it6 = toMany2.iterator();
            while (true) {
                if (it6.hasNext()) {
                    productSkuCache = it6.next();
                    String i17 = productSkuCache.i();
                    ProductBaseSku H3 = entity.H();
                    if (H3 != null) {
                        str40 = H3.getL2Id();
                    } else {
                        str40 = null;
                    }
                    if (Intrinsics.a(i17, str40)) {
                        break;
                    }
                } else {
                    productSkuCache = null;
                    break;
                }
            }
            ProductSkuCache productSkuCache2 = productSkuCache;
            if (productSkuCache2 != null) {
                y0Var = h(productSkuCache2);
                r10 = entity.r();
                if (r10 == null) {
                    list = r10.getMain();
                } else {
                    list = null;
                }
                List<ProductSize> P3 = entity.P();
                if (list == null) {
                    list = zr.b0.f39229a;
                }
                ArrayList arrayList19 = new ArrayList();
                for (Object obj2 : list) {
                    ProductImage productImage = (ProductImage) obj2;
                    if (productImage.getColorDisplayCode() != null && productImage.getUrl() != null) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    if (z19) {
                        arrayList19.add(obj2);
                    }
                }
                a10 = zr.k0.a(zr.q.i(arrayList19));
                int i18 = 16;
                if (a10 < 16) {
                    a10 = 16;
                }
                linkedHashMap = new LinkedHashMap(a10);
                it = arrayList19.iterator();
                while (true) {
                    hasNext = it.hasNext();
                    a0Var = this.f34791a;
                    str = "";
                    if (hasNext) {
                        break;
                    }
                    ProductImage productImage2 = (ProductImage) it.next();
                    if (a0Var.P()) {
                        str37 = e(productImage2.getModel(), P3);
                    } else {
                        str37 = null;
                    }
                    String f15 = f(productImage2.getModel(), P3);
                    String colorDisplayCode = productImage2.getColorDisplayCode();
                    Intrinsics.c(colorDisplayCode);
                    String url = productImage2.getUrl();
                    if (url == null) {
                        str38 = "";
                    } else {
                        str38 = url;
                    }
                    String videoUrl = productImage2.getVideoUrl();
                    if (videoUrl == null) {
                        str39 = "";
                    } else {
                        str39 = videoUrl;
                    }
                    linkedHashMap.put(colorDisplayCode, new xl.l0(str38, str39, str37, f15, "", productImage2.getModel(), true));
                }
                Q = entity.Q();
                List<ProductSize> P4 = entity.P();
                if (Q == null) {
                    Q = zr.b0.f39229a;
                }
                List<ProductSubImage> list12 = Q;
                ArrayList arrayList20 = new ArrayList(zr.q.i(list12));
                for (ProductSubImage productSubImage : list12) {
                    if (a0Var.P()) {
                        str34 = e(productSubImage.getModel(), P4);
                    } else {
                        str34 = null;
                    }
                    String f16 = f(productSubImage.getModel(), P4);
                    String url2 = productSubImage.getUrl();
                    if (url2 == null) {
                        str35 = "";
                    } else {
                        str35 = url2;
                    }
                    String videoUrl2 = productSubImage.getVideoUrl();
                    if (videoUrl2 == null) {
                        str36 = "";
                    } else {
                        str36 = videoUrl2;
                    }
                    arrayList20.add(new xl.l0(str35, str36, str34, f16, "", productSubImage.getModel(), false));
                }
                r11 = entity.r();
                if (r11 == null) {
                    list2 = r11.getChip();
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    list2 = zr.b0.f39229a;
                }
                ArrayList arrayList21 = new ArrayList();
                for (Object obj3 : list2) {
                    ProductImage productImage3 = (ProductImage) obj3;
                    if (productImage3.getColorDisplayCode() != null && productImage3.getUrl() != null) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        arrayList21.add(obj3);
                    }
                }
                a11 = zr.k0.a(zr.q.i(arrayList21));
                if (a11 >= 16) {
                    i18 = a11;
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap(i18);
                it2 = arrayList21.iterator();
                while (it2.hasNext()) {
                    ProductImage productImage4 = (ProductImage) it2.next();
                    String colorDisplayCode2 = productImage4.getColorDisplayCode();
                    Intrinsics.c(colorDisplayCode2);
                    String url3 = productImage4.getUrl();
                    Intrinsics.c(url3);
                    linkedHashMap6.put(colorDisplayCode2, url3);
                }
                r12 = entity.r();
                if (r12 == null) {
                    list3 = r12.getFeatures();
                } else {
                    list3 = null;
                }
                if (list3 == null) {
                    list3 = zr.b0.f39229a;
                }
                ArrayList arrayList22 = new ArrayList();
                for (Object obj4 : list3) {
                    if (((FeatureImage) obj4).getUrl() != null) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        arrayList22.add(obj4);
                    }
                }
                ArrayList arrayList23 = new ArrayList(zr.q.i(arrayList22));
                it3 = arrayList22.iterator();
                while (it3.hasNext()) {
                    FeatureImage featureImage = (FeatureImage) it3.next();
                    String url4 = featureImage.getUrl();
                    Intrinsics.c(url4);
                    String text = featureImage.getText();
                    if (text == null) {
                        str33 = "";
                    } else {
                        str33 = text;
                    }
                    arrayList23.add(new xl.l0(url4, "", null, null, str33, null, false));
                }
                String v4 = entity.v();
                String l10 = entity.l();
                List<String> R = entity.R();
                String A = entity.A();
                s.a aVar = gk.s.Companion;
                String B = entity.B();
                aVar.getClass();
                gk.s a12 = s.a.a(B);
                iterable = entity.skus;
                if (iterable == null) {
                    iterable = zr.b0.f39229a;
                }
                Iterable<ProductSkuCache> iterable2 = iterable;
                ArrayList arrayList24 = new ArrayList(zr.q.i(iterable2));
                for (ProductSkuCache productSkuCache3 : iterable2) {
                    Intrinsics.c(productSkuCache3);
                    arrayList24.add(h(productSkuCache3));
                }
                String e10 = entity.e();
                String L = entity.L();
                s10 = entity.s();
                if (s10 != null) {
                    str2 = "";
                } else {
                    str2 = s10;
                }
                h = entity.h();
                if (h != null) {
                    str3 = "";
                } else {
                    str3 = h;
                }
                t7 = entity.t();
                if (t7 == null) {
                    str4 = t7.getComposition();
                } else {
                    str4 = null;
                }
                toMany = entity.colors;
                if (toMany == null) {
                    ArrayList arrayList25 = new ArrayList();
                    Iterator<ProductColorCache> it7 = toMany.iterator();
                    while (it7.hasNext()) {
                        ProductColorCache next = it7.next();
                        Iterator<ProductColorCache> it8 = it7;
                        ArrayList arrayList26 = arrayList24;
                        if (!Intrinsics.a(next.d(), Boolean.TRUE)) {
                            arrayList25.add(next);
                        }
                        arrayList24 = arrayList26;
                        it7 = it8;
                    }
                    arrayList = arrayList24;
                    r42 = new ArrayList(zr.q.i(arrayList25));
                    Iterator it9 = arrayList25.iterator();
                    while (it9.hasNext()) {
                        ProductColorCache productColorCache = (ProductColorCache) it9.next();
                        Intrinsics.c(productColorCache);
                        String a13 = productColorCache.a();
                        if (a13 == null) {
                            str32 = "";
                        } else {
                            str32 = a13;
                        }
                        String b9 = productColorCache.b();
                        String c11 = productColorCache.c();
                        String f17 = productColorCache.f();
                        Boolean i19 = productColorCache.i();
                        if (i19 != null) {
                            z16 = i19.booleanValue();
                        } else {
                            z16 = false;
                        }
                        r42.add(new xl.d0(productColorCache.d(), str32, b9, c11, f17, z16));
                    }
                } else {
                    arrayList = arrayList24;
                    r42 = zr.b0.f39229a;
                }
                H = entity.H();
                if (H == null && (color4 = H.getColor()) != null) {
                    str5 = color4.getDisplayCode();
                } else {
                    str5 = null;
                }
                P = entity.P();
                if (P == null) {
                    List<ProductSize> list13 = P;
                    ArrayList arrayList27 = new ArrayList(zr.q.i(list13));
                    Iterator it10 = list13.iterator();
                    List list14 = r42;
                    while (it10.hasNext()) {
                        ProductSize productSize = (ProductSize) it10.next();
                        arrayList27.add(new xl.w0(productSize.getCode(), productSize.getDisplayCode(), productSize.getName(), productSize.getHidden()));
                        it10 = it10;
                        str = str;
                        list14 = list14;
                        v4 = v4;
                    }
                    list4 = list14;
                    str6 = v4;
                    str7 = str;
                    arrayList2 = arrayList27;
                } else {
                    list4 = r42;
                    str6 = v4;
                    str7 = "";
                    arrayList2 = null;
                }
                String N = entity.N();
                String O = entity.O();
                E = entity.E();
                if (E != null) {
                    u0Var = null;
                } else {
                    ProductRateCount rateCount = E.getRateCount();
                    float average = E.getAverage();
                    Integer count = E.getCount();
                    if (count != null) {
                        i10 = count.intValue();
                    } else {
                        i10 = 0;
                    }
                    float fit = E.getFit();
                    if (rateCount != null) {
                        i11 = rateCount.getOne();
                    } else {
                        i11 = 0;
                    }
                    if (rateCount != null) {
                        i12 = rateCount.getTwo();
                    } else {
                        i12 = 0;
                    }
                    if (rateCount != null) {
                        i13 = rateCount.getThree();
                    } else {
                        i13 = 0;
                    }
                    if (rateCount != null) {
                        i14 = rateCount.getFour();
                    } else {
                        i14 = 0;
                    }
                    if (rateCount != null) {
                        i15 = rateCount.getFive();
                    } else {
                        i15 = 0;
                    }
                    u0Var = new xl.u0(average, i10, fit, i11, i12, i13, i14, i15);
                }
                t10 = entity.t();
                if (t10 == null) {
                    str8 = t10.getCareInstruction();
                } else {
                    str8 = null;
                }
                k10 = entity.k();
                if (k10 == null) {
                    List<ProductFlag> list15 = k10;
                    ArrayList arrayList28 = new ArrayList(zr.q.i(list15));
                    Iterator it11 = list15.iterator();
                    while (it11.hasNext()) {
                        arrayList28.add(g((ProductFlag) it11.next()));
                    }
                    arrayList3 = arrayList28;
                } else {
                    arrayList3 = null;
                }
                x10 = entity.x();
                if (x10 == null) {
                    List<ProductPld> list16 = x10;
                    ArrayList arrayList29 = new ArrayList(zr.q.i(list16));
                    for (Iterator it12 = list16.iterator(); it12.hasNext(); it12 = it12) {
                        ProductPld productPld = (ProductPld) it12.next();
                        arrayList29.add(new xl.s0(productPld.getCode(), productPld.getDisplayCode(), productPld.getName(), productPld.getHidden()));
                    }
                    arrayList4 = arrayList29;
                } else {
                    arrayList4 = null;
                }
                zr.b0 b0Var = zr.b0.f39229a;
                boolean I = entity.I();
                c10 = entity.c();
                if (c10 == null) {
                    linkedHashMap3 = new LinkedHashMap(zr.k0.a(c10.size()));
                    Iterator it13 = c10.entrySet().iterator();
                    while (it13.hasNext()) {
                        Map.Entry entry = (Map.Entry) it13.next();
                        Object key = entry.getKey();
                        ProductAlteration productAlteration = (ProductAlteration) entry.getValue();
                        String groupId = productAlteration.getGroupId();
                        if (groupId == null) {
                            str23 = str7;
                        } else {
                            str23 = groupId;
                        }
                        String positionName = productAlteration.getPositionName();
                        if (positionName == null) {
                            str24 = str7;
                        } else {
                            str24 = positionName;
                        }
                        String unit = productAlteration.getUnit();
                        if (unit == null) {
                            str25 = str7;
                        } else {
                            str25 = unit;
                        }
                        Boolean alterationRequired = productAlteration.getAlterationRequired();
                        if (alterationRequired != null) {
                            z15 = alterationRequired.booleanValue();
                        } else {
                            z15 = false;
                        }
                        List<ProductAlterationMethod> methods = productAlteration.getMethods();
                        if (methods == null) {
                            methods = zr.b0.f39229a;
                        }
                        Iterator it14 = it13;
                        ArrayList arrayList30 = arrayList4;
                        ArrayList arrayList31 = arrayList2;
                        DecimalFormat decimalFormat = new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.ENGLISH));
                        List<ProductAlterationMethod> list17 = methods;
                        ArrayList arrayList32 = new ArrayList(zr.q.i(list17));
                        Iterator it15 = list17.iterator();
                        while (it15.hasNext()) {
                            ProductAlterationMethod productAlterationMethod = (ProductAlterationMethod) it15.next();
                            Integer id2 = productAlterationMethod.getId();
                            if (id2 != null) {
                                i16 = id2.intValue();
                            } else {
                                i16 = 0;
                            }
                            String name = productAlterationMethod.getName();
                            if (name == null) {
                                str26 = str7;
                            } else {
                                str26 = name;
                            }
                            String plu = productAlterationMethod.getPlu();
                            if (plu == null) {
                                str27 = str7;
                            } else {
                                str27 = plu;
                            }
                            ProductAlterationPrice price = productAlterationMethod.getPrice();
                            if (price != null) {
                                it5 = it15;
                                PriceCurrency priceCurrency = price.getPriceCurrency();
                                if (priceCurrency != null) {
                                    str30 = priceCurrency.getCode();
                                } else {
                                    str30 = null;
                                }
                                arrayList18 = arrayList23;
                                if (str30 == null) {
                                    str31 = str7;
                                } else {
                                    str31 = str30;
                                }
                                Double value = price.getValue();
                                str29 = o10;
                                y0Var3 = y0Var;
                                if (value != null) {
                                    f14 = (float) value.doubleValue();
                                } else {
                                    f14 = 0.0f;
                                }
                                ProductAlterationRebateInfo rebateInfo = price.getRebateInfo();
                                if (rebateInfo != null) {
                                    linkedHashMap4 = linkedHashMap6;
                                    Double rebateThreshold = rebateInfo.getRebateThreshold();
                                    Intrinsics.c(rebateThreshold);
                                    productCache4 = entity;
                                    str28 = str41;
                                    float doubleValue = (float) rebateThreshold.doubleValue();
                                    Double priceWithRebate = rebateInfo.getPriceWithRebate();
                                    Intrinsics.c(priceWithRebate);
                                    linkedHashMap5 = linkedHashMap3;
                                    xVar = new xl.x(doubleValue, (float) priceWithRebate.doubleValue());
                                } else {
                                    productCache4 = entity;
                                    str28 = str41;
                                    linkedHashMap4 = linkedHashMap6;
                                    linkedHashMap5 = linkedHashMap3;
                                    xVar = null;
                                }
                                wVar = new xl.w(str31, f14, xVar);
                            } else {
                                productCache4 = entity;
                                str28 = str41;
                                linkedHashMap4 = linkedHashMap6;
                                it5 = it15;
                                arrayList18 = arrayList23;
                                str29 = o10;
                                y0Var3 = y0Var;
                                linkedHashMap5 = linkedHashMap3;
                                wVar = null;
                            }
                            List<Float> lengths = productAlterationMethod.getLengths();
                            if (lengths == null) {
                                lengths = zr.b0.f39229a;
                            }
                            List<Float> list18 = lengths;
                            ArrayList arrayList33 = new ArrayList(zr.q.i(list18));
                            Iterator it16 = list18.iterator();
                            while (it16.hasNext()) {
                                arrayList33.add(decimalFormat.format(Float.valueOf(((Number) it16.next()).floatValue())));
                            }
                            arrayList32.add(new xl.v(i16, str26, str27, wVar, arrayList33));
                            it15 = it5;
                            arrayList23 = arrayList18;
                            o10 = str29;
                            y0Var = y0Var3;
                            linkedHashMap6 = linkedHashMap4;
                            entity = productCache4;
                            str41 = str28;
                            linkedHashMap3 = linkedHashMap5;
                        }
                        LinkedHashMap linkedHashMap7 = linkedHashMap3;
                        linkedHashMap7.put(key, new xl.u(str23, str24, str25, z15, arrayList32));
                        linkedHashMap3 = linkedHashMap7;
                        it13 = it14;
                        arrayList4 = arrayList30;
                        arrayList2 = arrayList31;
                    }
                    arrayList5 = arrayList4;
                    productCache2 = entity;
                    str9 = str41;
                    linkedHashMap2 = linkedHashMap6;
                    arrayList6 = arrayList2;
                    arrayList7 = arrayList23;
                    str10 = o10;
                    y0Var2 = y0Var;
                } else {
                    arrayList5 = arrayList4;
                    productCache2 = entity;
                    str9 = "entity";
                    linkedHashMap2 = linkedHashMap6;
                    arrayList6 = arrayList2;
                    arrayList7 = arrayList23;
                    str10 = o10;
                    y0Var2 = y0Var;
                    linkedHashMap3 = null;
                }
                if (linkedHashMap3 != null) {
                    map = zr.l0.d();
                } else {
                    map = linkedHashMap3;
                }
                z11 = productCache2.z();
                if (z11 == null) {
                    f10 = Float.valueOf(z11.getPrice());
                } else {
                    f10 = null;
                }
                z12 = productCache2.z();
                if (z12 == null) {
                    str11 = z12.getCurrency();
                } else {
                    str11 = null;
                }
                z13 = productCache2.z();
                if (z13 == null && (dualDisplayOriginPrice2 = z13.getDualDisplayOriginPrice()) != null) {
                    f11 = dualDisplayOriginPrice2.displayedPrice();
                } else {
                    f11 = null;
                }
                z14 = productCache2.z();
                if (z14 == null && (dualDisplayOriginPrice = z14.getDualDisplayOriginPrice()) != null) {
                    str12 = dualDisplayOriginPrice.displayedCurrency();
                } else {
                    str12 = null;
                }
                u = productCache2.u();
                if (u == null) {
                    String promoId = u.getPromoId();
                    if (promoId == null) {
                        promoId = str7;
                    }
                    String listPageUrl = u.getListPageUrl();
                    if (listPageUrl == null) {
                        listPageUrl = str7;
                    }
                    String description = u.getDescription();
                    if (description == null) {
                        description = str7;
                    }
                    o0Var = new xl.o0(promoId, listPageUrl, description);
                } else {
                    o0Var = null;
                }
                n10 = productCache2.n();
                if (n10 == null) {
                    String promoId2 = n10.getPromoId();
                    if (promoId2 == null) {
                        promoId2 = str7;
                    }
                    String description2 = n10.getDescription();
                    if (description2 == null) {
                        description2 = str7;
                    }
                    n0Var = new xl.n0(promoId2, description2);
                } else {
                    n0Var = null;
                }
                String C = productCache2.C();
                boolean T = productCache2.T();
                w10 = productCache2.w();
                if (w10 == null) {
                    List<NextModelProduct> list19 = w10;
                    arrayList8 = new ArrayList(zr.q.i(list19));
                    for (NextModelProduct nextModelProduct : list19) {
                        String id3 = nextModelProduct.getId();
                        if (id3 == null) {
                            id3 = str7;
                        }
                        arrayList8.add(new xl.s(id3, nextModelProduct.getPriceGroup()));
                    }
                } else {
                    arrayList8 = null;
                }
                if (arrayList8 != null) {
                    list5 = zr.b0.f39229a;
                } else {
                    list5 = arrayList8;
                }
                g4 = productCache2.g();
                if (g4 == null) {
                    List<CollectionModelProduct> list20 = g4;
                    arrayList9 = new ArrayList(zr.q.i(list20));
                    for (CollectionModelProduct collectionModelProduct : list20) {
                        String id4 = collectionModelProduct.getId();
                        if (id4 == null) {
                            id4 = str7;
                        }
                        arrayList9.add(new xl.g(id4, collectionModelProduct.getPriceGroup()));
                    }
                } else {
                    arrayList9 = null;
                }
                if (arrayList9 != null) {
                    list6 = zr.b0.f39229a;
                } else {
                    list6 = arrayList9;
                }
                M = productCache2.M();
                if (M == null) {
                    as.b bVar = new as.b();
                    Iterator it17 = M.iterator();
                    while (it17.hasNext()) {
                        com.fastretailing.data.product.entity.local.n nVar = (com.fastretailing.data.product.entity.local.n) it17.next();
                        ProductRepresentative productRepresentative = nVar.f8148l;
                        if (productRepresentative != null && (color3 = productRepresentative.getColor()) != null) {
                            str16 = color3.getDisplayCode();
                        } else {
                            str16 = null;
                        }
                        ProductRepresentative productRepresentative2 = nVar.f8148l;
                        if (str16 != null) {
                            Map<String, ProductImageSpa> main2 = nVar.f8140c.getMain();
                            if (productRepresentative2 != null && (color2 = productRepresentative2.getColor()) != null) {
                                str22 = color2.getDisplayCode();
                            } else {
                                str22 = null;
                            }
                            ProductImageSpa productImageSpa = main2.get(str22);
                            if (productImageSpa != null) {
                                str17 = productImageSpa.getImage();
                                String str42 = nVar.h;
                                String str43 = nVar.f8146j;
                                String str44 = nVar.f8141d;
                                if (productRepresentative2 == null) {
                                    str18 = productRepresentative2.getL2Id();
                                } else {
                                    str18 = null;
                                }
                                ProductListImageSpa productListImageSpa = nVar.f8140c;
                                list8 = nVar.f8138a;
                                if (list8 == null) {
                                    List<SimilarProductColor> list21 = list8;
                                    it4 = it17;
                                    list9 = list6;
                                    ArrayList arrayList34 = new ArrayList(zr.q.i(list21));
                                    for (Iterator it18 = list21.iterator(); it18.hasNext(); it18 = it18) {
                                        SimilarProductColor similarProductColor = (SimilarProductColor) it18.next();
                                        arrayList34.add(new ProductColor(similarProductColor.getCode(), similarProductColor.getDisplayCode(), similarProductColor.getName(), similarProductColor.getFilterCode(), Boolean.valueOf(!similarProductColor.getDisplay().getShowFlag()), Boolean.FALSE, null, 64, null));
                                    }
                                    arrayList14 = arrayList34;
                                } else {
                                    list9 = list6;
                                    it4 = it17;
                                    arrayList14 = null;
                                }
                                if (productRepresentative2 == null && (color = productRepresentative2.getColor()) != null) {
                                    str19 = color.getDisplayCode();
                                } else {
                                    str19 = null;
                                }
                                String str45 = nVar.f8139b;
                                SalesPriceSummary salesPriceSummary = nVar.f8144g;
                                list10 = nVar.f8150n;
                                if (list10 == null) {
                                    ArrayList arrayList35 = new ArrayList();
                                    Iterator it19 = list10.iterator();
                                    while (it19.hasNext()) {
                                        String str46 = str11;
                                        Object next2 = it19.next();
                                        Iterator it20 = it19;
                                        Float f18 = f10;
                                        if (Intrinsics.a(((ProductSize) next2).getHidden(), Boolean.FALSE)) {
                                            arrayList35.add(next2);
                                        }
                                        it19 = it20;
                                        str11 = str46;
                                        f10 = f18;
                                    }
                                    f13 = f10;
                                    str20 = str11;
                                    arrayList15 = arrayList35;
                                } else {
                                    f13 = f10;
                                    str20 = str11;
                                    arrayList15 = null;
                                }
                                String str47 = nVar.f8142e;
                                String str48 = nVar.f8149m;
                                list11 = nVar.f8151o;
                                if (list11 == null) {
                                    List<ProductFlag> list22 = list11;
                                    map3 = map;
                                    ArrayList arrayList36 = new ArrayList(zr.q.i(list22));
                                    Iterator it21 = list22.iterator();
                                    while (it21.hasNext()) {
                                        ProductFlag productFlag = (ProductFlag) it21.next();
                                        Iterator it22 = it21;
                                        String str49 = str9;
                                        Intrinsics.checkNotNullParameter(productFlag, str49);
                                        int id5 = productFlag.getId();
                                        String code = productFlag.getCode();
                                        String name2 = productFlag.getName();
                                        String type = productFlag.getType();
                                        q.a aVar2 = sk.q.Companion;
                                        String flagColor = productFlag.getFlagColor();
                                        aVar2.getClass();
                                        arrayList36.add(new xl.g0(id5, code, name2, type, q.a.a(flagColor), productFlag.getDescription(), productFlag.getRepresentative(), productFlag.getNameWording()));
                                        arrayList20 = arrayList20;
                                        str9 = str49;
                                        it21 = it22;
                                    }
                                    str21 = str9;
                                    arrayList16 = arrayList20;
                                    arrayList17 = arrayList36;
                                } else {
                                    map3 = map;
                                    str21 = str9;
                                    arrayList16 = arrayList20;
                                    arrayList17 = null;
                                }
                                bVar.add(new xl.i1(str42, str43, str44, str18, str17, productListImageSpa, arrayList14, str19, str45, salesPriceSummary, arrayList15, str47, str48, arrayList17, nVar.f8153q));
                                it17 = it4;
                                list6 = list9;
                                str11 = str20;
                                arrayList20 = arrayList16;
                                f10 = f13;
                                str9 = str21;
                                map = map3;
                            }
                        }
                        str17 = null;
                        String str422 = nVar.h;
                        String str432 = nVar.f8146j;
                        String str442 = nVar.f8141d;
                        if (productRepresentative2 == null) {
                        }
                        ProductListImageSpa productListImageSpa2 = nVar.f8140c;
                        list8 = nVar.f8138a;
                        if (list8 == null) {
                        }
                        if (productRepresentative2 == null) {
                        }
                        str19 = null;
                        String str452 = nVar.f8139b;
                        SalesPriceSummary salesPriceSummary2 = nVar.f8144g;
                        list10 = nVar.f8150n;
                        if (list10 == null) {
                        }
                        String str472 = nVar.f8142e;
                        String str482 = nVar.f8149m;
                        list11 = nVar.f8151o;
                        if (list11 == null) {
                        }
                        bVar.add(new xl.i1(str422, str432, str442, str18, str17, productListImageSpa2, arrayList14, str19, str452, salesPriceSummary2, arrayList15, str472, str482, arrayList17, nVar.f8153q));
                        it17 = it4;
                        list6 = list9;
                        str11 = str20;
                        arrayList20 = arrayList16;
                        f10 = f13;
                        str9 = str21;
                        map = map3;
                    }
                    map2 = map;
                    f12 = f10;
                    str13 = str11;
                    list7 = list6;
                    String str50 = str9;
                    arrayList10 = arrayList20;
                    Unit unit2 = Unit.f21786a;
                    as.b a14 = zr.o.a(bVar);
                    ArrayList arrayList37 = new ArrayList();
                    productCache3 = productCache2;
                    ToMany<ProductSkuCache> toMany3 = productCache3.skus;
                    if (toMany3 != null) {
                        Iterator<ProductSkuCache> it23 = toMany3.iterator();
                        while (it23.hasNext()) {
                            ProductColor d5 = it23.next().d();
                            if (d5 != null) {
                                String code2 = d5.getCode();
                                String displayCode = d5.getDisplayCode();
                                String name3 = d5.getName();
                                String filterCode = d5.getFilterCode();
                                if (d5.getHidden() != null) {
                                    bool = Boolean.valueOf(!r5.booleanValue());
                                } else {
                                    bool = null;
                                }
                                arrayList37.add(new ProductColor(code2, displayCode, filterCode, name3, bool, Boolean.FALSE, null, 64, null));
                                Unit unit3 = Unit.f21786a;
                            }
                        }
                        Unit unit4 = Unit.f21786a;
                    }
                    if (productCache3.G() != null && (r13 = productCache3.r()) != null && (main = r13.getMain()) != null) {
                        Iterator it24 = main.iterator();
                        while (true) {
                            if (it24.hasNext()) {
                                obj = it24.next();
                                if (Intrinsics.a(((ProductImage) obj).getColorDisplayCode(), productCache3.G())) {
                                    break;
                                }
                            } else {
                                obj = null;
                                break;
                            }
                        }
                        ProductImage productImage5 = (ProductImage) obj;
                        if (productImage5 != null) {
                            str14 = productImage5.getUrl();
                            String A2 = productCache3.A();
                            H2 = productCache3.H();
                            if (H2 == null) {
                                str15 = H2.getL2Id();
                            } else {
                                str15 = null;
                            }
                            String o11 = productCache3.o();
                            ProductListImage r14 = productCache3.r();
                            String G = productCache3.G();
                            String l11 = productCache3.l();
                            SalesPriceSummary z20 = productCache3.z();
                            P2 = productCache3.P();
                            if (P2 == null) {
                                ArrayList arrayList38 = new ArrayList();
                                for (Object obj5 : P2) {
                                    if (Intrinsics.a(((ProductSize) obj5).getHidden(), Boolean.FALSE)) {
                                        arrayList38.add(obj5);
                                    }
                                }
                                arrayList11 = arrayList38;
                            } else {
                                arrayList11 = null;
                            }
                            String v10 = productCache3.v();
                            k11 = productCache3.k();
                            if (k11 == null) {
                                List<ProductFlag> list23 = k11;
                                ArrayList arrayList39 = new ArrayList(zr.q.i(list23));
                                for (ProductFlag productFlag2 : list23) {
                                    Intrinsics.checkNotNullParameter(productFlag2, str50);
                                    int id6 = productFlag2.getId();
                                    String code3 = productFlag2.getCode();
                                    String name4 = productFlag2.getName();
                                    String type2 = productFlag2.getType();
                                    q.a aVar3 = sk.q.Companion;
                                    String flagColor2 = productFlag2.getFlagColor();
                                    aVar3.getClass();
                                    arrayList39.add(new xl.g0(id6, code3, name4, type2, q.a.a(flagColor2), productFlag2.getDescription(), productFlag2.getRepresentative(), productFlag2.getNameWording()));
                                }
                                arrayList12 = arrayList39;
                            } else {
                                arrayList12 = null;
                            }
                            S = productCache3.S();
                            if (S == null) {
                                List<com.fastretailing.data.product.entity.local.m> list24 = S;
                                ArrayList arrayList40 = new ArrayList(zr.q.i(list24));
                                for (com.fastretailing.data.product.entity.local.m mVar : list24) {
                                    arrayList40.add(new ProductTag(mVar.f8133a, mVar.f8134b, mVar.f8135c, mVar.f8136d, mVar.f8137e));
                                }
                                arrayList13 = arrayList40;
                            } else {
                                arrayList13 = null;
                            }
                            h1Var = new xl.h1(new xl.t1(A2, str15, o11, str14, r14, arrayList37, G, l11, z20, arrayList11, v10, arrayList12, arrayList13), a14);
                        }
                    }
                    str14 = null;
                    String A22 = productCache3.A();
                    H2 = productCache3.H();
                    if (H2 == null) {
                    }
                    String o112 = productCache3.o();
                    ProductListImage r142 = productCache3.r();
                    String G2 = productCache3.G();
                    String l112 = productCache3.l();
                    SalesPriceSummary z202 = productCache3.z();
                    P2 = productCache3.P();
                    if (P2 == null) {
                    }
                    String v102 = productCache3.v();
                    k11 = productCache3.k();
                    if (k11 == null) {
                    }
                    S = productCache3.S();
                    if (S == null) {
                    }
                    h1Var = new xl.h1(new xl.t1(A22, str15, o112, str14, r142, arrayList37, G2, l112, z202, arrayList11, v102, arrayList12, arrayList13), a14);
                } else {
                    map2 = map;
                    f12 = f10;
                    str13 = str11;
                    list7 = list6;
                    arrayList10 = arrayList20;
                    productCache3 = productCache2;
                    h1Var = null;
                }
                return new xl.y(z10, str10, y0Var2, linkedHashMap, arrayList10, linkedHashMap2, arrayList7, str6, l10, R, A, a12, arrayList, e10, L, str2, str3, str4, list4, str5, arrayList6, N, O, arrayList5, u0Var, arrayList3, str8, b0Var, I, map2, f12, str13, f11, str12, C, o0Var, n0Var, T, list5, list7, h1Var, productCache3.d(), (xl.d) null, productCache3.i(), 2112);
            }
        }
        y0Var = null;
        r10 = entity.r();
        if (r10 == null) {
        }
        List<ProductSize> P32 = entity.P();
        if (list == null) {
        }
        ArrayList arrayList192 = new ArrayList();
        while (r3.hasNext()) {
        }
        a10 = zr.k0.a(zr.q.i(arrayList192));
        int i182 = 16;
        if (a10 < 16) {
        }
        linkedHashMap = new LinkedHashMap(a10);
        it = arrayList192.iterator();
        while (true) {
            hasNext = it.hasNext();
            a0Var = this.f34791a;
            str = "";
            if (hasNext) {
            }
            linkedHashMap.put(colorDisplayCode, new xl.l0(str38, str39, str37, f15, "", productImage2.getModel(), true));
        }
        Q = entity.Q();
        List<ProductSize> P42 = entity.P();
        if (Q == null) {
        }
        List<ProductSubImage> list122 = Q;
        ArrayList arrayList202 = new ArrayList(zr.q.i(list122));
        while (r3.hasNext()) {
        }
        r11 = entity.r();
        if (r11 == null) {
        }
        if (list2 == null) {
        }
        ArrayList arrayList212 = new ArrayList();
        while (r3.hasNext()) {
        }
        a11 = zr.k0.a(zr.q.i(arrayList212));
        if (a11 >= 16) {
        }
        LinkedHashMap linkedHashMap62 = new LinkedHashMap(i182);
        it2 = arrayList212.iterator();
        while (it2.hasNext()) {
        }
        r12 = entity.r();
        if (r12 == null) {
        }
        if (list3 == null) {
        }
        ArrayList arrayList222 = new ArrayList();
        while (r5.hasNext()) {
        }
        ArrayList arrayList232 = new ArrayList(zr.q.i(arrayList222));
        it3 = arrayList222.iterator();
        while (it3.hasNext()) {
        }
        String v42 = entity.v();
        String l102 = entity.l();
        List<String> R2 = entity.R();
        String A3 = entity.A();
        s.a aVar4 = gk.s.Companion;
        String B2 = entity.B();
        aVar4.getClass();
        gk.s a122 = s.a.a(B2);
        iterable = entity.skus;
        if (iterable == null) {
        }
        Iterable<ProductSkuCache> iterable22 = iterable;
        ArrayList arrayList242 = new ArrayList(zr.q.i(iterable22));
        while (r6.hasNext()) {
        }
        String e102 = entity.e();
        String L2 = entity.L();
        s10 = entity.s();
        if (s10 != null) {
        }
        h = entity.h();
        if (h != null) {
        }
        t7 = entity.t();
        if (t7 == null) {
        }
        toMany = entity.colors;
        if (toMany == null) {
        }
        H = entity.H();
        if (H == null) {
        }
        str5 = null;
        P = entity.P();
        if (P == null) {
        }
        String N2 = entity.N();
        String O2 = entity.O();
        E = entity.E();
        if (E != null) {
        }
        t10 = entity.t();
        if (t10 == null) {
        }
        k10 = entity.k();
        if (k10 == null) {
        }
        x10 = entity.x();
        if (x10 == null) {
        }
        zr.b0 b0Var2 = zr.b0.f39229a;
        boolean I2 = entity.I();
        c10 = entity.c();
        if (c10 == null) {
        }
        if (linkedHashMap3 != null) {
        }
        z11 = productCache2.z();
        if (z11 == null) {
        }
        z12 = productCache2.z();
        if (z12 == null) {
        }
        z13 = productCache2.z();
        if (z13 == null) {
        }
        f11 = null;
        z14 = productCache2.z();
        if (z14 == null) {
        }
        str12 = null;
        u = productCache2.u();
        if (u == null) {
        }
        n10 = productCache2.n();
        if (n10 == null) {
        }
        String C2 = productCache2.C();
        boolean T2 = productCache2.T();
        w10 = productCache2.w();
        if (w10 == null) {
        }
        if (arrayList8 != null) {
        }
        g4 = productCache2.g();
        if (g4 == null) {
        }
        if (arrayList9 != null) {
        }
        M = productCache2.M();
        if (M == null) {
        }
        return new xl.y(z10, str10, y0Var2, linkedHashMap, arrayList10, linkedHashMap2, arrayList7, str6, l102, R2, A3, a122, arrayList, e102, L2, str2, str3, str4, list4, str5, arrayList6, N2, O2, arrayList5, u0Var, arrayList3, str8, b0Var2, I2, map2, f12, str13, f11, str12, C2, o0Var, n0Var, T2, list5, list7, h1Var, productCache3.d(), (xl.d) null, productCache3.i(), 2112);
    }

    @Override // w7.x
    @NotNull
    public final List<xl.y> b(@NotNull List<? extends ProductCache> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        ProductCache entity = (ProductCache) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    public final String e(List<Model> list, List<ProductSize> list2) {
        ?? r22;
        String str;
        String i10;
        Model model;
        ModelProduct products;
        String i11;
        ModelSize modelSize;
        String str2 = null;
        if (list != null) {
            r22 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Map<String, ModelSize> modelSize2 = ((Model) it.next()).getModelSize();
                if (modelSize2 != null) {
                    modelSize = modelSize2.get("universal");
                } else {
                    modelSize = null;
                }
                if (modelSize != null) {
                    r22.add(modelSize);
                }
            }
        } else {
            r22 = 0;
        }
        if (r22 == 0) {
            r22 = zr.b0.f39229a;
        }
        int size = r22.size();
        gk.t tVar = this.f34792b;
        String str3 = "-";
        if (size == 1) {
            String height = ((ModelSize) r22.get(0)).getHeight();
            if (height != null && (i11 = lj.o0.i(height)) != null) {
                str3 = i11;
            }
            if (list != null && (model = (Model) zr.z.v(list)) != null && (products = model.getProducts()) != null) {
                str2 = products.getSizeCode();
            }
            return tVar.a(R.string.text_model_size_label01, str3, d(str2, list2));
        }
        if (r22.size() < 2) {
            return null;
        }
        String height2 = ((ModelSize) r22.get(0)).getHeight();
        if (height2 == null || (str = lj.o0.i(height2)) == null) {
            str = "-";
        }
        String height3 = ((ModelSize) r22.get(1)).getHeight();
        if (height3 != null && (i10 = lj.o0.i(height3)) != null) {
            str3 = i10;
        }
        return tVar.a(R.string.text_model_size_label02, str, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v7, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    public final String f(List<Model> list, List<ProductSize> list2) {
        ?? r1;
        if (list != null) {
            r1 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ModelProduct products = ((Model) it.next()).getProducts();
                if (products != null) {
                    r1.add(products);
                }
            }
        } else {
            r1 = 0;
        }
        if (r1 == 0) {
            r1 = zr.b0.f39229a;
        }
        if (r1.size() < 2) {
            return null;
        }
        return this.f34792b.a(R.string.text_wearing_size_code02, d(((ModelProduct) r1.get(0)).getSizeCode(), list2), d(((ModelProduct) r1.get(1)).getSizeCode(), list2));
    }

    public final xl.g0 g(ProductFlag productFlag) {
        int id2 = productFlag.getId();
        String code = productFlag.getCode();
        String name = productFlag.getName();
        String description = productFlag.getDescription();
        String type = productFlag.getType();
        q.a aVar = sk.q.Companion;
        String flagColor = productFlag.getFlagColor();
        aVar.getClass();
        return new xl.g0(id2, code, name, type, q.a.a(flagColor), description, productFlag.getRepresentative(), productFlag.getNameWording());
    }

    public final xl.y0 h(ProductSkuCache productSkuCache) {
        String str;
        xl.d0 d0Var;
        double d5;
        Double d10;
        xl.w0 w0Var;
        xl.s0 s0Var;
        boolean z10;
        List<String> descriptionArgs;
        boolean z11;
        xl.q qVar;
        boolean z12;
        boolean z13;
        boolean z14;
        Float f10;
        String str2;
        DualDisplayOriginalPrice dualDisplayOriginalPrice;
        DualDisplayOriginalPrice dualDisplayOriginalPrice2;
        String str3;
        String currency;
        ProductSalesPrice m4 = productSkuCache.m();
        if (m4 == null || (currency = m4.getCurrency()) == null) {
            str = "";
        } else {
            str = currency;
        }
        ProductColor d11 = productSkuCache.d();
        if (d11 != null) {
            String code = d11.getCode();
            if (code == null) {
                str3 = "";
            } else {
                str3 = code;
            }
            d0Var = new xl.d0(d11.getHidden(), str3, d11.getDisplayCode(), d11.getFilterCode(), d11.getName(), false);
        } else {
            d0Var = null;
        }
        String i10 = productSkuCache.i();
        String a10 = productSkuCache.a();
        ProductSalesPrice m7 = productSkuCache.m();
        if (m7 != null) {
            d5 = m7.getPrice();
        } else {
            d5 = 0.0d;
        }
        double d12 = d5;
        ProductSalesPrice m10 = productSkuCache.m();
        if (m10 != null) {
            d10 = Double.valueOf(m10.getPrice());
        } else {
            d10 = null;
        }
        String r10 = productSkuCache.r();
        ProductSize q10 = productSkuCache.q();
        if (q10 != null) {
            w0Var = new xl.w0(q10.getCode(), q10.getDisplayCode(), q10.getName(), q10.getHidden());
        } else {
            w0Var = null;
        }
        List<ProductFlag> g4 = productSkuCache.g();
        if (g4 == null) {
            g4 = zr.b0.f39229a;
        }
        List<ProductFlag> list = g4;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(g((ProductFlag) it.next()));
        }
        ProductPld l10 = productSkuCache.l();
        if (l10 != null) {
            s0Var = new xl.s0(l10.getCode(), l10.getDisplayCode(), l10.getName(), l10.getHidden());
        } else {
            s0Var = null;
        }
        boolean o10 = productSkuCache.o();
        boolean e10 = productSkuCache.e();
        boolean u = productSkuCache.u();
        Boolean c10 = productSkuCache.c();
        boolean z15 = false;
        if (c10 != null) {
            z10 = c10.booleanValue();
        } else {
            z10 = false;
        }
        ProductSalesPrice m11 = productSkuCache.m();
        if (m11 != null) {
            z15 = m11.getDiscountFlag();
        }
        LimitedPurchase j10 = productSkuCache.j();
        if (j10 == null) {
            z12 = e10;
            z11 = u;
            z13 = o10;
            qVar = null;
        } else {
            if (j10.getDescriptionArgs() == null) {
                descriptionArgs = zr.b0.f39229a;
            } else {
                descriptionArgs = j10.getDescriptionArgs();
            }
            List<String> list2 = descriptionArgs;
            z11 = u;
            z12 = e10;
            z13 = o10;
            qVar = new xl.q(j10.getQuantity(), j10.getDescription(), j10.getDescriptionKind(), list2);
        }
        Boolean p10 = productSkuCache.p();
        if (p10 != null) {
            z14 = p10.booleanValue();
        } else {
            z14 = true;
        }
        boolean w10 = productSkuCache.w();
        ProductSalesPrice m12 = productSkuCache.m();
        if (m12 != null && (dualDisplayOriginalPrice2 = m12.getDualDisplayOriginalPrice()) != null) {
            f10 = dualDisplayOriginalPrice2.displayedPrice();
        } else {
            f10 = null;
        }
        ProductSalesPrice m13 = productSkuCache.m();
        if (m13 != null && (dualDisplayOriginalPrice = m13.getDualDisplayOriginalPrice()) != null) {
            str2 = dualDisplayOriginalPrice.displayedCurrency();
        } else {
            str2 = null;
        }
        return new xl.y0(str, d0Var, i10, a10, r10, d12, d10, w0Var, arrayList, s0Var, z13, z12, z11, z10, qVar, z14, Boolean.valueOf(z15), w10, f10, str2, productSkuCache.b(), 132096);
    }
}
