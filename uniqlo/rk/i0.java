package rk;

import com.fastretailing.data.cms.entity.CmsDataType;
import com.fastretailing.data.cms.entity.CmsProductIdsAndColors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import sk.g1;
import sk.m1;
import sk.o1;
import sk.q1;
import sk.r1;
import sk.t1;
import sk.y;
import sk.y1;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class i0<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements yq.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29771a;

    /* compiled from: HomeViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29772a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f29773b;

        static {
            int[] iArr = new int[yk.b.values().length];
            try {
                iArr[yk.b.RECOMMENDED_FOR_YOU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yk.b.RECOMMENDED_DISCOUNT_FOR_YOU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yk.b.RECOMMENDED_NEW_FOR_YOU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29772a = iArr;
            int[] iArr2 = new int[CmsDataType.values().length];
            try {
                iArr2[CmsDataType.STYLE_IDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CmsDataType.HASH_TAG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CmsDataType.PRODUCT_IDS_PLUS_COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f29773b = iArr2;
        }
    }

    public i0(u0 u0Var) {
        this.f29771a = u0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.i
    public final sk.v a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        xl.v0 v0Var;
        xl.v0 v0Var2;
        xl.v0 v0Var3;
        ArrayList arrayList;
        sk.x xVar;
        List<xl.b0> list;
        int i10;
        String str;
        String str2;
        List<String> list2;
        sk.x a10;
        Object obj10;
        boolean z10;
        sk.x a11;
        sk.v homeBusinessModel = (sk.v) obj;
        xl.a0 productListBusinessModel = (xl.a0) obj2;
        xl.v0 productRecommendationBusinessModel = (xl.v0) obj3;
        xl.v0 productRecommendationBusinessModelDiscount = (xl.v0) obj4;
        xl.v0 productRecommendationBusinessModelNew = (xl.v0) obj5;
        xl.v0 productRankingBusinessModel = (xl.v0) obj6;
        xl.v0 productRecentlyViewedBusinessModel = (xl.v0) obj7;
        Pair stylePair = (Pair) obj8;
        y8.a storeSelection = (y8.a) obj9;
        Intrinsics.checkNotNullParameter(homeBusinessModel, "homeBusinessModel");
        Intrinsics.checkNotNullParameter(productListBusinessModel, "productListBusinessModel");
        Intrinsics.checkNotNullParameter(productRecommendationBusinessModel, "productRecommendationBusinessModel");
        Intrinsics.checkNotNullParameter(productRecommendationBusinessModelDiscount, "productRecommendationBusinessModelDiscount");
        Intrinsics.checkNotNullParameter(productRecommendationBusinessModelNew, "productRecommendationBusinessModelNew");
        Intrinsics.checkNotNullParameter(productRankingBusinessModel, "productRankingBusinessModel");
        Intrinsics.checkNotNullParameter(productRecentlyViewedBusinessModel, "productRecentlyViewedBusinessModel");
        Intrinsics.checkNotNullParameter(stylePair, "stylePair");
        Intrinsics.checkNotNullParameter(storeSelection, "storeSelection");
        List<xl.b0> list3 = productListBusinessModel.f35804a;
        List<xl.p> products = productRankingBusinessModel.f36155c;
        List<xl.p> products2 = productRecentlyViewedBusinessModel.f36155c;
        String str3 = (String) stylePair.f21784a;
        xl.o oVar = (xl.o) stylePair.f21785b;
        u0 u0Var = this.f29771a;
        if (str3 != null) {
        }
        List<sk.x> list4 = homeBusinessModel.f31102a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            sk.x xVar2 = (sk.x) it.next();
            androidx.datastore.preferences.protobuf.m mVar = xVar2.f31125a;
            Iterator it2 = it;
            if (mVar instanceof g1) {
                g1 g1Var = (g1) mVar;
                int i11 = a.f29772a[g1Var.f30936i.ordinal()];
                String str4 = g1Var.f30935g;
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            ArrayList items = new ArrayList();
                            Intrinsics.checkNotNullParameter(items, "items");
                            if (!items.isEmpty()) {
                                a11 = sk.x.a(xVar2, g1.f(g1Var, "test", items.size(), items));
                                xVar2 = a11;
                                list = list3;
                                v0Var = productRecommendationBusinessModel;
                                v0Var2 = productRecommendationBusinessModelDiscount;
                                v0Var3 = productRecommendationBusinessModelNew;
                                arrayList = arrayList2;
                            }
                            a11 = null;
                            xVar2 = a11;
                            list = list3;
                            v0Var = productRecommendationBusinessModel;
                            v0Var2 = productRecommendationBusinessModelDiscount;
                            v0Var3 = productRecommendationBusinessModelNew;
                            arrayList = arrayList2;
                        } else {
                            if (!productRecommendationBusinessModelNew.f36155c.isEmpty()) {
                                if (str4 == null) {
                                    str4 = productRecommendationBusinessModelNew.f36154b;
                                }
                                List<xl.p> list5 = productRecommendationBusinessModelNew.f36155c;
                                a11 = sk.x.a(xVar2, g1.f(g1Var, str4, list5.size(), list5));
                                xVar2 = a11;
                                list = list3;
                                v0Var = productRecommendationBusinessModel;
                                v0Var2 = productRecommendationBusinessModelDiscount;
                                v0Var3 = productRecommendationBusinessModelNew;
                                arrayList = arrayList2;
                            }
                            a11 = null;
                            xVar2 = a11;
                            list = list3;
                            v0Var = productRecommendationBusinessModel;
                            v0Var2 = productRecommendationBusinessModelDiscount;
                            v0Var3 = productRecommendationBusinessModelNew;
                            arrayList = arrayList2;
                        }
                    } else {
                        if (!productRecommendationBusinessModelDiscount.f36155c.isEmpty()) {
                            if (str4 == null) {
                                str4 = productRecommendationBusinessModelDiscount.f36154b;
                            }
                            List<xl.p> list6 = productRecommendationBusinessModelDiscount.f36155c;
                            a11 = sk.x.a(xVar2, g1.f(g1Var, str4, list6.size(), list6));
                            xVar2 = a11;
                            list = list3;
                            v0Var = productRecommendationBusinessModel;
                            v0Var2 = productRecommendationBusinessModelDiscount;
                            v0Var3 = productRecommendationBusinessModelNew;
                            arrayList = arrayList2;
                        }
                        a11 = null;
                        xVar2 = a11;
                        list = list3;
                        v0Var = productRecommendationBusinessModel;
                        v0Var2 = productRecommendationBusinessModelDiscount;
                        v0Var3 = productRecommendationBusinessModelNew;
                        arrayList = arrayList2;
                    }
                } else {
                    if (!productRecommendationBusinessModel.f36155c.isEmpty()) {
                        if (str4 == null) {
                            str4 = productRecommendationBusinessModel.f36154b;
                        }
                        List<xl.p> list7 = productRecommendationBusinessModel.f36155c;
                        a11 = sk.x.a(xVar2, g1.f(g1Var, str4, list7.size(), list7));
                        xVar2 = a11;
                        list = list3;
                        v0Var = productRecommendationBusinessModel;
                        v0Var2 = productRecommendationBusinessModelDiscount;
                        v0Var3 = productRecommendationBusinessModelNew;
                        arrayList = arrayList2;
                    }
                    a11 = null;
                    xVar2 = a11;
                    list = list3;
                    v0Var = productRecommendationBusinessModel;
                    v0Var2 = productRecommendationBusinessModelDiscount;
                    v0Var3 = productRecommendationBusinessModelNew;
                    arrayList = arrayList2;
                }
            } else if (mVar instanceof r1) {
                if (!products.isEmpty()) {
                    r1 r1Var = (r1) mVar;
                    String str5 = r1Var.f31068g;
                    int size = products.size();
                    yk.b pageType = r1Var.f31069i;
                    v0Var = productRecommendationBusinessModel;
                    String str6 = r1Var.f31071k;
                    v0Var2 = productRecommendationBusinessModelDiscount;
                    Boolean bool = r1Var.f31072l;
                    v0Var3 = productRecommendationBusinessModelNew;
                    Boolean bool2 = r1Var.f31073m;
                    Boolean bool3 = r1Var.f31074n;
                    arrayList = arrayList2;
                    Intrinsics.checkNotNullParameter(pageType, "pageType");
                    Intrinsics.checkNotNullParameter(products, "products");
                    a10 = sk.x.a(xVar2, new r1(str5, size, pageType, products, str6, bool, bool2, bool3));
                    xVar2 = a10;
                    list = list3;
                } else {
                    v0Var = productRecommendationBusinessModel;
                    v0Var2 = productRecommendationBusinessModelDiscount;
                    v0Var3 = productRecommendationBusinessModelNew;
                    arrayList = arrayList2;
                    list = list3;
                    xVar = null;
                    xVar2 = xVar;
                }
            } else {
                v0Var = productRecommendationBusinessModel;
                v0Var2 = productRecommendationBusinessModelDiscount;
                v0Var3 = productRecommendationBusinessModelNew;
                arrayList = arrayList2;
                if (mVar instanceof t1) {
                    if (!products2.isEmpty()) {
                        String str7 = productRecentlyViewedBusinessModel.f36154b;
                        int size2 = products2.size();
                        t1 t1Var = (t1) mVar;
                        String str8 = t1Var.f31087j;
                        Boolean bool4 = t1Var.f31088k;
                        Boolean bool5 = t1Var.f31089l;
                        Boolean bool6 = t1Var.f31090m;
                        Intrinsics.checkNotNullParameter(products2, "products");
                        a10 = sk.x.a(xVar2, new t1(str7, size2, products2, str8, bool4, bool5, bool6));
                    }
                    list = list3;
                    xVar = null;
                    xVar2 = xVar;
                } else {
                    if (mVar instanceof o1) {
                        o1 o1Var = (o1) mVar;
                        if (!o1Var.f31040d.isEmpty()) {
                            List<q1> list8 = o1Var.f31040d;
                            ArrayList arrayList3 = new ArrayList();
                            for (q1 q1Var : list8) {
                                Iterator<T> it3 = list3.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj10 = it3.next();
                                        xl.b0 b0Var = (xl.b0) obj10;
                                        String str9 = b0Var.f35824m;
                                        String str10 = b0Var.f35817e;
                                        if (str9 == null) {
                                            z10 = Intrinsics.a(str10, q1Var.f31047a);
                                        } else if (Intrinsics.a(str10, q1Var.f31047a) && Intrinsics.a(b0Var.f35824m, q1Var.f31048b)) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            break;
                                        }
                                    } else {
                                        obj10 = null;
                                        break;
                                    }
                                }
                                xl.b0 b0Var2 = (xl.b0) obj10;
                                if (b0Var2 != null) {
                                    arrayList3.add(b0Var2);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList(zr.q.i(arrayList3));
                            Iterator it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                arrayList4.add(xl.b0.a((xl.b0) it4.next(), null, o1Var.f31039c, 8355839));
                            }
                            ArrayList productListItems = zr.z.O(arrayList4);
                            String str11 = o1Var.f31039c;
                            Intrinsics.checkNotNullParameter(productListItems, "productListItems");
                            a10 = sk.x.a(xVar2, new o1(str11, productListItems, o1Var.f31037a));
                        } else {
                            xVar = null;
                        }
                    } else {
                        xVar = null;
                        if (mVar instanceof y1) {
                            y.a aVar = sk.y.Companion;
                            y1 y1Var = (y1) mVar;
                            String str12 = y1Var.f31132a;
                            aVar.getClass();
                            boolean a12 = Intrinsics.a(str12, sk.y.OFFICIAL.getKey());
                            CmsDataType cmsDataType = y1Var.f31139i;
                            if (cmsDataType == null) {
                                i10 = -1;
                            } else {
                                i10 = a.f29773b[cmsDataType.ordinal()];
                            }
                            String str13 = "";
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    if (i10 != 3) {
                                        str = "-";
                                    } else {
                                        CmsProductIdsAndColors cmsProductIdsAndColors = y1Var.f31138g;
                                        if (cmsProductIdsAndColors != null && (list2 = cmsProductIdsAndColors.getDefault()) != null) {
                                            str2 = zr.z.z(list2, ",", null, null, null, 62);
                                        } else {
                                            str2 = null;
                                        }
                                        str = "PRODUCT_IDS_PLUS_COLOR:" + a12 + ":" + str2;
                                    }
                                } else {
                                    String str14 = y1Var.h;
                                    if (str14 != null) {
                                        str13 = str14;
                                    }
                                    str = "HASH_TAG:" + a12 + ":" + str13;
                                }
                            } else {
                                String str15 = y1Var.f31133b;
                                if (str15 != null) {
                                    str13 = str15;
                                }
                                str = "STYLE_IDS:" + a12 + ":" + str13;
                            }
                            List list9 = (List) u0Var.f29837i0.get(str);
                            if (list9 != null) {
                                ArrayList styleList = zr.z.O(list9);
                                String str16 = y1Var.f31132a;
                                String str17 = y1Var.f31133b;
                                String analyticsEventCategory = y1Var.f31135d;
                                String analyticsEventLabel = y1Var.f31136e;
                                String str18 = y1Var.f31137f;
                                CmsProductIdsAndColors cmsProductIdsAndColors2 = y1Var.f31138g;
                                String str19 = y1Var.h;
                                CmsDataType cmsDataType2 = y1Var.f31139i;
                                list = list3;
                                Intrinsics.checkNotNullParameter(styleList, "styleList");
                                Intrinsics.checkNotNullParameter(analyticsEventCategory, "analyticsEventCategory");
                                Intrinsics.checkNotNullParameter(analyticsEventLabel, "analyticsEventLabel");
                                xVar2 = sk.x.a(xVar2, new y1(str16, str17, styleList, analyticsEventCategory, analyticsEventLabel, str18, cmsProductIdsAndColors2, str19, cmsDataType2));
                            }
                        } else {
                            list = list3;
                            if (mVar instanceof m1) {
                                String str20 = storeSelection.f36721b;
                                String gaCategory = ((m1) mVar).f31017c;
                                Intrinsics.checkNotNullParameter(gaCategory, "gaCategory");
                                xVar2 = sk.x.a(xVar2, new m1(str20, storeSelection.f36720a, gaCategory));
                            }
                        }
                    }
                    list = list3;
                    xVar2 = xVar;
                }
                xVar2 = a10;
                list = list3;
            }
            ArrayList arrayList5 = arrayList;
            if (xVar2 != null) {
                arrayList5.add(xVar2);
            }
            list3 = list;
            arrayList2 = arrayList5;
            it = it2;
            productRecommendationBusinessModel = v0Var;
            productRecommendationBusinessModelDiscount = v0Var2;
            productRecommendationBusinessModelNew = v0Var3;
        }
        ArrayList items2 = arrayList2;
        Intrinsics.checkNotNullParameter(items2, "items");
        return new sk.v(items2);
    }
}
