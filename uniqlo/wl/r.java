package wl;

import com.fastretailing.data.cms.entity.CmsInfoBodySpa;
import com.fastretailing.data.cms.entity.CmsInfoChildren;
import com.fastretailing.data.cms.entity.CmsInfoResultSpa;
import com.fastretailing.data.product.entity.DefaultStyleItem;
import com.fastretailing.data.product.entity.ProductStyleResultV2;
import com.fastretailing.data.product.entity.UserStyleItemV2;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PdpTickerMapper.kt */
/* loaded from: classes2.dex */
public final class r implements w7.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34762a;

    @NotNull
    public static hl.d e(@NotNull CmsInfoResultSpa entity) {
        androidx.datastore.preferences.protobuf.m cVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<CmsInfoBodySpa> body = entity.getBody();
        ArrayList arrayList = new ArrayList(zr.q.i(body));
        for (CmsInfoBodySpa cmsInfoBodySpa : body) {
            String str = cmsInfoBodySpa.get_type();
            String str2 = "Ticker";
            String str3 = "";
            if (Intrinsics.a(str, "Link")) {
                String url = cmsInfoBodySpa.getUrl();
                if (url == null) {
                    url = "";
                }
                for (CmsInfoChildren cmsInfoChildren : cmsInfoBodySpa.getChildren()) {
                    if (Intrinsics.a(cmsInfoChildren.get_type(), "Ticker")) {
                        cVar = new hl.g(url, cmsInfoChildren.getMessageOne());
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            if (Intrinsics.a(str, "Certona")) {
                cVar = new hl.f(cmsInfoBodySpa.getHeading(), cmsInfoBodySpa.getHeadingType(), cmsInfoBodySpa.getPageType(), cmsInfoBodySpa.getGender(), cmsInfoBodySpa.getContentsType(), cmsInfoBodySpa.getSchemeForRecoPF(), cmsInfoBodySpa.getSchemeForRecoPF(), cmsInfoBodySpa.getPlatform(), cmsInfoBodySpa.isDiscountFilter(), cmsInfoBodySpa.getCategoryId(), cmsInfoBodySpa.isArea(), cmsInfoBodySpa.isLimitedOfferFilter(), cmsInfoBodySpa.isNewFilter());
            } else {
                cVar = new hl.c();
            }
            String str4 = cmsInfoBodySpa.get_type();
            if (!Intrinsics.a(str4, "Link")) {
                if (Intrinsics.a(str4, "Certona")) {
                    str2 = "Certona";
                } else {
                    str2 = "";
                }
            }
            String gaCategory = cmsInfoBodySpa.getGaCategory();
            if (gaCategory == null) {
                gaCategory = "";
            }
            String gaLabel = cmsInfoBodySpa.getGaLabel();
            if (gaLabel != null) {
                str3 = gaLabel;
            }
            arrayList.add(new hl.e(cVar, str2, gaCategory, str3));
        }
        return new hl.d(arrayList);
    }

    @Override // w7.x
    public final Object a(Object obj) {
        String str;
        switch (this.f34762a) {
            case 0:
                return e((CmsInfoResultSpa) obj);
            default:
                ProductStyleResultV2 entity = (ProductStyleResultV2) obj;
                Intrinsics.checkNotNullParameter(entity, "entity");
                List<DefaultStyleItem> defaultStyles = entity.getDefaultStyles();
                ArrayList arrayList = new ArrayList(zr.q.i(defaultStyles));
                for (DefaultStyleItem defaultStyleItem : defaultStyles) {
                    arrayList.add(new xl.k(defaultStyleItem.getStyleId(), d(defaultStyleItem.getImageUrl())));
                }
                xl.d1 d1Var = new xl.d1(R.string.text_official_outfit, R.string.text_app_viewmore_official_outfit, arrayList);
                List<UserStyleItemV2> userStyles = entity.getUserStyles();
                ArrayList arrayList2 = new ArrayList(zr.q.i(userStyles));
                for (UserStyleItemV2 userStyleItemV2 : userStyles) {
                    String styleId = userStyleItemV2.getStyleId();
                    String d5 = d(userStyleItemV2.getImageUrl());
                    String d10 = d(userStyleItemV2.getUserInfo().getImage());
                    String name = userStyleItemV2.getUserInfo().getName();
                    if (userStyleItemV2.getUserInfo().getHeight() != 0) {
                        str = String.valueOf(userStyleItemV2.getUserInfo().getHeight());
                    } else {
                        str = "";
                    }
                    String str2 = str;
                    String size = userStyleItemV2.getUserInfo().getSize();
                    if (kotlin.text.n.k(size)) {
                        size = "-";
                    }
                    arrayList2.add(new xl.s1(styleId, d5, new xl.q1(d10, name, str2, size, null, null)));
                }
                return new xl.b1(d1Var, new xl.d1(R.string.text_stylehint_posted_outfit, R.string.text_stylehint_view_more_postedstyling_button, arrayList2));
        }
    }

    @Override // w7.x
    public final List b(List entities) {
        switch (this.f34762a) {
            case 0:
                Intrinsics.checkNotNullParameter(entities, "entities");
                List list = entities;
                ArrayList arrayList = new ArrayList(zr.q.i(list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(e((CmsInfoResultSpa) it.next()));
                }
                return arrayList;
            default:
                throw a0.a.p(entities, "entities", "The operation is not supported.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        switch (this.f34762a) {
            case 0:
                CmsInfoResultSpa entity = (CmsInfoResultSpa) aVar;
                Intrinsics.checkNotNullParameter(entity, "entity");
                return zr.o.b(e(entity));
            default:
                Intrinsics.checkNotNullParameter((ProductStyleResultV2) aVar, "entity");
                throw new UnsupportedOperationException("The operation is not supported.");
        }
    }

    public final String d(String str) {
        if (kotlin.text.n.p(str, "//")) {
            return "https:".concat(str);
        }
        return str;
    }
}
