package dk;

import a2.p;
import com.fastretailing.data.navigation.entity.CategoryPathEr;
import com.fastretailing.data.navigation.entity.CmsBodyEr;
import com.fastretailing.data.navigation.entity.CmsContentEr;
import com.fastretailing.data.navigation.entity.CmsContentType;
import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.fastretailing.data.navigation.entity.CmsResultEr;
import com.google.gson.JsonSyntaxException;
import ek.a0;
import ek.b1;
import ek.c0;
import ek.c1;
import ek.d1;
import ek.e1;
import ek.f1;
import ek.g1;
import ek.h1;
import ek.i;
import ek.j0;
import ek.k;
import ek.k1;
import ek.l;
import ek.l1;
import ek.n;
import ek.n0;
import ek.n1;
import ek.o;
import ek.o0;
import ek.o1;
import ek.p0;
import ek.p1;
import ek.q0;
import ek.q1;
import ek.r;
import ek.r0;
import ek.r1;
import ek.s;
import ek.s0;
import ek.t;
import ek.t0;
import ek.u;
import ek.u0;
import ek.v0;
import ek.w;
import ek.w0;
import ek.x0;
import ek.y;
import ek.z;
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
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jh.m;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import w7.c0;
import w7.x;
import zr.b0;
import zr.q;

/* compiled from: CmsMapperER.kt */
/* loaded from: classes2.dex */
public final class a implements x<l, CmsResultEr> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k7.b f11983a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f11984b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final yr.d f11985c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final yr.d f11986d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final yr.d f11987e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final yr.d f11988f;

    /* compiled from: CmsMapperER.kt */
    /* renamed from: dk.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public /* synthetic */ class C0161a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11989a;

        static {
            int[] iArr = new int[CmsContentType.values().length];
            try {
                iArr[CmsContentType.PLP_TEMPLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CmsContentType.CMS_GENDER_COLLECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CmsContentType.HORIZONTAL_RULER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CmsContentType.SPACER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CmsContentType.HEADING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CmsContentType.CONTENTS_CARD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CmsContentType.LINK_TEXT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CmsContentType.IMAGE_PLUS_TEXT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CmsContentType.LINK.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CmsContentType.IMAGE_PLUS_TEXT_COLLECTION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CmsContentType.CLASS_LIST.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CmsContentType.MEDIA_BANNER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[CmsContentType.TABS_ER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[CmsContentType.TAB.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[CmsContentType.BUTTON_WITH_MODAL_GROUP.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[CmsContentType.MEDIA_WITH_PRODUCTS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[CmsContentType.BUTTON.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[CmsContentType.MEDIA_ENHANCEMENTS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[CmsContentType.IMAGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[CmsContentType.BUTTON_WITH_MODAL.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[CmsContentType.PRODUCT_COLLECTION.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[CmsContentType.VIDEO_IN_LINE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[CmsContentType.CAPTION.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[CmsContentType.MEDIA_CAROUSEL.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[CmsContentType.ANNOTATION.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[CmsContentType.TEXT.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[CmsContentType.BODY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[CmsContentType.ACCORDION.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[CmsContentType.CLASS_ITEM.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            f11989a = iArr;
        }
    }

    /* compiled from: CmsMapperER.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            a.this.f11983a.f();
            return "https://";
        }
    }

    /* compiled from: CmsMapperER.kt */
    /* loaded from: classes2.dex */
    public static final class c extends j implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return a.this.f11984b.getLocale();
        }
    }

    /* compiled from: CmsMapperER.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return a.this.f11983a.d();
        }
    }

    /* compiled from: CmsMapperER.kt */
    /* loaded from: classes2.dex */
    public static final class e extends j implements Function0<String> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return a.this.f11983a.f20611b;
        }
    }

    /* compiled from: CmsMapperER.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class f extends oh.a<List<? extends CmsContentEr>> {
    }

    public a(@NotNull k7.b endpoint, @NotNull w7.b apiParameter) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        this.f11983a = endpoint;
        this.f11984b = apiParameter;
        this.f11985c = yr.e.a(new b());
        this.f11986d = yr.e.a(new d());
        this.f11987e = yr.e.a(new e());
        this.f11988f = yr.e.a(new c());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0045. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x083c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02b8  */
    /* JADX WARN: Type inference failed for: r9v13, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList o(a aVar, List list, CmsContentEr cmsContentEr, boolean z10, int i10) {
        boolean z11;
        ArrayList arrayList;
        CmsContentEr cmsContentEr2;
        j0 j0Var;
        o oVar;
        ?? r92;
        ArrayList arrayList2;
        i iVar;
        List<CmsContentEr> media;
        String description;
        String title;
        i iVar2;
        CmsContentEr cmsContentEr3;
        List<CmsContentEr> media2;
        CmsContentEr cmsContentEr4;
        String caption;
        CmsContentEr cmsContentEr5;
        String description2;
        CmsContentEr cmsContentEr6;
        String title2;
        CmsContentEr cmsContentEr7;
        ArrayList arrayList3;
        n1 n1Var;
        CmsContentType type;
        List<CmsContentEr> media3;
        ArrayList arrayList4;
        u uVar;
        o oVar2;
        boolean z12;
        CmsContentEr cmsContentEr8 = (i10 & 2) != 0 ? null : cmsContentEr;
        boolean z13 = (i10 & 4) != 0 ? true : z10;
        aVar.getClass();
        ArrayList arrayList5 = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CmsContentEr cmsContentEr9 = (CmsContentEr) it.next();
                CmsContentType type2 = cmsContentEr9.getType();
                boolean z14 = false;
                switch (type2 == null ? -1 : C0161a.f11989a[type2.ordinal()]) {
                    case 3:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type3 = cmsContentEr9.getType();
                        if (type3 != null) {
                            type3.getKey();
                        }
                        h.a aVar2 = h.Companion;
                        String margin = cmsContentEr9.getMargin();
                        aVar2.getClass();
                        h hVar = h.FULL;
                        if (!Intrinsics.a(margin, hVar.getKey())) {
                            h hVar2 = h.Inner;
                            if (Intrinsics.a(margin, hVar2.getKey())) {
                                hVar = hVar2;
                            }
                        }
                        y.a aVar3 = y.Companion;
                        CmsContentVariantType variant = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar3.getClass();
                        y a10 = y.a.a(variant);
                        i.a aVar4 = fk.i.Companion;
                        String alignment = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar4.getClass();
                        arrayList.add(new n(new z(hVar, new r(a10, i.a.a(alignment)))));
                        break;
                    case 4:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type4 = cmsContentEr9.getType();
                        if (type4 != null) {
                            type4.getKey();
                        }
                        l1.a aVar5 = l1.Companion;
                        CmsContentVariantType variant2 = cmsContentEr9.getVariant();
                        aVar5.getClass();
                        arrayList.add(new n(new k1(l1.a.a(variant2)), new e1()));
                        break;
                    case 5:
                        z11 = z13;
                        arrayList = arrayList5;
                        String title3 = cmsContentEr9.getTitle();
                        cmsContentEr9.getHtmlTag();
                        CmsContentType type5 = cmsContentEr9.getType();
                        if (type5 != null) {
                            type5.getKey();
                        }
                        String s10 = aVar.s(cmsContentEr9.getLinkText());
                        String h = aVar.h(cmsContentEr9.getUrl());
                        w.a aVar6 = w.Companion;
                        String htmlTag = cmsContentEr9.getHtmlTag();
                        aVar6.getClass();
                        w a11 = w.a.a(htmlTag);
                        cmsContentEr9.getGaCategory();
                        cmsContentEr9.getGaLabel();
                        g.a aVar7 = g.Companion;
                        String displayType = cmsContentEr9.getDisplayType();
                        aVar7.getClass();
                        g a12 = g.a.a(displayType);
                        ArrayList e10 = aVar.e(cmsContentEr9.getCustomContent());
                        cmsContentEr9.getTarget();
                        t n10 = aVar.n(cmsContentEr9);
                        y.a aVar8 = y.Companion;
                        CmsContentVariantType variant3 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar8.getClass();
                        y a13 = y.a.a(variant3);
                        i.a aVar9 = fk.i.Companion;
                        String alignment2 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar9.getClass();
                        ek.x xVar = new ek.x(title3, s10, h, a11, a12, e10, new r(a13, i.a.a(alignment2)), n10);
                        arrayList.add(new n(xVar, aVar.l(xVar.f13266c, xVar.f13264a, "blank", "blank")));
                        break;
                    case 6:
                        z11 = z13;
                        arrayList = arrayList5;
                        arrayList.addAll(o(aVar, cmsContentEr9.getContent(), cmsContentEr9, false, 4));
                        break;
                    case 7:
                        z11 = z13;
                        arrayList = arrayList5;
                        o0 p10 = aVar.p(cmsContentEr9, cmsContentEr8);
                        arrayList.add(new n(p10, aVar.l(p10.f13159e, p10.f13155a, p10.f13160f, p10.f13161i)));
                        break;
                    case 8:
                        z11 = z13;
                        arrayList = arrayList5;
                        String title4 = cmsContentEr9.getTitle();
                        String str = title4 == null ? "" : title4;
                        String description3 = cmsContentEr9.getDescription();
                        String caption2 = cmsContentEr9.getCaption();
                        List<CmsContentEr> media4 = cmsContentEr9.getMedia();
                        v0 k10 = aVar.k(media4 != null ? (CmsContentEr) zr.z.v(media4) : null, cmsContentEr8);
                        CmsContentType type6 = cmsContentEr9.getType();
                        String key = type6 != null ? type6.getKey() : null;
                        ArrayList f10 = aVar.f(cmsContentEr9.getMedia(), true);
                        o oVar3 = f10 != null ? (o) zr.z.v(f10) : null;
                        CmsContentVariantType variant4 = cmsContentEr9.getVariant();
                        List<CmsContentEr> r10 = aVar.r(cmsContentEr9.getLinkText());
                        o0 p11 = (r10 == null || (cmsContentEr2 = (CmsContentEr) zr.z.v(r10)) == null) ? null : aVar.p(cmsContentEr2, cmsContentEr8);
                        y.a aVar10 = y.Companion;
                        CmsContentVariantType variant5 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar10.getClass();
                        y a14 = y.a.a(variant5);
                        i.a aVar11 = fk.i.Companion;
                        String alignment3 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar11.getClass();
                        arrayList.add(new n(new j0(str, description3, caption2, k10, key, oVar3, variant4, p11, new r(a14, i.a.a(alignment3)), 32)));
                        break;
                    case 9:
                        z11 = z13;
                        arrayList = arrayList5;
                        ArrayList e11 = aVar.e(cmsContentEr9.getChildren());
                        String gaCategory = cmsContentEr9.getGaCategory();
                        String gaLabel = cmsContentEr9.getGaLabel();
                        CmsContentType type7 = cmsContentEr9.getType();
                        if (type7 != null) {
                            type7.getKey();
                        }
                        String h10 = aVar.h(cmsContentEr9.getUrl());
                        if (e11 != null && (oVar = (o) zr.z.v(e11)) != null) {
                            if (oVar instanceof j0) {
                                j0Var = (j0) oVar;
                            } else {
                                j0Var = new j0("", "", "", null, null, null, null, null, null, 1016);
                            }
                        } else {
                            j0Var = new j0("", "", "", null, null, null, null, null, null, 1016);
                        }
                        j0 j0Var2 = j0Var;
                        cmsContentEr9.getTarget();
                        String subCategoryId = cmsContentEr9.getSubCategoryId();
                        t n11 = aVar.n(cmsContentEr9);
                        y.a aVar12 = y.Companion;
                        CmsContentVariantType variant6 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar12.getClass();
                        y a15 = y.a.a(variant6);
                        i.a aVar13 = fk.i.Companion;
                        String alignment4 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar13.getClass();
                        arrayList.add(new n(new n0(gaCategory, gaLabel, h10, j0Var2, e11, subCategoryId, n11, new r(a15, i.a.a(alignment4)))));
                        break;
                    case 10:
                        z11 = z13;
                        arrayList = arrayList5;
                        ArrayList e12 = aVar.e(cmsContentEr9.getChildren());
                        CmsContentType type8 = cmsContentEr9.getType();
                        if (type8 != null) {
                            type8.getKey();
                        }
                        CmsContentVariantType variant7 = cmsContentEr9.getVariant();
                        Boolean loop = cmsContentEr9.getLoop();
                        y.a aVar14 = y.Companion;
                        CmsContentVariantType variant8 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar14.getClass();
                        y a16 = y.a.a(variant8);
                        i.a aVar15 = fk.i.Companion;
                        String alignment5 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar15.getClass();
                        arrayList.add(new n(new c0(e12, variant7, loop, new r(a16, i.a.a(alignment5)))));
                        break;
                    case 11:
                        z11 = z13;
                        arrayList = arrayList5;
                        List<CmsContentEr> r11 = aVar.r(cmsContentEr9.getChildren());
                        if (r11 != null) {
                            List<CmsContentEr> list2 = r11;
                            r92 = new ArrayList(q.i(list2));
                            for (CmsContentEr cmsContentEr10 : list2) {
                                List<CmsContentEr> r12 = aVar.r(cmsContentEr10.getChildren());
                                if (r12 == null || (cmsContentEr7 = (CmsContentEr) zr.z.v(r12)) == null) {
                                    arrayList2 = null;
                                } else {
                                    List<CmsContentEr> r13 = aVar.r(cmsContentEr7.getChildren());
                                    if (r13 != null) {
                                        List<CmsContentEr> list3 = r13;
                                        arrayList3 = new ArrayList(q.i(list3));
                                        for (CmsContentEr cmsContentEr11 : list3) {
                                            List<CmsContentEr> r14 = aVar.r(cmsContentEr11.getChildren());
                                            if (r14 != null) {
                                                CmsContentEr cmsContentEr12 = (CmsContentEr) zr.z.v(r14);
                                                String title5 = cmsContentEr12 != null ? cmsContentEr12.getTitle() : null;
                                                String gaCategory2 = cmsContentEr11.getGaCategory();
                                                String gaLabel2 = cmsContentEr11.getGaLabel();
                                                String description4 = cmsContentEr12 != null ? cmsContentEr12.getDescription() : null;
                                                v0 k11 = aVar.k((cmsContentEr12 == null || (media3 = cmsContentEr12.getMedia()) == null) ? null : (CmsContentEr) zr.z.v(media3), cmsContentEr8);
                                                String key2 = (cmsContentEr12 == null || (type = cmsContentEr12.getType()) == null) ? null : type.getKey();
                                                String h11 = aVar.h(cmsContentEr11.getUrl());
                                                y.a aVar16 = y.Companion;
                                                CmsContentVariantType variant9 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                                                aVar16.getClass();
                                                y a17 = y.a.a(variant9);
                                                i.a aVar17 = fk.i.Companion;
                                                String alignment6 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                                                aVar17.getClass();
                                                n1Var = new n1(gaCategory2, gaLabel2, title5, description4, k11, key2, h11, new r(a17, i.a.a(alignment6)), 96);
                                            } else {
                                                n1Var = new n1(null, null, null, null, null, null, null, null, 1023);
                                            }
                                            arrayList3.add(n1Var);
                                        }
                                    } else {
                                        arrayList3 = null;
                                    }
                                    arrayList2 = arrayList3;
                                }
                                CmsContentType type9 = cmsContentEr10.getType();
                                int i11 = type9 == null ? -1 : C0161a.f11989a[type9.ordinal()];
                                if (i11 == 9) {
                                    List<CmsContentEr> r15 = aVar.r(cmsContentEr10.getChildren());
                                    CmsContentEr cmsContentEr13 = r15 != null ? (CmsContentEr) zr.z.v(r15) : null;
                                    CmsContentType type10 = cmsContentEr10.getType();
                                    String key3 = type10 != null ? type10.getKey() : null;
                                    String gaCategory3 = cmsContentEr10.getGaCategory();
                                    String gaLabel3 = cmsContentEr10.getGaLabel();
                                    String str2 = (cmsContentEr13 == null || (title = cmsContentEr13.getTitle()) == null) ? "" : title;
                                    String str3 = (cmsContentEr13 == null || (description = cmsContentEr13.getDescription()) == null) ? "" : description;
                                    v0 k12 = aVar.k((cmsContentEr13 == null || (media = cmsContentEr13.getMedia()) == null) ? null : (CmsContentEr) zr.z.v(media), cmsContentEr8);
                                    String h12 = aVar.h(cmsContentEr10.getUrl());
                                    y.a aVar18 = y.Companion;
                                    CmsContentVariantType variant10 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                                    aVar18.getClass();
                                    y a18 = y.a.a(variant10);
                                    i.a aVar19 = fk.i.Companion;
                                    String alignment7 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                                    aVar19.getClass();
                                    iVar = new ek.i(gaCategory3, gaLabel3, str2, str3, "", k12, null, key3, h12, new r(a18, i.a.a(alignment7)), 448);
                                } else if (i11 != 29) {
                                    iVar2 = new ek.i(null, null, null, null, null, null, null, null, null, null, 4095);
                                    r92.add(iVar2);
                                } else {
                                    CmsContentType type11 = cmsContentEr10.getType();
                                    String key4 = type11 != null ? type11.getKey() : null;
                                    String gaCategory4 = cmsContentEr10.getGaCategory();
                                    String gaLabel4 = cmsContentEr10.getGaLabel();
                                    List<CmsContentEr> content = cmsContentEr10.getContent();
                                    String str4 = (content == null || (cmsContentEr6 = (CmsContentEr) zr.z.v(content)) == null || (title2 = cmsContentEr6.getTitle()) == null) ? "" : title2;
                                    List<CmsContentEr> content2 = cmsContentEr10.getContent();
                                    String str5 = (content2 == null || (cmsContentEr5 = (CmsContentEr) zr.z.v(content2)) == null || (description2 = cmsContentEr5.getDescription()) == null) ? "" : description2;
                                    List<CmsContentEr> content3 = cmsContentEr10.getContent();
                                    String str6 = (content3 == null || (cmsContentEr4 = (CmsContentEr) zr.z.v(content3)) == null || (caption = cmsContentEr4.getCaption()) == null) ? "" : caption;
                                    List<CmsContentEr> content4 = cmsContentEr10.getContent();
                                    v0 k13 = aVar.k((content4 == null || (cmsContentEr3 = (CmsContentEr) zr.z.v(content4)) == null || (media2 = cmsContentEr3.getMedia()) == null) ? null : (CmsContentEr) zr.z.v(media2), cmsContentEr8);
                                    y.a aVar20 = y.Companion;
                                    CmsContentVariantType variant11 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                                    aVar20.getClass();
                                    y a19 = y.a.a(variant11);
                                    i.a aVar21 = fk.i.Companion;
                                    String alignment8 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                                    aVar21.getClass();
                                    iVar = new ek.i(gaCategory4, gaLabel4, str4, str5, str6, k13, arrayList2, key4, "", new r(a19, i.a.a(alignment8)), 384);
                                }
                                iVar2 = iVar;
                                r92.add(iVar2);
                            }
                        } else {
                            r92 = b0.f39229a;
                        }
                        CmsContentType type12 = cmsContentEr9.getType();
                        String key5 = type12 != null ? type12.getKey() : null;
                        y.a aVar22 = y.Companion;
                        CmsContentVariantType variant12 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar22.getClass();
                        y a20 = y.a.a(variant12);
                        i.a aVar23 = fk.i.Companion;
                        String alignment9 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar23.getClass();
                        arrayList.add(new n(new k(r92, key5, new r(a20, i.a.a(alignment9)))));
                        break;
                    case 12:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type13 = cmsContentEr9.getType();
                        String key6 = type13 != null ? type13.getKey() : null;
                        ArrayList e13 = aVar.e(cmsContentEr9.getChildren());
                        String copyrightText = cmsContentEr9.getCopyrightText();
                        s.a aVar24 = s.Companion;
                        String copyrightTextColor = cmsContentEr9.getCopyrightTextColor();
                        aVar24.getClass();
                        s sVar = s.WHITE;
                        Integer valueOf = Integer.valueOf(Intrinsics.a(copyrightTextColor, sVar.getColor()) ? sVar.getColorRes() : s.BLACK.getColorRes());
                        String description5 = cmsContentEr9.getDescription();
                        String modelName = cmsContentEr9.getModelName();
                        c1.a aVar25 = c1.Companion;
                        String modelNameColor = cmsContentEr9.getModelNameColor();
                        aVar25.getClass();
                        c1 c1Var = c1.WHITE;
                        Integer valueOf2 = Integer.valueOf(Intrinsics.a(modelNameColor, c1Var.getColor()) ? c1Var.getColorRes() : c1.BLACK.getColorRes());
                        String priceLabel = cmsContentEr9.getPriceLabel();
                        s0.a aVar26 = s0.Companion;
                        String priceTextColor = cmsContentEr9.getPriceTextColor();
                        aVar26.getClass();
                        Integer valueOf3 = Integer.valueOf(s0.a.a(priceTextColor));
                        q0.a aVar27 = q0.Companion;
                        String textColor = cmsContentEr9.getTextColor();
                        aVar27.getClass();
                        q0 q0Var = q0.BLACK;
                        Integer valueOf4 = Integer.valueOf(Intrinsics.a(textColor, q0Var.getColor()) ? q0Var.getColorRes() : q0.WHITE.getColorRes());
                        String priceText = cmsContentEr9.getPriceText();
                        String title6 = cmsContentEr9.getTitle();
                        CmsContentVariantType variant13 = cmsContentEr9.getVariant();
                        List<u7.g> logoImage = cmsContentEr9.getLogoImage();
                        if (logoImage != null) {
                            List<u7.g> list4 = logoImage;
                            ArrayList arrayList6 = new ArrayList(q.i(list4));
                            for (u7.g gVar : list4) {
                                String a21 = lj.o0.a(gVar.b());
                                if (a21 == null) {
                                    a21 = "";
                                }
                                arrayList6.add(new p0(a21, gVar.a()));
                            }
                            arrayList4 = arrayList6;
                        } else {
                            arrayList4 = null;
                        }
                        r0.a aVar28 = r0.Companion;
                        String dualPriceOriginalTextColor = cmsContentEr9.getDualPriceOriginalTextColor();
                        aVar28.getClass();
                        r0 r0Var = r0.BLACK;
                        Integer valueOf5 = Integer.valueOf(Intrinsics.a(dualPriceOriginalTextColor, r0Var.getKey()) ? r0Var.getColorRes() : r0.WHITE.getColorRes());
                        u.a aVar29 = u.Companion;
                        String dualPriceOriginalAlignment = cmsContentEr9.getDualPriceOriginalAlignment();
                        aVar29.getClass();
                        u uVar2 = u.LEFT;
                        if (!Intrinsics.a(dualPriceOriginalAlignment, uVar2.getDualPriceOriginalAlignment())) {
                            u uVar3 = u.RIGHT;
                            if (Intrinsics.a(dualPriceOriginalAlignment, uVar3.getDualPriceOriginalAlignment())) {
                                uVar = uVar3;
                                String dualPriceOriginal = cmsContentEr9.getDualPriceOriginal();
                                String productName = cmsContentEr9.getProductName();
                                String str7 = productName != null ? "" : productName;
                                y.a aVar30 = y.Companion;
                                CmsContentVariantType variant14 = cmsContentEr8 == null ? cmsContentEr8.getVariant() : null;
                                aVar30.getClass();
                                y a22 = y.a.a(variant14);
                                i.a aVar31 = fk.i.Companion;
                                String alignment10 = cmsContentEr8 == null ? cmsContentEr8.getAlignment() : null;
                                aVar31.getClass();
                                arrayList.add(new n(new t0(key6, e13, copyrightText, valueOf, description5, modelName, valueOf2, priceLabel, valueOf3, valueOf4, priceText, title6, variant13, arrayList4, valueOf5, uVar, dualPriceOriginal, str7, new r(a22, i.a.a(alignment10)))));
                                break;
                            }
                        }
                        uVar = uVar2;
                        String dualPriceOriginal2 = cmsContentEr9.getDualPriceOriginal();
                        String productName2 = cmsContentEr9.getProductName();
                        if (productName2 != null) {
                        }
                        y.a aVar302 = y.Companion;
                        if (cmsContentEr8 == null) {
                        }
                        aVar302.getClass();
                        y a222 = y.a.a(variant14);
                        i.a aVar312 = fk.i.Companion;
                        if (cmsContentEr8 == null) {
                        }
                        aVar312.getClass();
                        arrayList.add(new n(new t0(key6, e13, copyrightText, valueOf, description5, modelName, valueOf2, priceLabel, valueOf3, valueOf4, priceText, title6, variant13, arrayList4, valueOf5, uVar, dualPriceOriginal2, str7, new r(a222, i.a.a(alignment10)))));
                    case 13:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type14 = cmsContentEr9.getType();
                        String key7 = type14 != null ? type14.getKey() : null;
                        ArrayList e14 = aVar.e(cmsContentEr9.getChildren());
                        Integer defaultIndex = cmsContentEr9.getDefaultIndex();
                        CmsContentVariantType variant15 = cmsContentEr9.getVariant();
                        y.a aVar32 = y.Companion;
                        CmsContentVariantType variant16 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar32.getClass();
                        y a23 = y.a.a(variant16);
                        i.a aVar33 = fk.i.Companion;
                        String alignment11 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar33.getClass();
                        arrayList.add(new n(new p1(key7, e14, defaultIndex, variant15, new r(a23, i.a.a(alignment11)))));
                        break;
                    case 14:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type15 = cmsContentEr9.getType();
                        String key8 = type15 != null ? type15.getKey() : null;
                        String gaCategory5 = cmsContentEr9.getGaCategory();
                        String gaLabel5 = cmsContentEr9.getGaLabel();
                        String label = cmsContentEr9.getLabel();
                        String target = cmsContentEr9.getTarget();
                        String url = cmsContentEr9.getUrl();
                        t n12 = aVar.n(cmsContentEr9);
                        y.a aVar34 = y.Companion;
                        CmsContentVariantType variant17 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar34.getClass();
                        y a24 = y.a.a(variant17);
                        i.a aVar35 = fk.i.Companion;
                        String alignment12 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar35.getClass();
                        arrayList.add(new n(new o1(key8, gaCategory5, gaLabel5, label, target, url, n12, new r(a24, i.a.a(alignment12)))));
                        break;
                    case 15:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type16 = cmsContentEr9.getType();
                        String key9 = type16 != null ? type16.getKey() : null;
                        Boolean swipeable = cmsContentEr9.getSwipeable();
                        boolean booleanValue = swipeable != null ? swipeable.booleanValue() : true;
                        ArrayList e15 = aVar.e(cmsContentEr9.getChildren());
                        y.a aVar36 = y.Companion;
                        CmsContentVariantType variant18 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar36.getClass();
                        y a25 = y.a.a(variant18);
                        i.a aVar37 = fk.i.Companion;
                        String alignment13 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar37.getClass();
                        arrayList.add(new n(new ek.e(key9, booleanValue, e15, new r(a25, i.a.a(alignment13)))));
                        break;
                    case 16:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type17 = cmsContentEr9.getType();
                        String key10 = type17 != null ? type17.getKey() : null;
                        String buttonText = cmsContentEr9.getButtonText();
                        String subCategoryId2 = cmsContentEr9.getSubCategoryId();
                        String modalTitle = cmsContentEr9.getModalTitle();
                        String title7 = cmsContentEr9.getTitle();
                        String gaCategory6 = cmsContentEr9.getGaCategory();
                        String gaLabel6 = cmsContentEr9.getGaLabel();
                        ArrayList f11 = aVar.f(cmsContentEr9.getMedia(), false);
                        ArrayList f12 = aVar.f(cmsContentEr9.getModalContents(), true);
                        ArrayList f13 = aVar.f(cmsContentEr9.getButtonContainer(), true);
                        y.a aVar38 = y.Companion;
                        CmsContentVariantType variant19 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar38.getClass();
                        y a26 = y.a.a(variant19);
                        i.a aVar39 = fk.i.Companion;
                        String alignment14 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar39.getClass();
                        arrayList.add(new n(new b1(key10, f13, buttonText, gaCategory6, gaLabel6, f11, f12, modalTitle, subCategoryId2, title7, new r(a26, i.a.a(alignment14)))));
                        break;
                    case 17:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type18 = cmsContentEr9.getType();
                        String key11 = type18 != null ? type18.getKey() : null;
                        String s11 = aVar.s(cmsContentEr9.getChildren());
                        Boolean disabled = cmsContentEr9.getDisabled();
                        Boolean ecRenewal = cmsContentEr9.getEcRenewal();
                        String gaCategory7 = cmsContentEr9.getGaCategory();
                        String gaLabel7 = cmsContentEr9.getGaLabel();
                        String href = cmsContentEr9.getHref();
                        Boolean isSmall = cmsContentEr9.isSmall();
                        String target2 = cmsContentEr9.getTarget();
                        f.a aVar40 = fk.f.Companion;
                        Boolean disabled2 = cmsContentEr9.getDisabled();
                        CmsContentVariantType variant20 = cmsContentEr9.getVariant();
                        Boolean isSmall2 = cmsContentEr9.isSmall();
                        aVar40.getClass();
                        fk.f a27 = f.a.a(disabled2, variant20, isSmall2);
                        e.a aVar41 = fk.e.Companion;
                        Boolean isSmall3 = cmsContentEr9.isSmall();
                        aVar41.getClass();
                        fk.e a28 = e.a.a(isSmall3);
                        t m4 = aVar.m(cmsContentEr9);
                        y.a aVar42 = y.Companion;
                        CmsContentVariantType variant21 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar42.getClass();
                        y a29 = y.a.a(variant21);
                        i.a aVar43 = fk.i.Companion;
                        String alignment15 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar43.getClass();
                        arrayList.add(new n(new ek.d(key11, s11, disabled, ecRenewal, gaCategory7, gaLabel7, href, isSmall, target2, a27, a28, m4, new r(a29, i.a.a(alignment15)))));
                        break;
                    case 18:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type19 = cmsContentEr9.getType();
                        String key12 = type19 != null ? type19.getKey() : null;
                        String gaCategory8 = cmsContentEr9.getGaCategory();
                        String gaLabel8 = cmsContentEr9.getGaLabel();
                        w0 q10 = aVar.q(cmsContentEr9.getBottomLeftContent(), false);
                        w0 q11 = aVar.q(cmsContentEr9.getBottomRightContent(), true);
                        w0 q12 = aVar.q(cmsContentEr9.getTopLeftContent(), false);
                        w0 q13 = aVar.q(cmsContentEr9.getTopRightContent(), true);
                        ArrayList e16 = aVar.e(cmsContentEr9.getChildren());
                        if (e16 == null || (oVar2 = (o) zr.z.v(e16)) == null) {
                            oVar2 = f1.f13061a;
                        }
                        o oVar4 = oVar2;
                        y.a aVar44 = y.Companion;
                        CmsContentVariantType variant22 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar44.getClass();
                        y a30 = y.a.a(variant22);
                        i.a aVar45 = fk.i.Companion;
                        String alignment16 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar45.getClass();
                        arrayList.add(new n(new x0(key12, q10, q11, oVar4, gaCategory8, gaLabel8, q12, q13, new r(a30, i.a.a(alignment16)))));
                        break;
                    case 19:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type20 = cmsContentEr9.getType();
                        String key13 = type20 != null ? type20.getKey() : null;
                        String a31 = lj.o0.a(cmsContentEr9.getSrc());
                        String str8 = a31 == null ? "" : a31;
                        String alt = cmsContentEr9.getAlt();
                        String str9 = alt == null ? "" : alt;
                        Integer height = cmsContentEr9.getHeight();
                        Integer width = cmsContentEr9.getWidth();
                        y.a aVar46 = y.Companion;
                        CmsContentVariantType variant23 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar46.getClass();
                        y a32 = y.a.a(variant23);
                        i.a aVar47 = fk.i.Companion;
                        String alignment17 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar47.getClass();
                        arrayList.add(new n(new ek.b0(key13, str8, str9, height, width, new r(a32, i.a.a(alignment17)))));
                        break;
                    case 20:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type21 = cmsContentEr9.getType();
                        String key14 = type21 != null ? type21.getKey() : null;
                        String buttonLabel = cmsContentEr9.getButtonLabel();
                        String modalTitle2 = cmsContentEr9.getModalTitle();
                        ArrayList f14 = aVar.f(cmsContentEr9.getModalContents(), true);
                        String gaCategory9 = cmsContentEr9.getGaCategory();
                        String gaLabel9 = cmsContentEr9.getGaLabel();
                        y.a aVar48 = y.Companion;
                        CmsContentVariantType variant24 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar48.getClass();
                        y a33 = y.a.a(variant24);
                        i.a aVar49 = fk.i.Companion;
                        String alignment18 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar49.getClass();
                        arrayList.add(new n(new ek.f(key14, buttonLabel, modalTitle2, f14, gaCategory9, gaLabel9, new r(a33, i.a.a(alignment18)))));
                        break;
                    case 21:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type22 = cmsContentEr9.getType();
                        String key15 = type22 != null ? type22.getKey() : null;
                        String gaCategory10 = cmsContentEr9.getGaCategory();
                        CmsContentVariantType variant25 = cmsContentEr9.getVariant();
                        CmsContentEr productIds = cmsContentEr9.getProductIds();
                        List<String> list5 = productIds != null ? productIds.getDefault() : null;
                        List<String> deprioritized = productIds != null ? productIds.getDeprioritized() : null;
                        List<String> prioritized = productIds != null ? productIds.getPrioritized() : null;
                        y.a aVar50 = y.Companion;
                        CmsContentVariantType variant26 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar50.getClass();
                        y a34 = y.a.a(variant26);
                        i.a aVar51 = fk.i.Companion;
                        String alignment19 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar51.getClass();
                        arrayList.add(new n(new g1(key15, gaCategory10, new h1(list5, deprioritized, prioritized, new r(a34, i.a.a(alignment19))), variant25, new r(y.a.a(cmsContentEr8 != null ? cmsContentEr8.getVariant() : null), i.a.a(cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null)))));
                        break;
                    case 22:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type23 = cmsContentEr9.getType();
                        String key16 = type23 != null ? type23.getKey() : null;
                        String a35 = lj.o0.a(cmsContentEr9.getVideoUrl());
                        String str10 = a35 == null ? "" : a35;
                        String a36 = lj.o0.a(cmsContentEr9.getPosterImage());
                        String str11 = a36 == null ? "" : a36;
                        String altText = cmsContentEr9.getAltText();
                        String str12 = altText == null ? "" : altText;
                        Boolean loop2 = cmsContentEr9.getLoop();
                        if (loop2 == null) {
                            String posterImage = cmsContentEr9.getPosterImage();
                            if (posterImage == null || posterImage.length() == 0) {
                                z12 = true;
                                c0.a aVar52 = w7.c0.Companion;
                                String aspectRatio = cmsContentEr9.getAspectRatio();
                                aVar52.getClass();
                                String a37 = c0.a.a(aspectRatio);
                                Integer height2 = cmsContentEr9.getHeight();
                                Integer width2 = cmsContentEr9.getWidth();
                                y.a aVar53 = y.Companion;
                                CmsContentVariantType variant27 = cmsContentEr8 == null ? cmsContentEr8.getVariant() : null;
                                aVar53.getClass();
                                y a38 = y.a.a(variant27);
                                i.a aVar54 = fk.i.Companion;
                                String alignment20 = cmsContentEr8 == null ? cmsContentEr8.getAlignment() : null;
                                aVar54.getClass();
                                arrayList.add(new n(new r1(key16, str10, str11, str12, z12, a37, height2, width2, new r(a38, i.a.a(alignment20)))));
                                break;
                            }
                        } else {
                            z14 = loop2.booleanValue();
                        }
                        z12 = z14;
                        c0.a aVar522 = w7.c0.Companion;
                        String aspectRatio2 = cmsContentEr9.getAspectRatio();
                        aVar522.getClass();
                        String a372 = c0.a.a(aspectRatio2);
                        Integer height22 = cmsContentEr9.getHeight();
                        Integer width22 = cmsContentEr9.getWidth();
                        y.a aVar532 = y.Companion;
                        if (cmsContentEr8 == null) {
                        }
                        aVar532.getClass();
                        y a382 = y.a.a(variant27);
                        i.a aVar542 = fk.i.Companion;
                        if (cmsContentEr8 == null) {
                        }
                        aVar542.getClass();
                        arrayList.add(new n(new r1(key16, str10, str11, str12, z12, a372, height22, width22, new r(a382, i.a.a(alignment20)))));
                        break;
                    case 23:
                        z11 = z13;
                        arrayList = arrayList5;
                        CmsContentType type24 = cmsContentEr9.getType();
                        String key17 = type24 != null ? type24.getKey() : null;
                        String s12 = aVar.s(cmsContentEr9.getChildren());
                        String color = cmsContentEr9.getColor();
                        String textAlign = cmsContentEr9.getTextAlign();
                        CmsContentVariantType variant28 = cmsContentEr9.getVariant();
                        y.a aVar55 = y.Companion;
                        CmsContentVariantType variant29 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar55.getClass();
                        y a39 = y.a.a(variant29);
                        i.a aVar56 = fk.i.Companion;
                        String alignment21 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar56.getClass();
                        arrayList.add(new n(new ek.g(key17, s12, color, textAlign, variant28, new r(a39, i.a.a(alignment21)))));
                        break;
                    case 24:
                        CmsContentType type25 = cmsContentEr9.getType();
                        String key18 = type25 != null ? type25.getKey() : null;
                        d.a aVar57 = fk.d.Companion;
                        String arrowVariant = cmsContentEr9.getArrowVariant();
                        aVar57.getClass();
                        fk.d a40 = d.a.a(arrowVariant);
                        Boolean autoplay = cmsContentEr9.getAutoplay();
                        Boolean ecRenewal2 = cmsContentEr9.getEcRenewal();
                        String gaCategory11 = cmsContentEr9.getGaCategory();
                        String gaLabel10 = cmsContentEr9.getGaLabel();
                        ArrayList e17 = aVar.e(cmsContentEr9.getChildren());
                        y.a aVar58 = y.Companion;
                        CmsContentVariantType variant30 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar58.getClass();
                        y a41 = y.a.a(variant30);
                        i.a aVar59 = fk.i.Companion;
                        String alignment22 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar59.getClass();
                        boolean z15 = z13;
                        z11 = z13;
                        arrayList = arrayList5;
                        arrayList.add(new n(new u0(key18, z15, a40, autoplay, ecRenewal2, gaCategory11, gaLabel10, e17, new r(a41, i.a.a(alignment22)))));
                        break;
                    case 25:
                        CmsContentType type26 = cmsContentEr9.getType();
                        String s13 = aVar.s(cmsContentEr9.getChildren());
                        b.a aVar60 = fk.b.Companion;
                        String color2 = cmsContentEr9.getColor();
                        aVar60.getClass();
                        Integer valueOf6 = Integer.valueOf(b.a.a(color2));
                        a.C0187a c0187a = fk.a.Companion;
                        String textAlign2 = cmsContentEr9.getTextAlign();
                        c0187a.getClass();
                        fk.a a42 = a.C0187a.a(textAlign2);
                        c.a aVar61 = fk.c.Companion;
                        CmsContentVariantType variant31 = cmsContentEr9.getVariant();
                        aVar61.getClass();
                        fk.c a43 = c.a.a(variant31);
                        y.a aVar62 = y.Companion;
                        CmsContentVariantType variant32 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar62.getClass();
                        y a44 = y.a.a(variant32);
                        i.a aVar63 = fk.i.Companion;
                        String alignment23 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar63.getClass();
                        arrayList5.add(new n(new ek.b(type26, s13, valueOf6, a42, a43, new r(a44, i.a.a(alignment23)))));
                        z11 = z13;
                        arrayList = arrayList5;
                        break;
                    case 26:
                    case 27:
                        CmsContentType type27 = cmsContentEr9.getType();
                        String s14 = aVar.s(cmsContentEr9.getChildren());
                        j.a aVar64 = fk.j.Companion;
                        String color3 = cmsContentEr9.getColor();
                        aVar64.getClass();
                        Integer valueOf7 = Integer.valueOf(j.a.a(color3));
                        i.a aVar65 = fk.i.Companion;
                        String textAlign3 = cmsContentEr9.getTextAlign();
                        aVar65.getClass();
                        fk.i a45 = i.a.a(textAlign3);
                        y.a aVar66 = y.Companion;
                        CmsContentVariantType variant33 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar66.getClass();
                        arrayList5.add(new n(new q1(type27, s14, valueOf7, a45, new r(y.a.a(variant33), i.a.a(cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null)))));
                        z11 = z13;
                        arrayList = arrayList5;
                        break;
                    case 28:
                        CmsContentType type28 = cmsContentEr9.getType();
                        String label2 = cmsContentEr9.getLabel();
                        Boolean expanded = cmsContentEr9.getExpanded();
                        String gaCategory12 = cmsContentEr9.getGaCategory();
                        String gaLabel11 = cmsContentEr9.getGaLabel();
                        ArrayList e18 = aVar.e(cmsContentEr9.getChildren());
                        y.a aVar67 = y.Companion;
                        CmsContentVariantType variant34 = cmsContentEr8 != null ? cmsContentEr8.getVariant() : null;
                        aVar67.getClass();
                        y a46 = y.a.a(variant34);
                        i.a aVar68 = fk.i.Companion;
                        String alignment24 = cmsContentEr8 != null ? cmsContentEr8.getAlignment() : null;
                        aVar68.getClass();
                        arrayList5.add(new n(new ek.a(type28, label2, expanded, e18, gaCategory12, gaLabel11, new r(a46, i.a.a(alignment24)))));
                        z11 = z13;
                        arrayList = arrayList5;
                        break;
                    default:
                        z11 = z13;
                        arrayList = arrayList5;
                        break;
                }
                arrayList5 = arrayList;
                z13 = z11;
            }
        }
        return arrayList5;
    }

    @Override // w7.x
    @NotNull
    public final List<l> b(@NotNull List<? extends CmsResultEr> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends CmsResultEr> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((CmsResultEr) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        CmsResultEr entity = (CmsResultEr) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return zr.o.b(a(entity));
    }

    public final String d(String str) {
        StringBuilder m4;
        if (kotlin.text.n.p(str, "/")) {
            m4 = a0.a.o(i());
        } else {
            m4 = p.m(i(), "/");
        }
        m4.append(str);
        return m4.toString();
    }

    public final ArrayList e(m mVar) {
        List<CmsContentEr> r10;
        if (mVar != null && (r10 = r(mVar)) != null && (!r10.isEmpty())) {
            return f(r10, true);
        }
        return null;
    }

    public final ArrayList f(List list, boolean z10) {
        ArrayList arrayList = null;
        if (list != null && (!list.isEmpty())) {
            ArrayList o10 = o(this, list, null, z10, 2);
            arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(q.i(o10));
            Iterator it = o10.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(arrayList.add(((n) it.next()).f13133a)));
            }
        }
        return arrayList;
    }

    public final String h(String str) {
        String str2;
        boolean z10;
        boolean a10;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        boolean z11 = true;
        if (str2.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str = "";
        } else {
            if (Intrinsics.a(str2, "/")) {
                a10 = true;
            } else {
                a10 = Intrinsics.a(str2, i());
            }
            if (!a10) {
                z11 = Intrinsics.a(str2, i() + "/");
            }
            if (z11) {
                str = d("/app/home");
            } else if (!kotlin.text.n.p(str2, (String) this.f11985c.getValue())) {
                str = d(str2);
            }
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String i() {
        return ((String) this.f11986d.getValue()) + "/" + ((String) this.f11987e.getValue()) + "/" + ((String) this.f11988f.getValue());
    }

    @Override // w7.x
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final l a(@NotNull CmsResultEr entity) {
        int i10;
        CmsBodyEr cmsBodyEr;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<CmsBodyEr> body = entity.getBody();
        if (body != null) {
            Iterator<T> it = body.iterator();
            if (it.hasNext()) {
                CmsContentType type = ((CmsBodyEr) it.next()).getType();
                if (type == null) {
                    i10 = -1;
                } else {
                    i10 = C0161a.f11989a[type.ordinal()];
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        return d1.f13047a;
                    }
                    HashMap hashMap = new HashMap();
                    List<CmsBodyEr> body2 = entity.getBody();
                    if (body2 != null) {
                        List<CmsBodyEr> list = body2;
                        ArrayList arrayList = new ArrayList(q.i(list));
                        for (CmsBodyEr cmsBodyEr2 : list) {
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put(0, new ek.p(o(this, cmsBodyEr2.getWomen(), null, false, 6)));
                            hashMap2.put(1, new ek.p(o(this, cmsBodyEr2.getMen(), null, false, 6)));
                            hashMap2.put(2, new ek.p(o(this, cmsBodyEr2.getKids(), null, false, 6)));
                            hashMap2.put(3, new ek.p(o(this, cmsBodyEr2.getBaby(), null, false, 6)));
                            arrayList.add(hashMap2);
                        }
                        hashMap = (HashMap) zr.z.v(arrayList);
                        if (hashMap == null) {
                            hashMap = new HashMap();
                        }
                    }
                    return new ek.m(hashMap);
                }
                List<CmsBodyEr> body3 = entity.getBody();
                if (body3 != null && (cmsBodyEr = (CmsBodyEr) zr.z.v(body3)) != null) {
                    String categoryId = cmsBodyEr.getCategoryId();
                    String gaCategory = cmsBodyEr.getGaCategory();
                    ArrayList o10 = o(this, cmsBodyEr.getTopArea(), null, false, 6);
                    ArrayList o11 = o(this, cmsBodyEr.getLineupArea(), null, false, 6);
                    ArrayList o12 = o(this, cmsBodyEr.getContentsArea(), null, false, 6);
                    List<CategoryPathEr> categoryPath = entity.getCategoryPath();
                    ArrayList arrayList2 = new ArrayList();
                    if (categoryPath != null) {
                        for (CategoryPathEr categoryPathEr : categoryPath) {
                            arrayList2.add(new ek.j(categoryPathEr.getId(), categoryPathEr.getName(), categoryPathEr.getLocale()));
                        }
                    }
                    return new ek.q(categoryId, gaCategory, o10, o11, o12, arrayList2);
                }
                return d1.f13047a;
            }
        }
        return d1.f13047a;
    }

    public final v0 k(CmsContentEr cmsContentEr, CmsContentEr cmsContentEr2) {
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
            y.a aVar = y.Companion;
            if (cmsContentEr2 != null) {
                cmsContentVariantType = cmsContentEr2.getVariant();
            } else {
                cmsContentVariantType = null;
            }
            aVar.getClass();
            y a13 = y.a.a(cmsContentVariantType);
            i.a aVar2 = fk.i.Companion;
            if (cmsContentEr2 != null) {
                str5 = cmsContentEr2.getAlignment();
            }
            aVar2.getClass();
            return new v0(alt, height, str, str2, width, str3, str4, altText, aspectRatio, loop, progressBar, variant, new r(a13, i.a.a(str5)));
        }
        return new v0(0);
    }

    public final t l(String str, String str2, String str3, String str4) {
        if (str != null) {
            if (str2 == null) {
                str2 = "";
            }
            return new ek.c(new t.a(str2, h(str), str3, str4, 94));
        }
        return new e1();
    }

    public final t m(CmsContentEr cmsContentEr) {
        if (lj.o0.f(cmsContentEr.getHref())) {
            return new ek.c(new t.a(null, h(cmsContentEr.getHref()), cmsContentEr.getGaCategory(), cmsContentEr.getGaLabel(), 95));
        }
        return new e1();
    }

    public final t n(CmsContentEr cmsContentEr) {
        if (lj.o0.f(cmsContentEr.getUrl())) {
            return new ek.c(new t.a(null, h(cmsContentEr.getUrl()), cmsContentEr.getGaCategory(), cmsContentEr.getGaLabel(), 95));
        }
        return new e1();
    }

    public final o0 p(CmsContentEr cmsContentEr, CmsContentEr cmsContentEr2) {
        String str;
        a0 a0Var;
        String str2;
        String str3;
        CmsContentVariantType cmsContentVariantType;
        String s10 = s(cmsContentEr.getChildren());
        if (s10 == null) {
            str = "";
        } else {
            str = s10;
        }
        a0.a aVar = a0.Companion;
        String icon = cmsContentEr.getIcon();
        aVar.getClass();
        if (Intrinsics.a(icon, "store")) {
            a0Var = a0.STORE;
        } else {
            a0Var = a0.NIL;
        }
        a0 a0Var2 = a0Var;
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
        t m4 = m(cmsContentEr);
        y.a aVar2 = y.Companion;
        if (cmsContentEr2 != null) {
            cmsContentVariantType = cmsContentEr2.getVariant();
        } else {
            cmsContentVariantType = null;
        }
        aVar2.getClass();
        y a10 = y.a.a(cmsContentVariantType);
        i.a aVar3 = fk.i.Companion;
        if (cmsContentEr2 != null) {
            str4 = cmsContentEr2.getAlignment();
        }
        aVar3.getClass();
        return new o0(str, a0Var2, iconPosition, str2, str3, s11, target, new r(a10, i.a.a(str4)), m4);
    }

    public final w0 q(List<CmsContentEr> list, boolean z10) {
        o oVar;
        ArrayList f10 = f(list, true);
        if (f10 != null) {
            oVar = (o) zr.z.v(f10);
        } else {
            oVar = null;
        }
        if (oVar == null) {
            oVar = f1.f13061a;
        }
        return new w0(oVar, z10);
    }

    public final List<CmsContentEr> r(m mVar) {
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

    public final String s(m mVar) {
        try {
            return (String) new jh.h().e(mVar, String.class);
        } catch (JsonSyntaxException unused) {
            vt.a.f33658a.b("JsonSyntaxException: transformToString", new Object[0]);
            return null;
        }
    }
}
