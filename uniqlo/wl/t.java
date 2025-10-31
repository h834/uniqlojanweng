package wl;

import com.fastretailing.data.navigation.entity.CmsContentEr;
import com.fastretailing.data.navigation.entity.CmsContentType;
import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.fastretailing.data.product.entity.Breadcrumbs;
import com.fastretailing.data.product.entity.CmsPromotionalMessage;
import com.fastretailing.data.product.entity.CmsPromotionalMessageBody;
import com.fastretailing.data.product.entity.CmsPromotionalMessagePosition;
import com.fastretailing.data.product.entity.DualDisplayOriginalPrice;
import com.fastretailing.data.product.entity.FeatureImage;
import com.fastretailing.data.product.entity.LimitedPurchase;
import com.fastretailing.data.product.entity.ProductAlteration;
import com.fastretailing.data.product.entity.ProductAlterationMethod;
import com.fastretailing.data.product.entity.ProductAlterationPrice;
import com.fastretailing.data.product.entity.ProductAlterationRebateInfo;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductImage;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductMaterial;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductRateCount;
import com.fastretailing.data.product.entity.ProductRating;
import com.fastretailing.data.product.entity.ProductSalesPrice;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductSubImage;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import com.google.gson.JsonSyntaxException;
import ek.a0;
import ek.c1;
import ek.l1;
import ek.q0;
import ek.r0;
import ek.s;
import ek.s0;
import ek.t;
import ek.u;
import ek.w;
import ek.y;
import fk.a;
import fk.b;
import fk.c;
import fk.d;
import fk.e;
import fk.f;
import fk.g;
import fk.h;
import fk.i;
import fk.j;
import gk.s;
import io.objectbox.relation.ToMany;
import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.q;
import w7.c0;

/* compiled from: ProductMapperV1.kt */
/* loaded from: classes2.dex */
public final class t implements w7.x<xl.y, ProductCache> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k7.b f34776a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f34777b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final yr.d f34778c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final yr.d f34779d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final yr.d f34780e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final yr.d f34781f;

    /* compiled from: ProductMapperV1.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34782a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f34783b;

        static {
            int[] iArr = new int[CmsPromotionalMessagePosition.values().length];
            try {
                iArr[CmsPromotionalMessagePosition.CART_MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CmsPromotionalMessagePosition.IMARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CmsPromotionalMessagePosition.MODAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34782a = iArr;
            int[] iArr2 = new int[CmsContentType.values().length];
            try {
                iArr2[CmsContentType.HORIZONTAL_RULER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CmsContentType.SPACER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CmsContentType.HEADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CmsContentType.CONTENTS_CARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CmsContentType.LINK_TEXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CmsContentType.IMAGE_PLUS_TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CmsContentType.LINK.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[CmsContentType.IMAGE_PLUS_TEXT_COLLECTION.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[CmsContentType.CLASS_LIST.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[CmsContentType.MEDIA_BANNER.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[CmsContentType.TABS_ER.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[CmsContentType.TAB.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[CmsContentType.BUTTON_WITH_MODAL_GROUP.ordinal()] = 13;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[CmsContentType.MEDIA_WITH_PRODUCTS.ordinal()] = 14;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[CmsContentType.BUTTON.ordinal()] = 15;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[CmsContentType.MEDIA_ENHANCEMENTS.ordinal()] = 16;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[CmsContentType.IMAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[CmsContentType.BUTTON_WITH_MODAL.ordinal()] = 18;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[CmsContentType.PRODUCT_COLLECTION.ordinal()] = 19;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[CmsContentType.VIDEO_IN_LINE.ordinal()] = 20;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[CmsContentType.CAPTION.ordinal()] = 21;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[CmsContentType.MEDIA_CAROUSEL.ordinal()] = 22;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[CmsContentType.ANNOTATION.ordinal()] = 23;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[CmsContentType.TEXT.ordinal()] = 24;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[CmsContentType.BODY.ordinal()] = 25;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr2[CmsContentType.ACCORDION.ordinal()] = 26;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr2[CmsContentType.CLASS_ITEM.ordinal()] = 27;
            } catch (NoSuchFieldError unused30) {
            }
            f34783b = iArr2;
        }
    }

    /* compiled from: ProductMapperV1.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            t.this.f34776a.f();
            return "https://";
        }
    }

    /* compiled from: ProductMapperV1.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return t.this.f34777b.getLocale();
        }
    }

    /* compiled from: ProductMapperV1.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return t.this.f34776a.d();
        }
    }

    /* compiled from: ProductMapperV1.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function0<String> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return t.this.f34776a.f20611b;
        }
    }

    /* compiled from: ProductMapperV1.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class f extends oh.a<List<? extends CmsContentEr>> {
    }

    public t(@NotNull k7.b endpoint, @NotNull w7.b apiParameter) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        this.f34776a = endpoint;
        this.f34777b = apiParameter;
        this.f34778c = yr.e.a(new b());
        this.f34779d = yr.e.a(new d());
        this.f34780e = yr.e.a(new e());
        this.f34781f = yr.e.a(new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.Map] */
    @Override // w7.x
    public final xl.y a(ProductCache productCache) {
        boolean z10;
        List<ProductImage> list;
        List<ProductImage> list2;
        List<FeatureImage> list3;
        String str;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        xl.u0 u0Var;
        String str5;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        String str6;
        ArrayList arrayList6;
        boolean z11;
        String str7;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        String str8;
        LinkedHashMap linkedHashMap3;
        LinkedHashMap linkedHashMap4;
        Float f10;
        String str9;
        Float f11;
        String str10;
        List<CmsPromotionalMessageBody> list4;
        xl.e eVar;
        int i16;
        ek.n nVar;
        ek.n nVar2;
        ek.n nVar3;
        DualDisplayOriginalPrice dualDisplayOriginPrice;
        DualDisplayOriginalPrice dualDisplayOriginPrice2;
        String str11;
        String str12;
        String str13;
        boolean z12;
        int i17;
        String str14;
        String str15;
        ArrayList arrayList7;
        ArrayList arrayList8;
        Iterator it;
        boolean z13;
        String str16;
        LinkedHashMap linkedHashMap5;
        LinkedHashMap linkedHashMap6;
        String str17;
        xl.w wVar;
        String str18;
        float f12;
        xl.x xVar;
        String str19;
        boolean z14;
        String str20;
        xl.d0 d0Var;
        double d5;
        Double d10;
        Iterator it2;
        String str21;
        String str22;
        List<String> list5;
        xl.w0 w0Var;
        ArrayList arrayList9;
        xl.s0 s0Var;
        xl.q qVar;
        boolean z15;
        boolean z16;
        Float f13;
        String str23;
        DualDisplayOriginalPrice dualDisplayOriginalPrice;
        DualDisplayOriginalPrice dualDisplayOriginalPrice2;
        String str24;
        String currency;
        String str25;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        ProductCache entity = productCache;
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (System.currentTimeMillis() - entity.F() < 3600000) {
            z10 = true;
        } else {
            z10 = false;
        }
        String o10 = entity.o();
        ProductListImage r10 = entity.r();
        if (r10 != null) {
            list = r10.getMain();
        } else {
            list = null;
        }
        if (list == null) {
            list = zr.b0.f39229a;
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj : list) {
            ProductImage productImage = (ProductImage) obj;
            if (productImage.getColorDisplayCode() != null && productImage.getUrl() != null) {
                z20 = true;
            } else {
                z20 = false;
            }
            if (z20) {
                arrayList10.add(obj);
            }
        }
        int a10 = zr.k0.a(zr.q.i(arrayList10));
        int i18 = 16;
        if (a10 < 16) {
            a10 = 16;
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap(a10);
        Iterator it3 = arrayList10.iterator();
        while (it3.hasNext()) {
            ProductImage productImage2 = (ProductImage) it3.next();
            String colorDisplayCode = productImage2.getColorDisplayCode();
            Intrinsics.c(colorDisplayCode);
            String url = productImage2.getUrl();
            Intrinsics.c(url);
            linkedHashMap7.put(colorDisplayCode, new xl.l0(url, "", null, null, "", null, true));
        }
        List<ProductSubImage> Q = entity.Q();
        if (Q == null) {
            Q = zr.b0.f39229a;
        }
        ArrayList arrayList11 = new ArrayList();
        for (Object obj2 : Q) {
            if (((ProductSubImage) obj2).getUrl() != null) {
                z19 = true;
            } else {
                z19 = false;
            }
            if (z19) {
                arrayList11.add(obj2);
            }
        }
        ArrayList arrayList12 = new ArrayList(zr.q.i(arrayList11));
        Iterator it4 = arrayList11.iterator();
        while (it4.hasNext()) {
            String url2 = ((ProductSubImage) it4.next()).getUrl();
            Intrinsics.c(url2);
            arrayList12.add(new xl.l0(url2, "", null, null, "", null, false));
        }
        ProductListImage r11 = entity.r();
        if (r11 != null) {
            list2 = r11.getChip();
        } else {
            list2 = null;
        }
        if (list2 == null) {
            list2 = zr.b0.f39229a;
        }
        ArrayList arrayList13 = new ArrayList();
        for (Object obj3 : list2) {
            ProductImage productImage3 = (ProductImage) obj3;
            if (productImage3.getColorDisplayCode() != null && productImage3.getUrl() != null) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (z18) {
                arrayList13.add(obj3);
            }
        }
        int a11 = zr.k0.a(zr.q.i(arrayList13));
        if (a11 >= 16) {
            i18 = a11;
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap(i18);
        Iterator it5 = arrayList13.iterator();
        while (it5.hasNext()) {
            ProductImage productImage4 = (ProductImage) it5.next();
            String colorDisplayCode2 = productImage4.getColorDisplayCode();
            Intrinsics.c(colorDisplayCode2);
            String url3 = productImage4.getUrl();
            Intrinsics.c(url3);
            linkedHashMap8.put(colorDisplayCode2, url3);
        }
        ProductListImage r12 = entity.r();
        if (r12 != null) {
            list3 = r12.getFeatures();
        } else {
            list3 = null;
        }
        if (list3 == null) {
            list3 = zr.b0.f39229a;
        }
        ArrayList arrayList14 = new ArrayList();
        for (Object obj4 : list3) {
            if (((FeatureImage) obj4).getUrl() != null) {
                z17 = true;
            } else {
                z17 = false;
            }
            if (z17) {
                arrayList14.add(obj4);
            }
        }
        ArrayList arrayList15 = new ArrayList(zr.q.i(arrayList14));
        Iterator it6 = arrayList14.iterator();
        while (true) {
            str = "";
            if (!it6.hasNext()) {
                break;
            }
            FeatureImage featureImage = (FeatureImage) it6.next();
            String url4 = featureImage.getUrl();
            Intrinsics.c(url4);
            String text = featureImage.getText();
            if (text == null) {
                str25 = "";
            } else {
                str25 = text;
            }
            arrayList15.add(new xl.l0(url4, "", null, null, str25, null, false));
        }
        String v4 = entity.v();
        String l10 = entity.l();
        List<String> R = entity.R();
        String A = entity.A();
        s.a aVar = gk.s.Companion;
        String B = entity.B();
        aVar.getClass();
        gk.s a12 = s.a.a(B);
        Iterable iterable = entity.skus;
        if (iterable == null) {
            iterable = zr.b0.f39229a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList16 = new ArrayList(zr.q.i(iterable2));
        Iterator it7 = iterable2.iterator();
        while (it7.hasNext()) {
            ProductSkuCache productSkuCache = (ProductSkuCache) it7.next();
            Intrinsics.c(productSkuCache);
            ProductSalesPrice m4 = productSkuCache.m();
            if (m4 == null || (currency = m4.getCurrency()) == null) {
                str20 = "";
            } else {
                str20 = currency;
            }
            ProductColor d11 = productSkuCache.d();
            if (d11 != null) {
                String code = d11.getCode();
                if (code == null) {
                    str24 = "";
                } else {
                    str24 = code;
                }
                d0Var = new xl.d0(d11.getHidden(), str24, d11.getDisplayCode(), d11.getFilterCode(), d11.getName(), false);
            } else {
                d0Var = null;
            }
            String i19 = productSkuCache.i();
            String a13 = productSkuCache.a();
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
            String r13 = productSkuCache.r();
            ProductSize q10 = productSkuCache.q();
            if (q10 != null) {
                it2 = it7;
                list5 = R;
                str22 = l10;
                str21 = v4;
                w0Var = new xl.w0(q10.getCode(), q10.getDisplayCode(), q10.getName(), q10.getHidden());
            } else {
                it2 = it7;
                str21 = v4;
                str22 = l10;
                list5 = R;
                w0Var = null;
            }
            List<ProductFlag> g4 = productSkuCache.g();
            if (g4 == null) {
                g4 = zr.b0.f39229a;
            }
            List<ProductFlag> list6 = g4;
            ArrayList arrayList17 = new ArrayList(zr.q.i(list6));
            Iterator it8 = list6.iterator();
            while (it8.hasNext()) {
                arrayList17.add(q((ProductFlag) it8.next()));
            }
            ProductPld l11 = productSkuCache.l();
            if (l11 != null) {
                arrayList9 = arrayList15;
                s0Var = new xl.s0(l11.getCode(), l11.getDisplayCode(), l11.getName(), l11.getHidden());
            } else {
                arrayList9 = arrayList15;
                s0Var = null;
            }
            boolean o11 = productSkuCache.o();
            boolean e10 = productSkuCache.e();
            boolean u = productSkuCache.u();
            LimitedPurchase j10 = productSkuCache.j();
            if (j10 == null) {
                qVar = null;
            } else {
                qVar = new xl.q(j10.getQuantity(), j10.getDescription(), null, zr.b0.f39229a);
            }
            ProductSalesPrice m11 = productSkuCache.m();
            if (m11 != null) {
                z15 = m11.getDiscountFlag();
            } else {
                z15 = false;
            }
            Boolean p10 = productSkuCache.p();
            if (p10 != null) {
                z16 = p10.booleanValue();
            } else {
                z16 = true;
            }
            ProductSalesPrice m12 = productSkuCache.m();
            if (m12 != null && (dualDisplayOriginalPrice2 = m12.getDualDisplayOriginalPrice()) != null) {
                f13 = dualDisplayOriginalPrice2.displayedPrice();
            } else {
                f13 = null;
            }
            ProductSalesPrice m13 = productSkuCache.m();
            if (m13 != null && (dualDisplayOriginalPrice = m13.getDualDisplayOriginalPrice()) != null) {
                str23 = dualDisplayOriginalPrice.displayedCurrency();
            } else {
                str23 = null;
            }
            arrayList16.add(new xl.y0(str20, d0Var, i19, a13, r13, d12, d10, w0Var, arrayList17, s0Var, o11, e10, u, false, qVar, z16, Boolean.valueOf(z15), false, f13, str23, productSkuCache.b(), 672768));
            arrayList15 = arrayList9;
            it7 = it2;
            R = list5;
            l10 = str22;
            v4 = str21;
        }
        ArrayList arrayList18 = arrayList15;
        String str26 = v4;
        String str27 = l10;
        List<String> list7 = R;
        String e11 = entity.e();
        String L = entity.L();
        String s10 = entity.s();
        if (s10 == null) {
            str2 = "";
        } else {
            str2 = s10;
        }
        String h = entity.h();
        if (h == null) {
            str3 = "";
        } else {
            str3 = h;
        }
        ProductMaterial t7 = entity.t();
        if (t7 != null) {
            str4 = t7.getComposition();
        } else {
            str4 = null;
        }
        ToMany<ProductColorCache> toMany = entity.colors;
        if (toMany != null) {
            ArrayList arrayList19 = new ArrayList(zr.q.i(toMany));
            for (ProductColorCache productColorCache : toMany) {
                Intrinsics.c(productColorCache);
                String a14 = productColorCache.a();
                if (a14 == null) {
                    str19 = "";
                } else {
                    str19 = a14;
                }
                String b9 = productColorCache.b();
                String c10 = productColorCache.c();
                String f14 = productColorCache.f();
                Boolean i20 = productColorCache.i();
                if (i20 != null) {
                    z14 = i20.booleanValue();
                } else {
                    z14 = false;
                }
                arrayList19.add(new xl.d0(productColorCache.d(), str19, b9, c10, f14, z14));
            }
            arrayList = arrayList19;
        } else {
            arrayList = null;
        }
        String G = entity.G();
        List<ProductSize> P = entity.P();
        if (P != null) {
            List<ProductSize> list8 = P;
            ArrayList arrayList20 = new ArrayList(zr.q.i(list8));
            for (Iterator it9 = list8.iterator(); it9.hasNext(); it9 = it9) {
                ProductSize productSize = (ProductSize) it9.next();
                arrayList20.add(new xl.w0(productSize.getCode(), productSize.getDisplayCode(), productSize.getName(), productSize.getHidden()));
            }
            arrayList2 = arrayList20;
        } else {
            arrayList2 = null;
        }
        String N = entity.N();
        String O = entity.O();
        ProductRating E = entity.E();
        if (E == null) {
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
        ProductMaterial t10 = entity.t();
        if (t10 != null) {
            str5 = t10.getCareInstruction();
        } else {
            str5 = null;
        }
        List<ProductFlag> k10 = entity.k();
        if (k10 != null) {
            List<ProductFlag> list9 = k10;
            ArrayList arrayList21 = new ArrayList(zr.q.i(list9));
            Iterator it10 = list9.iterator();
            while (it10.hasNext()) {
                arrayList21.add(q((ProductFlag) it10.next()));
            }
            arrayList3 = arrayList21;
        } else {
            arrayList3 = null;
        }
        List<ProductPld> x10 = entity.x();
        if (x10 != null) {
            List<ProductPld> list10 = x10;
            ArrayList arrayList22 = new ArrayList(zr.q.i(list10));
            for (Iterator it11 = list10.iterator(); it11.hasNext(); it11 = it11) {
                ProductPld productPld = (ProductPld) it11.next();
                arrayList22.add(new xl.s0(productPld.getCode(), productPld.getDisplayCode(), productPld.getName(), productPld.getHidden()));
            }
            arrayList4 = arrayList22;
        } else {
            arrayList4 = null;
        }
        zr.b0 b0Var = zr.b0.f39229a;
        boolean I = entity.I();
        Map<String, ProductAlteration> c11 = entity.c();
        if (c11 != null) {
            linkedHashMap3 = new LinkedHashMap(zr.k0.a(c11.size()));
            Iterator it12 = c11.entrySet().iterator();
            while (it12.hasNext()) {
                Map.Entry entry = (Map.Entry) it12.next();
                Object key = entry.getKey();
                ProductAlteration productAlteration = (ProductAlteration) entry.getValue();
                String groupId = productAlteration.getGroupId();
                if (groupId == null) {
                    str11 = str;
                } else {
                    str11 = groupId;
                }
                String positionName = productAlteration.getPositionName();
                if (positionName == null) {
                    str12 = str;
                } else {
                    str12 = positionName;
                }
                String unit = productAlteration.getUnit();
                if (unit == null) {
                    str13 = str;
                } else {
                    str13 = unit;
                }
                Boolean alterationRequired = productAlteration.getAlterationRequired();
                if (alterationRequired != null) {
                    z12 = alterationRequired.booleanValue();
                } else {
                    z12 = false;
                }
                List<ProductAlterationMethod> methods = productAlteration.getMethods();
                if (methods == null) {
                    methods = zr.b0.f39229a;
                }
                Iterator it13 = it12;
                String str28 = e11;
                DecimalFormat decimalFormat = new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.ENGLISH));
                List<ProductAlterationMethod> list11 = methods;
                ArrayList arrayList23 = new ArrayList(zr.q.i(list11));
                Iterator it14 = list11.iterator();
                while (it14.hasNext()) {
                    ProductAlterationMethod productAlterationMethod = (ProductAlterationMethod) it14.next();
                    Integer id2 = productAlterationMethod.getId();
                    if (id2 != null) {
                        i17 = id2.intValue();
                    } else {
                        i17 = 0;
                    }
                    String name = productAlterationMethod.getName();
                    if (name == null) {
                        str14 = str;
                    } else {
                        str14 = name;
                    }
                    String plu = productAlterationMethod.getPlu();
                    if (plu == null) {
                        str15 = str;
                    } else {
                        str15 = plu;
                    }
                    ProductAlterationPrice price = productAlterationMethod.getPrice();
                    if (price != null) {
                        it = it14;
                        String currency2 = price.getCurrency();
                        arrayList8 = arrayList16;
                        if (currency2 == null) {
                            str18 = str;
                        } else {
                            str18 = currency2;
                        }
                        Double value = price.getValue();
                        linkedHashMap5 = linkedHashMap7;
                        linkedHashMap6 = linkedHashMap8;
                        if (value != null) {
                            f12 = (float) value.doubleValue();
                        } else {
                            f12 = 0.0f;
                        }
                        ProductAlterationRebateInfo rebateInfo = price.getRebateInfo();
                        if (rebateInfo != null) {
                            arrayList7 = arrayList12;
                            Double rebateThreshold = rebateInfo.getRebateThreshold();
                            Intrinsics.c(rebateThreshold);
                            z13 = z10;
                            str16 = o10;
                            float doubleValue = (float) rebateThreshold.doubleValue();
                            Double priceWithRebate = rebateInfo.getPriceWithRebate();
                            Intrinsics.c(priceWithRebate);
                            str17 = str;
                            xVar = new xl.x(doubleValue, (float) priceWithRebate.doubleValue());
                        } else {
                            arrayList7 = arrayList12;
                            z13 = z10;
                            str16 = o10;
                            str17 = str;
                            xVar = null;
                        }
                        wVar = new xl.w(str18, f12, xVar);
                    } else {
                        arrayList7 = arrayList12;
                        arrayList8 = arrayList16;
                        it = it14;
                        z13 = z10;
                        str16 = o10;
                        linkedHashMap5 = linkedHashMap7;
                        linkedHashMap6 = linkedHashMap8;
                        str17 = str;
                        wVar = null;
                    }
                    List<Float> lengths = productAlterationMethod.getLengths();
                    if (lengths == null) {
                        lengths = zr.b0.f39229a;
                    }
                    List<Float> list12 = lengths;
                    ArrayList arrayList24 = new ArrayList(zr.q.i(list12));
                    Iterator it15 = list12.iterator();
                    while (it15.hasNext()) {
                        arrayList24.add(decimalFormat.format(Float.valueOf(((Number) it15.next()).floatValue())));
                    }
                    arrayList23.add(new xl.v(i17, str14, str15, wVar, arrayList24));
                    str = str17;
                    it14 = it;
                    arrayList16 = arrayList8;
                    linkedHashMap7 = linkedHashMap5;
                    linkedHashMap8 = linkedHashMap6;
                    arrayList12 = arrayList7;
                    z10 = z13;
                    o10 = str16;
                }
                linkedHashMap3.put(key, new xl.u(str11, str12, str13, z12, arrayList23));
                it12 = it13;
                e11 = str28;
                linkedHashMap8 = linkedHashMap8;
            }
            arrayList5 = arrayList12;
            str6 = e11;
            arrayList6 = arrayList16;
            z11 = z10;
            str7 = o10;
            linkedHashMap = linkedHashMap7;
            linkedHashMap2 = linkedHashMap8;
            str8 = str;
        } else {
            arrayList5 = arrayList12;
            str6 = e11;
            arrayList6 = arrayList16;
            z11 = z10;
            str7 = o10;
            linkedHashMap = linkedHashMap7;
            linkedHashMap2 = linkedHashMap8;
            str8 = "";
            linkedHashMap3 = null;
        }
        if (linkedHashMap3 == null) {
            linkedHashMap4 = zr.l0.d();
        } else {
            linkedHashMap4 = linkedHashMap3;
        }
        SalesPriceSummary z21 = entity.z();
        if (z21 != null) {
            f10 = Float.valueOf(z21.getPrice());
        } else {
            f10 = null;
        }
        SalesPriceSummary z22 = entity.z();
        if (z22 != null) {
            str9 = z22.getCurrency();
        } else {
            str9 = null;
        }
        SalesPriceSummary z23 = entity.z();
        if (z23 != null && (dualDisplayOriginPrice2 = z23.getDualDisplayOriginPrice()) != null) {
            f11 = dualDisplayOriginPrice2.displayedPrice();
        } else {
            f11 = null;
        }
        SalesPriceSummary z24 = entity.z();
        if (z24 != null && (dualDisplayOriginPrice = z24.getDualDisplayOriginPrice()) != null) {
            str10 = dualDisplayOriginPrice.displayedCurrency();
        } else {
            str10 = null;
        }
        boolean T = entity.T();
        String D = entity.D();
        String C = entity.C();
        if (D == null) {
            D = str8;
        }
        if (C == null) {
            C = str8;
        }
        xl.o0 o0Var = new xl.o0(D, str8, C);
        CmsPromotionalMessage f15 = entity.f();
        if (f15 != null) {
            list4 = f15.getBody();
        } else {
            list4 = null;
        }
        ArrayList arrayList25 = new ArrayList();
        ArrayList arrayList26 = new ArrayList();
        if (list4 != null) {
            eVar = null;
            for (CmsPromotionalMessageBody cmsPromotionalMessageBody : list4) {
                CmsPromotionalMessagePosition position = cmsPromotionalMessageBody.getPosition();
                if (position == null) {
                    i16 = -1;
                } else {
                    i16 = a.f34782a[position.ordinal()];
                }
                if (i16 != 1) {
                    if (i16 != 2) {
                        if (i16 == 3) {
                            ek.h1 i21 = i(cmsPromotionalMessageBody.getComponents(), null);
                            if (n(cmsPromotionalMessageBody.getContent(), null).isEmpty()) {
                                nVar = null;
                            } else {
                                nVar = (ek.n) zr.z.t(n(cmsPromotionalMessageBody.getContent(), null));
                            }
                            arrayList26.add(new xl.e(i21, nVar));
                        }
                    } else {
                        ek.h1 i22 = i(cmsPromotionalMessageBody.getComponents(), null);
                        if (n(cmsPromotionalMessageBody.getContent(), null).isEmpty()) {
                            nVar2 = null;
                        } else {
                            nVar2 = (ek.n) zr.z.t(n(cmsPromotionalMessageBody.getContent(), null));
                        }
                        eVar = new xl.e(i22, nVar2);
                    }
                } else {
                    ek.h1 i23 = i(cmsPromotionalMessageBody.getComponents(), null);
                    if (n(cmsPromotionalMessageBody.getContent(), null).isEmpty()) {
                        nVar3 = null;
                    } else {
                        nVar3 = (ek.n) zr.z.t(n(cmsPromotionalMessageBody.getContent(), null));
                    }
                    arrayList25.add(new xl.e(i23, nVar3));
                }
            }
        } else {
            eVar = null;
        }
        return new xl.y(z11, str7, (xl.y0) null, linkedHashMap, arrayList5, linkedHashMap2, arrayList18, str26, str27, list7, A, a12, arrayList6, str6, L, str2, str3, str4, arrayList, G, arrayList2, N, O, arrayList4, u0Var, arrayList3, str5, b0Var, I, linkedHashMap4, f10, str9, f11, str10, (String) null, o0Var, (xl.n0) null, T, (List) null, (List) null, (xl.h1) null, (Breadcrumbs) null, new xl.d(arrayList25, eVar, arrayList26), entity.i(), 2004);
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

    public final String d(String str) {
        StringBuilder m4;
        if (kotlin.text.n.p(str, "/")) {
            m4 = a0.a.o(h());
        } else {
            m4 = a2.p.m(h(), "/");
        }
        m4.append(str);
        return m4.toString();
    }

    public final ArrayList e(jh.m mVar) {
        List<CmsContentEr> r10;
        if (mVar != null && (r10 = r(mVar)) != null && (!r10.isEmpty())) {
            return f(r10);
        }
        return null;
    }

    public final ArrayList f(List list) {
        ArrayList arrayList = null;
        if (list != null && (!list.isEmpty())) {
            ArrayList n10 = n(list, null);
            arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(zr.q.i(n10));
            Iterator it = n10.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(arrayList.add(((ek.n) it.next()).f13133a)));
            }
        }
        return arrayList;
    }

    public final String g(String str) {
        String str2;
        boolean a10;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        boolean z10 = true;
        if (Intrinsics.a(str2, "/")) {
            a10 = true;
        } else {
            a10 = Intrinsics.a(str2, h());
        }
        if (!a10) {
            z10 = Intrinsics.a(str2, h() + "/");
        }
        if (z10) {
            str = d("/app/home");
        } else if (!kotlin.text.n.p(str2, (String) this.f34778c.getValue())) {
            str = d(str2);
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String h() {
        return ((String) this.f34779d.getValue()) + "/" + ((String) this.f34780e.getValue()) + "/" + ((String) this.f34781f.getValue());
    }

    public final ek.h1 i(CmsContentEr cmsContentEr, CmsContentEr cmsContentEr2) {
        List<String> list;
        List<String> list2;
        List<String> list3;
        CmsContentVariantType cmsContentVariantType;
        String str = null;
        if (cmsContentEr != null) {
            list = cmsContentEr.getDefault();
        } else {
            list = null;
        }
        if (cmsContentEr != null) {
            list2 = cmsContentEr.getDeprioritized();
        } else {
            list2 = null;
        }
        if (cmsContentEr != null) {
            list3 = cmsContentEr.getPrioritized();
        } else {
            list3 = null;
        }
        y.a aVar = ek.y.Companion;
        if (cmsContentEr2 != null) {
            cmsContentVariantType = cmsContentEr2.getVariant();
        } else {
            cmsContentVariantType = null;
        }
        aVar.getClass();
        ek.y a10 = y.a.a(cmsContentVariantType);
        i.a aVar2 = fk.i.Companion;
        if (cmsContentEr2 != null) {
            str = cmsContentEr2.getAlignment();
        }
        aVar2.getClass();
        return new ek.h1(list, list2, list3, new ek.r(a10, i.a.a(str)));
    }

    public final ek.v0 j(CmsContentEr cmsContentEr, CmsContentEr cmsContentEr2) {
        String str;
        String str2;
        String str3;
        String str4;
        CmsContentVariantType cmsContentVariantType;
        if (cmsContentEr != null) {
            String alt = cmsContentEr.getAlt();
            Integer height = cmsContentEr.getHeight();
            String a10 = lj.o0.a(cmsContentEr.getSrc());
            if (a10 == null) {
                str = "";
            } else {
                str = a10;
            }
            CmsContentType type = cmsContentEr.getType();
            String str5 = null;
            if (type != null) {
                str2 = type.getKey();
            } else {
                str2 = null;
            }
            Integer width = cmsContentEr.getWidth();
            String a11 = lj.o0.a(cmsContentEr.getVideoUrl());
            if (a11 == null) {
                str3 = "";
            } else {
                str3 = a11;
            }
            String a12 = lj.o0.a(cmsContentEr.getPosterImage());
            if (a12 == null) {
                str4 = "";
            } else {
                str4 = a12;
            }
            String altText = cmsContentEr.getAltText();
            String aspectRatio = cmsContentEr.getAspectRatio();
            Boolean loop = cmsContentEr.getLoop();
            Boolean progressBar = cmsContentEr.getProgressBar();
            CmsContentVariantType variant = cmsContentEr.getVariant();
            y.a aVar = ek.y.Companion;
            if (cmsContentEr2 != null) {
                cmsContentVariantType = cmsContentEr2.getVariant();
            } else {
                cmsContentVariantType = null;
            }
            aVar.getClass();
            ek.y a13 = y.a.a(cmsContentVariantType);
            i.a aVar2 = fk.i.Companion;
            if (cmsContentEr2 != null) {
                str5 = cmsContentEr2.getAlignment();
            }
            aVar2.getClass();
            return new ek.v0(alt, height, str, str2, width, str3, str4, altText, aspectRatio, loop, progressBar, variant, new ek.r(a13, i.a.a(str5)));
        }
        return new ek.v0(0);
    }

    public final ek.t k(String str, String str2, String str3, String str4) {
        if (str != null) {
            if (str2 == null) {
                str2 = "";
            }
            return new ek.c(new t.a(str2, g(str), str3, str4, 94));
        }
        return new ek.e1();
    }

    public final ek.t l(CmsContentEr cmsContentEr) {
        if (lj.o0.f(cmsContentEr.getHref())) {
            return new ek.c(new t.a(null, g(cmsContentEr.getHref()), cmsContentEr.getGaCategory(), cmsContentEr.getGaLabel(), 95));
        }
        return new ek.e1();
    }

    public final ek.t m(CmsContentEr cmsContentEr) {
        if (lj.o0.f(cmsContentEr.getUrl())) {
            return new ek.c(new t.a(null, g(cmsContentEr.getUrl()), cmsContentEr.getGaCategory(), cmsContentEr.getGaLabel(), 95));
        }
        return new ek.e1();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0035. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:271:0x07d2  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x07f3  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x07e2  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029c  */
    /* JADX WARN: Type inference failed for: r8v14, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList n(List list, CmsContentEr cmsContentEr) {
        int i10;
        t tVar;
        Iterator it;
        CmsContentVariantType cmsContentVariantType;
        String str;
        CmsContentVariantType cmsContentVariantType2;
        String str2;
        String str3;
        CmsContentEr cmsContentEr2;
        String str4;
        ek.o oVar;
        ek.o0 o0Var;
        CmsContentVariantType cmsContentVariantType3;
        String str5;
        CmsContentEr cmsContentEr3;
        ek.j0 j0Var;
        CmsContentVariantType cmsContentVariantType4;
        String str6;
        ek.o oVar2;
        CmsContentVariantType cmsContentVariantType5;
        String str7;
        ?? r82;
        String str8;
        CmsContentVariantType cmsContentVariantType6;
        String str9;
        ArrayList arrayList;
        int i11;
        CmsContentEr cmsContentEr4;
        String str10;
        String str11;
        String str12;
        CmsContentEr cmsContentEr5;
        CmsContentVariantType cmsContentVariantType7;
        String str13;
        ek.i iVar;
        List<CmsContentEr> media;
        String description;
        String title;
        ek.i iVar2;
        String str14;
        String str15;
        String str16;
        String str17;
        CmsContentEr cmsContentEr6;
        CmsContentVariantType cmsContentVariantType8;
        String str18;
        CmsContentEr cmsContentEr7;
        List<CmsContentEr> media2;
        CmsContentEr cmsContentEr8;
        String caption;
        CmsContentEr cmsContentEr9;
        String description2;
        CmsContentEr cmsContentEr10;
        String title2;
        CmsContentEr cmsContentEr11;
        ArrayList arrayList2;
        ek.n1 n1Var;
        String str19;
        String str20;
        CmsContentEr cmsContentEr12;
        String str21;
        CmsContentVariantType cmsContentVariantType9;
        String str22;
        CmsContentType type;
        List<CmsContentEr> media3;
        String str23;
        int colorRes;
        int colorRes2;
        int colorRes3;
        ArrayList arrayList3;
        int colorRes4;
        ek.u uVar;
        String productName;
        String str24;
        CmsContentVariantType cmsContentVariantType10;
        String str25;
        String str26;
        CmsContentVariantType cmsContentVariantType11;
        String str27;
        String str28;
        CmsContentVariantType cmsContentVariantType12;
        String str29;
        String str30;
        CmsContentVariantType cmsContentVariantType13;
        String str31;
        String str32;
        CmsContentVariantType cmsContentVariantType14;
        String str33;
        String str34;
        CmsContentVariantType cmsContentVariantType15;
        String str35;
        String str36;
        ek.o oVar3;
        CmsContentVariantType cmsContentVariantType16;
        String str37;
        String str38;
        String str39;
        String str40;
        CmsContentVariantType cmsContentVariantType17;
        String str41;
        String str42;
        CmsContentVariantType cmsContentVariantType18;
        String str43;
        String str44;
        CmsContentVariantType cmsContentVariantType19;
        String str45;
        String str46;
        String str47;
        String str48;
        String str49;
        boolean z10;
        CmsContentVariantType cmsContentVariantType20;
        String str50;
        String str51;
        CmsContentVariantType cmsContentVariantType21;
        String str52;
        String str53;
        CmsContentVariantType cmsContentVariantType22;
        String str54;
        CmsContentVariantType cmsContentVariantType23;
        String str55;
        CmsContentVariantType cmsContentVariantType24;
        String str56;
        CmsContentVariantType cmsContentVariantType25;
        String str57;
        t tVar2 = this;
        ArrayList arrayList4 = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            t tVar3 = tVar2;
            while (it2.hasNext()) {
                CmsContentEr cmsContentEr13 = (CmsContentEr) it2.next();
                CmsContentType type2 = cmsContentEr13.getType();
                if (type2 == null) {
                    i10 = -1;
                } else {
                    i10 = a.f34783b[type2.ordinal()];
                }
                boolean z11 = false;
                boolean z12 = true;
                switch (i10) {
                    case 1:
                        tVar = tVar2;
                        it = it2;
                        CmsContentType type3 = cmsContentEr13.getType();
                        if (type3 != null) {
                            type3.getKey();
                        }
                        h.a aVar = fk.h.Companion;
                        String margin = cmsContentEr13.getMargin();
                        aVar.getClass();
                        fk.h hVar = fk.h.FULL;
                        if (!Intrinsics.a(margin, hVar.getKey())) {
                            fk.h hVar2 = fk.h.Inner;
                            if (Intrinsics.a(margin, hVar2.getKey())) {
                                hVar = hVar2;
                            }
                        }
                        y.a aVar2 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType = null;
                        }
                        aVar2.getClass();
                        ek.y a10 = y.a.a(cmsContentVariantType);
                        i.a aVar3 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str = cmsContentEr.getAlignment();
                        } else {
                            str = null;
                        }
                        aVar3.getClass();
                        arrayList4.add(new ek.n(new ek.z(hVar, new ek.r(a10, i.a.a(str))), zr.b0.f39229a));
                        break;
                    case 2:
                        tVar = tVar2;
                        it = it2;
                        CmsContentType type4 = cmsContentEr13.getType();
                        if (type4 != null) {
                            type4.getKey();
                        }
                        l1.a aVar4 = ek.l1.Companion;
                        CmsContentVariantType variant = cmsContentEr13.getVariant();
                        aVar4.getClass();
                        arrayList4.add(new ek.n(new ek.k1(l1.a.a(variant)), new ek.e1()));
                        break;
                    case 3:
                        tVar = tVar2;
                        it = it2;
                        String title3 = cmsContentEr13.getTitle();
                        cmsContentEr13.getHtmlTag();
                        CmsContentType type5 = cmsContentEr13.getType();
                        if (type5 != null) {
                            type5.getKey();
                        }
                        String s10 = tVar3.s(cmsContentEr13.getLinkText());
                        String g4 = tVar3.g(cmsContentEr13.getUrl());
                        w.a aVar5 = ek.w.Companion;
                        String htmlTag = cmsContentEr13.getHtmlTag();
                        aVar5.getClass();
                        ek.w a11 = w.a.a(htmlTag);
                        cmsContentEr13.getGaCategory();
                        cmsContentEr13.getGaLabel();
                        g.a aVar6 = fk.g.Companion;
                        String displayType = cmsContentEr13.getDisplayType();
                        aVar6.getClass();
                        fk.g a12 = g.a.a(displayType);
                        ArrayList e10 = tVar3.e(cmsContentEr13.getCustomContent());
                        cmsContentEr13.getTarget();
                        ek.t m4 = tVar3.m(cmsContentEr13);
                        y.a aVar7 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType2 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType2 = null;
                        }
                        aVar7.getClass();
                        ek.y a13 = y.a.a(cmsContentVariantType2);
                        i.a aVar8 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str2 = cmsContentEr.getAlignment();
                        } else {
                            str2 = null;
                        }
                        aVar8.getClass();
                        ek.x xVar = new ek.x(title3, s10, g4, a11, a12, e10, new ek.r(a13, i.a.a(str2)), m4);
                        arrayList4.add(new ek.n(xVar, tVar3.k(xVar.f13266c, xVar.f13264a, "blank", "blank")));
                        break;
                    case 4:
                        tVar = tVar2;
                        it = it2;
                        arrayList4.addAll(tVar3.n(cmsContentEr13.getContent(), cmsContentEr13));
                        break;
                    case 5:
                        tVar = tVar2;
                        it = it2;
                        ek.o0 o10 = tVar3.o(cmsContentEr13, cmsContentEr);
                        arrayList4.add(new ek.n(o10, tVar3.k(o10.f13159e, o10.f13155a, o10.f13160f, o10.f13161i)));
                        break;
                    case 6:
                        it = it2;
                        String title4 = cmsContentEr13.getTitle();
                        if (title4 == null) {
                            str3 = "";
                        } else {
                            str3 = title4;
                        }
                        String description3 = cmsContentEr13.getDescription();
                        String caption2 = cmsContentEr13.getCaption();
                        List<CmsContentEr> media4 = cmsContentEr13.getMedia();
                        if (media4 != null) {
                            cmsContentEr2 = (CmsContentEr) zr.z.v(media4);
                        } else {
                            cmsContentEr2 = null;
                        }
                        tVar = this;
                        ek.v0 j10 = tVar.j(cmsContentEr2, cmsContentEr);
                        CmsContentType type6 = cmsContentEr13.getType();
                        if (type6 != null) {
                            str4 = type6.getKey();
                        } else {
                            str4 = null;
                        }
                        ArrayList f10 = tVar.f(cmsContentEr13.getMedia());
                        if (f10 != null) {
                            oVar = (ek.o) zr.z.v(f10);
                        } else {
                            oVar = null;
                        }
                        CmsContentVariantType variant2 = cmsContentEr13.getVariant();
                        List<CmsContentEr> r10 = tVar.r(cmsContentEr13.getLinkText());
                        if (r10 != null && (cmsContentEr3 = (CmsContentEr) zr.z.v(r10)) != null) {
                            o0Var = tVar.o(cmsContentEr3, cmsContentEr);
                        } else {
                            o0Var = null;
                        }
                        y.a aVar9 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType3 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType3 = null;
                        }
                        aVar9.getClass();
                        ek.y a14 = y.a.a(cmsContentVariantType3);
                        i.a aVar10 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str5 = cmsContentEr.getAlignment();
                        } else {
                            str5 = null;
                        }
                        aVar10.getClass();
                        arrayList4.add(new ek.n(new ek.j0(str3, description3, caption2, j10, str4, oVar, variant2, o0Var, new ek.r(a14, i.a.a(str5)), 32), zr.b0.f39229a));
                        tVar3 = tVar;
                        break;
                    case 7:
                        it = it2;
                        ArrayList e11 = tVar3.e(cmsContentEr13.getChildren());
                        String gaCategory = cmsContentEr13.getGaCategory();
                        String gaLabel = cmsContentEr13.getGaLabel();
                        CmsContentType type7 = cmsContentEr13.getType();
                        if (type7 != null) {
                            type7.getKey();
                        }
                        String g10 = tVar3.g(cmsContentEr13.getUrl());
                        if (e11 != null && (oVar2 = (ek.o) zr.z.v(e11)) != null) {
                            if (oVar2 instanceof ek.j0) {
                                j0Var = (ek.j0) oVar2;
                            } else {
                                j0Var = new ek.j0("", "", "", null, null, null, null, null, null, 1016);
                            }
                        } else {
                            j0Var = new ek.j0("", "", "", null, null, null, null, null, null, 1016);
                        }
                        ek.j0 j0Var2 = j0Var;
                        cmsContentEr13.getTarget();
                        String subCategoryId = cmsContentEr13.getSubCategoryId();
                        ek.t m7 = tVar3.m(cmsContentEr13);
                        y.a aVar11 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType4 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType4 = null;
                        }
                        aVar11.getClass();
                        ek.y a15 = y.a.a(cmsContentVariantType4);
                        i.a aVar12 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str6 = cmsContentEr.getAlignment();
                        } else {
                            str6 = null;
                        }
                        aVar12.getClass();
                        arrayList4.add(new ek.n(new ek.n0(gaCategory, gaLabel, g10, j0Var2, e11, subCategoryId, m7, new ek.r(a15, i.a.a(str6))), zr.b0.f39229a));
                        tVar = this;
                        tVar3 = tVar;
                        break;
                    case 8:
                        it = it2;
                        ArrayList e12 = tVar3.e(cmsContentEr13.getChildren());
                        CmsContentType type8 = cmsContentEr13.getType();
                        if (type8 != null) {
                            type8.getKey();
                        }
                        CmsContentVariantType variant3 = cmsContentEr13.getVariant();
                        Boolean loop = cmsContentEr13.getLoop();
                        y.a aVar13 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType5 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType5 = null;
                        }
                        aVar13.getClass();
                        ek.y a16 = y.a.a(cmsContentVariantType5);
                        i.a aVar14 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str7 = cmsContentEr.getAlignment();
                        } else {
                            str7 = null;
                        }
                        aVar14.getClass();
                        arrayList4.add(new ek.n(new ek.c0(e12, variant3, loop, new ek.r(a16, i.a.a(str7))), zr.b0.f39229a));
                        tVar = this;
                        break;
                    case 9:
                        it = it2;
                        List<CmsContentEr> r11 = tVar3.r(cmsContentEr13.getChildren());
                        if (r11 != null) {
                            List<CmsContentEr> list2 = r11;
                            r82 = new ArrayList(zr.q.i(list2));
                            for (CmsContentEr cmsContentEr14 : list2) {
                                List<CmsContentEr> r12 = tVar3.r(cmsContentEr14.getChildren());
                                if (r12 != null && (cmsContentEr11 = (CmsContentEr) zr.z.v(r12)) != null) {
                                    List<CmsContentEr> r13 = tVar3.r(cmsContentEr11.getChildren());
                                    if (r13 != null) {
                                        List<CmsContentEr> list3 = r13;
                                        arrayList2 = new ArrayList(zr.q.i(list3));
                                        for (CmsContentEr cmsContentEr15 : list3) {
                                            List<CmsContentEr> r14 = tVar3.r(cmsContentEr15.getChildren());
                                            if (r14 != null) {
                                                CmsContentEr cmsContentEr16 = (CmsContentEr) zr.z.v(r14);
                                                if (cmsContentEr16 != null) {
                                                    str19 = cmsContentEr16.getTitle();
                                                } else {
                                                    str19 = null;
                                                }
                                                String gaCategory2 = cmsContentEr15.getGaCategory();
                                                String gaLabel2 = cmsContentEr15.getGaLabel();
                                                if (cmsContentEr16 != null) {
                                                    str20 = cmsContentEr16.getDescription();
                                                } else {
                                                    str20 = null;
                                                }
                                                if (cmsContentEr16 != null && (media3 = cmsContentEr16.getMedia()) != null) {
                                                    cmsContentEr12 = (CmsContentEr) zr.z.v(media3);
                                                } else {
                                                    cmsContentEr12 = null;
                                                }
                                                ek.v0 j11 = tVar3.j(cmsContentEr12, cmsContentEr);
                                                if (cmsContentEr16 != null && (type = cmsContentEr16.getType()) != null) {
                                                    str21 = type.getKey();
                                                } else {
                                                    str21 = null;
                                                }
                                                String g11 = tVar3.g(cmsContentEr15.getUrl());
                                                y.a aVar15 = ek.y.Companion;
                                                if (cmsContentEr != null) {
                                                    cmsContentVariantType9 = cmsContentEr.getVariant();
                                                } else {
                                                    cmsContentVariantType9 = null;
                                                }
                                                aVar15.getClass();
                                                ek.y a17 = y.a.a(cmsContentVariantType9);
                                                i.a aVar16 = fk.i.Companion;
                                                if (cmsContentEr != null) {
                                                    str22 = cmsContentEr.getAlignment();
                                                } else {
                                                    str22 = null;
                                                }
                                                aVar16.getClass();
                                                n1Var = new ek.n1(gaCategory2, gaLabel2, str19, str20, j11, str21, g11, new ek.r(a17, i.a.a(str22)), 96);
                                            } else {
                                                n1Var = new ek.n1(null, null, null, null, null, null, null, null, 1023);
                                            }
                                            arrayList2.add(n1Var);
                                        }
                                    } else {
                                        arrayList2 = null;
                                    }
                                    arrayList = arrayList2;
                                } else {
                                    arrayList = null;
                                }
                                CmsContentType type9 = cmsContentEr14.getType();
                                if (type9 == null) {
                                    i11 = -1;
                                } else {
                                    i11 = a.f34783b[type9.ordinal()];
                                }
                                if (i11 != 7) {
                                    if (i11 != 27) {
                                        iVar2 = new ek.i(null, null, null, null, null, null, null, null, null, null, 4095);
                                        r82.add(iVar2);
                                    } else {
                                        CmsContentType type10 = cmsContentEr14.getType();
                                        if (type10 != null) {
                                            str14 = type10.getKey();
                                        } else {
                                            str14 = null;
                                        }
                                        String gaCategory3 = cmsContentEr14.getGaCategory();
                                        String gaLabel3 = cmsContentEr14.getGaLabel();
                                        List<CmsContentEr> content = cmsContentEr14.getContent();
                                        if (content == null || (cmsContentEr10 = (CmsContentEr) zr.z.v(content)) == null || (title2 = cmsContentEr10.getTitle()) == null) {
                                            str15 = "";
                                        } else {
                                            str15 = title2;
                                        }
                                        List<CmsContentEr> content2 = cmsContentEr14.getContent();
                                        if (content2 == null || (cmsContentEr9 = (CmsContentEr) zr.z.v(content2)) == null || (description2 = cmsContentEr9.getDescription()) == null) {
                                            str16 = "";
                                        } else {
                                            str16 = description2;
                                        }
                                        List<CmsContentEr> content3 = cmsContentEr14.getContent();
                                        if (content3 == null || (cmsContentEr8 = (CmsContentEr) zr.z.v(content3)) == null || (caption = cmsContentEr8.getCaption()) == null) {
                                            str17 = "";
                                        } else {
                                            str17 = caption;
                                        }
                                        List<CmsContentEr> content4 = cmsContentEr14.getContent();
                                        if (content4 != null && (cmsContentEr7 = (CmsContentEr) zr.z.v(content4)) != null && (media2 = cmsContentEr7.getMedia()) != null) {
                                            cmsContentEr6 = (CmsContentEr) zr.z.v(media2);
                                        } else {
                                            cmsContentEr6 = null;
                                        }
                                        ek.v0 j12 = tVar3.j(cmsContentEr6, cmsContentEr);
                                        y.a aVar17 = ek.y.Companion;
                                        if (cmsContentEr != null) {
                                            cmsContentVariantType8 = cmsContentEr.getVariant();
                                        } else {
                                            cmsContentVariantType8 = null;
                                        }
                                        aVar17.getClass();
                                        ek.y a18 = y.a.a(cmsContentVariantType8);
                                        i.a aVar18 = fk.i.Companion;
                                        if (cmsContentEr != null) {
                                            str18 = cmsContentEr.getAlignment();
                                        } else {
                                            str18 = null;
                                        }
                                        aVar18.getClass();
                                        iVar = new ek.i(gaCategory3, gaLabel3, str15, str16, str17, j12, arrayList, str14, "", new ek.r(a18, i.a.a(str18)), 384);
                                    }
                                } else {
                                    List<CmsContentEr> r15 = tVar3.r(cmsContentEr14.getChildren());
                                    if (r15 != null) {
                                        cmsContentEr4 = (CmsContentEr) zr.z.v(r15);
                                    } else {
                                        cmsContentEr4 = null;
                                    }
                                    CmsContentType type11 = cmsContentEr14.getType();
                                    if (type11 != null) {
                                        str10 = type11.getKey();
                                    } else {
                                        str10 = null;
                                    }
                                    String gaCategory4 = cmsContentEr14.getGaCategory();
                                    String gaLabel4 = cmsContentEr14.getGaLabel();
                                    if (cmsContentEr4 == null || (title = cmsContentEr4.getTitle()) == null) {
                                        str11 = "";
                                    } else {
                                        str11 = title;
                                    }
                                    if (cmsContentEr4 == null || (description = cmsContentEr4.getDescription()) == null) {
                                        str12 = "";
                                    } else {
                                        str12 = description;
                                    }
                                    if (cmsContentEr4 != null && (media = cmsContentEr4.getMedia()) != null) {
                                        cmsContentEr5 = (CmsContentEr) zr.z.v(media);
                                    } else {
                                        cmsContentEr5 = null;
                                    }
                                    ek.v0 j13 = tVar3.j(cmsContentEr5, cmsContentEr);
                                    String g12 = tVar3.g(cmsContentEr14.getUrl());
                                    y.a aVar19 = ek.y.Companion;
                                    if (cmsContentEr != null) {
                                        cmsContentVariantType7 = cmsContentEr.getVariant();
                                    } else {
                                        cmsContentVariantType7 = null;
                                    }
                                    aVar19.getClass();
                                    ek.y a19 = y.a.a(cmsContentVariantType7);
                                    i.a aVar20 = fk.i.Companion;
                                    if (cmsContentEr != null) {
                                        str13 = cmsContentEr.getAlignment();
                                    } else {
                                        str13 = null;
                                    }
                                    aVar20.getClass();
                                    iVar = new ek.i(gaCategory4, gaLabel4, str11, str12, "", j13, null, str10, g12, new ek.r(a19, i.a.a(str13)), 448);
                                }
                                iVar2 = iVar;
                                r82.add(iVar2);
                            }
                        } else {
                            r82 = zr.b0.f39229a;
                        }
                        CmsContentType type12 = cmsContentEr13.getType();
                        if (type12 != null) {
                            str8 = type12.getKey();
                        } else {
                            str8 = null;
                        }
                        y.a aVar21 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType6 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType6 = null;
                        }
                        aVar21.getClass();
                        ek.y a20 = y.a.a(cmsContentVariantType6);
                        i.a aVar22 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str9 = cmsContentEr.getAlignment();
                        } else {
                            str9 = null;
                        }
                        aVar22.getClass();
                        arrayList4.add(new ek.n(new ek.k(r82, str8, new ek.r(a20, i.a.a(str9))), zr.b0.f39229a));
                        tVar = this;
                        break;
                    case 10:
                        it = it2;
                        CmsContentType type13 = cmsContentEr13.getType();
                        if (type13 != null) {
                            str23 = type13.getKey();
                        } else {
                            str23 = null;
                        }
                        ArrayList e13 = tVar3.e(cmsContentEr13.getChildren());
                        String copyrightText = cmsContentEr13.getCopyrightText();
                        s.a aVar23 = ek.s.Companion;
                        String copyrightTextColor = cmsContentEr13.getCopyrightTextColor();
                        aVar23.getClass();
                        ek.s sVar = ek.s.WHITE;
                        if (Intrinsics.a(copyrightTextColor, sVar.getColor())) {
                            colorRes = sVar.getColorRes();
                        } else {
                            colorRes = ek.s.BLACK.getColorRes();
                        }
                        Integer valueOf = Integer.valueOf(colorRes);
                        String description4 = cmsContentEr13.getDescription();
                        String modelName = cmsContentEr13.getModelName();
                        c1.a aVar24 = ek.c1.Companion;
                        String modelNameColor = cmsContentEr13.getModelNameColor();
                        aVar24.getClass();
                        ek.c1 c1Var = ek.c1.WHITE;
                        if (Intrinsics.a(modelNameColor, c1Var.getColor())) {
                            colorRes2 = c1Var.getColorRes();
                        } else {
                            colorRes2 = ek.c1.BLACK.getColorRes();
                        }
                        Integer valueOf2 = Integer.valueOf(colorRes2);
                        String priceLabel = cmsContentEr13.getPriceLabel();
                        s0.a aVar25 = ek.s0.Companion;
                        String priceTextColor = cmsContentEr13.getPriceTextColor();
                        aVar25.getClass();
                        Integer valueOf3 = Integer.valueOf(s0.a.a(priceTextColor));
                        q0.a aVar26 = ek.q0.Companion;
                        String textColor = cmsContentEr13.getTextColor();
                        aVar26.getClass();
                        ek.q0 q0Var = ek.q0.BLACK;
                        if (Intrinsics.a(textColor, q0Var.getColor())) {
                            colorRes3 = q0Var.getColorRes();
                        } else {
                            colorRes3 = ek.q0.WHITE.getColorRes();
                        }
                        Integer valueOf4 = Integer.valueOf(colorRes3);
                        String priceText = cmsContentEr13.getPriceText();
                        String title5 = cmsContentEr13.getTitle();
                        CmsContentVariantType variant4 = cmsContentEr13.getVariant();
                        List<u7.g> logoImage = cmsContentEr13.getLogoImage();
                        if (logoImage != null) {
                            List<u7.g> list4 = logoImage;
                            ArrayList arrayList5 = new ArrayList(zr.q.i(list4));
                            for (u7.g gVar : list4) {
                                String a21 = lj.o0.a(gVar.b());
                                if (a21 == null) {
                                    a21 = "";
                                }
                                arrayList5.add(new ek.p0(a21, gVar.a()));
                            }
                            arrayList3 = arrayList5;
                        } else {
                            arrayList3 = null;
                        }
                        r0.a aVar27 = ek.r0.Companion;
                        String dualPriceOriginalTextColor = cmsContentEr13.getDualPriceOriginalTextColor();
                        aVar27.getClass();
                        ek.r0 r0Var = ek.r0.BLACK;
                        if (Intrinsics.a(dualPriceOriginalTextColor, r0Var.getKey())) {
                            colorRes4 = r0Var.getColorRes();
                        } else {
                            colorRes4 = ek.r0.WHITE.getColorRes();
                        }
                        Integer valueOf5 = Integer.valueOf(colorRes4);
                        u.a aVar28 = ek.u.Companion;
                        String dualPriceOriginalAlignment = cmsContentEr13.getDualPriceOriginalAlignment();
                        aVar28.getClass();
                        ek.u uVar2 = ek.u.LEFT;
                        if (!Intrinsics.a(dualPriceOriginalAlignment, uVar2.getDualPriceOriginalAlignment())) {
                            ek.u uVar3 = ek.u.RIGHT;
                            if (Intrinsics.a(dualPriceOriginalAlignment, uVar3.getDualPriceOriginalAlignment())) {
                                uVar = uVar3;
                                String dualPriceOriginal = cmsContentEr13.getDualPriceOriginal();
                                productName = cmsContentEr13.getProductName();
                                if (productName != null) {
                                    str24 = "";
                                } else {
                                    str24 = productName;
                                }
                                y.a aVar29 = ek.y.Companion;
                                if (cmsContentEr == null) {
                                    cmsContentVariantType10 = cmsContentEr.getVariant();
                                } else {
                                    cmsContentVariantType10 = null;
                                }
                                aVar29.getClass();
                                ek.y a22 = y.a.a(cmsContentVariantType10);
                                i.a aVar30 = fk.i.Companion;
                                if (cmsContentEr == null) {
                                    str25 = cmsContentEr.getAlignment();
                                } else {
                                    str25 = null;
                                }
                                aVar30.getClass();
                                arrayList4.add(new ek.n(new ek.t0(str23, e13, copyrightText, valueOf, description4, modelName, valueOf2, priceLabel, valueOf3, valueOf4, priceText, title5, variant4, arrayList3, valueOf5, uVar, dualPriceOriginal, str24, new ek.r(a22, i.a.a(str25))), zr.b0.f39229a));
                                tVar = this;
                                break;
                            }
                        }
                        uVar = uVar2;
                        String dualPriceOriginal2 = cmsContentEr13.getDualPriceOriginal();
                        productName = cmsContentEr13.getProductName();
                        if (productName != null) {
                        }
                        y.a aVar292 = ek.y.Companion;
                        if (cmsContentEr == null) {
                        }
                        aVar292.getClass();
                        ek.y a222 = y.a.a(cmsContentVariantType10);
                        i.a aVar302 = fk.i.Companion;
                        if (cmsContentEr == null) {
                        }
                        aVar302.getClass();
                        arrayList4.add(new ek.n(new ek.t0(str23, e13, copyrightText, valueOf, description4, modelName, valueOf2, priceLabel, valueOf3, valueOf4, priceText, title5, variant4, arrayList3, valueOf5, uVar, dualPriceOriginal2, str24, new ek.r(a222, i.a.a(str25))), zr.b0.f39229a));
                        tVar = this;
                    case 11:
                        it = it2;
                        CmsContentType type14 = cmsContentEr13.getType();
                        if (type14 != null) {
                            str26 = type14.getKey();
                        } else {
                            str26 = null;
                        }
                        ArrayList e14 = tVar3.e(cmsContentEr13.getChildren());
                        Integer defaultIndex = cmsContentEr13.getDefaultIndex();
                        CmsContentVariantType variant5 = cmsContentEr13.getVariant();
                        y.a aVar31 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType11 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType11 = null;
                        }
                        aVar31.getClass();
                        ek.y a23 = y.a.a(cmsContentVariantType11);
                        i.a aVar32 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str27 = cmsContentEr.getAlignment();
                        } else {
                            str27 = null;
                        }
                        aVar32.getClass();
                        arrayList4.add(new ek.n(new ek.p1(str26, e14, defaultIndex, variant5, new ek.r(a23, i.a.a(str27))), zr.b0.f39229a));
                        tVar = this;
                        break;
                    case 12:
                        it = it2;
                        CmsContentType type15 = cmsContentEr13.getType();
                        if (type15 != null) {
                            str28 = type15.getKey();
                        } else {
                            str28 = null;
                        }
                        String gaCategory5 = cmsContentEr13.getGaCategory();
                        String gaLabel5 = cmsContentEr13.getGaLabel();
                        String label = cmsContentEr13.getLabel();
                        String target = cmsContentEr13.getTarget();
                        String url = cmsContentEr13.getUrl();
                        ek.t m10 = tVar3.m(cmsContentEr13);
                        y.a aVar33 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType12 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType12 = null;
                        }
                        aVar33.getClass();
                        ek.y a24 = y.a.a(cmsContentVariantType12);
                        i.a aVar34 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str29 = cmsContentEr.getAlignment();
                        } else {
                            str29 = null;
                        }
                        aVar34.getClass();
                        arrayList4.add(new ek.n(new ek.o1(str28, gaCategory5, gaLabel5, label, target, url, m10, new ek.r(a24, i.a.a(str29))), zr.b0.f39229a));
                        tVar = this;
                        break;
                    case 13:
                        it = it2;
                        CmsContentType type16 = cmsContentEr13.getType();
                        if (type16 != null) {
                            str30 = type16.getKey();
                        } else {
                            str30 = null;
                        }
                        Boolean swipeable = cmsContentEr13.getSwipeable();
                        if (swipeable != null) {
                            z12 = swipeable.booleanValue();
                        }
                        ArrayList e15 = tVar3.e(cmsContentEr13.getChildren());
                        y.a aVar35 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType13 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType13 = null;
                        }
                        aVar35.getClass();
                        ek.y a25 = y.a.a(cmsContentVariantType13);
                        i.a aVar36 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str31 = cmsContentEr.getAlignment();
                        } else {
                            str31 = null;
                        }
                        aVar36.getClass();
                        arrayList4.add(new ek.n(new ek.e(str30, z12, e15, new ek.r(a25, i.a.a(str31))), zr.b0.f39229a));
                        tVar = this;
                        break;
                    case 14:
                        it = it2;
                        CmsContentType type17 = cmsContentEr13.getType();
                        if (type17 != null) {
                            str32 = type17.getKey();
                        } else {
                            str32 = null;
                        }
                        String buttonText = cmsContentEr13.getButtonText();
                        String subCategoryId2 = cmsContentEr13.getSubCategoryId();
                        String modalTitle = cmsContentEr13.getModalTitle();
                        String title6 = cmsContentEr13.getTitle();
                        String gaCategory6 = cmsContentEr13.getGaCategory();
                        String gaLabel6 = cmsContentEr13.getGaLabel();
                        ArrayList f11 = tVar3.f(cmsContentEr13.getMedia());
                        ArrayList f12 = tVar3.f(cmsContentEr13.getModalContents());
                        ArrayList f13 = tVar3.f(cmsContentEr13.getButtonContainer());
                        y.a aVar37 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType14 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType14 = null;
                        }
                        aVar37.getClass();
                        ek.y a26 = y.a.a(cmsContentVariantType14);
                        i.a aVar38 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str33 = cmsContentEr.getAlignment();
                        } else {
                            str33 = null;
                        }
                        aVar38.getClass();
                        arrayList4.add(new ek.n(new ek.b1(str32, f13, buttonText, gaCategory6, gaLabel6, f11, f12, modalTitle, subCategoryId2, title6, new ek.r(a26, i.a.a(str33))), zr.b0.f39229a));
                        tVar = this;
                        break;
                    case 15:
                        CmsContentType type18 = cmsContentEr13.getType();
                        if (type18 != null) {
                            str34 = type18.getKey();
                        } else {
                            str34 = null;
                        }
                        String s11 = tVar3.s(cmsContentEr13.getChildren());
                        Boolean disabled = cmsContentEr13.getDisabled();
                        Boolean ecRenewal = cmsContentEr13.getEcRenewal();
                        String gaCategory7 = cmsContentEr13.getGaCategory();
                        String gaLabel7 = cmsContentEr13.getGaLabel();
                        String href = cmsContentEr13.getHref();
                        Boolean isSmall = cmsContentEr13.isSmall();
                        String target2 = cmsContentEr13.getTarget();
                        f.a aVar39 = fk.f.Companion;
                        Boolean disabled2 = cmsContentEr13.getDisabled();
                        it = it2;
                        CmsContentVariantType variant6 = cmsContentEr13.getVariant();
                        Boolean isSmall2 = cmsContentEr13.isSmall();
                        aVar39.getClass();
                        fk.f a27 = f.a.a(disabled2, variant6, isSmall2);
                        e.a aVar40 = fk.e.Companion;
                        Boolean isSmall3 = cmsContentEr13.isSmall();
                        aVar40.getClass();
                        fk.e a28 = e.a.a(isSmall3);
                        ek.t l10 = tVar3.l(cmsContentEr13);
                        y.a aVar41 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType15 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType15 = null;
                        }
                        aVar41.getClass();
                        ek.y a29 = y.a.a(cmsContentVariantType15);
                        i.a aVar42 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str35 = cmsContentEr.getAlignment();
                        } else {
                            str35 = null;
                        }
                        aVar42.getClass();
                        arrayList4.add(new ek.n(new ek.d(str34, s11, disabled, ecRenewal, gaCategory7, gaLabel7, href, isSmall, target2, a27, a28, l10, new ek.r(a29, i.a.a(str35))), zr.b0.f39229a));
                        tVar = this;
                        break;
                    case 16:
                        CmsContentType type19 = cmsContentEr13.getType();
                        if (type19 != null) {
                            str36 = type19.getKey();
                        } else {
                            str36 = null;
                        }
                        String gaCategory8 = cmsContentEr13.getGaCategory();
                        String gaLabel8 = cmsContentEr13.getGaLabel();
                        ek.w0 p10 = tVar3.p(cmsContentEr13.getBottomLeftContent(), false);
                        ek.w0 p11 = tVar3.p(cmsContentEr13.getBottomRightContent(), true);
                        ek.w0 p12 = tVar3.p(cmsContentEr13.getTopLeftContent(), false);
                        ek.w0 p13 = tVar3.p(cmsContentEr13.getTopRightContent(), true);
                        ArrayList e16 = tVar3.e(cmsContentEr13.getChildren());
                        if (e16 == null || (oVar3 = (ek.o) zr.z.v(e16)) == null) {
                            oVar3 = ek.f1.f13061a;
                        }
                        ek.o oVar4 = oVar3;
                        y.a aVar43 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType16 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType16 = null;
                        }
                        aVar43.getClass();
                        ek.y a30 = y.a.a(cmsContentVariantType16);
                        i.a aVar44 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str37 = cmsContentEr.getAlignment();
                        } else {
                            str37 = null;
                        }
                        aVar44.getClass();
                        arrayList4.add(new ek.n(new ek.x0(str36, p10, p11, oVar4, gaCategory8, gaLabel8, p12, p13, new ek.r(a30, i.a.a(str37))), zr.b0.f39229a));
                        tVar = tVar2;
                        it = it2;
                        break;
                    case 17:
                        CmsContentType type20 = cmsContentEr13.getType();
                        if (type20 != null) {
                            str38 = type20.getKey();
                        } else {
                            str38 = null;
                        }
                        String a31 = lj.o0.a(cmsContentEr13.getSrc());
                        if (a31 == null) {
                            str39 = "";
                        } else {
                            str39 = a31;
                        }
                        String alt = cmsContentEr13.getAlt();
                        if (alt == null) {
                            str40 = "";
                        } else {
                            str40 = alt;
                        }
                        Integer height = cmsContentEr13.getHeight();
                        Integer width = cmsContentEr13.getWidth();
                        y.a aVar45 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType17 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType17 = null;
                        }
                        aVar45.getClass();
                        ek.y a32 = y.a.a(cmsContentVariantType17);
                        i.a aVar46 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str41 = cmsContentEr.getAlignment();
                        } else {
                            str41 = null;
                        }
                        aVar46.getClass();
                        arrayList4.add(new ek.n(new ek.b0(str38, str39, str40, height, width, new ek.r(a32, i.a.a(str41))), zr.b0.f39229a));
                        tVar = tVar2;
                        it = it2;
                        break;
                    case 18:
                        CmsContentType type21 = cmsContentEr13.getType();
                        if (type21 != null) {
                            str42 = type21.getKey();
                        } else {
                            str42 = null;
                        }
                        String buttonLabel = cmsContentEr13.getButtonLabel();
                        String modalTitle2 = cmsContentEr13.getModalTitle();
                        ArrayList f14 = tVar3.f(cmsContentEr13.getModalContents());
                        String gaCategory9 = cmsContentEr13.getGaCategory();
                        String gaLabel9 = cmsContentEr13.getGaLabel();
                        y.a aVar47 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType18 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType18 = null;
                        }
                        aVar47.getClass();
                        ek.y a33 = y.a.a(cmsContentVariantType18);
                        i.a aVar48 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str43 = cmsContentEr.getAlignment();
                        } else {
                            str43 = null;
                        }
                        aVar48.getClass();
                        arrayList4.add(new ek.n(new ek.f(str42, buttonLabel, modalTitle2, f14, gaCategory9, gaLabel9, new ek.r(a33, i.a.a(str43))), zr.b0.f39229a));
                        tVar = tVar2;
                        it = it2;
                        break;
                    case 19:
                        CmsContentType type22 = cmsContentEr13.getType();
                        if (type22 != null) {
                            str44 = type22.getKey();
                        } else {
                            str44 = null;
                        }
                        String gaCategory10 = cmsContentEr13.getGaCategory();
                        CmsContentVariantType variant7 = cmsContentEr13.getVariant();
                        ek.h1 i12 = tVar3.i(cmsContentEr13.getProductIds(), cmsContentEr);
                        y.a aVar49 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType19 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType19 = null;
                        }
                        aVar49.getClass();
                        ek.y a34 = y.a.a(cmsContentVariantType19);
                        i.a aVar50 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str45 = cmsContentEr.getAlignment();
                        } else {
                            str45 = null;
                        }
                        aVar50.getClass();
                        arrayList4.add(new ek.n(new ek.g1(str44, gaCategory10, i12, variant7, new ek.r(a34, i.a.a(str45))), zr.b0.f39229a));
                        tVar = tVar2;
                        it = it2;
                        break;
                    case 20:
                        CmsContentType type23 = cmsContentEr13.getType();
                        if (type23 != null) {
                            str46 = type23.getKey();
                        } else {
                            str46 = null;
                        }
                        String a35 = lj.o0.a(cmsContentEr13.getVideoUrl());
                        if (a35 == null) {
                            str47 = "";
                        } else {
                            str47 = a35;
                        }
                        String a36 = lj.o0.a(cmsContentEr13.getPosterImage());
                        if (a36 == null) {
                            str48 = "";
                        } else {
                            str48 = a36;
                        }
                        String altText = cmsContentEr13.getAltText();
                        if (altText == null) {
                            str49 = "";
                        } else {
                            str49 = altText;
                        }
                        Boolean loop2 = cmsContentEr13.getLoop();
                        if (loop2 != null) {
                            z11 = loop2.booleanValue();
                        } else {
                            String posterImage = cmsContentEr13.getPosterImage();
                            if (posterImage == null || posterImage.length() == 0) {
                                z10 = true;
                                c0.a aVar51 = w7.c0.Companion;
                                String aspectRatio = cmsContentEr13.getAspectRatio();
                                aVar51.getClass();
                                String a37 = c0.a.a(aspectRatio);
                                Integer height2 = cmsContentEr13.getHeight();
                                Integer width2 = cmsContentEr13.getWidth();
                                y.a aVar52 = ek.y.Companion;
                                if (cmsContentEr == null) {
                                    cmsContentVariantType20 = cmsContentEr.getVariant();
                                } else {
                                    cmsContentVariantType20 = null;
                                }
                                aVar52.getClass();
                                ek.y a38 = y.a.a(cmsContentVariantType20);
                                i.a aVar53 = fk.i.Companion;
                                if (cmsContentEr == null) {
                                    str50 = cmsContentEr.getAlignment();
                                } else {
                                    str50 = null;
                                }
                                aVar53.getClass();
                                arrayList4.add(new ek.n(new ek.r1(str46, str47, str48, str49, z10, a37, height2, width2, new ek.r(a38, i.a.a(str50))), zr.b0.f39229a));
                                tVar = tVar2;
                                it = it2;
                                break;
                            }
                        }
                        z10 = z11;
                        c0.a aVar512 = w7.c0.Companion;
                        String aspectRatio2 = cmsContentEr13.getAspectRatio();
                        aVar512.getClass();
                        String a372 = c0.a.a(aspectRatio2);
                        Integer height22 = cmsContentEr13.getHeight();
                        Integer width22 = cmsContentEr13.getWidth();
                        y.a aVar522 = ek.y.Companion;
                        if (cmsContentEr == null) {
                        }
                        aVar522.getClass();
                        ek.y a382 = y.a.a(cmsContentVariantType20);
                        i.a aVar532 = fk.i.Companion;
                        if (cmsContentEr == null) {
                        }
                        aVar532.getClass();
                        arrayList4.add(new ek.n(new ek.r1(str46, str47, str48, str49, z10, a372, height22, width22, new ek.r(a382, i.a.a(str50))), zr.b0.f39229a));
                        tVar = tVar2;
                        it = it2;
                        break;
                    case 21:
                        CmsContentType type24 = cmsContentEr13.getType();
                        if (type24 != null) {
                            str51 = type24.getKey();
                        } else {
                            str51 = null;
                        }
                        String s12 = tVar3.s(cmsContentEr13.getChildren());
                        String color = cmsContentEr13.getColor();
                        String textAlign = cmsContentEr13.getTextAlign();
                        CmsContentVariantType variant8 = cmsContentEr13.getVariant();
                        y.a aVar54 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType21 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType21 = null;
                        }
                        aVar54.getClass();
                        ek.y a39 = y.a.a(cmsContentVariantType21);
                        i.a aVar55 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str52 = cmsContentEr.getAlignment();
                        } else {
                            str52 = null;
                        }
                        aVar55.getClass();
                        arrayList4.add(new ek.n(new ek.g(str51, s12, color, textAlign, variant8, new ek.r(a39, i.a.a(str52))), zr.b0.f39229a));
                        tVar = tVar2;
                        it = it2;
                        break;
                    case 22:
                        CmsContentType type25 = cmsContentEr13.getType();
                        if (type25 != null) {
                            str53 = type25.getKey();
                        } else {
                            str53 = null;
                        }
                        d.a aVar56 = fk.d.Companion;
                        String arrowVariant = cmsContentEr13.getArrowVariant();
                        aVar56.getClass();
                        fk.d a40 = d.a.a(arrowVariant);
                        Boolean autoplay = cmsContentEr13.getAutoplay();
                        Boolean ecRenewal2 = cmsContentEr13.getEcRenewal();
                        String gaCategory11 = cmsContentEr13.getGaCategory();
                        String gaLabel10 = cmsContentEr13.getGaLabel();
                        ArrayList e17 = tVar3.e(cmsContentEr13.getChildren());
                        y.a aVar57 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType22 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType22 = null;
                        }
                        aVar57.getClass();
                        ek.y a41 = y.a.a(cmsContentVariantType22);
                        i.a aVar58 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str54 = cmsContentEr.getAlignment();
                        } else {
                            str54 = null;
                        }
                        aVar58.getClass();
                        arrayList4.add(new ek.n(new ek.u0(str53, true, a40, autoplay, ecRenewal2, gaCategory11, gaLabel10, e17, new ek.r(a41, i.a.a(str54))), zr.b0.f39229a));
                        tVar = tVar2;
                        it = it2;
                        break;
                    case 23:
                        CmsContentType type26 = cmsContentEr13.getType();
                        String s13 = tVar3.s(cmsContentEr13.getChildren());
                        b.a aVar59 = fk.b.Companion;
                        String color2 = cmsContentEr13.getColor();
                        aVar59.getClass();
                        Integer valueOf6 = Integer.valueOf(b.a.a(color2));
                        a.C0187a c0187a = fk.a.Companion;
                        String textAlign2 = cmsContentEr13.getTextAlign();
                        c0187a.getClass();
                        fk.a a42 = a.C0187a.a(textAlign2);
                        c.a aVar60 = fk.c.Companion;
                        CmsContentVariantType variant9 = cmsContentEr13.getVariant();
                        aVar60.getClass();
                        fk.c a43 = c.a.a(variant9);
                        y.a aVar61 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType23 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType23 = null;
                        }
                        aVar61.getClass();
                        ek.y a44 = y.a.a(cmsContentVariantType23);
                        i.a aVar62 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str55 = cmsContentEr.getAlignment();
                        } else {
                            str55 = null;
                        }
                        aVar62.getClass();
                        arrayList4.add(new ek.n(new ek.b(type26, s13, valueOf6, a42, a43, new ek.r(a44, i.a.a(str55))), zr.b0.f39229a));
                        tVar = tVar2;
                        it = it2;
                        break;
                    case 24:
                    case 25:
                        CmsContentType type27 = cmsContentEr13.getType();
                        String s14 = tVar3.s(cmsContentEr13.getChildren());
                        j.a aVar63 = fk.j.Companion;
                        String color3 = cmsContentEr13.getColor();
                        aVar63.getClass();
                        Integer valueOf7 = Integer.valueOf(j.a.a(color3));
                        i.a aVar64 = fk.i.Companion;
                        String textAlign3 = cmsContentEr13.getTextAlign();
                        aVar64.getClass();
                        fk.i a45 = i.a.a(textAlign3);
                        y.a aVar65 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType24 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType24 = null;
                        }
                        aVar65.getClass();
                        ek.y a46 = y.a.a(cmsContentVariantType24);
                        if (cmsContentEr != null) {
                            str56 = cmsContentEr.getAlignment();
                        } else {
                            str56 = null;
                        }
                        arrayList4.add(new ek.n(new ek.q1(type27, s14, valueOf7, a45, new ek.r(a46, i.a.a(str56))), zr.b0.f39229a));
                        tVar = tVar2;
                        it = it2;
                        break;
                    case 26:
                        CmsContentType type28 = cmsContentEr13.getType();
                        String label2 = cmsContentEr13.getLabel();
                        Boolean expanded = cmsContentEr13.getExpanded();
                        String gaCategory12 = cmsContentEr13.getGaCategory();
                        String gaLabel11 = cmsContentEr13.getGaLabel();
                        ArrayList e18 = tVar3.e(cmsContentEr13.getChildren());
                        y.a aVar66 = ek.y.Companion;
                        if (cmsContentEr != null) {
                            cmsContentVariantType25 = cmsContentEr.getVariant();
                        } else {
                            cmsContentVariantType25 = null;
                        }
                        aVar66.getClass();
                        ek.y a47 = y.a.a(cmsContentVariantType25);
                        i.a aVar67 = fk.i.Companion;
                        if (cmsContentEr != null) {
                            str57 = cmsContentEr.getAlignment();
                        } else {
                            str57 = null;
                        }
                        aVar67.getClass();
                        arrayList4.add(new ek.n(new ek.a(type28, label2, expanded, e18, gaCategory12, gaLabel11, new ek.r(a47, i.a.a(str57))), zr.b0.f39229a));
                        tVar = tVar2;
                        it = it2;
                        break;
                    default:
                        tVar = tVar2;
                        it = it2;
                        break;
                }
                tVar2 = tVar;
                it2 = it;
            }
        }
        return arrayList4;
    }

    public final ek.o0 o(CmsContentEr cmsContentEr, CmsContentEr cmsContentEr2) {
        String str;
        ek.a0 a0Var;
        String str2;
        String str3;
        CmsContentVariantType cmsContentVariantType;
        String s10 = s(cmsContentEr.getChildren());
        if (s10 == null) {
            str = "";
        } else {
            str = s10;
        }
        a0.a aVar = ek.a0.Companion;
        String icon = cmsContentEr.getIcon();
        aVar.getClass();
        if (Intrinsics.a(icon, "store")) {
            a0Var = ek.a0.STORE;
        } else {
            a0Var = ek.a0.NIL;
        }
        ek.a0 a0Var2 = a0Var;
        String iconPosition = cmsContentEr.getIconPosition();
        CmsContentType type = cmsContentEr.getType();
        String str4 = null;
        if (type != null) {
            str2 = type.getKey();
        } else {
            str2 = null;
        }
        String href = cmsContentEr.getHref();
        if (href == null) {
            str3 = "";
        } else {
            str3 = href;
        }
        String target = cmsContentEr.getTarget();
        String s11 = s(cmsContentEr.getChildren());
        ek.t l10 = l(cmsContentEr);
        y.a aVar2 = ek.y.Companion;
        if (cmsContentEr2 != null) {
            cmsContentVariantType = cmsContentEr2.getVariant();
        } else {
            cmsContentVariantType = null;
        }
        aVar2.getClass();
        ek.y a10 = y.a.a(cmsContentVariantType);
        i.a aVar3 = fk.i.Companion;
        if (cmsContentEr2 != null) {
            str4 = cmsContentEr2.getAlignment();
        }
        aVar3.getClass();
        return new ek.o0(str, a0Var2, iconPosition, str2, str3, s11, target, new ek.r(a10, i.a.a(str4)), l10);
    }

    public final ek.w0 p(List<CmsContentEr> list, boolean z10) {
        ek.o oVar;
        ArrayList f10 = f(list);
        if (f10 != null) {
            oVar = (ek.o) zr.z.v(f10);
        } else {
            oVar = null;
        }
        if (oVar == null) {
            oVar = ek.f1.f13061a;
        }
        return new ek.w0(oVar, z10);
    }

    public final xl.g0 q(ProductFlag productFlag) {
        int id2 = productFlag.getId();
        String code = productFlag.getCode();
        String name = productFlag.getName();
        String description = productFlag.getDescription();
        String type = productFlag.getType();
        q.a aVar = sk.q.Companion;
        String type2 = productFlag.getType();
        aVar.getClass();
        return new xl.g0(id2, code, name, type, q.a.b(type2), description, productFlag.getRepresentative(), productFlag.getNameWording());
    }

    public final List<CmsContentEr> r(jh.m mVar) {
        Object f10;
        try {
            Type type = new f().getType();
            jh.h hVar = new jh.h();
            oh.a<?> aVar = oh.a.get(type);
            if (mVar == null) {
                f10 = null;
            } else {
                f10 = hVar.f(new com.google.gson.internal.bind.a(mVar), aVar);
            }
            return (List) f10;
        } catch (JsonSyntaxException unused) {
            vt.a.f33658a.b("JsonSyntaxException: transformToList", new Object[0]);
            return null;
        }
    }

    public final String s(jh.m mVar) {
        try {
            return (String) new jh.h().e(mVar, String.class);
        } catch (JsonSyntaxException unused) {
            vt.a.f33658a.b("JsonSyntaxException: transformToString", new Object[0]);
            return null;
        }
    }
}
