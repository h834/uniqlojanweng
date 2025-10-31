package wl;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.CmsHeadingItem;
import com.fastretailing.data.product.entity.CmsImageItem;
import com.fastretailing.data.product.entity.CmsImagePlusTextItem;
import com.fastretailing.data.product.entity.CmsItem;
import com.fastretailing.data.product.entity.CmsLinkItem;
import com.fastretailing.data.product.entity.CmsProductCollectionItem;
import com.fastretailing.data.product.entity.CmsTickerItem;
import com.fastretailing.data.product.entity.LayoutType;
import com.fastretailing.data.product.entity.ProductDetailResult;
import com.fastretailing.data.product.entity.ProductSync;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.m;
import xl.n1;
import xl.o1;
import xl.p1;
import xl.t;

/* compiled from: PDPBannerMapper.kt */
/* loaded from: classes2.dex */
public final class q implements w7.x<xl.t, SPAResponseT<ProductDetailResult>> {

    /* compiled from: PDPBannerMapper.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34758a;

        static {
            int[] iArr = new int[LayoutType.values().length];
            try {
                iArr[LayoutType.CMS_IMAGE_PLUS_TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutType.CMS_TICKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutType.CMS_LINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LayoutType.CMS_HEADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LayoutType.CMS_PRODUCT_COLLECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f34758a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x022e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List d(CmsItem cmsItem) {
        CmsImagePlusTextItem cmsImagePlusTextItem;
        String str;
        String str2;
        String str3;
        String str4;
        String head;
        String str5;
        String key;
        xl.m mVar;
        int colorRes;
        String title;
        String str6;
        String description;
        String str7;
        List b9;
        CmsTickerItem cmsTickerItem;
        String str8;
        String str9;
        String str10;
        int colorRes2;
        int colorRes3;
        xl.p1 p1Var;
        CmsLinkItem cmsLinkItem;
        List b10;
        int i10 = a.f34758a[cmsItem.getLayoutType().ordinal()];
        boolean z10 = false;
        String str11 = null;
        CmsProductCollectionItem cmsProductCollectionItem = null;
        CmsHeadingItem cmsHeadingItem = null;
        String str12 = null;
        xl.p1 p1Var2 = null;
        String key2 = "";
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            return zr.b0.f39229a;
                        }
                        if (cmsItem instanceof CmsProductCollectionItem) {
                            cmsProductCollectionItem = (CmsProductCollectionItem) cmsItem;
                        }
                        if (cmsProductCollectionItem != null) {
                            List b11 = zr.o.b(new t.c(cmsProductCollectionItem.getGaCategory(), cmsProductCollectionItem.getType(), cmsProductCollectionItem.getProductIds()));
                            if (b11 != null) {
                                return b11;
                            }
                        }
                        return zr.b0.f39229a;
                    }
                    if (cmsItem instanceof CmsHeadingItem) {
                        cmsHeadingItem = (CmsHeadingItem) cmsItem;
                    }
                    if (cmsHeadingItem == null || (b10 = zr.o.b(new t.d(cmsHeadingItem.getGaCategory(), cmsHeadingItem.getGaLabel(), cmsHeadingItem.getContent(), cmsHeadingItem.getSubContent(), cmsHeadingItem.getColor(), cmsHeadingItem.getHtmlTag(), cmsHeadingItem.getAlign()))) == null) {
                        return zr.b0.f39229a;
                    }
                    return b10;
                }
                if (cmsItem instanceof CmsLinkItem) {
                    cmsLinkItem = (CmsLinkItem) cmsItem;
                } else {
                    cmsLinkItem = null;
                }
                if (cmsLinkItem != null) {
                    String url = cmsLinkItem.getUrl();
                    if (url == null) {
                        url = "";
                    }
                    CmsImageItem cmsImageItem = (CmsImageItem) zr.z.v(cmsLinkItem.getChildren());
                    if (cmsImageItem != null) {
                        str12 = cmsImageItem.getImageUrl();
                    }
                    if (str12 == null) {
                        str12 = "";
                    }
                    if (!kotlin.text.n.p(str12, "https:")) {
                        if (str12.length() == 0) {
                            z10 = true;
                        }
                        if (!z10) {
                            str12 = "https:".concat(str12);
                        }
                    }
                    String gaCategory = cmsLinkItem.getGaCategory();
                    if (gaCategory == null) {
                        gaCategory = "";
                    }
                    String gaLabel = cmsLinkItem.getGaLabel();
                    if (gaLabel != null) {
                        key2 = gaLabel;
                    }
                    List b12 = zr.o.b(new t.b(url, str12, gaCategory, key2));
                    if (b12 != null) {
                        return b12;
                    }
                }
                return zr.b0.f39229a;
            }
            if (cmsItem instanceof CmsTickerItem) {
                cmsTickerItem = (CmsTickerItem) cmsItem;
            } else {
                cmsTickerItem = null;
            }
            if (cmsTickerItem != null) {
                String url2 = cmsTickerItem.getUrl();
                if (url2 == null) {
                    str8 = "";
                } else {
                    str8 = url2;
                }
                String gaCategory2 = cmsTickerItem.getGaCategory();
                if (gaCategory2 == null) {
                    str9 = "";
                } else {
                    str9 = gaCategory2;
                }
                String gaLabel2 = cmsTickerItem.getGaLabel();
                if (gaLabel2 == null) {
                    str10 = "";
                } else {
                    str10 = gaLabel2;
                }
                String messageOne = cmsTickerItem.getMessageOne();
                n1.a aVar = xl.n1.Companion;
                String key3 = cmsTickerItem.getTypeOne();
                if (key3 == null) {
                    key3 = "";
                }
                aVar.getClass();
                Intrinsics.checkNotNullParameter(key3, "key");
                xl.n1 n1Var = xl.n1.PRIMARY;
                if (Intrinsics.a(key3, n1Var.getKey())) {
                    colorRes2 = n1Var.getColorRes();
                } else {
                    xl.n1 n1Var2 = xl.n1.SECONDARY;
                    if (Intrinsics.a(key3, n1Var2.getKey())) {
                        colorRes2 = n1Var2.getColorRes();
                    } else {
                        xl.n1 n1Var3 = xl.n1.ATTENTION;
                        if (Intrinsics.a(key3, n1Var3.getKey())) {
                            colorRes2 = n1Var3.getColorRes();
                        } else {
                            colorRes2 = n1Var.getColorRes();
                        }
                    }
                }
                int i11 = colorRes2;
                o1.a aVar2 = xl.o1.Companion;
                String typeOne = cmsTickerItem.getTypeOne();
                if (typeOne != null) {
                    key2 = typeOne;
                }
                aVar2.getClass();
                Intrinsics.checkNotNullParameter(key2, "key");
                xl.o1 o1Var = xl.o1.PRIMARY;
                if (Intrinsics.a(key2, o1Var.getKey())) {
                    colorRes3 = o1Var.getColorRes();
                } else {
                    xl.o1 o1Var2 = xl.o1.SECONDARY;
                    if (Intrinsics.a(key2, o1Var2.getKey())) {
                        colorRes3 = o1Var2.getColorRes();
                    } else {
                        xl.o1 o1Var3 = xl.o1.ATTENTION;
                        if (Intrinsics.a(key2, o1Var3.getKey())) {
                            colorRes3 = o1Var3.getColorRes();
                        } else {
                            colorRes3 = o1Var.getColorRes();
                        }
                    }
                }
                int i12 = colorRes3;
                p1.a aVar3 = xl.p1.Companion;
                String variant = cmsTickerItem.getVariant();
                aVar3.getClass();
                xl.p1[] values = xl.p1.values();
                int length = values.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        break;
                    }
                    xl.p1 p1Var3 = values[i13];
                    if (Intrinsics.a(p1Var3.getValue(), variant)) {
                        p1Var2 = p1Var3;
                        break;
                    }
                    i13++;
                }
                if (p1Var2 == null) {
                    p1Var = xl.p1.STATIC;
                } else {
                    p1Var = p1Var2;
                }
                Boolean toggleCloseButton = cmsTickerItem.getToggleCloseButton();
                if (toggleCloseButton != null) {
                    z10 = toggleCloseButton.booleanValue();
                }
                List b13 = zr.o.b(new t.e(str8, str9, str10, messageOne, i11, i12, p1Var, z10));
                if (b13 != null) {
                    return b13;
                }
            }
            return zr.b0.f39229a;
        }
        if (cmsItem instanceof CmsImagePlusTextItem) {
            cmsImagePlusTextItem = (CmsImagePlusTextItem) cmsItem;
        } else {
            cmsImagePlusTextItem = null;
        }
        if (cmsImagePlusTextItem != null) {
            String link = cmsImagePlusTextItem.getLink();
            if (link == null) {
                str = "";
            } else {
                str = link;
            }
            String gaCategory3 = cmsImagePlusTextItem.getGaCategory();
            if (gaCategory3 == null) {
                str2 = "";
            } else {
                str2 = gaCategory3;
            }
            String gaLabel3 = cmsImagePlusTextItem.getGaLabel();
            if (gaLabel3 == null) {
                str3 = "";
            } else {
                str3 = gaLabel3;
            }
            CmsImageItem cmsImageItem2 = (CmsImageItem) zr.z.v(cmsImagePlusTextItem.getChildren());
            if (cmsImageItem2 != null) {
                str11 = cmsImageItem2.getImageUrl();
            }
            if (str11 == null) {
                str11 = "";
            }
            if (!kotlin.text.n.p(str11, "https:")) {
                if (str11.length() == 0) {
                    z10 = true;
                }
                if (!z10) {
                    str4 = "https:".concat(str11);
                    head = cmsImagePlusTextItem.getHead();
                    if (head != null) {
                        str5 = "";
                    } else {
                        str5 = head;
                    }
                    m.a aVar4 = xl.m.Companion;
                    key = cmsImagePlusTextItem.getHeadColor();
                    if (key == null) {
                        key = "";
                    }
                    aVar4.getClass();
                    Intrinsics.checkNotNullParameter(key, "key");
                    mVar = xl.m.NORMAL;
                    if (!Intrinsics.a(key, mVar.getKey())) {
                        colorRes = mVar.getColorRes();
                    } else {
                        xl.m mVar2 = xl.m.WEAK;
                        if (Intrinsics.a(key, mVar2.getKey())) {
                            colorRes = mVar2.getColorRes();
                        } else {
                            xl.m mVar3 = xl.m.CAUTION;
                            if (Intrinsics.a(key, mVar3.getKey())) {
                                colorRes = mVar3.getColorRes();
                            } else {
                                colorRes = mVar.getColorRes();
                            }
                        }
                    }
                    int i14 = colorRes;
                    title = cmsImagePlusTextItem.getTitle();
                    if (title != null) {
                        str6 = "";
                    } else {
                        str6 = title;
                    }
                    description = cmsImagePlusTextItem.getDescription();
                    if (description != null) {
                        str7 = "";
                    } else {
                        str7 = description;
                    }
                    b9 = zr.o.b(new t.a(str, str2, str3, str4, str6, str7, str5, i14));
                    if (b9 != null) {
                        return b9;
                    }
                }
            }
            str4 = str11;
            head = cmsImagePlusTextItem.getHead();
            if (head != null) {
            }
            m.a aVar42 = xl.m.Companion;
            key = cmsImagePlusTextItem.getHeadColor();
            if (key == null) {
            }
            aVar42.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            mVar = xl.m.NORMAL;
            if (!Intrinsics.a(key, mVar.getKey())) {
            }
            int i142 = colorRes;
            title = cmsImagePlusTextItem.getTitle();
            if (title != null) {
            }
            description = cmsImagePlusTextItem.getDescription();
            if (description != null) {
            }
            b9 = zr.o.b(new t.a(str, str2, str3, str4, str6, str7, str5, i142));
            if (b9 != null) {
            }
        }
        return zr.b0.f39229a;
    }

    @Override // w7.x
    public final xl.t a(SPAResponseT<ProductDetailResult> sPAResponseT) {
        ProductSync productSync;
        boolean z10;
        boolean z11;
        SPAResponseT<ProductDetailResult> entity = sPAResponseT;
        Intrinsics.checkNotNullParameter(entity, "entity");
        ProductDetailResult result = entity.getResult();
        if (result != null && (productSync = result.getProductSync()) != null) {
            List<CmsItem> header = productSync.getHeader();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = header.iterator();
            while (true) {
                boolean z12 = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((CmsItem) next).getLayoutType() != LayoutType.NONE) {
                    z12 = false;
                }
                if (!z12) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                zr.u.l(d((CmsItem) it2.next()), arrayList2);
            }
            List<CmsItem> content = productSync.getContent();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : content) {
                if (((CmsItem) obj).getLayoutType() == LayoutType.NONE) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                zr.u.l(d((CmsItem) it3.next()), arrayList4);
            }
            List<CmsItem> footer = productSync.getFooter();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : footer) {
                if (((CmsItem) obj2).getLayoutType() == LayoutType.NONE) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it4 = arrayList5.iterator();
            while (it4.hasNext()) {
                zr.u.l(d((CmsItem) it4.next()), arrayList6);
            }
            return new xl.t(arrayList2, arrayList4, arrayList6);
        }
        return new xl.t(0);
    }

    @Override // w7.x
    @NotNull
    public final List<xl.t> b(@NotNull List<? extends SPAResponseT<ProductDetailResult>> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        SPAResponseT entity = (SPAResponseT) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
