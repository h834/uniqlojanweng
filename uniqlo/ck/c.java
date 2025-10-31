package ck;

import com.fastretailing.data.cms.entity.CmsDataType;
import com.fastretailing.data.cms.entity.CmsImageSpa;
import com.fastretailing.data.cms.entity.CmsInfoBodySpa;
import com.fastretailing.data.cms.entity.CmsInfoContentSpa;
import com.fastretailing.data.cms.entity.CmsInfoResultSpa;
import com.fastretailing.data.cms.entity.CmsInfoResultSpaList;
import com.fastretailing.data.cms.entity.CmsProductId;
import com.fastretailing.data.cms.entity.CmsProductIdsAndColors;
import com.fastretailing.data.cms.entity.FloatingTicker;
import com.google.gson.JsonSyntaxException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import kotlin.text.r;
import lj.o0;
import ms.j;
import org.jetbrains.annotations.NotNull;
import sk.a1;
import sk.a2;
import sk.c;
import sk.c0;
import sk.c2;
import sk.d2;
import sk.e0;
import sk.e1;
import sk.e2;
import sk.f0;
import sk.f1;
import sk.g0;
import sk.g1;
import sk.h;
import sk.h2;
import sk.j0;
import sk.j1;
import sk.k;
import sk.k0;
import sk.k1;
import sk.k2;
import sk.l;
import sk.l0;
import sk.l1;
import sk.m;
import sk.m0;
import sk.m1;
import sk.n0;
import sk.n1;
import sk.o1;
import sk.q;
import sk.q1;
import sk.r1;
import sk.s;
import sk.s0;
import sk.t1;
import sk.u;
import sk.u0;
import sk.v;
import sk.v0;
import sk.w;
import sk.w0;
import sk.x0;
import sk.y0;
import sk.y1;
import vt.a;
import w7.x;
import zr.b0;
import zr.o;
import zr.p;
import zr.q;
import zr.z;

/* compiled from: CmsMapperResponsive.kt */
/* loaded from: classes2.dex */
public final class c implements x<w, CmsInfoResultSpaList> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k7.b f7456a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f7457b;

    /* renamed from: c, reason: collision with root package name */
    public int f7458c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final yr.d f7459d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final yr.d f7460e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final yr.d f7461f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final yr.d f7462g;

    /* compiled from: CmsMapperResponsive.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f7463a;

        /* renamed from: b, reason: collision with root package name */
        public final String f7464b;

        /* renamed from: c, reason: collision with root package name */
        public final String f7465c;

        /* renamed from: d, reason: collision with root package name */
        public final CmsProductId f7466d;

        public a(String str, String str2, String str3, CmsProductId cmsProductId) {
            this.f7463a = str;
            this.f7464b = str2;
            this.f7465c = str3;
            this.f7466d = cmsProductId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f7463a, aVar.f7463a) && Intrinsics.a(this.f7464b, aVar.f7464b) && Intrinsics.a(this.f7465c, aVar.f7465c) && Intrinsics.a(this.f7466d, aVar.f7466d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int i10 = 0;
            String str = this.f7463a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.f7464b;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.f7465c;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            CmsProductId cmsProductId = this.f7466d;
            if (cmsProductId != null) {
                i10 = cmsProductId.hashCode();
            }
            return i13 + i10;
        }

        @NotNull
        public final String toString() {
            return "CmsLinkData(url=" + this.f7463a + ", gaCategory=" + this.f7464b + ", gaLabel=" + this.f7465c + ", productIds=" + this.f7466d + ")";
        }
    }

    /* compiled from: CmsMapperResponsive.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7467a;

        static {
            int[] iArr = new int[CmsDataType.values().length];
            try {
                iArr[CmsDataType.STYLE_IDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CmsDataType.PRODUCT_IDS_PLUS_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CmsDataType.HASH_TAG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7467a = iArr;
        }
    }

    /* compiled from: CmsMapperResponsive.kt */
    /* renamed from: ck.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0090c extends j implements Function0<String> {
        public C0090c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            c.this.f7456a.f();
            return "https://";
        }
    }

    /* compiled from: CmsMapperResponsive.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c.this.f7457b.getLocale();
        }
    }

    /* compiled from: CmsMapperResponsive.kt */
    /* loaded from: classes2.dex */
    public static final class e extends j implements Function0<String> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c.this.f7456a.d();
        }
    }

    /* compiled from: CmsMapperResponsive.kt */
    /* loaded from: classes2.dex */
    public static final class f extends j implements Function0<String> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c.this.f7456a.f20611b;
        }
    }

    /* compiled from: CmsMapperResponsive.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class g extends oh.a<List<? extends CmsInfoContentSpa>> {
    }

    public c(@NotNull k7.b endpoint, @NotNull w7.b apiParameter) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        this.f7456a = endpoint;
        this.f7457b = apiParameter;
        this.f7459d = yr.e.a(new C0090c());
        this.f7460e = yr.e.a(new e());
        this.f7461f = yr.e.a(new f());
        this.f7462g = yr.e.a(new d());
    }

    public static n0 d(h2 h2Var, CmsInfoContentSpa cmsInfoContentSpa) {
        String str;
        String str2;
        y0 y0Var;
        String str3;
        String str4;
        String str5;
        String title = cmsInfoContentSpa.getTitle();
        ArrayList arrayList = null;
        if (title != null) {
            str = n.n(title, "\\n", "\n");
        } else {
            str = null;
        }
        String description = cmsInfoContentSpa.getDescription();
        if (description != null) {
            str2 = n.n(description, "\\n", "\n");
        } else {
            str2 = null;
        }
        y0.a aVar = y0.Companion;
        String type = cmsInfoContentSpa.getType();
        aVar.getClass();
        y0[] values = y0.values();
        int length = values.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                y0Var = values[i10];
                if (Intrinsics.a(y0Var.getType(), type)) {
                    break;
                }
                i10++;
            } else {
                y0Var = null;
                break;
            }
        }
        String priceText = cmsInfoContentSpa.getPriceText();
        String priceLabel = cmsInfoContentSpa.getPriceLabel();
        x0.a aVar2 = x0.Companion;
        String priceTextColor = cmsInfoContentSpa.getPriceTextColor();
        String str6 = "";
        if (priceTextColor == null) {
            priceTextColor = "";
        }
        aVar2.getClass();
        int a10 = x0.a.a(priceTextColor);
        m0.a aVar3 = m0.Companion;
        String textColor = cmsInfoContentSpa.getTextColor();
        aVar3.getClass();
        int a11 = m0.a.a(textColor);
        String buttonLabel = cmsInfoContentSpa.getButtonLabel();
        String productName = cmsInfoContentSpa.getProductName();
        if (productName == null) {
            str3 = "";
        } else {
            str3 = productName;
        }
        String modelName = cmsInfoContentSpa.getModelName();
        if (modelName == null) {
            str4 = "";
        } else {
            str4 = modelName;
        }
        l.a aVar4 = l.Companion;
        String modelNameColor = cmsInfoContentSpa.getModelNameColor();
        aVar4.getClass();
        int a12 = l.a.a(modelNameColor);
        String copyrightText = cmsInfoContentSpa.getCopyrightText();
        if (copyrightText != null) {
            str5 = n.n(copyrightText, "\\n", "\n");
        } else {
            str5 = null;
        }
        int a13 = l.a.a(cmsInfoContentSpa.getCopyrightTextColor());
        String categoryText = cmsInfoContentSpa.getCategoryText();
        List<CmsImageSpa> logoImage = cmsInfoContentSpa.getLogoImage();
        if (logoImage != null) {
            List<CmsImageSpa> list = logoImage;
            arrayList = new ArrayList(q.i(list));
            for (CmsImageSpa cmsImageSpa : list) {
                arrayList.add(new k0(o0.a(cmsImageSpa.getSmallMediumImageUrl()), cmsImageSpa.getAltText()));
            }
        }
        ArrayList arrayList2 = arrayList;
        String dualPriceOriginal = cmsInfoContentSpa.getDualPriceOriginal();
        x0.a aVar5 = x0.Companion;
        String dualPriceOriginalTextColor = cmsInfoContentSpa.getDualPriceOriginalTextColor();
        if (dualPriceOriginalTextColor != null) {
            str6 = dualPriceOriginalTextColor;
        }
        aVar5.getClass();
        return new n0(h2Var, str, str2, categoryText, y0Var, null, priceText, priceLabel, Integer.valueOf(a10), Integer.valueOf(a11), buttonLabel, str3, str4, Integer.valueOf(a12), str5, Integer.valueOf(a13), arrayList2, dualPriceOriginal, Integer.valueOf(x0.a.a(str6)), sk.n.LEFT);
    }

    public static h2 g(CmsInfoContentSpa cmsInfoContentSpa, String str) {
        String largeImageUrl;
        String str2;
        String str3;
        String str4;
        boolean z10;
        if (o0.f(cmsInfoContentSpa.getSmallMediumImageUrl())) {
            largeImageUrl = cmsInfoContentSpa.getSmallMediumImageUrl();
        } else {
            largeImageUrl = cmsInfoContentSpa.getLargeImageUrl();
        }
        String a10 = o0.a(largeImageUrl);
        if (a10 == null) {
            str2 = "";
        } else {
            str2 = a10;
        }
        String a11 = o0.a(cmsInfoContentSpa.getSmallMediumVideoUrl());
        if (a11 == null) {
            str3 = "";
        } else {
            str3 = a11;
        }
        String altText = cmsInfoContentSpa.getAltText();
        if (altText == null) {
            str4 = "";
        } else {
            str4 = altText;
        }
        Boolean loop = cmsInfoContentSpa.getLoop();
        if (loop != null) {
            z10 = loop.booleanValue();
        } else {
            z10 = false;
        }
        return new h2(str2, str3, str4, z10, null, null, str, 240);
    }

    public static ArrayList m(CmsProductId cmsProductId) {
        List<String> list;
        q1 q1Var;
        if (cmsProductId == null || (list = cmsProductId.getDefault()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List L = r.L((String) it.next(), new String[]{"-"});
            if (L.size() == 3) {
                q1Var = new q1(L.get(0) + "-" + L.get(1), (String) L.get(2));
            } else {
                q1Var = null;
            }
            if (q1Var != null) {
                arrayList.add(q1Var);
            }
        }
        return arrayList;
    }

    public static h2 q(CmsInfoContentSpa cmsInfoContentSpa, String str) {
        String str2;
        String str3;
        String str4;
        boolean z10;
        String a10 = o0.a(cmsInfoContentSpa.getSmallMediumPosterImage());
        if (a10 == null) {
            str2 = "";
        } else {
            str2 = a10;
        }
        String a11 = o0.a(cmsInfoContentSpa.getSmallMediumVideoUrl());
        if (a11 == null) {
            str3 = "";
        } else {
            str3 = a11;
        }
        String altText = cmsInfoContentSpa.getAltText();
        if (altText == null) {
            str4 = "";
        } else {
            str4 = altText;
        }
        Boolean loop = cmsInfoContentSpa.getLoop();
        if (loop != null) {
            z10 = loop.booleanValue();
        } else {
            z10 = false;
        }
        return new h2(str2, str3, str4, z10, cmsInfoContentSpa.getWidth(), cmsInfoContentSpa.getHeight(), str, 192);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x00b7. Please report as an issue. */
    @Override // w7.x
    public final w a(CmsInfoResultSpaList cmsInfoResultSpaList) {
        Integer num;
        Iterator it;
        Integer num2;
        v l10;
        Iterator it2;
        Integer num3;
        sk.x xVar;
        FloatingTicker floatingTicker;
        CmsInfoResultSpa cmsInfoResultSpa;
        CmsInfoResultSpaList entity = cmsInfoResultSpaList;
        Intrinsics.checkNotNullParameter(entity, "entity");
        HashMap hashMap = new HashMap();
        int i10 = -1;
        if (entity.getForMessageResult()) {
            List<CmsInfoResultSpa> list = entity.getList();
            if (list != null && (cmsInfoResultSpa = (CmsInfoResultSpa) z.v(list)) != null) {
                hashMap.put(-1, l(cmsInfoResultSpa));
            }
        } else {
            List<CmsInfoResultSpa> list2 = entity.getList();
            int i11 = 0;
            if (list2 != null) {
                Iterator<CmsInfoResultSpa> it3 = list2.iterator();
                int i12 = 0;
                while (true) {
                    if (it3.hasNext()) {
                        if (it3.next().getCategoryPath().isEmpty()) {
                            break;
                        }
                        i12++;
                    } else {
                        i12 = -1;
                        break;
                    }
                }
                num = Integer.valueOf(i12);
            } else {
                num = null;
            }
            List<CmsInfoResultSpa> list3 = entity.getList();
            if (list3 != null) {
                Iterator it4 = list3.iterator();
                int i13 = 0;
                while (it4.hasNext()) {
                    Object next = it4.next();
                    int i14 = i11 + 1;
                    if (i11 >= 0) {
                        CmsInfoResultSpa cmsInfoResultSpa2 = (CmsInfoResultSpa) next;
                        this.f7458c = i13;
                        if (num != null && i11 == num.intValue()) {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            s0 s0Var = null;
                            int i15 = i13;
                            for (CmsInfoBodySpa cmsInfoBodySpa : cmsInfoResultSpa2.getBody()) {
                                i15++;
                                String str = cmsInfoBodySpa.get_type();
                                switch (str.hashCode()) {
                                    case -135823546:
                                        it2 = it4;
                                        num3 = num;
                                        if (str.equals("CmsCategoryMenu")) {
                                            ArrayList j10 = j(i15, null, cmsInfoBodySpa.getCategoryContainer());
                                            List<CmsInfoContentSpa> linksContainer = cmsInfoBodySpa.getLinksContainer();
                                            if (linksContainer == null) {
                                                linksContainer = b0.f39229a;
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            for (CmsInfoContentSpa cmsInfoContentSpa : linksContainer) {
                                                if (Intrinsics.a(cmsInfoContentSpa.get_type(), "CmsTransitionButton")) {
                                                    m.a aVar = new m.a(cmsInfoContentSpa.getLabel(), null, null, p(cmsInfoContentSpa.getUrl()), cmsInfoContentSpa.getGaCategory(), cmsInfoContentSpa.getGaLabel(), 94);
                                                    e2 e2Var = new e2(cmsInfoContentSpa.getLabel());
                                                    k2 k2Var = new k2(aVar);
                                                    int i16 = this.f7458c + 1;
                                                    this.f7458c = i16;
                                                    xVar = new sk.x(e2Var, k2Var, i16, i15);
                                                } else {
                                                    xVar = null;
                                                }
                                                if (xVar != null) {
                                                    arrayList3.add(xVar);
                                                }
                                            }
                                            arrayList.addAll(z.D(arrayList3, j10));
                                            i13 = 0;
                                            break;
                                        }
                                        a.C0488a c0488a = vt.a.f33658a;
                                        c0488a.j("cmsMapper");
                                        String k10 = a0.a.k("transformTop implement: ", cmsInfoBodySpa.get_type());
                                        i13 = 0;
                                        c0488a.a(k10, new Object[0]);
                                        break;
                                    case 286987539:
                                        it2 = it4;
                                        num3 = num;
                                        if (str.equals("CmsContentsCard")) {
                                            arrayList.addAll(j(i15, cmsInfoBodySpa.getType(), cmsInfoBodySpa.getContent()));
                                            i13 = 0;
                                            break;
                                        }
                                        a.C0488a c0488a2 = vt.a.f33658a;
                                        c0488a2.j("cmsMapper");
                                        String k102 = a0.a.k("transformTop implement: ", cmsInfoBodySpa.get_type());
                                        i13 = 0;
                                        c0488a2.a(k102, new Object[0]);
                                        break;
                                    case 761619308:
                                        if (str.equals("CmsVerticalScroll")) {
                                            List<FloatingTicker> floatingTickers = cmsInfoBodySpa.getFloatingTickers();
                                            if (floatingTickers != null && (floatingTicker = (FloatingTicker) z.v(floatingTickers)) != null) {
                                                s0Var = new s0(floatingTicker.getEnableClose(), floatingTicker.getMessage(), floatingTicker.getLinkUrl(), floatingTicker.getGaCategory(), floatingTicker.getGaLabel());
                                            } else {
                                                s0Var = null;
                                            }
                                            ArrayList arrayList4 = new ArrayList();
                                            List<CmsInfoContentSpa> items = cmsInfoBodySpa.getItems();
                                            if (items != null) {
                                                for (CmsInfoContentSpa cmsInfoContentSpa2 : items) {
                                                    Iterator it5 = it4;
                                                    Integer num4 = num;
                                                    if (Intrinsics.a(cmsInfoContentSpa2.get_type(), "CmsMediaCarousel")) {
                                                        arrayList4.add(e(cmsInfoContentSpa2, null));
                                                    } else {
                                                        a.C0488a c0488a3 = vt.a.f33658a;
                                                        c0488a3.j("cmsMapper");
                                                        c0488a3.a(a0.a.k("parseCmsVerticalScroll implement: ", cmsInfoBodySpa.get_type()), new Object[0]);
                                                    }
                                                    it4 = it5;
                                                    num = num4;
                                                }
                                            }
                                            it2 = it4;
                                            num3 = num;
                                            arrayList2.addAll(arrayList4);
                                            i13 = 0;
                                            break;
                                        }
                                        it2 = it4;
                                        num3 = num;
                                        a.C0488a c0488a22 = vt.a.f33658a;
                                        c0488a22.j("cmsMapper");
                                        String k1022 = a0.a.k("transformTop implement: ", cmsInfoBodySpa.get_type());
                                        i13 = 0;
                                        c0488a22.a(k1022, new Object[0]);
                                        break;
                                    case 1613750965:
                                        if (str.equals("CmsSpacer")) {
                                            cmsInfoBodySpa.getSpaces();
                                            s sVar = new s();
                                            b0 b0Var = b0.f39229a;
                                            int i17 = this.f7458c + 1;
                                            this.f7458c = i17;
                                            arrayList.add(new sk.x(sVar, b0Var, i17, i15));
                                            it2 = it4;
                                            num3 = num;
                                            i13 = 0;
                                            break;
                                        }
                                        it2 = it4;
                                        num3 = num;
                                        a.C0488a c0488a222 = vt.a.f33658a;
                                        c0488a222.j("cmsMapper");
                                        String k10222 = a0.a.k("transformTop implement: ", cmsInfoBodySpa.get_type());
                                        i13 = 0;
                                        c0488a222.a(k10222, new Object[0]);
                                        break;
                                    default:
                                        it2 = it4;
                                        num3 = num;
                                        a.C0488a c0488a2222 = vt.a.f33658a;
                                        c0488a2222.j("cmsMapper");
                                        String k102222 = a0.a.k("transformTop implement: ", cmsInfoBodySpa.get_type());
                                        i13 = 0;
                                        c0488a2222.a(k102222, new Object[0]);
                                        break;
                                }
                                it4 = it2;
                                num = num3;
                            }
                            it = it4;
                            num2 = num;
                            arrayList2.add(new v0(arrayList));
                            w0 w0Var = new w0(arrayList2, s0Var);
                            b0 b0Var2 = b0.f39229a;
                            int i18 = this.f7458c + 1;
                            this.f7458c = i18;
                            l10 = new v(o.b(new sk.x(w0Var, b0Var2, i18, i18)));
                        } else {
                            it = it4;
                            num2 = num;
                            l10 = l(cmsInfoResultSpa2);
                        }
                        i10++;
                        hashMap.put(Integer.valueOf(i10), l10);
                        it4 = it;
                        i11 = i14;
                        num = num2;
                    } else {
                        p.h();
                        throw null;
                    }
                }
            }
        }
        return new w(hashMap);
    }

    @Override // w7.x
    @NotNull
    public final List<w> b(@NotNull List<? extends CmsInfoResultSpaList> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        CmsInfoResultSpaList entity = (CmsInfoResultSpaList) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    public final u0 e(CmsInfoContentSpa cmsInfoContentSpa, String str) {
        sk.e eVar;
        h2 h2Var;
        m k1Var;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<CmsInfoContentSpa> children = cmsInfoContentSpa.getChildren();
        CmsProductId cmsProductId = null;
        if (children != null) {
            for (CmsInfoContentSpa cmsInfoContentSpa2 : children) {
                if (Intrinsics.a(cmsInfoContentSpa2.get_type(), "CmsLink")) {
                    String url = cmsInfoContentSpa2.getUrl();
                    String gaCategory = cmsInfoContentSpa2.getGaCategory();
                    String gaLabel = cmsInfoContentSpa2.getGaLabel();
                    List<CmsInfoContentSpa> children2 = cmsInfoContentSpa2.getChildren();
                    if (children2 != null) {
                        for (CmsInfoContentSpa cmsInfoContentSpa3 : children2) {
                            if (Intrinsics.a(cmsInfoContentSpa3.get_type(), "CmsMediaBanner")) {
                                List<CmsInfoContentSpa> children3 = cmsInfoContentSpa3.getChildren();
                                if (children3 != null) {
                                    for (CmsInfoContentSpa cmsInfoContentSpa4 : children3) {
                                        String str2 = cmsInfoContentSpa4.get_type();
                                        if (Intrinsics.a(str2, "CmsImage")) {
                                            h2Var = g(cmsInfoContentSpa4, str);
                                        } else if (Intrinsics.a(str2, "CmsVideoInline")) {
                                            h2Var = q(cmsInfoContentSpa4, str);
                                        } else {
                                            a.C0488a c0488a = vt.a.f33658a;
                                            c0488a.j("cmsMapper");
                                            c0488a.a(a0.a.k("toMediaBannerData implement: ", cmsInfoContentSpa3.get_type()), new Object[0]);
                                            h2Var = new h2("", null, null, false, null, null, null, 510);
                                        }
                                        arrayList.add(d(h2Var, cmsInfoContentSpa3));
                                        CmsInfoContentSpa cmsInfoContentSpa5 = cmsInfoContentSpa3;
                                        m.a aVar = new m.a(null, null, m(cmsProductId), p(url), gaCategory, gaLabel, 79);
                                        if (o0.f(url)) {
                                            k1Var = new sk.d(aVar);
                                        } else {
                                            k1Var = new k1();
                                        }
                                        arrayList2.add(k1Var);
                                        cmsProductId = null;
                                        cmsInfoContentSpa3 = cmsInfoContentSpa5;
                                    }
                                }
                            } else {
                                a.C0488a c0488a2 = vt.a.f33658a;
                                c0488a2.j("cmsMapper");
                                c0488a2.a(a0.a.k("createMediaBannerHorizontalListData 2 implement: ", cmsInfoContentSpa3.get_type()), new Object[0]);
                            }
                            cmsProductId = null;
                        }
                    }
                } else {
                    a.C0488a c0488a3 = vt.a.f33658a;
                    c0488a3.j("cmsMapper");
                    c0488a3.a(a0.a.k("createMediaBannerHorizontalListData implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                }
                cmsProductId = null;
            }
        }
        Boolean autoplay = cmsInfoContentSpa.getAutoplay();
        if (autoplay != null) {
            boolean booleanValue = autoplay.booleanValue();
            Integer delay = cmsInfoContentSpa.getDelay();
            if (delay != null) {
                eVar = new sk.e(delay.intValue(), booleanValue);
                return new u0(arrayList, arrayList2, eVar, 56);
            }
        }
        eVar = null;
        return new u0(arrayList, arrayList2, eVar, 56);
    }

    public final String f(String str) {
        StringBuilder m4;
        if (n.p(str, "/")) {
            m4 = a0.a.o(h());
        } else {
            m4 = a2.p.m(h(), "/");
        }
        m4.append(str);
        return m4.toString();
    }

    public final String h() {
        return ((String) this.f7460e.getValue()) + "/" + ((String) this.f7461f.getValue()) + "/" + ((String) this.f7462g.getValue());
    }

    public final List<sk.x> i(CmsInfoContentSpa cmsInfoContentSpa, int i10) {
        if (!Intrinsics.a(cmsInfoContentSpa.getMobileVisibility(), Boolean.TRUE)) {
            return b0.f39229a;
        }
        return j(i10, null, cmsInfoContentSpa.getChildren());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0035. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:377:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0c63 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0202  */
    /* JADX WARN: Type inference failed for: r13v25, types: [sk.d] */
    /* JADX WARN: Type inference failed for: r8v42, types: [sk.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList j(int i10, String str, List list) {
        Iterator it;
        Iterator it2;
        Iterator it3;
        h2 h2Var;
        Iterator it4;
        Iterator it5;
        Iterator it6;
        Iterator it7;
        Iterator it8;
        Iterator it9;
        String str2;
        m k1Var;
        CmsInfoContentSpa cmsInfoContentSpa;
        int i11;
        String str3;
        CmsProductIdsAndColors cmsProductIdsAndColors;
        String str4;
        String str5;
        String gaCategory;
        String str6;
        String gaLabel;
        String str7;
        sk.x xVar;
        String str8;
        Iterator it10;
        m k1Var2;
        boolean z10;
        m k1Var3;
        String str9;
        boolean z11;
        String str10;
        String str11;
        String str12;
        boolean z12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        k1 k1Var4;
        String str27;
        String str28;
        String str29;
        m k1Var5;
        Iterator it11;
        boolean z13;
        boolean z14;
        String url;
        k1 k1Var6;
        Pair pair;
        List L;
        Integer num;
        Integer num2;
        m k1Var7;
        boolean z15;
        sk.x xVar2;
        m k1Var8;
        sk.x xVar3;
        String str30;
        String str31;
        l0 l0Var;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it12 = list.iterator();
            while (it12.hasNext()) {
                CmsInfoContentSpa cmsInfoContentSpa2 = (CmsInfoContentSpa) it12.next();
                String str32 = cmsInfoContentSpa2.get_type();
                CmsProductId cmsProductId = null;
                sk.x xVar4 = null;
                r11 = null;
                r11 = null;
                r11 = null;
                r11 = null;
                sk.x xVar5 = null;
                String str33 = "";
                switch (str32.hashCode()) {
                    case -1732611901:
                        it = it12;
                        if (str32.equals("CmsLink")) {
                            ArrayList arrayList2 = new ArrayList();
                            a aVar = new a(cmsInfoContentSpa2.getUrl(), cmsInfoContentSpa2.getGaCategory(), cmsInfoContentSpa2.getGaLabel(), null);
                            List<CmsInfoContentSpa> children = cmsInfoContentSpa2.getChildren();
                            if (children != null) {
                                Iterator it13 = children.iterator();
                                while (it13.hasNext()) {
                                    CmsInfoContentSpa cmsInfoContentSpa3 = (CmsInfoContentSpa) it13.next();
                                    String str34 = cmsInfoContentSpa3.get_type();
                                    if (Intrinsics.a(str34, "CmsMediaBanner")) {
                                        ArrayList arrayList3 = new ArrayList();
                                        ArrayList arrayList4 = new ArrayList();
                                        List<CmsInfoContentSpa> children2 = cmsInfoContentSpa3.getChildren();
                                        if (children2 != null) {
                                            for (CmsInfoContentSpa cmsInfoContentSpa4 : children2) {
                                                String str35 = cmsInfoContentSpa4.get_type();
                                                if (Intrinsics.a(str35, "CmsImage")) {
                                                    h2Var = g(cmsInfoContentSpa4, null);
                                                    it3 = it13;
                                                } else {
                                                    it3 = it13;
                                                    if (Intrinsics.a(str35, "CmsVideoInline")) {
                                                        h2Var = q(cmsInfoContentSpa4, null);
                                                    } else {
                                                        a.C0488a c0488a = vt.a.f33658a;
                                                        c0488a.j("cmsMapper");
                                                        c0488a.a(a0.a.k("toMediaBannerData implement: ", cmsInfoContentSpa3.get_type()), new Object[0]);
                                                        h2Var = new h2("", null, null, false, null, null, null, 510);
                                                    }
                                                }
                                                arrayList3.add(d(h2Var, cmsInfoContentSpa3));
                                                arrayList4.add(k(aVar));
                                                it13 = it3;
                                            }
                                        }
                                        it2 = it13;
                                        u0 u0Var = new u0(arrayList3, arrayList4, null, 60);
                                        b0 b0Var = b0.f39229a;
                                        int i12 = this.f7458c + 1;
                                        this.f7458c = i12;
                                        arrayList2.addAll(o.b(new sk.x(u0Var, b0Var, i12, i10)));
                                    } else {
                                        it2 = it13;
                                        if (Intrinsics.a(str34, "CmsImage")) {
                                            a1 a1Var = new a1(o.b(g(cmsInfoContentSpa3, str)), true);
                                            m k10 = k(aVar);
                                            int i13 = this.f7458c + 1;
                                            this.f7458c = i13;
                                            arrayList2.add(new sk.x(a1Var, k10, i13, i10));
                                        } else {
                                            a.C0488a c0488a2 = vt.a.f33658a;
                                            c0488a2.j("cmsMapper");
                                            c0488a2.a(a0.a.k("parseCmsLink implement: ", cmsInfoContentSpa3.get_type()), new Object[0]);
                                        }
                                    }
                                    it13 = it2;
                                }
                            }
                            arrayList.addAll(arrayList2);
                            it12 = it;
                        }
                        a.C0488a c0488a3 = vt.a.f33658a;
                        c0488a3.j("cmsMapper");
                        c0488a3.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case -1732381625:
                        it = it12;
                        if (str32.equals("CmsTabs")) {
                            it12 = it;
                        }
                        a.C0488a c0488a32 = vt.a.f33658a;
                        c0488a32.j("cmsMapper");
                        c0488a32.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case -1732377098:
                        it = it12;
                        if (str32.equals("CmsText")) {
                            String o10 = o(cmsInfoContentSpa2.getContent());
                            if (o10 != null) {
                                str33 = o10;
                            }
                            c2.a aVar2 = c2.Companion;
                            String type = cmsInfoContentSpa2.getType();
                            aVar2.getClass();
                            a2 a2Var = new a2(Integer.valueOf(c2.a.a(type)), str33);
                            k1 k1Var9 = new k1();
                            int i14 = this.f7458c + 1;
                            this.f7458c = i14;
                            arrayList.add(new sk.x(a2Var, k1Var9, i14, i10));
                            it12 = it;
                        }
                        a.C0488a c0488a322 = vt.a.f33658a;
                        c0488a322.j("cmsMapper");
                        c0488a322.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case -1570019424:
                        it = it12;
                        if (str32.equals("CmsAccordionGroup")) {
                            ArrayList arrayList5 = new ArrayList();
                            List<CmsInfoContentSpa> items = cmsInfoContentSpa2.getItems();
                            if (items != null) {
                                Iterator it14 = items.iterator();
                                while (it14.hasNext()) {
                                    CmsInfoContentSpa cmsInfoContentSpa5 = (CmsInfoContentSpa) it14.next();
                                    if (Intrinsics.a(cmsInfoContentSpa5.get_type(), "CmsAccordion")) {
                                        ArrayList arrayList6 = new ArrayList();
                                        List<CmsInfoContentSpa> children3 = cmsInfoContentSpa5.getChildren();
                                        if (children3 != null) {
                                            Iterator it15 = children3.iterator();
                                            while (it15.hasNext()) {
                                                CmsInfoContentSpa cmsInfoContentSpa6 = (CmsInfoContentSpa) it15.next();
                                                if (Intrinsics.a(cmsInfoContentSpa6.get_type(), "CmsAccordionList")) {
                                                    ArrayList arrayList7 = new ArrayList();
                                                    List<CmsInfoContentSpa> children4 = cmsInfoContentSpa6.getChildren();
                                                    if (children4 != null) {
                                                        Iterator it16 = children4.iterator();
                                                        while (it16.hasNext()) {
                                                            CmsInfoContentSpa cmsInfoContentSpa7 = (CmsInfoContentSpa) it16.next();
                                                            if (Intrinsics.a(cmsInfoContentSpa7.get_type(), "CmsAccordionListItem")) {
                                                                String label = cmsInfoContentSpa7.getLabel();
                                                                List<CmsInfoContentSpa> n10 = n(cmsInfoContentSpa7.getImage());
                                                                if (n10 != null && (cmsInfoContentSpa = (CmsInfoContentSpa) z.v(n10)) != null) {
                                                                    str2 = cmsInfoContentSpa.getSmallMediumImageUrl();
                                                                } else {
                                                                    str2 = null;
                                                                }
                                                                String a10 = o0.a(str2);
                                                                it7 = it14;
                                                                it8 = it15;
                                                                m.a aVar3 = new m.a(cmsInfoContentSpa7.getLabel(), null, null, p(cmsInfoContentSpa7.getUrl()), cmsInfoContentSpa7.getGaCategory(), cmsInfoContentSpa7.getGaLabel(), 94);
                                                                if (o0.f(cmsInfoContentSpa7.getUrl())) {
                                                                    it9 = it16;
                                                                    k1Var = new h(cmsInfoContentSpa7.getLabel(), aVar3);
                                                                } else {
                                                                    it9 = it16;
                                                                    k1Var = new k1();
                                                                }
                                                                arrayList7.add(new sk.b(label, a10, k1Var, cmsInfoContentSpa7.getUrl()));
                                                            } else {
                                                                it7 = it14;
                                                                it8 = it15;
                                                                it9 = it16;
                                                                a.C0488a c0488a4 = vt.a.f33658a;
                                                                c0488a4.j("cmsMapper");
                                                                c0488a4.a(a0.a.k("parseCmsAccordionList implement: ", cmsInfoContentSpa7.get_type()), new Object[0]);
                                                            }
                                                            it16 = it9;
                                                            it14 = it7;
                                                            it15 = it8;
                                                        }
                                                    }
                                                    it5 = it14;
                                                    it6 = it15;
                                                    arrayList6.add(new sk.a(cmsInfoContentSpa5.getHeadingText(), arrayList7, new h(cmsInfoContentSpa5.getLabel(), new m.a(cmsInfoContentSpa5.getLabel(), null, null, p(cmsInfoContentSpa5.getUrl()), cmsInfoContentSpa5.getGaCategory(), cmsInfoContentSpa5.getGaLabel(), 94))));
                                                } else {
                                                    it5 = it14;
                                                    it6 = it15;
                                                    a.C0488a c0488a5 = vt.a.f33658a;
                                                    c0488a5.j("cmsMapper");
                                                    c0488a5.a(a0.a.k("parseCmsAccordion implement: ", cmsInfoContentSpa6.get_type()), new Object[0]);
                                                }
                                                it14 = it5;
                                                it15 = it6;
                                            }
                                        }
                                        it4 = it14;
                                        arrayList5.addAll(arrayList6);
                                    } else {
                                        it4 = it14;
                                        a.C0488a c0488a6 = vt.a.f33658a;
                                        c0488a6.j("cmsMapper");
                                        c0488a6.a(a0.a.k("parseCmsAccordionGroup implement: ", cmsInfoContentSpa5.get_type()), new Object[0]);
                                    }
                                    it14 = it4;
                                }
                            }
                            e1 e1Var = new e1(arrayList5);
                            k1 k1Var10 = new k1();
                            int i15 = this.f7458c + 1;
                            this.f7458c = i15;
                            arrayList.addAll(o.b(new sk.x(e1Var, k1Var10, i15, i10)));
                            it12 = it;
                        }
                        a.C0488a c0488a3222 = vt.a.f33658a;
                        c0488a3222.j("cmsMapper");
                        c0488a3222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                        break;
                    case -1376374587:
                        it = it12;
                        if (str32.equals("CmsStyling")) {
                            CmsDataType dataType = cmsInfoContentSpa2.getDataType();
                            if (dataType == null) {
                                i11 = -1;
                            } else {
                                i11 = b.f7467a[dataType.ordinal()];
                            }
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    if (i11 != 3) {
                                        xVar = null;
                                        if (xVar != null) {
                                            arrayList.add(xVar);
                                        }
                                        it12 = it;
                                    } else {
                                        str5 = cmsInfoContentSpa2.getHashTag();
                                        str4 = null;
                                        cmsProductIdsAndColors = null;
                                        String str36 = str5;
                                        String str37 = str4;
                                        CmsProductIdsAndColors cmsProductIdsAndColors2 = cmsProductIdsAndColors;
                                        String type2 = cmsInfoContentSpa2.getType();
                                        gaCategory = cmsInfoContentSpa2.getGaCategory();
                                        if (gaCategory != null) {
                                            str6 = "";
                                        } else {
                                            str6 = gaCategory;
                                        }
                                        gaLabel = cmsInfoContentSpa2.getGaLabel();
                                        if (gaLabel != null) {
                                            str7 = "";
                                        } else {
                                            str7 = gaLabel;
                                        }
                                        y1 y1Var = new y1(type2, str37, new ArrayList(), str6, str7, cmsInfoContentSpa2.getFilterType(), cmsProductIdsAndColors2, str36, cmsInfoContentSpa2.getDataType());
                                        b0 b0Var2 = b0.f39229a;
                                        int i16 = this.f7458c + 1;
                                        this.f7458c = i16;
                                        xVar = new sk.x(y1Var, b0Var2, i16, i10);
                                        if (xVar != null) {
                                        }
                                        it12 = it;
                                    }
                                } else {
                                    str4 = null;
                                    cmsProductIdsAndColors = cmsInfoContentSpa2.getProductIdsAndColors();
                                }
                            } else {
                                List<String> styleIds = cmsInfoContentSpa2.getStyleIds();
                                if (styleIds != null) {
                                    str3 = z.z(styleIds, ",", null, null, null, 62);
                                } else {
                                    str3 = null;
                                }
                                cmsProductIdsAndColors = null;
                                str4 = str3;
                            }
                            str5 = null;
                            String str362 = str5;
                            String str372 = str4;
                            CmsProductIdsAndColors cmsProductIdsAndColors22 = cmsProductIdsAndColors;
                            String type22 = cmsInfoContentSpa2.getType();
                            gaCategory = cmsInfoContentSpa2.getGaCategory();
                            if (gaCategory != null) {
                            }
                            gaLabel = cmsInfoContentSpa2.getGaLabel();
                            if (gaLabel != null) {
                            }
                            y1 y1Var2 = new y1(type22, str372, new ArrayList(), str6, str7, cmsInfoContentSpa2.getFilterType(), cmsProductIdsAndColors22, str362, cmsInfoContentSpa2.getDataType());
                            b0 b0Var22 = b0.f39229a;
                            int i162 = this.f7458c + 1;
                            this.f7458c = i162;
                            xVar = new sk.x(y1Var2, b0Var22, i162, i10);
                            if (xVar != null) {
                            }
                            it12 = it;
                        }
                        a.C0488a c0488a32222 = vt.a.f33658a;
                        c0488a32222.j("cmsMapper");
                        c0488a32222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case -949619401:
                        it = it12;
                        if (str32.equals("CmsImagePlusTextCollection")) {
                            String layout = cmsInfoContentSpa2.getLayout();
                            ArrayList arrayList8 = new ArrayList();
                            List<CmsInfoContentSpa> items2 = cmsInfoContentSpa2.getItems();
                            if (items2 != null) {
                                Iterator it17 = items2.iterator();
                                int i17 = 0;
                                while (it17.hasNext()) {
                                    Object next = it17.next();
                                    int i18 = i17 + 1;
                                    if (i17 >= 0) {
                                        CmsInfoContentSpa cmsInfoContentSpa8 = (CmsInfoContentSpa) next;
                                        String str38 = cmsInfoContentSpa8.get_type();
                                        if (Intrinsics.a(str38, "CmsImagePlusText")) {
                                            if (i17 == 0) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            String link = cmsInfoContentSpa8.getLink();
                                            m.a aVar4 = new m.a(null, null, m(null), p(link), cmsInfoContentSpa8.getGaCategory(), cmsInfoContentSpa8.getGaLabel(), 79);
                                            if (o0.f(link)) {
                                                k1Var3 = new sk.d(aVar4);
                                            } else {
                                                k1Var3 = new k1();
                                            }
                                            ArrayList arrayList9 = new ArrayList();
                                            List<CmsInfoContentSpa> children5 = cmsInfoContentSpa8.getChildren();
                                            if (children5 != null) {
                                                for (CmsInfoContentSpa cmsInfoContentSpa9 : children5) {
                                                    Iterator it18 = it17;
                                                    String str39 = cmsInfoContentSpa9.get_type();
                                                    if (Intrinsics.a(str39, "CmsImage")) {
                                                        c0.Companion.getClass();
                                                        c0 a11 = c0.a.a(layout);
                                                        String str40 = cmsInfoContentSpa8.get_type();
                                                        String head = cmsInfoContentSpa8.getHead();
                                                        String headColor = cmsInfoContentSpa8.getHeadColor();
                                                        Boolean displayViewItemButton = cmsInfoContentSpa8.getDisplayViewItemButton();
                                                        String viewItemButtonText = cmsInfoContentSpa8.getViewItemButtonText();
                                                        if (viewItemButtonText == null) {
                                                            str18 = "";
                                                        } else {
                                                            str18 = viewItemButtonText;
                                                        }
                                                        String a12 = o0.a(cmsInfoContentSpa9.getSmallMediumImageUrl());
                                                        if (a12 == null) {
                                                            str19 = "";
                                                        } else {
                                                            str19 = a12;
                                                        }
                                                        String title = cmsInfoContentSpa8.getTitle();
                                                        if (title == null) {
                                                            str20 = "";
                                                        } else {
                                                            str20 = title;
                                                        }
                                                        String description = cmsInfoContentSpa8.getDescription();
                                                        if (description == null) {
                                                            str21 = "";
                                                        } else {
                                                            str21 = description;
                                                        }
                                                        String productPrice = cmsInfoContentSpa8.getProductPrice();
                                                        if (productPrice == null) {
                                                            str22 = "";
                                                        } else {
                                                            str22 = productPrice;
                                                        }
                                                        String textWithProductPrice = cmsInfoContentSpa8.getTextWithProductPrice();
                                                        if (textWithProductPrice == null) {
                                                            str23 = "";
                                                        } else {
                                                            str23 = textWithProductPrice;
                                                        }
                                                        String productPriceSecond = cmsInfoContentSpa8.getProductPriceSecond();
                                                        if (productPriceSecond == null) {
                                                            str24 = "";
                                                        } else {
                                                            str24 = productPriceSecond;
                                                        }
                                                        String textWithProductPriceSecond = cmsInfoContentSpa8.getTextWithProductPriceSecond();
                                                        if (textWithProductPriceSecond == null) {
                                                            str25 = "";
                                                        } else {
                                                            str25 = textWithProductPriceSecond;
                                                        }
                                                        n1.a aVar5 = n1.Companion;
                                                        String priceColor = cmsInfoContentSpa8.getPriceColor();
                                                        if (priceColor == null) {
                                                            priceColor = "";
                                                        }
                                                        aVar5.getClass();
                                                        int a13 = n1.a.a(priceColor);
                                                        String flag = cmsInfoContentSpa8.getFlag();
                                                        if (flag == null) {
                                                            str26 = "";
                                                        } else {
                                                            str26 = flag;
                                                        }
                                                        q.a aVar6 = sk.q.Companion;
                                                        String flagColor = cmsInfoContentSpa8.getFlagColor();
                                                        if (flagColor == null) {
                                                            flagColor = "";
                                                        }
                                                        aVar6.getClass();
                                                        str9 = layout;
                                                        f1 f1Var = new f1(a11, str40, head, headColor, displayViewItemButton, str18, str19, z10, str20, str21, str23, str22, str25, str24, Integer.valueOf(a13), str26, Integer.valueOf(q.a.a(flagColor)), cmsInfoContentSpa8.getPriceSize());
                                                        z11 = z10;
                                                        int i19 = this.f7458c + 1;
                                                        this.f7458c = i19;
                                                        arrayList9.add(new sk.x(f1Var, k1Var3, i19, i10));
                                                    } else {
                                                        str9 = layout;
                                                        z11 = z10;
                                                        if (Intrinsics.a(str39, "CmsVideoInline")) {
                                                            c0.a aVar7 = c0.Companion;
                                                            String layout2 = cmsInfoContentSpa8.getLayout();
                                                            aVar7.getClass();
                                                            c0 a14 = c0.a.a(layout2);
                                                            String a15 = o0.a(cmsInfoContentSpa9.getSmallMediumPosterImage());
                                                            if (a15 == null) {
                                                                str10 = "";
                                                            } else {
                                                                str10 = a15;
                                                            }
                                                            String a16 = o0.a(cmsInfoContentSpa9.getSmallMediumVideoUrl());
                                                            if (a16 == null) {
                                                                str11 = "";
                                                            } else {
                                                                str11 = a16;
                                                            }
                                                            String altText = cmsInfoContentSpa9.getAltText();
                                                            if (altText == null) {
                                                                str12 = "";
                                                            } else {
                                                                str12 = altText;
                                                            }
                                                            Boolean loop = cmsInfoContentSpa9.getLoop();
                                                            if (loop != null) {
                                                                z12 = loop.booleanValue();
                                                            } else {
                                                                z12 = false;
                                                            }
                                                            boolean z16 = z12;
                                                            Integer width = cmsInfoContentSpa9.getWidth();
                                                            Integer height = cmsInfoContentSpa9.getHeight();
                                                            Boolean displayViewItemButton2 = cmsInfoContentSpa8.getDisplayViewItemButton();
                                                            String viewItemButtonText2 = cmsInfoContentSpa8.getViewItemButtonText();
                                                            if (viewItemButtonText2 == null) {
                                                                str13 = "";
                                                            } else {
                                                                str13 = viewItemButtonText2;
                                                            }
                                                            String title2 = cmsInfoContentSpa8.getTitle();
                                                            if (title2 == null) {
                                                                str14 = "";
                                                            } else {
                                                                str14 = title2;
                                                            }
                                                            String description2 = cmsInfoContentSpa8.getDescription();
                                                            if (description2 == null) {
                                                                str15 = "";
                                                            } else {
                                                                str15 = description2;
                                                            }
                                                            String productPrice2 = cmsInfoContentSpa8.getProductPrice();
                                                            if (productPrice2 == null) {
                                                                str16 = "";
                                                            } else {
                                                                str16 = productPrice2;
                                                            }
                                                            n1.a aVar8 = n1.Companion;
                                                            String priceColor2 = cmsInfoContentSpa8.getPriceColor();
                                                            if (priceColor2 == null) {
                                                                priceColor2 = "";
                                                            }
                                                            aVar8.getClass();
                                                            Integer valueOf = Integer.valueOf(n1.a.a(priceColor2));
                                                            String flag2 = cmsInfoContentSpa8.getFlag();
                                                            if (flag2 == null) {
                                                                str17 = "";
                                                            } else {
                                                                str17 = flag2;
                                                            }
                                                            q.a aVar9 = sk.q.Companion;
                                                            String flagColor2 = cmsInfoContentSpa8.getFlagColor();
                                                            if (flagColor2 == null) {
                                                                flagColor2 = "";
                                                            }
                                                            aVar9.getClass();
                                                            j1 j1Var = new j1(a14, str10, str11, str12, z16, width, height, displayViewItemButton2, str13, str14, str15, str16, valueOf, str17, Integer.valueOf(q.a.a(flagColor2)));
                                                            int i20 = this.f7458c + 1;
                                                            this.f7458c = i20;
                                                            arrayList9.add(new sk.x(j1Var, k1Var3, i20, i10));
                                                        } else {
                                                            a.C0488a c0488a7 = vt.a.f33658a;
                                                            c0488a7.j("cmsMapper");
                                                            c0488a7.a(a0.a.k("parseCmsImagePlusText implement: ", cmsInfoContentSpa9.get_type()), new Object[0]);
                                                        }
                                                    }
                                                    z10 = z11;
                                                    it17 = it18;
                                                    layout = str9;
                                                }
                                            }
                                            str8 = layout;
                                            it10 = it17;
                                            arrayList8.addAll(arrayList9);
                                        } else {
                                            str8 = layout;
                                            it10 = it17;
                                            if (Intrinsics.a(str38, "CmsProductCollection")) {
                                                o1 o1Var = new o1(false);
                                                List<q1> m4 = m(cmsInfoContentSpa8.getProductIds());
                                                if (m4 == null) {
                                                    m4 = b0.f39229a;
                                                }
                                                Intrinsics.checkNotNullParameter(m4, "<set-?>");
                                                o1Var.f31040d = m4;
                                                o1Var.f31039c = cmsInfoContentSpa8.getGaCategory();
                                                String url2 = cmsInfoContentSpa8.getUrl();
                                                m.a aVar10 = new m.a(null, null, m(cmsInfoContentSpa8.getProductIds()), p(url2), cmsInfoContentSpa8.getGaCategory(), cmsInfoContentSpa8.getGaLabel(), 79);
                                                if (o0.f(url2)) {
                                                    k1Var2 = new sk.d(aVar10);
                                                } else {
                                                    k1Var2 = new k1();
                                                }
                                                int i21 = this.f7458c + 1;
                                                this.f7458c = i21;
                                                arrayList8.add(new sk.x(o1Var, k1Var2, i21, i10));
                                            } else {
                                                a.C0488a c0488a8 = vt.a.f33658a;
                                                c0488a8.j("cmsMapper");
                                                c0488a8.a(a0.a.k("parseCmsImagePlusTextCollection implement: ", cmsInfoContentSpa8.get_type()), new Object[0]);
                                            }
                                        }
                                        i17 = i18;
                                        it17 = it10;
                                        layout = str8;
                                    } else {
                                        p.h();
                                        throw null;
                                    }
                                }
                            }
                            arrayList.addAll(arrayList8);
                            it12 = it;
                        }
                        a.C0488a c0488a322222 = vt.a.f33658a;
                        c0488a322222.j("cmsMapper");
                        c0488a322222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case -765161843:
                        it = it12;
                        if (str32.equals("CmsCategoryImageContainer")) {
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = new ArrayList();
                            List<CmsInfoContentSpa> children6 = cmsInfoContentSpa2.getChildren();
                            if (children6 != null) {
                                for (CmsInfoContentSpa cmsInfoContentSpa10 : children6) {
                                    if (Intrinsics.a(cmsInfoContentSpa10.get_type(), "CmsCategoryImage")) {
                                        String text = cmsInfoContentSpa10.getText();
                                        if (text == null) {
                                            text = "";
                                        }
                                        String a17 = o0.a(cmsInfoContentSpa10.getSrc());
                                        if (a17 == null) {
                                            a17 = "";
                                        }
                                        arrayList10.add(new f0(text, a17));
                                        String categoryLink = cmsInfoContentSpa10.getCategoryLink();
                                        m.a aVar11 = new m.a(null, null, m(null), p(categoryLink), cmsInfoContentSpa10.getGaCategory(), cmsInfoContentSpa10.getGaLabel(), 79);
                                        if (o0.f(categoryLink)) {
                                            k1Var4 = new sk.d(aVar11);
                                        } else {
                                            k1Var4 = new k1();
                                        }
                                        arrayList11.add(k1Var4);
                                    } else {
                                        a.C0488a c0488a9 = vt.a.f33658a;
                                        c0488a9.j("cmsMapper");
                                        c0488a9.a(a0.a.k("parseCmsCategoryImageContainer implement: ", cmsInfoContentSpa10.get_type()), new Object[0]);
                                    }
                                }
                            }
                            e0 e0Var = new e0(arrayList10);
                            int i22 = this.f7458c + 1;
                            this.f7458c = i22;
                            arrayList.addAll(o.b(new sk.x(e0Var, arrayList11, i22, i10)));
                            it12 = it;
                        }
                        a.C0488a c0488a3222222 = vt.a.f33658a;
                        c0488a3222222.j("cmsMapper");
                        c0488a3222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case -521793392:
                        it = it12;
                        if (str32.equals("CmsLinkText")) {
                            String label2 = cmsInfoContentSpa2.getLabel();
                            if (label2 == null) {
                                str27 = "";
                            } else {
                                str27 = label2;
                            }
                            String alignment = cmsInfoContentSpa2.getAlignment();
                            if (alignment == null) {
                                str28 = "";
                            } else {
                                str28 = alignment;
                            }
                            String type3 = cmsInfoContentSpa2.getType();
                            if (type3 == null) {
                                str29 = "";
                            } else {
                                str29 = type3;
                            }
                            String iconName = cmsInfoContentSpa2.getIconName();
                            String iconPosition = cmsInfoContentSpa2.getIconPosition();
                            String url3 = cmsInfoContentSpa2.getUrl();
                            String gaCategory2 = cmsInfoContentSpa2.getGaCategory();
                            String gaLabel2 = cmsInfoContentSpa2.getGaLabel();
                            j0 j0Var = new j0(str27, str28, str29, iconName, iconPosition, false);
                            m.a aVar12 = new m.a(null, null, m(null), p(url3), gaCategory2, gaLabel2, 79);
                            if (o0.f(url3)) {
                                k1Var5 = new sk.d(aVar12);
                            } else {
                                k1Var5 = new k1();
                            }
                            int i23 = this.f7458c + 1;
                            this.f7458c = i23;
                            arrayList.add(new sk.x(j0Var, k1Var5, i23, i10));
                            it12 = it;
                        }
                        a.C0488a c0488a32222222 = vt.a.f33658a;
                        c0488a32222222.j("cmsMapper");
                        c0488a32222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case -447685069:
                        if (str32.equals("CmsBannerCollection")) {
                            ArrayList arrayList12 = new ArrayList();
                            as.b bVar = new as.b();
                            List<CmsInfoContentSpa> children7 = cmsInfoContentSpa2.getChildren();
                            if (children7 != null) {
                                for (CmsInfoContentSpa cmsInfoContentSpa11 : children7) {
                                    List<CmsInfoContentSpa> children8 = cmsInfoContentSpa11.getChildren();
                                    if (children8 != null) {
                                        for (CmsInfoContentSpa cmsInfoContentSpa12 : children8) {
                                            String a18 = o0.a(cmsInfoContentSpa12.getSmallMediumImageUrl());
                                            if (Intrinsics.a(cmsInfoContentSpa11.getUrl(), "/")) {
                                                url = f("");
                                                it11 = it12;
                                            } else {
                                                String url4 = cmsInfoContentSpa11.getUrl();
                                                it11 = it12;
                                                if (url4 != null && n.p(url4, "//")) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                if (z13) {
                                                    url = a0.a.k("https:", cmsInfoContentSpa11.getUrl());
                                                } else {
                                                    String url5 = cmsInfoContentSpa11.getUrl();
                                                    if (url5 != null && n.p(url5, "/")) {
                                                        z14 = true;
                                                    } else {
                                                        z14 = false;
                                                    }
                                                    if (z14) {
                                                        String url6 = cmsInfoContentSpa11.getUrl();
                                                        if (url6 == null) {
                                                            url6 = "";
                                                        }
                                                        url = f(url6);
                                                    } else {
                                                        url = cmsInfoContentSpa11.getUrl();
                                                    }
                                                }
                                            }
                                            m.a aVar13 = new m.a(null, null, m(null), p(url), cmsInfoContentSpa11.getGaCategory(), cmsInfoContentSpa11.getGaLabel(), 79);
                                            if (o0.f(url)) {
                                                k1Var6 = new sk.d(aVar13);
                                            } else {
                                                k1Var6 = new k1();
                                            }
                                            arrayList12.add(k1Var6);
                                            String smallMediumImageRatio = cmsInfoContentSpa12.getSmallMediumImageRatio();
                                            if (smallMediumImageRatio != null && (L = r.L(smallMediumImageRatio, new String[]{"x"})) != null) {
                                                String str41 = (String) z.w(0, L);
                                                if (str41 != null) {
                                                    num = Integer.valueOf(Integer.parseInt(str41));
                                                } else {
                                                    num = null;
                                                }
                                                String str42 = (String) z.w(1, L);
                                                if (str42 != null) {
                                                    num2 = Integer.valueOf(Integer.parseInt(str42));
                                                } else {
                                                    num2 = null;
                                                }
                                                Intrinsics.checkNotNullParameter(new Pair(num, num2), "<this>");
                                                if (num != null && num2 != null) {
                                                    pair = new Pair(num, num2);
                                                    bVar.add(new k(a18, pair));
                                                    it12 = it11;
                                                }
                                            }
                                            pair = null;
                                            bVar.add(new k(a18, pair));
                                            it12 = it11;
                                        }
                                    }
                                }
                            }
                            it = it12;
                            sk.j jVar = new sk.j(o.a(bVar));
                            int i24 = this.f7458c + 1;
                            this.f7458c = i24;
                            arrayList.add(new sk.x(jVar, arrayList12, i24, i10));
                            it12 = it;
                        }
                        it = it12;
                        a.C0488a c0488a322222222 = vt.a.f33658a;
                        c0488a322222222.j("cmsMapper");
                        c0488a322222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                        break;
                    case 286987539:
                        if (str32.equals("CmsContentsCard")) {
                            arrayList.addAll(j(i10, null, n(cmsInfoContentSpa2.getContent())));
                            it = it12;
                            it12 = it;
                        }
                        it = it12;
                        a.C0488a c0488a3222222222 = vt.a.f33658a;
                        c0488a3222222222.j("cmsMapper");
                        c0488a3222222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case 371466939:
                        if (str32.equals("CmsMediaCarousel")) {
                            u0 e10 = e(cmsInfoContentSpa2, str);
                            b0 b0Var3 = b0.f39229a;
                            int i25 = this.f7458c + 1;
                            this.f7458c = i25;
                            arrayList.add(new sk.x(e10, b0Var3, i25, i10));
                            it = it12;
                            it12 = it;
                        }
                        it = it12;
                        a.C0488a c0488a32222222222 = vt.a.f33658a;
                        c0488a32222222222.j("cmsMapper");
                        c0488a32222222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case 430671404:
                        if (str32.equals("CmsLinkButtonContainer")) {
                            ArrayList arrayList13 = new ArrayList();
                            List<CmsInfoContentSpa> children9 = cmsInfoContentSpa2.getChildren();
                            if (children9 != null) {
                                for (CmsInfoContentSpa cmsInfoContentSpa13 : children9) {
                                    if (Intrinsics.a(cmsInfoContentSpa13.get_type(), "CmsLinkButton")) {
                                        String url7 = cmsInfoContentSpa13.getUrl();
                                        m.a aVar14 = new m.a(null, null, m(cmsProductId), p(url7), cmsInfoContentSpa13.getGaCategory(), cmsInfoContentSpa13.getGaLabel(), 79);
                                        if (o0.f(url7)) {
                                            k1Var7 = new sk.d(aVar14);
                                        } else {
                                            k1Var7 = new k1();
                                        }
                                        if (k1Var7 instanceof k1) {
                                            l1 l1Var = new l1();
                                            int i26 = this.f7458c + 1;
                                            this.f7458c = i26;
                                            xVar2 = new sk.x(l1Var, k1Var7, i26, i10);
                                        } else {
                                            String label3 = cmsInfoContentSpa13.getLabel();
                                            if (label3 == null) {
                                                label3 = "";
                                            }
                                            Boolean disabled = cmsInfoContentSpa13.getDisabled();
                                            if (disabled != null) {
                                                z15 = disabled.booleanValue();
                                            } else {
                                                z15 = true;
                                            }
                                            g0 g0Var = new g0(label3, z15);
                                            int i27 = this.f7458c + 1;
                                            this.f7458c = i27;
                                            xVar2 = new sk.x(g0Var, k1Var7, i27, i10);
                                        }
                                        arrayList13.add(xVar2);
                                    } else {
                                        a.C0488a c0488a10 = vt.a.f33658a;
                                        c0488a10.j("cmsMapper");
                                        c0488a10.a(a0.a.k("parseCmsLinkButtonContainer implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                                    }
                                    cmsProductId = null;
                                }
                            }
                            arrayList.addAll(arrayList13);
                            it = it12;
                            it12 = it;
                        }
                        it = it12;
                        a.C0488a c0488a322222222222 = vt.a.f33658a;
                        c0488a322222222222.j("cmsMapper");
                        c0488a322222222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case 672824898:
                        if (str32.equals("CmsContentVisibility")) {
                            arrayList.addAll(i(cmsInfoContentSpa2, i10));
                            it = it12;
                            it12 = it;
                        }
                        it = it12;
                        a.C0488a c0488a3222222222222 = vt.a.f33658a;
                        c0488a3222222222222.j("cmsMapper");
                        c0488a3222222222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case 1167777877:
                        if (str32.equals("CmsCertona")) {
                            String scheme = cmsInfoContentSpa2.getScheme();
                            m.a aVar15 = new m.a(null, null, m(null), p(""), cmsInfoContentSpa2.getGaCategory(), cmsInfoContentSpa2.getGaLabel(), 79);
                            if (o0.f("")) {
                                k1Var8 = new sk.d(aVar15);
                            } else {
                                k1Var8 = new k1();
                            }
                            if (scheme != null) {
                                int hashCode = scheme.hashCode();
                                if (hashCode != -940285105) {
                                    if (hashCode != -940225523) {
                                        if (hashCode == -940195732 && scheme.equals("gender4_rr")) {
                                            g1 g1Var = new g1(null, yk.b.RECOMMENDATION, scheme, null, null, null, 235);
                                            int i28 = this.f7458c + 1;
                                            this.f7458c = i28;
                                            xVar3 = new sk.x(g1Var, k1Var8, i28, i10);
                                            if (xVar3 != null) {
                                                arrayList.add(xVar3);
                                            }
                                            it = it12;
                                        }
                                    } else if (scheme.equals("gender3_rr")) {
                                        t1 t1Var = new t1(null, scheme, null, null, 119);
                                        int i29 = this.f7458c + 1;
                                        this.f7458c = i29;
                                        xVar3 = new sk.x(t1Var, k1Var8, i29, i10);
                                        if (xVar3 != null) {
                                        }
                                        it = it12;
                                    }
                                    it12 = it;
                                } else if (scheme.equals("gender1_rr")) {
                                    r1 r1Var = new r1(null, yk.b.RANKING, scheme, null, null, null, 235);
                                    int i30 = this.f7458c + 1;
                                    this.f7458c = i30;
                                    xVar5 = new sk.x(r1Var, k1Var8, i30, i10);
                                }
                            }
                            xVar3 = xVar5;
                            if (xVar3 != null) {
                            }
                            it = it12;
                            it12 = it;
                        }
                        it = it12;
                        a.C0488a c0488a32222222222222 = vt.a.f33658a;
                        c0488a32222222222222.j("cmsMapper");
                        c0488a32222222222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                        break;
                    case 1208127581:
                        if (str32.equals("CmsSelectedStore")) {
                            if (Intrinsics.a(cmsInfoContentSpa2.getContentType(), "withLink")) {
                                String gaCategory3 = cmsInfoContentSpa2.getGaCategory();
                                if (gaCategory3 != null) {
                                    str33 = gaCategory3;
                                }
                                m1 m1Var = new m1(str33, 3);
                                k1 k1Var11 = new k1();
                                int i31 = this.f7458c + 1;
                                this.f7458c = i31;
                                xVar4 = new sk.x(m1Var, k1Var11, i31, i10);
                            } else {
                                a.C0488a c0488a11 = vt.a.f33658a;
                                c0488a11.j("cmsMapper");
                                c0488a11.a(a0.a.k("parseCmsSelectedStore implement: ", cmsInfoContentSpa2.getContentType()), new Object[0]);
                            }
                            if (xVar4 != null) {
                                arrayList.add(xVar4);
                            }
                            it = it12;
                            it12 = it;
                        }
                        it = it12;
                        a.C0488a c0488a322222222222222 = vt.a.f33658a;
                        c0488a322222222222222.j("cmsMapper");
                        c0488a322222222222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case 1294146713:
                        if (str32.equals("CmsHeading")) {
                            String o11 = o(cmsInfoContentSpa2.getContent());
                            if (o11 == null) {
                                str30 = "";
                            } else {
                                str30 = o11;
                            }
                            String o12 = o(cmsInfoContentSpa2.getSubContent());
                            if (o12 == null) {
                                str31 = "";
                            } else {
                                str31 = o12;
                            }
                            c2.a aVar16 = c2.Companion;
                            String color = cmsInfoContentSpa2.getColor();
                            aVar16.getClass();
                            Integer valueOf2 = Integer.valueOf(c2.a.a(color));
                            u.a aVar17 = u.Companion;
                            String htmlTag = cmsInfoContentSpa2.getHtmlTag();
                            aVar17.getClass();
                            u a19 = u.a.a(htmlTag);
                            c.a aVar18 = sk.c.Companion;
                            String align = cmsInfoContentSpa2.getAlign();
                            aVar18.getClass();
                            sk.c a20 = c.a.a(align);
                            l0.a aVar19 = l0.Companion;
                            String margins = cmsInfoContentSpa2.getMargins();
                            aVar19.getClass();
                            l0 l0Var2 = l0.WITH_MARGIN;
                            if (Intrinsics.a(margins, l0Var2.getMargins())) {
                                l0Var = l0Var2;
                            } else {
                                l0Var = l0.NO_MARGIN;
                            }
                            d2 d2Var = new d2(str30, str31, valueOf2, a19, a20, l0Var, false);
                            k1 k1Var12 = new k1();
                            int i32 = this.f7458c + 1;
                            this.f7458c = i32;
                            arrayList.add(new sk.x(d2Var, k1Var12, i32, i10));
                            it = it12;
                            it12 = it;
                        }
                        it = it12;
                        a.C0488a c0488a3222222222222222 = vt.a.f33658a;
                        c0488a3222222222222222.j("cmsMapper");
                        c0488a3222222222222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    case 1613750965:
                        if (str32.equals("CmsSpacer")) {
                            cmsInfoContentSpa2.getSpaces();
                            s sVar = new s();
                            b0 b0Var4 = b0.f39229a;
                            int i33 = this.f7458c + 1;
                            this.f7458c = i33;
                            arrayList.add(new sk.x(sVar, b0Var4, i33, i10));
                            it = it12;
                            it12 = it;
                        }
                        it = it12;
                        a.C0488a c0488a32222222222222222 = vt.a.f33658a;
                        c0488a32222222222222222.j("cmsMapper");
                        c0488a32222222222222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                    default:
                        it = it12;
                        a.C0488a c0488a322222222222222222 = vt.a.f33658a;
                        c0488a322222222222222222.j("cmsMapper");
                        c0488a322222222222222222.a(a0.a.k("parseContentChild implement: ", cmsInfoContentSpa2.get_type()), new Object[0]);
                        it12 = it;
                }
            }
        }
        return arrayList;
    }

    public final m k(a aVar) {
        ArrayList m4 = m(aVar.f7466d);
        String str = aVar.f7463a;
        m.a aVar2 = new m.a(null, null, m4, p(str), aVar.f7464b, aVar.f7465c, 79);
        if (o0.f(str)) {
            return new sk.d(aVar2);
        }
        return new k1();
    }

    public final v l(CmsInfoResultSpa cmsInfoResultSpa) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (CmsInfoBodySpa cmsInfoBodySpa : cmsInfoResultSpa.getBody()) {
            i10++;
            if (Intrinsics.a(cmsInfoBodySpa.get_type(), "CmsContentsCard")) {
                ArrayList j10 = j(i10, cmsInfoBodySpa.getType(), cmsInfoBodySpa.getContent());
                if (j10.isEmpty()) {
                    i10--;
                } else {
                    arrayList.addAll(j10);
                }
            } else {
                a.C0488a c0488a = vt.a.f33658a;
                c0488a.j("cmsMapper");
                c0488a.a(a0.a.k("transformGender implement: ", cmsInfoBodySpa.get_type()), new Object[0]);
            }
        }
        return new v(arrayList);
    }

    public final List<CmsInfoContentSpa> n(jh.m mVar) {
        Object f10;
        try {
            Type type = new g().getType();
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

    public final String o(jh.m mVar) {
        try {
            return (String) new jh.h().e(mVar, String.class);
        } catch (JsonSyntaxException unused) {
            vt.a.f33658a.b("JsonSyntaxException: transformToString", new Object[0]);
            return null;
        }
    }

    public final String p(String str) {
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
            return f("/app/home");
        }
        if (!n.p(str2, (String) this.f7459d.getValue())) {
            return f(str2);
        }
        return str;
    }
}
