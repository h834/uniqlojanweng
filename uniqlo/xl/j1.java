package xl;

import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductListImageSpa;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductTag;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.SimilarProductTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f35931a;

    /* renamed from: b, reason: collision with root package name */
    public final String f35932b;

    /* renamed from: c, reason: collision with root package name */
    public final String f35933c;

    /* renamed from: d, reason: collision with root package name */
    public final String f35934d;

    /* renamed from: e, reason: collision with root package name */
    public final String f35935e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final c f35936f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final c f35937g;

    @NotNull
    public final c h;

    /* renamed from: i, reason: collision with root package name */
    public final String f35938i;

    /* renamed from: j, reason: collision with root package name */
    public final List<String> f35939j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f35940k;

    /* renamed from: l, reason: collision with root package name */
    public final List<ProductSize> f35941l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final String f35942m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final String f35943n;

    /* renamed from: o, reason: collision with root package name */
    public final SalesPriceSummary f35944o;

    /* renamed from: p, reason: collision with root package name */
    public final List<g0> f35945p;

    /* renamed from: q, reason: collision with root package name */
    public final String f35946q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final b f35947r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f35948s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f35949t;

    @NotNull
    public final h1.n u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final String f35950v;

    /* compiled from: SimilarProductBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static String a(List list) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((g0) obj).a()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((g0) it.next()).f35884c);
            }
            return zr.z.z(arrayList2, ", ", null, null, null, 62);
        }

        public static c b(List list, c cVar) {
            Object obj;
            Iterator it = list.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = ((c) next).f35951a;
                if (cVar != null) {
                    obj = cVar.f35951a;
                }
                if (Intrinsics.a(str, obj)) {
                    obj = next;
                    break;
                }
            }
            c cVar2 = (c) obj;
            if (cVar2 == null) {
                return new c(null, null, null, false, false, 0, 63);
            }
            return cVar2;
        }

        /* JADX WARN: Removed duplicated region for block: B:125:0x0330  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x044c  */
        /* JADX WARN: Removed duplicated region for block: B:185:0x050c  */
        /* JADX WARN: Removed duplicated region for block: B:188:0x0515  */
        /* JADX WARN: Removed duplicated region for block: B:191:0x0520  */
        /* JADX WARN: Removed duplicated region for block: B:203:0x0553  */
        /* JADX WARN: Removed duplicated region for block: B:206:0x0560  */
        /* JADX WARN: Removed duplicated region for block: B:223:0x055a  */
        /* JADX WARN: Removed duplicated region for block: B:224:0x054d  */
        /* JADX WARN: Removed duplicated region for block: B:225:0x0518  */
        /* JADX WARN: Removed duplicated region for block: B:226:0x050f  */
        /* JADX WARN: Removed duplicated region for block: B:233:0x0500  */
        /* JADX WARN: Removed duplicated region for block: B:281:0x022f  */
        /* JADX WARN: Removed duplicated region for block: B:282:0x0222  */
        /* JADX WARN: Removed duplicated region for block: B:283:0x01ee  */
        /* JADX WARN: Removed duplicated region for block: B:284:0x01e5  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x01e2  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x01eb  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x01f6  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0228  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0235  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0289  */
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static List c(@NotNull h1 similarProductBusinessModel, @NotNull an.a0 featureFlagsConfiguration) {
            boolean z10;
            boolean z11;
            Object cVar;
            Object cVar2;
            Object cVar3;
            List list;
            String str;
            String str2;
            String str3;
            String str4;
            List<g0> list2;
            SalesPriceSummary salesPriceSummary;
            ArrayList arrayList;
            String str5;
            boolean z12;
            Iterator it;
            Object obj;
            c cVar4;
            List list3;
            List<ProductColor> list4;
            String str6;
            List list5;
            String str7;
            String str8;
            String str9;
            String str10;
            List<g0> list6;
            t1 t1Var;
            ArrayList arrayList2;
            String str11;
            boolean z13;
            ProductListImageSpa productListImageSpa;
            boolean z14;
            List list7;
            Map<String, String> chip;
            String str12;
            boolean z15;
            String str13;
            Map<String, String> chip2;
            boolean z16;
            boolean z17;
            boolean z18;
            ProductListImage productListImage;
            boolean z19;
            boolean z20;
            List list8;
            List list9;
            List<ProductImage> chip3;
            List q10;
            Iterator it2;
            String str14;
            List<ProductImage> chip4;
            List<ProductTag> list10;
            Intrinsics.checkNotNullParameter(similarProductBusinessModel, "similarProductBusinessModel");
            String str15 = "featureFlagsConfiguration";
            Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
            t1 viewingProductBusinessModel = similarProductBusinessModel.f35907a;
            if (viewingProductBusinessModel != null && (list10 = viewingProductBusinessModel.f36132m) != null && (!list10.isEmpty())) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                List<i1> list11 = similarProductBusinessModel.f35908b;
                if (list11 != null && (!list11.isEmpty())) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    as.b bVar = new as.b();
                    Intrinsics.checkNotNullParameter(viewingProductBusinessModel, "viewingProductBusinessModel");
                    Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                    List list12 = viewingProductBusinessModel.f36132m;
                    if (list12 == null) {
                        list12 = zr.b0.f39229a;
                    }
                    ArrayList a10 = c.a.a(list12);
                    String str16 = viewingProductBusinessModel.f36121a;
                    String str17 = viewingProductBusinessModel.f36123c;
                    String str18 = viewingProductBusinessModel.f36127g;
                    String str19 = viewingProductBusinessModel.f36122b;
                    if (zr.p.d(a10) >= 0) {
                        cVar = a10.get(0);
                    } else {
                        cVar = new c(null, null, null, false, false, 0, 63);
                    }
                    c cVar5 = (c) cVar;
                    if (1 <= zr.p.d(a10)) {
                        cVar2 = a10.get(1);
                    } else {
                        cVar2 = new c(null, null, null, false, false, 0, 63);
                    }
                    c cVar6 = (c) cVar2;
                    if (2 <= zr.p.d(a10)) {
                        cVar3 = a10.get(2);
                    } else {
                        cVar3 = new c(null, null, null, false, false, 0, 63);
                    }
                    c cVar7 = (c) cVar3;
                    String str20 = viewingProductBusinessModel.f36124d;
                    List<ProductColor> list13 = viewingProductBusinessModel.f36126f;
                    if (list13 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = list13.iterator();
                        while (true) {
                            boolean hasNext = it3.hasNext();
                            int i10 = 16;
                            productListImage = viewingProductBusinessModel.f36125e;
                            if (!hasNext) {
                                break;
                            }
                            ProductColor productColor = (ProductColor) it3.next();
                            if (productListImage != null && (chip4 = productListImage.getChip()) != null) {
                                List<ProductImage> list14 = chip4;
                                it2 = it3;
                                int a11 = zr.k0.a(zr.q.i(list14));
                                if (a11 >= 16) {
                                    i10 = a11;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
                                for (Iterator it4 = list14.iterator(); it4.hasNext(); it4 = it4) {
                                    ProductImage productImage = (ProductImage) it4.next();
                                    linkedHashMap.put(productImage.getColorDisplayCode(), productImage.getUrl());
                                }
                                str14 = (String) linkedHashMap.get(productColor.getDisplayCode());
                            } else {
                                it2 = it3;
                                str14 = null;
                            }
                            if (str14 != null) {
                                arrayList3.add(str14);
                            }
                            it3 = it2;
                        }
                        List q11 = zr.z.q(arrayList3);
                        if (q11 != null) {
                            List list15 = q11;
                            if (!(list15 instanceof Collection) || !list15.isEmpty()) {
                                Iterator it5 = list15.iterator();
                                while (it5.hasNext()) {
                                    if (((String) it5.next()).length() == 0) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    if (!z19) {
                                        z20 = false;
                                        break;
                                    }
                                }
                            }
                            z20 = true;
                            if (z20) {
                                list9 = null;
                            } else {
                                if (productListImage != null && (chip3 = productListImage.getChip()) != null) {
                                    List<ProductImage> list16 = chip3;
                                    int a12 = zr.k0.a(zr.q.i(list16));
                                    list8 = q11;
                                    if (a12 < 16) {
                                        a12 = 16;
                                    }
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(a12);
                                    for (Iterator it6 = list16.iterator(); it6.hasNext(); it6 = it6) {
                                        ProductImage productImage2 = (ProductImage) it6.next();
                                        linkedHashMap2.put(productImage2.getColorDisplayCode(), productImage2.getUrl());
                                    }
                                    String str21 = (String) linkedHashMap2.get(viewingProductBusinessModel.f36127g);
                                    if (str21 != null && (q10 = zr.z.q(zr.z.D(list15, zr.o.b(str21)))) != null) {
                                        list9 = q10;
                                    }
                                } else {
                                    list8 = q11;
                                }
                                list9 = list8;
                            }
                            list = list9;
                            boolean z21 = viewingProductBusinessModel.f36133n;
                            List<ProductSize> list17 = viewingProductBusinessModel.f36129j;
                            str = viewingProductBusinessModel.h;
                            if (str != null) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            str3 = viewingProductBusinessModel.f36130k;
                            if (str3 != null) {
                                str4 = "";
                            } else {
                                str4 = str3;
                            }
                            SalesPriceSummary salesPriceSummary2 = viewingProductBusinessModel.f36128i;
                            list2 = viewingProductBusinessModel.f36131l;
                            if (list2 == null) {
                                salesPriceSummary = salesPriceSummary2;
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj2 : list2) {
                                    if (((g0) obj2).a()) {
                                        arrayList4.add(obj2);
                                    }
                                }
                                arrayList = arrayList4;
                            } else {
                                salesPriceSummary = salesPriceSummary2;
                                arrayList = null;
                            }
                            if (list2 == null) {
                                str5 = a(list2);
                            } else {
                                str5 = null;
                            }
                            b bVar2 = b.VIEWING;
                            if (list2 != null) {
                                List<g0> list18 = list2;
                                if (!(list18 instanceof Collection) || !list18.isEmpty()) {
                                    Iterator<T> it7 = list18.iterator();
                                    while (it7.hasNext()) {
                                        if (Intrinsics.a(((g0) it7.next()).f35883b, wl.a0.MULTI_BUY.getValue())) {
                                            z12 = true;
                                            break;
                                        }
                                    }
                                }
                            }
                            z12 = false;
                            bVar.add(new j1(str16, null, str17, str18, str19, cVar5, cVar6, cVar7, str20, list, z21, list17, str2, str4, salesPriceSummary, arrayList, str5, bVar2, z12, featureFlagsConfiguration.v()));
                            if (!list11.isEmpty()) {
                                List<i1> list19 = list11;
                                ArrayList arrayList5 = new ArrayList(zr.q.i(list19));
                                Iterator it8 = list19.iterator();
                                while (it8.hasNext()) {
                                    i1 similarProductItem = (i1) it8.next();
                                    Intrinsics.checkNotNullParameter(similarProductItem, "similarProductItem");
                                    List<ProductTag> viewingProductTags = viewingProductBusinessModel.f36132m;
                                    Intrinsics.checkNotNullParameter(viewingProductTags, "viewingProductTags");
                                    Intrinsics.checkNotNullParameter(featureFlagsConfiguration, str15);
                                    ArrayList viewingProductTags2 = c.a.a(viewingProductTags);
                                    List similarProductTagList = similarProductItem.f35925o;
                                    if (similarProductTagList == null) {
                                        similarProductTagList = zr.b0.f39229a;
                                    }
                                    Intrinsics.checkNotNullParameter(similarProductTagList, "similarProductTagList");
                                    Intrinsics.checkNotNullParameter(viewingProductTags2, "viewingProductTags");
                                    if (viewingProductTags2.size() - similarProductTagList.size() <= 0) {
                                        if (viewingProductTags2.size() == similarProductTagList.size()) {
                                            if (!viewingProductTags2.isEmpty()) {
                                                Iterator it9 = viewingProductTags2.iterator();
                                                while (it9.hasNext()) {
                                                    c cVar8 = (c) it9.next();
                                                    List list20 = similarProductTagList;
                                                    if (!(list20 instanceof Collection) || !list20.isEmpty()) {
                                                        Iterator it10 = list20.iterator();
                                                        while (it10.hasNext()) {
                                                            if (Intrinsics.a(((SimilarProductTag) it10.next()).getGroup(), cVar8.f35951a)) {
                                                                z18 = true;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    z18 = false;
                                                    if (!z18) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                }
                                            }
                                            z17 = true;
                                            if (z17) {
                                                z16 = true;
                                                if (z16) {
                                                    List list21 = similarProductTagList;
                                                    ArrayList arrayList6 = new ArrayList(zr.q.i(list21));
                                                    int i11 = 0;
                                                    for (Object obj3 : list21) {
                                                        int i12 = i11 + 1;
                                                        if (i11 >= 0) {
                                                            SimilarProductTag similarProductTag = (SimilarProductTag) obj3;
                                                            arrayList6.add(new c(similarProductTag.getGroup(), similarProductTag.getGroupName(), similarProductTag.getTagName(), Intrinsics.a(similarProductTag.isMatched(), Boolean.TRUE), false, i11, 16));
                                                            it8 = it8;
                                                            i11 = i12;
                                                        } else {
                                                            zr.p.h();
                                                            throw null;
                                                        }
                                                    }
                                                    it = it8;
                                                    list3 = arrayList6;
                                                    String str22 = similarProductItem.f35912a;
                                                    String str23 = similarProductItem.f35913b;
                                                    String str24 = similarProductItem.f35914c;
                                                    String str25 = similarProductItem.h;
                                                    String str26 = similarProductItem.f35915d;
                                                    c b9 = b(list3, (c) zr.z.w(0, viewingProductTags2));
                                                    c b10 = b(list3, (c) zr.z.w(1, viewingProductTags2));
                                                    c b11 = b(list3, (c) zr.z.w(2, viewingProductTags2));
                                                    String str27 = similarProductItem.f35916e;
                                                    list4 = similarProductItem.f35918g;
                                                    if (list4 == null) {
                                                        ArrayList arrayList7 = new ArrayList();
                                                        for (Object obj4 : list4) {
                                                            String str28 = str15;
                                                            if (Intrinsics.a(((ProductColor) obj4).getHidden(), Boolean.FALSE)) {
                                                                arrayList7.add(obj4);
                                                            }
                                                            str15 = str28;
                                                        }
                                                        str6 = str15;
                                                        ArrayList arrayList8 = new ArrayList(zr.q.i(arrayList7));
                                                        Iterator it11 = arrayList7.iterator();
                                                        while (true) {
                                                            boolean hasNext2 = it11.hasNext();
                                                            productListImageSpa = similarProductItem.f35917f;
                                                            if (!hasNext2) {
                                                                break;
                                                            }
                                                            ProductColor productColor2 = (ProductColor) it11.next();
                                                            if (productListImageSpa == null || (chip2 = productListImageSpa.getChip()) == null || (str13 = chip2.get(productColor2.getDisplayCode())) == null) {
                                                                str13 = "";
                                                            }
                                                            arrayList8.add(str13);
                                                        }
                                                        if (!arrayList8.isEmpty()) {
                                                            Iterator it12 = arrayList8.iterator();
                                                            while (it12.hasNext()) {
                                                                if (((String) it12.next()).length() == 0) {
                                                                    z15 = true;
                                                                } else {
                                                                    z15 = false;
                                                                }
                                                                if (!z15) {
                                                                    z14 = false;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z14 = true;
                                                        if (!z14 && productListImageSpa != null && (chip = productListImageSpa.getChip()) != null && (str12 = chip.get(similarProductItem.h)) != null) {
                                                            list7 = zr.z.q(zr.z.D(arrayList8, zr.o.b(str12)));
                                                        } else {
                                                            list7 = null;
                                                        }
                                                        list5 = list7;
                                                    } else {
                                                        str6 = str15;
                                                        list5 = null;
                                                    }
                                                    boolean z22 = similarProductItem.f35926p;
                                                    List<ProductSize> list22 = similarProductItem.f35921k;
                                                    str7 = similarProductItem.f35919i;
                                                    if (str7 != null) {
                                                        str8 = "";
                                                    } else {
                                                        str8 = str7;
                                                    }
                                                    str9 = similarProductItem.f35922l;
                                                    if (str9 != null) {
                                                        str10 = "";
                                                    } else {
                                                        str10 = str9;
                                                    }
                                                    SalesPriceSummary salesPriceSummary3 = similarProductItem.f35920j;
                                                    list6 = similarProductItem.f35924n;
                                                    if (list6 == null) {
                                                        ArrayList arrayList9 = new ArrayList();
                                                        for (Object obj5 : list6) {
                                                            t1 t1Var2 = viewingProductBusinessModel;
                                                            if (((g0) obj5).a()) {
                                                                arrayList9.add(obj5);
                                                            }
                                                            viewingProductBusinessModel = t1Var2;
                                                        }
                                                        t1Var = viewingProductBusinessModel;
                                                        arrayList2 = arrayList9;
                                                    } else {
                                                        t1Var = viewingProductBusinessModel;
                                                        arrayList2 = null;
                                                    }
                                                    if (list6 == null) {
                                                        str11 = a(list6);
                                                    } else {
                                                        str11 = null;
                                                    }
                                                    b bVar3 = b.SIMILAR_PRODUCT;
                                                    if (list6 != null) {
                                                        List<g0> list23 = list6;
                                                        if (!(list23 instanceof Collection) || !list23.isEmpty()) {
                                                            Iterator<T> it13 = list23.iterator();
                                                            while (it13.hasNext()) {
                                                                if (Intrinsics.a(((g0) it13.next()).f35883b, wl.a0.MULTI_BUY.getValue())) {
                                                                    z13 = true;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    z13 = false;
                                                    arrayList5.add(new j1(str22, str23, str24, str25, str26, b9, b10, b11, str27, list5, z22, list22, str8, str10, salesPriceSummary3, arrayList2, str11, bVar3, z13, featureFlagsConfiguration.v()));
                                                    it8 = it;
                                                    str15 = str6;
                                                    viewingProductBusinessModel = t1Var;
                                                }
                                            }
                                        }
                                        z16 = false;
                                        if (z16) {
                                        }
                                    }
                                    it = it8;
                                    as.b bVar4 = new as.b();
                                    Iterator it14 = viewingProductTags2.iterator();
                                    int i13 = 0;
                                    while (it14.hasNext()) {
                                        Object next = it14.next();
                                        int i14 = i13 + 1;
                                        if (i13 >= 0) {
                                            c cVar9 = (c) next;
                                            Iterator it15 = similarProductTagList.iterator();
                                            while (true) {
                                                if (it15.hasNext()) {
                                                    obj = it15.next();
                                                    if (Intrinsics.a(((SimilarProductTag) obj).getGroup(), cVar9.f35951a)) {
                                                        break;
                                                    }
                                                } else {
                                                    obj = null;
                                                    break;
                                                }
                                            }
                                            SimilarProductTag similarProductTag2 = (SimilarProductTag) obj;
                                            if (similarProductTag2 != null) {
                                                cVar4 = new c(similarProductTag2.getGroup(), similarProductTag2.getGroupName(), similarProductTag2.getTagName(), Intrinsics.a(similarProductTag2.isMatched(), Boolean.TRUE), false, i13, 16);
                                            } else {
                                                cVar4 = new c(cVar9.f35951a, null, null, false, false, i13, 30);
                                            }
                                            bVar4.add(cVar4);
                                            i13 = i14;
                                        } else {
                                            zr.p.h();
                                            throw null;
                                        }
                                    }
                                    list3 = zr.z.G(new k1(), zr.o.a(bVar4));
                                    String str222 = similarProductItem.f35912a;
                                    String str232 = similarProductItem.f35913b;
                                    String str242 = similarProductItem.f35914c;
                                    String str252 = similarProductItem.h;
                                    String str262 = similarProductItem.f35915d;
                                    c b92 = b(list3, (c) zr.z.w(0, viewingProductTags2));
                                    c b102 = b(list3, (c) zr.z.w(1, viewingProductTags2));
                                    c b112 = b(list3, (c) zr.z.w(2, viewingProductTags2));
                                    String str272 = similarProductItem.f35916e;
                                    list4 = similarProductItem.f35918g;
                                    if (list4 == null) {
                                    }
                                    boolean z222 = similarProductItem.f35926p;
                                    List<ProductSize> list222 = similarProductItem.f35921k;
                                    str7 = similarProductItem.f35919i;
                                    if (str7 != null) {
                                    }
                                    str9 = similarProductItem.f35922l;
                                    if (str9 != null) {
                                    }
                                    SalesPriceSummary salesPriceSummary32 = similarProductItem.f35920j;
                                    list6 = similarProductItem.f35924n;
                                    if (list6 == null) {
                                    }
                                    if (list6 == null) {
                                    }
                                    b bVar32 = b.SIMILAR_PRODUCT;
                                    if (list6 != null) {
                                    }
                                    z13 = false;
                                    arrayList5.add(new j1(str222, str232, str242, str252, str262, b92, b102, b112, str272, list5, z222, list222, str8, str10, salesPriceSummary32, arrayList2, str11, bVar32, z13, featureFlagsConfiguration.v()));
                                    it8 = it;
                                    str15 = str6;
                                    viewingProductBusinessModel = t1Var;
                                }
                                bVar.addAll(arrayList5);
                            }
                            return zr.o.a(bVar);
                        }
                    }
                    list = null;
                    boolean z212 = viewingProductBusinessModel.f36133n;
                    List<ProductSize> list172 = viewingProductBusinessModel.f36129j;
                    str = viewingProductBusinessModel.h;
                    if (str != null) {
                    }
                    str3 = viewingProductBusinessModel.f36130k;
                    if (str3 != null) {
                    }
                    SalesPriceSummary salesPriceSummary22 = viewingProductBusinessModel.f36128i;
                    list2 = viewingProductBusinessModel.f36131l;
                    if (list2 == null) {
                    }
                    if (list2 == null) {
                    }
                    b bVar22 = b.VIEWING;
                    if (list2 != null) {
                    }
                    z12 = false;
                    bVar.add(new j1(str16, null, str17, str18, str19, cVar5, cVar6, cVar7, str20, list, z212, list172, str2, str4, salesPriceSummary, arrayList, str5, bVar22, z12, featureFlagsConfiguration.v()));
                    if (!list11.isEmpty()) {
                    }
                    return zr.o.a(bVar);
                }
            }
            return zr.b0.f39229a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SimilarProductBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class b {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b VIEWING = new b("VIEWING", 0);
        public static final b SIMILAR_PRODUCT = new b("SIMILAR_PRODUCT", 1);

        private static final /* synthetic */ b[] $values() {
            return new b[]{VIEWING, SIMILAR_PRODUCT};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private b(String str, int i10) {
        }

        @NotNull
        public static fs.a<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* compiled from: SimilarProductBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f35951a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f35952b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f35953c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f35954d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f35955e;

        /* renamed from: f, reason: collision with root package name */
        public final int f35956f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f35957g;

        /* compiled from: SimilarProductBusinessModel.kt */
        /* loaded from: classes2.dex */
        public static final class a {
            @NotNull
            public static ArrayList a(@NotNull List productTagList) {
                Intrinsics.checkNotNullParameter(productTagList, "productTagList");
                List I = zr.z.I(productTagList, 3);
                ArrayList arrayList = new ArrayList(zr.q.i(I));
                int i10 = 0;
                for (Object obj : I) {
                    int i11 = i10 + 1;
                    if (i10 >= 0) {
                        ProductTag productTag = (ProductTag) obj;
                        arrayList.add(new c(productTag.getGroup(), productTag.getGroupName(), productTag.getTagName(), false, Intrinsics.a(productTag.getDisplay(), Boolean.TRUE), i10, 8));
                        i10 = i11;
                    } else {
                        zr.p.h();
                        throw null;
                    }
                }
                return arrayList;
            }
        }

        public c() {
            this(null, null, null, false, false, 0, 63);
        }

        public final boolean a(@NotNull String group) {
            Intrinsics.checkNotNullParameter(group, "group");
            if (!this.f35957g && Intrinsics.a(this.f35951a, group)) {
                return true;
            }
            return false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.a(this.f35951a, cVar.f35951a) && Intrinsics.a(this.f35952b, cVar.f35952b) && Intrinsics.a(this.f35953c, cVar.f35953c) && this.f35954d == cVar.f35954d && this.f35955e == cVar.f35955e && this.f35956f == cVar.f35956f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f35956f) + a0.f.d(this.f35955e, a0.f.d(this.f35954d, a0.a.d(this.f35953c, a0.a.d(this.f35952b, this.f35951a.hashCode() * 31, 31), 31), 31), 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Tag(group=");
            sb2.append(this.f35951a);
            sb2.append(", groupName=");
            sb2.append(this.f35952b);
            sb2.append(", name=");
            sb2.append(this.f35953c);
            sb2.append(", isMatch=");
            sb2.append(this.f35954d);
            sb2.append(", display=");
            sb2.append(this.f35955e);
            sb2.append(", priority=");
            return a0.f.k(sb2, this.f35956f, ")");
        }

        public c(String str, String str2, String str3, boolean z10, boolean z11, int i10, int i11) {
            String str4 = (i11 & 1) != 0 ? "" : str;
            String str5 = (i11 & 2) == 0 ? str2 : "";
            String str6 = (i11 & 4) != 0 ? "-" : str3;
            boolean z12 = (i11 & 8) != 0 ? false : z10;
            boolean z13 = (i11 & 16) != 0 ? true : z11;
            int i12 = (i11 & 32) != 0 ? 0 : i10;
            ag.x.l(str4, "group", str5, "groupName", str6, "name");
            this.f35951a = str4;
            this.f35952b = str5;
            this.f35953c = str6;
            this.f35954d = z12;
            this.f35955e = z13;
            this.f35956f = i12;
            this.f35957g = Intrinsics.a(str6, "-");
        }
    }

    public j1(String str, String str2, String str3, String str4, String str5, @NotNull c tag1, @NotNull c tag2, @NotNull c tag3, String str6, List<String> list, boolean z10, List<ProductSize> list2, @NotNull String gender, @NotNull String name, SalesPriceSummary salesPriceSummary, List<g0> list3, String str7, @NotNull b productType, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(tag1, "tag1");
        Intrinsics.checkNotNullParameter(tag2, "tag2");
        Intrinsics.checkNotNullParameter(tag3, "tag3");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(productType, "productType");
        this.f35931a = str;
        this.f35932b = str2;
        this.f35933c = str3;
        this.f35934d = str4;
        this.f35935e = str5;
        this.f35936f = tag1;
        this.f35937g = tag2;
        this.h = tag3;
        this.f35938i = str6;
        this.f35939j = list;
        this.f35940k = z10;
        this.f35941l = list2;
        this.f35942m = gender;
        this.f35943n = name;
        this.f35944o = salesPriceSummary;
        this.f35945p = list3;
        this.f35946q = str7;
        this.f35947r = productType;
        this.f35948s = z11;
        this.f35949t = z12;
        this.u = new h1.n(z10);
        StringBuilder sb2 = new StringBuilder();
        if (!lj.h.c(list2)) {
            sb2.append(", ");
            if (list2 != null) {
                int size = list2.size();
                if (size != 0 && size != 1) {
                    r2 = ag.x.h(((ProductSize) zr.z.t(list2)).getName(), "-", ((ProductSize) zr.z.A(list2)).getName());
                } else {
                    ProductSize productSize = (ProductSize) zr.z.v(list2);
                    r2 = productSize != null ? productSize.getName() : null;
                    if (r2 == null) {
                        r2 = "";
                    }
                }
            }
            sb2.append(r2);
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        this.f35950v = sb3;
    }

    public final boolean a() {
        if (!(!Intrinsics.a(this.f35936f.f35953c, "-")) && !(!Intrinsics.a(this.f35937g.f35953c, "-")) && !(!Intrinsics.a(this.h.f35953c, "-"))) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        if (Intrinsics.a(this.f35931a, j1Var.f35931a) && Intrinsics.a(this.f35932b, j1Var.f35932b) && Intrinsics.a(this.f35933c, j1Var.f35933c) && Intrinsics.a(this.f35934d, j1Var.f35934d) && Intrinsics.a(this.f35935e, j1Var.f35935e) && Intrinsics.a(this.f35936f, j1Var.f35936f) && Intrinsics.a(this.f35937g, j1Var.f35937g) && Intrinsics.a(this.h, j1Var.h) && Intrinsics.a(this.f35938i, j1Var.f35938i) && Intrinsics.a(this.f35939j, j1Var.f35939j) && this.f35940k == j1Var.f35940k && Intrinsics.a(this.f35941l, j1Var.f35941l) && Intrinsics.a(this.f35942m, j1Var.f35942m) && Intrinsics.a(this.f35943n, j1Var.f35943n) && Intrinsics.a(this.f35944o, j1Var.f35944o) && Intrinsics.a(this.f35945p, j1Var.f35945p) && Intrinsics.a(this.f35946q, j1Var.f35946q) && this.f35947r == j1Var.f35947r && this.f35948s == j1Var.f35948s && this.f35949t == j1Var.f35949t) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int i10 = 0;
        String str = this.f35931a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f35932b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f35933c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f35934d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f35935e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int hashCode11 = (this.h.hashCode() + ((this.f35937g.hashCode() + ((this.f35936f.hashCode() + ((i14 + hashCode5) * 31)) * 31)) * 31)) * 31;
        String str6 = this.f35938i;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i15 = (hashCode11 + hashCode6) * 31;
        List<String> list = this.f35939j;
        if (list == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = list.hashCode();
        }
        int d5 = a0.f.d(this.f35940k, (i15 + hashCode7) * 31, 31);
        List<ProductSize> list2 = this.f35941l;
        if (list2 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = list2.hashCode();
        }
        int d10 = a0.a.d(this.f35943n, a0.a.d(this.f35942m, (d5 + hashCode8) * 31, 31), 31);
        SalesPriceSummary salesPriceSummary = this.f35944o;
        if (salesPriceSummary == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = salesPriceSummary.hashCode();
        }
        int i16 = (d10 + hashCode9) * 31;
        List<g0> list3 = this.f35945p;
        if (list3 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = list3.hashCode();
        }
        int i17 = (i16 + hashCode10) * 31;
        String str7 = this.f35946q;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return Boolean.hashCode(this.f35949t) + a0.f.d(this.f35948s, (this.f35947r.hashCode() + ((i17 + i10) * 31)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SimilarProductTableCellItem(productId=");
        sb2.append(this.f35931a);
        sb2.append(", productGroup=");
        sb2.append(this.f35932b);
        sb2.append(", l1Id=");
        sb2.append(this.f35933c);
        sb2.append(", colorCode=");
        sb2.append(this.f35934d);
        sb2.append(", l2Id=");
        sb2.append(this.f35935e);
        sb2.append(", tag1=");
        sb2.append(this.f35936f);
        sb2.append(", tag2=");
        sb2.append(this.f35937g);
        sb2.append(", tag3=");
        sb2.append(this.h);
        sb2.append(", productImage=");
        sb2.append(this.f35938i);
        sb2.append(", colorChips=");
        sb2.append(this.f35939j);
        sb2.append(", isFavorite=");
        sb2.append(this.f35940k);
        sb2.append(", sizeRange=");
        sb2.append(this.f35941l);
        sb2.append(", gender=");
        sb2.append(this.f35942m);
        sb2.append(", name=");
        sb2.append(this.f35943n);
        sb2.append(", priceSummary=");
        sb2.append(this.f35944o);
        sb2.append(", pricePromotionList=");
        sb2.append(this.f35945p);
        sb2.append(", productPromotionText=");
        sb2.append(this.f35946q);
        sb2.append(", productType=");
        sb2.append(this.f35947r);
        sb2.append(", isMultiBuy=");
        sb2.append(this.f35948s);
        sb2.append(", isAvailableDiscount=");
        return a0.f.m(sb2, this.f35949t, ")");
    }
}
