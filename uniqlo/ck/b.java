package ck;

import androidx.datastore.preferences.protobuf.m;
import com.fastretailing.data.cms.entity.CmsContent;
import com.fastretailing.data.cms.entity.CmsDestination;
import com.fastretailing.data.cms.entity.CmsItem;
import com.fastretailing.data.cms.entity.CmsLayout;
import com.fastretailing.data.cms.entity.CmsLayoutType;
import com.fastretailing.data.cms.entity.CmsResultV2;
import com.fastretailing.data.cms.entity.CmsSection;
import com.fastretailing.data.cms.entity.CmsV2;
import com.fastretailing.data.cms.entity.FloatingTicker;
import com.fastretailing.data.cms.entity.GenderSections;
import com.fastretailing.data.cms.entity.ImageVideoLayout;
import com.fastretailing.data.cms.entity.ProductIdPriceGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import sk.a0;
import sk.a1;
import sk.a2;
import sk.b2;
import sk.c;
import sk.c1;
import sk.c2;
import sk.d;
import sk.d0;
import sk.d1;
import sk.d2;
import sk.e0;
import sk.f;
import sk.f0;
import sk.g;
import sk.g0;
import sk.g1;
import sk.h0;
import sk.h2;
import sk.i0;
import sk.j0;
import sk.k0;
import sk.k1;
import sk.l;
import sk.l0;
import sk.l1;
import sk.m;
import sk.m0;
import sk.n;
import sk.n0;
import sk.n1;
import sk.o1;
import sk.q;
import sk.q1;
import sk.r1;
import sk.s0;
import sk.t1;
import sk.u;
import sk.u0;
import sk.v;
import sk.v0;
import sk.w;
import sk.w0;
import sk.w1;
import sk.x0;
import sk.x1;
import sk.y0;
import w7.x;
import yk.b;
import zr.b0;
import zr.o;
import zr.p;
import zr.q;
import zr.z;

/* compiled from: CmsMapperNormal.kt */
/* loaded from: classes2.dex */
public final class b implements x<w, CmsV2> {

    /* compiled from: CmsMapperNormal.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7455a;

        static {
            int[] iArr = new int[CmsLayoutType.values().length];
            try {
                iArr[CmsLayoutType.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CmsLayoutType.IMAGE_PLUS_TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CmsLayoutType.MEDIA_BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CmsLayoutType.LINK_TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CmsLayoutType.CATEGORY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CmsLayoutType.LINK_IMAGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CmsLayoutType.BANNER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CmsLayoutType.LINK_LIST.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CmsLayoutType.PRODUCT_COLLECTION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CmsLayoutType.MEDIA_CAROUSEL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CmsLayoutType.MEDIA_CAROUSEL_FOR_IMAGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CmsLayoutType.TEXT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[CmsLayoutType.IMAGE_WITH_OVERLAY_TEXT_GRID.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[CmsLayoutType.LINK_BUTTON.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[CmsLayoutType.RECOMMENDATION.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f7455a = iArr;
        }
    }

    public static sk.x d(CmsItem cmsItem, int i10, int i11) {
        String str;
        boolean z10;
        Boolean uppercase;
        CmsLayout layout = cmsItem.getLayout();
        if (layout != null) {
            str = layout.getLabel();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        String str2 = str;
        CmsLayout layout2 = cmsItem.getLayout();
        if (layout2 != null && (uppercase = layout2.getUppercase()) != null) {
            z10 = uppercase.booleanValue();
        } else {
            z10 = false;
        }
        return new sk.x(new j0(str2, null, null, null, null, z10), g(cmsItem.getDestination()), i10, i11);
    }

    public static sk.x e(CmsItem cmsItem, int i10, int i11) {
        String str;
        String str2;
        String str3;
        boolean z10;
        Boolean uppercase;
        CmsLayout layout = cmsItem.getLayout();
        if (layout == null || (str = layout.getTitle()) == null) {
            str = "";
        }
        String str4 = str;
        c2.a aVar = c2.Companion;
        CmsLayout layout2 = cmsItem.getLayout();
        String str5 = null;
        if (layout2 != null) {
            str2 = layout2.getTitleColor();
        } else {
            str2 = null;
        }
        aVar.getClass();
        Integer valueOf = Integer.valueOf(c2.a.a(str2));
        u.a aVar2 = u.Companion;
        CmsLayout layout3 = cmsItem.getLayout();
        if (layout3 != null) {
            str3 = layout3.getHeaderType();
        } else {
            str3 = null;
        }
        aVar2.getClass();
        u a10 = u.a.a(str3);
        c.a aVar3 = sk.c.Companion;
        CmsLayout layout4 = cmsItem.getLayout();
        if (layout4 != null) {
            str5 = layout4.getAlignment();
        }
        aVar3.getClass();
        sk.c a11 = c.a.a(str5);
        CmsLayout layout5 = cmsItem.getLayout();
        if (layout5 != null && (uppercase = layout5.getUppercase()) != null) {
            z10 = uppercase.booleanValue();
        } else {
            z10 = false;
        }
        return new sk.x(new d2(str4, "", valueOf, a10, a11, l0.NO_MARGIN, z10), new k1(), i10, i11);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:155:0x02f4. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v29, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v31, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v34, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v39, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v16, types: [sk.u0] */
    /* JADX WARN: Type inference failed for: r7v5, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.ArrayList] */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w f(@NotNull CmsV2 entity) {
        String str;
        int i10;
        int i11;
        List<GenderSections> list;
        List<CmsContent> list2;
        int i12;
        ?? r72;
        String str2;
        int i13;
        Iterator it;
        Iterator it2;
        Iterator it3;
        ?? arrayList;
        String str3;
        Iterator it4;
        String str4;
        float ratio;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        boolean z10;
        String str13;
        String str14;
        String dualPriceOriginal;
        String description;
        String title;
        String imageUrl;
        String str15;
        Boolean bool;
        String title2;
        Integer num;
        String targetKey;
        boolean z11;
        List<ProductIdPriceGroup> list3;
        String str16;
        Boolean favoriteButtonHidden;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        boolean z12;
        sk.x xVar;
        Boolean disable;
        String str24;
        Iterator it5;
        Iterator it6;
        Iterator it7;
        Boolean bool2;
        String str25;
        Boolean bool3;
        m t1Var;
        String str26;
        Boolean bool4;
        Boolean bool5;
        Boolean bool6;
        Boolean bool7;
        Boolean bool8;
        String str27;
        Boolean bool9;
        Boolean bool10;
        Boolean bool11;
        GenderSections sectionTop;
        int i14;
        s0 s0Var;
        int i15;
        String str28;
        Iterator it8;
        CmsSection cmsSection;
        v0 v0Var;
        int i16;
        Iterator it9;
        String str29;
        Iterator it10;
        sk.x e10;
        String str30;
        String str31;
        float ratio2;
        String str32;
        String str33;
        String str34;
        String str35;
        String str36;
        String str37;
        String str38;
        String str39;
        boolean z13;
        String description2;
        String title3;
        String imageUrl2;
        Intrinsics.checkNotNullParameter(entity, "entity");
        HashMap hashMap = new HashMap();
        CmsResultV2 result = entity.getResult();
        int i17 = 1;
        String str40 = "";
        if (result == null || (sectionTop = result.getSectionTop()) == null) {
            str = "";
            i10 = -1;
            i11 = 0;
        } else {
            ArrayList arrayList2 = new ArrayList();
            List<CmsContent> cmsSections = sectionTop.getCmsSections();
            if (cmsSections == null) {
                cmsSections = b0.f39229a;
            }
            List<CmsContent> list4 = cmsSections;
            ArrayList arrayList3 = new ArrayList(q.i(list4));
            Iterator it11 = list4.iterator();
            int i18 = 0;
            i11 = 0;
            while (it11.hasNext()) {
                CmsContent cmsContent = (CmsContent) it11.next();
                List<CmsSection> content = cmsContent.getContent();
                if (content == null) {
                    content = b0.f39229a;
                }
                ArrayList arrayList4 = new ArrayList();
                for (CmsSection cmsSection2 : content) {
                    i18++;
                    i11++;
                    CmsLayoutType layoutType = cmsSection2.getLayoutType();
                    if (layoutType == null) {
                        i15 = -1;
                    } else {
                        i15 = a.f7455a[layoutType.ordinal()];
                    }
                    if (i15 != i17 && i15 != 2) {
                        if (i15 != 3) {
                            if (i15 != 4) {
                                str28 = str40;
                                it8 = it11;
                                v0Var = null;
                                if (v0Var == null) {
                                    arrayList4.add(v0Var);
                                }
                                str40 = str28;
                                it11 = it8;
                                i17 = 1;
                            }
                        } else {
                            v0Var = h(cmsSection2);
                            str28 = str40;
                            it8 = it11;
                            if (v0Var == null) {
                            }
                            str40 = str28;
                            it11 = it8;
                            i17 = 1;
                        }
                    }
                    List<CmsItem> items = cmsSection2.getItems();
                    if (items != null) {
                        Iterator it12 = items.iterator();
                        int i19 = 0;
                        while (it12.hasNext()) {
                            CmsItem cmsItem = (CmsItem) it12.next();
                            CmsLayoutType layoutType2 = cmsSection2.getLayoutType();
                            if (layoutType2 == null) {
                                it9 = it12;
                                i16 = -1;
                            } else {
                                i16 = a.f7455a[layoutType2.ordinal()];
                                it9 = it12;
                            }
                            if (i16 != 1) {
                                if (i16 != 2) {
                                    e10 = d(cmsItem, i18, i11);
                                    str29 = str40;
                                    it10 = it11;
                                } else {
                                    int i20 = i19 + 1;
                                    CmsLayout layout = cmsItem.getLayout();
                                    if (layout != null && (imageUrl2 = layout.getImageUrl()) != null) {
                                        str30 = imageUrl2;
                                    } else {
                                        str30 = str40;
                                    }
                                    d0.a aVar = d0.Companion;
                                    CmsLayout layout2 = cmsItem.getLayout();
                                    if (layout2 != null) {
                                        str29 = str40;
                                        str31 = layout2.getImageSize();
                                    } else {
                                        str29 = str40;
                                        str31 = null;
                                    }
                                    aVar.getClass();
                                    d0 d0Var = d0.SMALL;
                                    it10 = it11;
                                    if (Intrinsics.a(str31, d0Var.getKey())) {
                                        ratio2 = d0Var.getRatio();
                                    } else {
                                        ratio2 = d0.LARGE.getRatio();
                                    }
                                    float f10 = ratio2;
                                    CmsLayout layout3 = cmsItem.getLayout();
                                    if (layout3 != null && (title3 = layout3.getTitle()) != null) {
                                        str32 = title3;
                                    } else {
                                        str32 = str29;
                                    }
                                    CmsLayout layout4 = cmsItem.getLayout();
                                    if (layout4 != null && (description2 = layout4.getDescription()) != null) {
                                        str33 = description2;
                                    } else {
                                        str33 = str29;
                                    }
                                    CmsLayout layout5 = cmsItem.getLayout();
                                    if (layout5 != null) {
                                        str34 = layout5.getPrice();
                                    } else {
                                        str34 = null;
                                    }
                                    if (str34 == null) {
                                        str35 = str29;
                                    } else {
                                        str35 = str34;
                                    }
                                    n1.a aVar2 = n1.Companion;
                                    CmsLayout layout6 = cmsItem.getLayout();
                                    if (layout6 != null) {
                                        str36 = layout6.getPriceColor();
                                    } else {
                                        str36 = null;
                                    }
                                    if (str36 == null) {
                                        str36 = str29;
                                    }
                                    aVar2.getClass();
                                    Integer valueOf = Integer.valueOf(n1.a.a(str36));
                                    CmsLayout layout7 = cmsItem.getLayout();
                                    if (layout7 != null) {
                                        str37 = layout7.getFlagName();
                                    } else {
                                        str37 = null;
                                    }
                                    if (str37 == null) {
                                        str38 = str29;
                                    } else {
                                        str38 = str37;
                                    }
                                    q.a aVar3 = sk.q.Companion;
                                    CmsLayout layout8 = cmsItem.getLayout();
                                    if (layout8 != null) {
                                        str39 = layout8.getFlagColor();
                                    } else {
                                        str39 = null;
                                    }
                                    if (str39 == null) {
                                        str39 = str29;
                                    }
                                    aVar3.getClass();
                                    Integer valueOf2 = Integer.valueOf(q.a.a(str39));
                                    List<CmsItem> items2 = cmsSection2.getItems();
                                    if (items2 != null && i19 == items2.size() - 1) {
                                        z13 = true;
                                        e10 = new sk.x(new sk.b0(str30, f10, str32, str33, str35, valueOf, str38, valueOf2, !z13), g(cmsItem.getDestination()), i18, i11);
                                        i19 = i20;
                                    }
                                    z13 = false;
                                    e10 = new sk.x(new sk.b0(str30, f10, str32, str33, str35, valueOf, str38, valueOf2, !z13), g(cmsItem.getDestination()), i18, i11);
                                    i19 = i20;
                                }
                            } else {
                                str29 = str40;
                                it10 = it11;
                                e10 = e(cmsItem, i18, i11);
                            }
                            arrayList2.add(e10);
                            it12 = it9;
                            str40 = str29;
                            it11 = it10;
                        }
                        str28 = str40;
                        it8 = it11;
                        Unit unit = Unit.f21786a;
                    } else {
                        str28 = str40;
                        it8 = it11;
                    }
                    List<CmsSection> content2 = cmsContent.getContent();
                    if (content2 != null) {
                        cmsSection = (CmsSection) z.A(content2);
                    } else {
                        cmsSection = null;
                    }
                    if (Intrinsics.a(cmsSection2, cmsSection)) {
                        v0Var = new v0(arrayList2);
                        if (v0Var == null) {
                        }
                        str40 = str28;
                        it11 = it8;
                        i17 = 1;
                    }
                    v0Var = null;
                    if (v0Var == null) {
                    }
                    str40 = str28;
                    it11 = it8;
                    i17 = 1;
                }
                arrayList3.add(arrayList4);
                i17 = 1;
            }
            str = str40;
            FloatingTicker floatingTicker = sectionTop.getFloatingTicker();
            if (floatingTicker != null) {
                s0Var = new s0(floatingTicker.getEnableClose(), floatingTicker.getMessage(), floatingTicker.getLinkUrl(), floatingTicker.getGaCategory(), floatingTicker.getGaLabel());
                i14 = 0;
            } else {
                i14 = 0;
                s0Var = null;
            }
            hashMap.put(Integer.valueOf(i14), new v(o.b(new sk.x(new w0(z.q(zr.q.j(arrayList3)), s0Var), b0.f39229a, i18, i18))));
            i10 = 0;
        }
        CmsResultV2 result2 = entity.getResult();
        if (result2 != null) {
            list = result2.getSectionsByGenre();
        } else {
            list = null;
        }
        if (list == null) {
            list = b0.f39229a;
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it13 = list.iterator();
        while (it13.hasNext()) {
            i10++;
            List<CmsContent> cmsSections2 = ((GenderSections) it13.next()).getCmsSections();
            if (cmsSections2 == null) {
                cmsSections2 = b0.f39229a;
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it14 = cmsSections2.iterator();
            int i21 = 0;
            int i22 = 0;
            while (it14.hasNext()) {
                i21++;
                List<CmsSection> content3 = ((CmsContent) it14.next()).getContent();
                if (content3 == null) {
                    content3 = b0.f39229a;
                }
                ArrayList arrayList7 = new ArrayList();
                Iterator it15 = content3.iterator();
                while (it15.hasNext()) {
                    CmsSection cmsSection3 = (CmsSection) it15.next();
                    i22++;
                    CmsLayoutType layoutType3 = cmsSection3.getLayoutType();
                    if (layoutType3 == null) {
                        i13 = -1;
                    } else {
                        i13 = a.f7455a[layoutType3.ordinal()];
                    }
                    switch (i13) {
                        case 1:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            List<CmsItem> items3 = cmsSection3.getItems();
                            if (items3 == null) {
                                items3 = b0.f39229a;
                            }
                            List<CmsItem> list5 = items3;
                            arrayList = new ArrayList(zr.q.i(list5));
                            Iterator it16 = list5.iterator();
                            while (it16.hasNext()) {
                                arrayList.add(e((CmsItem) it16.next(), i22, i11));
                            }
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                        case 2:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            List<CmsItem> items4 = cmsSection3.getItems();
                            if (items4 == null) {
                                items4 = b0.f39229a;
                            }
                            List<CmsItem> list6 = items4;
                            arrayList = new ArrayList(zr.q.i(list6));
                            Iterator it17 = list6.iterator();
                            int i23 = 0;
                            while (it17.hasNext()) {
                                Object next = it17.next();
                                int i24 = i23 + 1;
                                if (i23 >= 0) {
                                    CmsItem cmsItem2 = (CmsItem) next;
                                    i22 += i23;
                                    CmsLayout layout9 = cmsItem2.getLayout();
                                    if (layout9 != null && (imageUrl = layout9.getImageUrl()) != null) {
                                        str3 = imageUrl;
                                    } else {
                                        str3 = str;
                                    }
                                    d0.a aVar4 = d0.Companion;
                                    CmsLayout layout10 = cmsItem2.getLayout();
                                    if (layout10 != null) {
                                        String imageSize = layout10.getImageSize();
                                        it4 = it17;
                                        str4 = imageSize;
                                    } else {
                                        it4 = it17;
                                        str4 = null;
                                    }
                                    aVar4.getClass();
                                    d0 d0Var2 = d0.SMALL;
                                    if (Intrinsics.a(str4, d0Var2.getKey())) {
                                        ratio = d0Var2.getRatio();
                                    } else {
                                        ratio = d0.LARGE.getRatio();
                                    }
                                    float f11 = ratio;
                                    CmsLayout layout11 = cmsItem2.getLayout();
                                    if (layout11 != null && (title = layout11.getTitle()) != null) {
                                        str5 = title;
                                    } else {
                                        str5 = str;
                                    }
                                    CmsLayout layout12 = cmsItem2.getLayout();
                                    if (layout12 != null && (description = layout12.getDescription()) != null) {
                                        str6 = description;
                                    } else {
                                        str6 = str;
                                    }
                                    CmsLayout layout13 = cmsItem2.getLayout();
                                    if (layout13 != null) {
                                        str7 = layout13.getPrice();
                                    } else {
                                        str7 = null;
                                    }
                                    if (str7 == null) {
                                        str8 = str;
                                    } else {
                                        str8 = str7;
                                    }
                                    n1.a aVar5 = n1.Companion;
                                    CmsLayout layout14 = cmsItem2.getLayout();
                                    if (layout14 != null) {
                                        str9 = layout14.getPriceColor();
                                    } else {
                                        str9 = null;
                                    }
                                    if (str9 == null) {
                                        str9 = str;
                                    }
                                    aVar5.getClass();
                                    Integer valueOf3 = Integer.valueOf(n1.a.a(str9));
                                    CmsLayout layout15 = cmsItem2.getLayout();
                                    if (layout15 != null) {
                                        str10 = layout15.getFlagName();
                                    } else {
                                        str10 = null;
                                    }
                                    if (str10 == null) {
                                        str11 = str;
                                    } else {
                                        str11 = str10;
                                    }
                                    q.a aVar6 = sk.q.Companion;
                                    CmsLayout layout16 = cmsItem2.getLayout();
                                    if (layout16 != null) {
                                        str12 = layout16.getFlagColor();
                                    } else {
                                        str12 = null;
                                    }
                                    if (str12 == null) {
                                        str12 = str;
                                    }
                                    aVar6.getClass();
                                    Integer valueOf4 = Integer.valueOf(q.a.a(str12));
                                    if (cmsSection3.getItems() != null && i23 == r2.size() - 1) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    boolean z14 = !z10;
                                    CmsLayout layout17 = cmsItem2.getLayout();
                                    if (layout17 != null && (dualPriceOriginal = layout17.getDualPriceOriginal()) != null) {
                                        str13 = dualPriceOriginal;
                                    } else {
                                        str13 = str;
                                    }
                                    CmsLayout layout18 = cmsItem2.getLayout();
                                    if (layout18 != null) {
                                        str14 = layout18.getDualPriceOriginalTextColor();
                                    } else {
                                        str14 = null;
                                    }
                                    if (str14 == null) {
                                        str14 = str;
                                    }
                                    arrayList.add(new sk.x(new a0(str3, f11, str5, str6, str8, valueOf3, str11, valueOf4, z14, str13, Integer.valueOf(n1.a.a(str14))), g(cmsItem2.getDestination()), i22, i21));
                                    it17 = it4;
                                    i23 = i24;
                                } else {
                                    p.h();
                                    throw null;
                                }
                            }
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                            break;
                        case 3:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            arrayList = o.b(new sk.x(h(cmsSection3), b0.f39229a, i22, i22));
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                        case 4:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            List<CmsItem> items5 = cmsSection3.getItems();
                            if (items5 == null) {
                                items5 = b0.f39229a;
                            }
                            List<CmsItem> list7 = items5;
                            arrayList = new ArrayList(zr.q.i(list7));
                            Iterator it18 = list7.iterator();
                            while (it18.hasNext()) {
                                arrayList.add(d((CmsItem) it18.next(), i22, i21));
                            }
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                        case 5:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            arrayList = o.b(new sk.x(new g(null, null), new k1(), i22, i21));
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                        case 6:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            List<CmsItem> items6 = cmsSection3.getItems();
                            if (items6 == null) {
                                items6 = b0.f39229a;
                            }
                            List<CmsItem> list8 = items6;
                            arrayList = new ArrayList(zr.q.i(list8));
                            for (CmsItem cmsItem3 : list8) {
                                arrayList.add(new sk.x(new a1(o.b(j(cmsItem3)), true), g(cmsItem3.getDestination()), i22, i21));
                            }
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                        case 7:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            List<CmsItem> items7 = cmsSection3.getItems();
                            if (items7 == null) {
                                items7 = b0.f39229a;
                            }
                            List<CmsItem> list9 = items7;
                            arrayList = new ArrayList(zr.q.i(list9));
                            for (CmsItem cmsItem4 : list9) {
                                CmsLayout layout19 = cmsItem4.getLayout();
                                if (layout19 == null || (str15 = layout19.getImageUrl()) == null) {
                                    str15 = str;
                                }
                                arrayList.add(new sk.x(new d1(str15), g(cmsItem4.getDestination()), i22, i21));
                            }
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                            break;
                        case 8:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            List<CmsItem> items8 = cmsSection3.getItems();
                            if (items8 == null) {
                                items8 = b0.f39229a;
                            }
                            ArrayList arrayList10 = new ArrayList();
                            for (CmsItem cmsItem5 : items8) {
                                CmsLayout layout20 = cmsItem5.getLayout();
                                if (layout20 != null && (title2 = layout20.getTitle()) != null) {
                                    CmsLayout layout21 = cmsItem5.getLayout();
                                    if (layout21 != null && (targetKey = layout21.getTargetKey()) != null) {
                                        b2.Companion.getClass();
                                        b2 a10 = b2.a.a(targetKey, false);
                                        if (a10 != null) {
                                            num = Integer.valueOf(a10.getIcon());
                                            arrayList9.add(new h0(num, title2));
                                            bool = Boolean.valueOf(arrayList8.add(g(cmsItem5.getDestination())));
                                        }
                                    }
                                    num = null;
                                    arrayList9.add(new h0(num, title2));
                                    bool = Boolean.valueOf(arrayList8.add(g(cmsItem5.getDestination())));
                                } else {
                                    bool = null;
                                }
                                if (bool != null) {
                                    arrayList10.add(bool);
                                }
                            }
                            arrayList = o.b(new sk.x(new i0(arrayList9), arrayList8, i22, i21));
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                            break;
                        case 9:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            List<CmsItem> items9 = cmsSection3.getItems();
                            if (items9 == null) {
                                items9 = b0.f39229a;
                            }
                            List<CmsItem> list10 = items9;
                            arrayList = new ArrayList(zr.q.i(list10));
                            for (CmsItem cmsItem6 : list10) {
                                CmsLayout layout22 = cmsItem6.getLayout();
                                if (layout22 != null && (favoriteButtonHidden = layout22.getFavoriteButtonHidden()) != null) {
                                    z11 = favoriteButtonHidden.booleanValue();
                                } else {
                                    z11 = true;
                                }
                                ArrayList arrayList11 = new ArrayList();
                                arrayList11.add(g(cmsItem6.getDestination()));
                                o1 o1Var = new o1(z11);
                                CmsDestination destination = cmsItem6.getDestination();
                                if (destination != null) {
                                    list3 = destination.getProductIds();
                                } else {
                                    list3 = null;
                                }
                                List<q1> i25 = i(list3);
                                if (i25 == null) {
                                    i25 = b0.f39229a;
                                }
                                Intrinsics.checkNotNullParameter(i25, "<set-?>");
                                o1Var.f31040d = i25;
                                CmsDestination destination2 = cmsItem6.getDestination();
                                if (destination2 != null) {
                                    str16 = destination2.getEventCategory();
                                } else {
                                    str16 = null;
                                }
                                o1Var.f31039c = str16;
                                arrayList.add(new sk.x(o1Var, arrayList11, i22, i21));
                            }
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                            break;
                        case 10:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = new ArrayList();
                            List<CmsItem> items10 = cmsSection3.getItems();
                            if (items10 != null) {
                                for (CmsItem cmsItem7 : items10) {
                                    h2 j10 = j(cmsItem7);
                                    CmsLayout layout23 = cmsItem7.getLayout();
                                    if (layout23 == null || (str17 = layout23.getTitle()) == null) {
                                        str17 = str;
                                    }
                                    CmsLayout layout24 = cmsItem7.getLayout();
                                    if (layout24 == null || (str18 = layout24.getDescription()) == null) {
                                        str18 = str;
                                    }
                                    arrayList12.add(new w1(j10, str17, str18));
                                    arrayList13.add(g(cmsItem7.getDestination()));
                                }
                                Unit unit2 = Unit.f21786a;
                            }
                            arrayList = o.b(new sk.x(new x1(arrayList12), arrayList13, i22, i21));
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                            break;
                        case 11:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = new ArrayList();
                            List<CmsItem> items11 = cmsSection3.getItems();
                            if (items11 != null) {
                                for (CmsItem cmsItem8 : items11) {
                                    arrayList14.add(j(cmsItem8));
                                    arrayList15.add(g(cmsItem8.getDestination()));
                                }
                                Unit unit3 = Unit.f21786a;
                            }
                            arrayList = o.b(new sk.x(new a1(arrayList14, false), arrayList15, i22, i21));
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                        case 12:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            List<CmsItem> items12 = cmsSection3.getItems();
                            if (items12 == null) {
                                items12 = b0.f39229a;
                            }
                            List<CmsItem> list11 = items12;
                            arrayList = new ArrayList(zr.q.i(list11));
                            for (CmsItem cmsItem9 : list11) {
                                CmsLayout layout25 = cmsItem9.getLayout();
                                if (layout25 == null || (str19 = layout25.getTitle()) == null) {
                                    str19 = str;
                                }
                                c2.a aVar7 = c2.Companion;
                                CmsLayout layout26 = cmsItem9.getLayout();
                                if (layout26 != null) {
                                    str20 = layout26.getTitleColor();
                                } else {
                                    str20 = null;
                                }
                                aVar7.getClass();
                                arrayList.add(new sk.x(new a2(Integer.valueOf(c2.a.a(str20)), str19), new k1(), i22, i21));
                            }
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                            break;
                        case 13:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = new ArrayList();
                            List<CmsItem> items13 = cmsSection3.getItems();
                            if (items13 != null) {
                                for (CmsItem cmsItem10 : items13) {
                                    CmsLayout layout27 = cmsItem10.getLayout();
                                    if (layout27 == null || (str21 = layout27.getText()) == null) {
                                        str21 = str;
                                    }
                                    CmsLayout layout28 = cmsItem10.getLayout();
                                    if (layout28 == null || (str22 = layout28.getImageUrl()) == null) {
                                        str22 = str;
                                    }
                                    arrayList16.add(new f0(str21, str22));
                                    arrayList17.add(g(cmsItem10.getDestination()));
                                }
                                Unit unit4 = Unit.f21786a;
                            }
                            arrayList = o.b(new sk.x(new e0(arrayList16), arrayList17, i22, i21));
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                            break;
                        case 14:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            List<CmsItem> items14 = cmsSection3.getItems();
                            if (items14 == null) {
                                items14 = b0.f39229a;
                            }
                            List<CmsItem> list12 = items14;
                            arrayList = new ArrayList(zr.q.i(list12));
                            for (CmsItem cmsItem11 : list12) {
                                sk.m g4 = g(cmsItem11.getDestination());
                                if (g4 instanceof k1) {
                                    xVar = new sk.x(new l1(), g4, i22, i21);
                                } else {
                                    CmsLayout layout29 = cmsItem11.getLayout();
                                    if (layout29 == null || (str23 = layout29.getLabel()) == null) {
                                        str23 = str;
                                    }
                                    CmsLayout layout30 = cmsItem11.getLayout();
                                    if (layout30 != null && (disable = layout30.getDisable()) != null) {
                                        z12 = disable.booleanValue();
                                    } else {
                                        z12 = true;
                                    }
                                    xVar = new sk.x(new g0(str23, z12), g4, i22, i21);
                                }
                                arrayList.add(xVar);
                            }
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                            break;
                        case 15:
                            List<CmsItem> items15 = cmsSection3.getItems();
                            if (items15 == null) {
                                items15 = b0.f39229a;
                            }
                            List<CmsItem> list13 = items15;
                            arrayList = new ArrayList(zr.q.i(list13));
                            Iterator it19 = list13.iterator();
                            while (it19.hasNext()) {
                                CmsLayout layout31 = ((CmsItem) it19.next()).getLayout();
                                if (layout31 != null) {
                                    str24 = layout31.getSchemeForRecoPF();
                                } else {
                                    str24 = null;
                                }
                                Iterator it20 = it13;
                                if (Intrinsics.a(str24, "general")) {
                                    if (layout31 != null) {
                                        str27 = layout31.getHeading();
                                    } else {
                                        str27 = null;
                                    }
                                    yk.b bVar = yk.b.RANKING;
                                    if (layout31 != null) {
                                        bool9 = layout31.isDiscountFilter();
                                    } else {
                                        bool9 = null;
                                    }
                                    if (layout31 != null) {
                                        bool10 = layout31.isNewFilter();
                                    } else {
                                        bool10 = null;
                                    }
                                    if (layout31 != null) {
                                        bool11 = layout31.isLimitedOfferFilter();
                                    } else {
                                        bool11 = null;
                                    }
                                    t1Var = new r1(str27, bVar, str24, bool9, bool10, bool11, 10);
                                    it5 = it14;
                                    it6 = it15;
                                    it7 = it19;
                                } else if (Intrinsics.a(str24, "item2vec_purchase")) {
                                    if (layout31 != null) {
                                        str26 = layout31.getHeading();
                                    } else {
                                        str26 = null;
                                    }
                                    b.a aVar8 = yk.b.Companion;
                                    if (layout31 != null) {
                                        it5 = it14;
                                        bool4 = layout31.isDiscountFilter();
                                    } else {
                                        it5 = it14;
                                        bool4 = null;
                                    }
                                    if (layout31 != null) {
                                        it6 = it15;
                                        bool5 = layout31.isNewFilter();
                                    } else {
                                        it6 = it15;
                                        bool5 = null;
                                    }
                                    aVar8.getClass();
                                    it7 = it19;
                                    yk.b a11 = b.a.a(false, bool4, bool5);
                                    if (layout31 != null) {
                                        bool6 = layout31.isDiscountFilter();
                                    } else {
                                        bool6 = null;
                                    }
                                    if (layout31 != null) {
                                        bool7 = layout31.isNewFilter();
                                    } else {
                                        bool7 = null;
                                    }
                                    if (layout31 != null) {
                                        bool8 = layout31.isLimitedOfferFilter();
                                    } else {
                                        bool8 = null;
                                    }
                                    t1Var = new g1(str26, a11, str24, bool6, bool7, bool8, 10);
                                } else {
                                    it5 = it14;
                                    it6 = it15;
                                    it7 = it19;
                                    if (layout31 != null) {
                                        bool2 = layout31.isDiscountFilter();
                                    } else {
                                        bool2 = null;
                                    }
                                    if (layout31 != null) {
                                        str25 = layout31.getHeading();
                                    } else {
                                        str25 = null;
                                    }
                                    if (layout31 != null) {
                                        bool3 = layout31.isNewFilter();
                                    } else {
                                        bool3 = null;
                                    }
                                    t1Var = new t1(str25, str24, bool2, bool3, 70);
                                }
                                arrayList.add(new sk.x(t1Var, new k1(), i22, i21));
                                it13 = it20;
                                it19 = it7;
                                it14 = it5;
                                it15 = it6;
                            }
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                        default:
                            it = it13;
                            it2 = it14;
                            it3 = it15;
                            arrayList = b0.f39229a;
                            zr.u.l((Iterable) arrayList, arrayList7);
                            it13 = it;
                            it14 = it2;
                            it15 = it3;
                    }
                }
                zr.u.l(arrayList7, arrayList6);
                it13 = it13;
            }
            hashMap.put(Integer.valueOf(i10), new v(arrayList6));
            zr.u.l(arrayList6, arrayList5);
            it13 = it13;
        }
        CmsResultV2 result3 = entity.getResult();
        if (result3 != null) {
            list2 = result3.getSectionsForMessage();
        } else {
            list2 = null;
        }
        if (list2 == null) {
            list2 = b0.f39229a;
        }
        ArrayList arrayList18 = new ArrayList();
        Iterator it21 = list2.iterator();
        while (it21.hasNext()) {
            List<CmsSection> content4 = ((CmsContent) it21.next()).getContent();
            if (content4 == null) {
                content4 = b0.f39229a;
            }
            ArrayList arrayList19 = new ArrayList();
            int i26 = 0;
            for (CmsSection cmsSection4 : content4) {
                i26++;
                CmsLayoutType layoutType4 = cmsSection4.getLayoutType();
                if (layoutType4 == null) {
                    i12 = -1;
                } else {
                    i12 = a.f7455a[layoutType4.ordinal()];
                }
                if (i12 == 7) {
                    List<CmsItem> items16 = cmsSection4.getItems();
                    if (items16 == null) {
                        items16 = b0.f39229a;
                    }
                    List<CmsItem> list14 = items16;
                    r72 = new ArrayList(zr.q.i(list14));
                    for (CmsItem cmsItem12 : list14) {
                        CmsLayout layout32 = cmsItem12.getLayout();
                        if (layout32 == null || (str2 = layout32.getImageUrl()) == null) {
                            str2 = str;
                        }
                        r72.add(new sk.x(new f(str2), g(cmsItem12.getDestination()), i26, i26));
                    }
                } else {
                    r72 = b0.f39229a;
                }
                zr.u.l((Iterable) r72, arrayList19);
            }
            zr.u.l(arrayList19, arrayList18);
        }
        if (!arrayList18.isEmpty()) {
            hashMap.put(-1, new v(arrayList18));
        }
        Unit unit5 = Unit.f21786a;
        return new w(hashMap);
    }

    public static sk.m g(CmsDestination cmsDestination) {
        String str;
        String str2;
        String str3;
        String str4;
        List<ProductIdPriceGroup> list;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9 = null;
        if (cmsDestination != null) {
            str = cmsDestination.getHeaderTitle();
        } else {
            str = null;
        }
        if (cmsDestination != null) {
            str2 = cmsDestination.getHeaderImageUrl();
        } else {
            str2 = null;
        }
        if (cmsDestination != null) {
            str3 = cmsDestination.getHeaderDescription();
        } else {
            str3 = null;
        }
        if (cmsDestination != null) {
            str4 = cmsDestination.getTargetKey();
        } else {
            str4 = null;
        }
        if (cmsDestination != null) {
            list = cmsDestination.getProductIds();
        } else {
            list = null;
        }
        ArrayList i10 = i(list);
        if (cmsDestination != null) {
            str5 = cmsDestination.getUrl();
        } else {
            str5 = null;
        }
        if (cmsDestination != null) {
            str6 = cmsDestination.getProductId();
        } else {
            str6 = null;
        }
        if (cmsDestination != null) {
            str7 = cmsDestination.getEventCategory();
        } else {
            str7 = null;
        }
        if (cmsDestination != null) {
            str8 = cmsDestination.getEventLabel();
        } else {
            str8 = null;
        }
        m.a aVar = new m.a(str, str2, str3, str4, i10, str5, str6, str7, str8);
        if (cmsDestination != null) {
            str9 = cmsDestination.getUrl();
        }
        if (o0.f(str9)) {
            return new d(aVar);
        }
        return new k1();
    }

    public static u0 h(CmsSection cmsSection) {
        String str;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList;
        String str5;
        String str6;
        y0 y0Var;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        int colorRes;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        n nVar;
        n nVar2;
        String copyrightText;
        List<ImageVideoLayout> logoImage;
        String description;
        String title;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        List<CmsItem> items = cmsSection.getItems();
        if (items == null) {
            items = b0.f39229a;
        }
        Iterator it = items.iterator();
        while (it.hasNext()) {
            CmsItem cmsItem = (CmsItem) it.next();
            arrayList3.add(g(cmsItem.getDestination()));
            CmsLayout layout = cmsItem.getLayout();
            String str21 = "";
            if (layout != null && (title = layout.getTitle()) != null) {
                str = kotlin.text.n.n(title, "\\n", "");
            } else {
                str = null;
            }
            CmsLayout layout2 = cmsItem.getLayout();
            if (layout2 != null && (description = layout2.getDescription()) != null) {
                str2 = kotlin.text.n.n(description, "\\n", "");
            } else {
                str2 = null;
            }
            CmsLayout layout3 = cmsItem.getLayout();
            if (layout3 != null) {
                str3 = layout3.getButtonLabel();
            } else {
                str3 = null;
            }
            h2 j10 = j(cmsItem);
            CmsLayout layout4 = cmsItem.getLayout();
            if (layout4 != null) {
                str4 = layout4.getLayout();
            } else {
                str4 = null;
            }
            CmsLayout layout5 = cmsItem.getLayout();
            if (layout5 != null && (logoImage = layout5.getLogoImage()) != null) {
                List<ImageVideoLayout> list = logoImage;
                ArrayList arrayList4 = new ArrayList(zr.q.i(list));
                for (ImageVideoLayout imageVideoLayout : list) {
                    arrayList4.add(new k0(imageVideoLayout.getImageUrl(), imageVideoLayout.getAltText()));
                }
                arrayList = arrayList4;
            } else {
                arrayList = null;
            }
            m0.a aVar = m0.Companion;
            CmsLayout layout6 = cmsItem.getLayout();
            if (layout6 != null) {
                str5 = layout6.getColor();
            } else {
                str5 = null;
            }
            aVar.getClass();
            int a10 = m0.a.a(str5);
            y0.a aVar2 = y0.Companion;
            CmsLayout layout7 = cmsItem.getLayout();
            if (layout7 != null) {
                str6 = layout7.getType();
            } else {
                str6 = null;
            }
            aVar2.getClass();
            y0[] values = y0.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    y0 y0Var2 = values[i10];
                    if (Intrinsics.a(y0Var2.getType(), str6)) {
                        y0Var = y0Var2;
                        break;
                    }
                    i10++;
                } else {
                    y0Var = null;
                    break;
                }
            }
            CmsLayout layout8 = cmsItem.getLayout();
            if (layout8 != null) {
                str7 = layout8.getPrice();
            } else {
                str7 = null;
            }
            CmsLayout layout9 = cmsItem.getLayout();
            if (layout9 != null) {
                str8 = layout9.getLabel();
            } else {
                str8 = null;
            }
            x0.a aVar3 = x0.Companion;
            CmsLayout layout10 = cmsItem.getLayout();
            if (layout10 != null) {
                str9 = layout10.getPriceColor();
            } else {
                str9 = null;
            }
            if (str9 == null) {
                str9 = "";
            }
            aVar3.getClass();
            int a11 = x0.a.a(str9);
            CmsLayout layout11 = cmsItem.getLayout();
            if (layout11 != null) {
                str10 = layout11.getProductName();
            } else {
                str10 = null;
            }
            if (str10 == null) {
                str11 = "";
            } else {
                str11 = str10;
            }
            CmsLayout layout12 = cmsItem.getLayout();
            if (layout12 != null) {
                str12 = layout12.getModelName();
            } else {
                str12 = null;
            }
            if (str12 == null) {
                str13 = "";
            } else {
                str13 = str12;
            }
            c1.a aVar4 = c1.Companion;
            CmsLayout layout13 = cmsItem.getLayout();
            if (layout13 != null) {
                str14 = layout13.getModelNameColor();
            } else {
                str14 = null;
            }
            aVar4.getClass();
            c1 c1Var = c1.BLACK;
            Iterator it2 = it;
            if (Intrinsics.a(str14, c1Var.getColor())) {
                colorRes = c1Var.getColorRes();
            } else {
                colorRes = c1.WHITE.getColorRes();
            }
            CmsLayout layout14 = cmsItem.getLayout();
            if (layout14 != null && (copyrightText = layout14.getCopyrightText()) != null) {
                str15 = kotlin.text.n.n(copyrightText, "\\n", "");
            } else {
                str15 = null;
            }
            l.a aVar5 = l.Companion;
            CmsLayout layout15 = cmsItem.getLayout();
            if (layout15 != null) {
                str16 = layout15.getCopyrightTextColor();
            } else {
                str16 = null;
            }
            aVar5.getClass();
            int a12 = l.a.a(str16);
            CmsLayout layout16 = cmsItem.getLayout();
            if (layout16 != null) {
                str17 = layout16.getCategoryText();
            } else {
                str17 = null;
            }
            CmsLayout layout17 = cmsItem.getLayout();
            if (layout17 != null) {
                str18 = layout17.getDualPriceOriginal();
            } else {
                str18 = null;
            }
            CmsLayout layout18 = cmsItem.getLayout();
            if (layout18 != null) {
                str19 = layout18.getDualPriceOriginalTextColor();
            } else {
                str19 = null;
            }
            if (str19 != null) {
                str21 = str19;
            }
            int a13 = x0.a.a(str21);
            n.a aVar6 = n.Companion;
            CmsLayout layout19 = cmsItem.getLayout();
            if (layout19 != null) {
                str20 = layout19.getDualPriceOriginalAlignment();
            } else {
                str20 = null;
            }
            aVar6.getClass();
            n nVar3 = n.LEFT;
            ArrayList arrayList5 = arrayList3;
            if (Intrinsics.a(str20, nVar3.getDualPriceOriginalAlignment())) {
                nVar = nVar3;
            } else {
                n nVar4 = n.RIGHT;
                nVar = nVar3;
                if (Intrinsics.a(str20, nVar4.getDualPriceOriginalAlignment())) {
                    nVar2 = nVar4;
                    arrayList2.add(new n0(j10, str, str2, str17, y0Var, str4, str7, str8, Integer.valueOf(a11), Integer.valueOf(a10), str3, str11, str13, Integer.valueOf(colorRes), str15, Integer.valueOf(a12), arrayList, str18, Integer.valueOf(a13), nVar2));
                    it = it2;
                    arrayList3 = arrayList5;
                }
            }
            nVar2 = nVar;
            arrayList2.add(new n0(j10, str, str2, str17, y0Var, str4, str7, str8, Integer.valueOf(a11), Integer.valueOf(a10), str3, str11, str13, Integer.valueOf(colorRes), str15, Integer.valueOf(a12), arrayList, str18, Integer.valueOf(a13), nVar2));
            it = it2;
            arrayList3 = arrayList5;
        }
        return new u0(arrayList2, arrayList3, null, 60);
    }

    public static ArrayList i(List list) {
        if (list != null) {
            List<ProductIdPriceGroup> list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            for (ProductIdPriceGroup productIdPriceGroup : list2) {
                arrayList.add(new q1(productIdPriceGroup.getProductId(), productIdPriceGroup.getPriceGroup()));
            }
            return arrayList;
        }
        return null;
    }

    public static h2 j(CmsItem cmsItem) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z10;
        Integer num;
        Integer num2;
        Boolean loop;
        CmsLayout layout = cmsItem.getLayout();
        if (layout != null) {
            str = layout.getImageUrl();
        } else {
            str = null;
        }
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        CmsLayout layout2 = cmsItem.getLayout();
        if (layout2 != null) {
            str3 = layout2.getVideoUrl();
        } else {
            str3 = null;
        }
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        CmsLayout layout3 = cmsItem.getLayout();
        if (layout3 != null) {
            str5 = layout3.getAltText();
        } else {
            str5 = null;
        }
        if (str5 == null) {
            str6 = "";
        } else {
            str6 = str5;
        }
        CmsLayout layout4 = cmsItem.getLayout();
        if (layout4 != null && (loop = layout4.getLoop()) != null) {
            z10 = loop.booleanValue();
        } else {
            CmsLayout layout5 = cmsItem.getLayout();
            if (layout5 != null) {
                str7 = layout5.getImageUrl();
            } else {
                str7 = null;
            }
            if (str7 != null && str7.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        boolean z11 = z10;
        CmsLayout layout6 = cmsItem.getLayout();
        if (layout6 != null) {
            num = layout6.getWidth();
        } else {
            num = null;
        }
        CmsLayout layout7 = cmsItem.getLayout();
        if (layout7 != null) {
            num2 = layout7.getHeight();
        } else {
            num2 = null;
        }
        return new h2(str2, str4, str6, z11, num, num2, null, 448);
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ w a(CmsV2 cmsV2) {
        return f(cmsV2);
    }

    @Override // w7.x
    @NotNull
    public final List<w> b(@NotNull List<? extends CmsV2> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends CmsV2> list = entities;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(f((CmsV2) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        CmsV2 entity = (CmsV2) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return o.b(f(entity));
    }
}
