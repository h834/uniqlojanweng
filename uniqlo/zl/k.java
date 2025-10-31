package zl;

import com.fastretailing.data.cms.entity.CmsInfo;
import com.fastretailing.data.cms.entity.CmsInfoBody;
import com.fastretailing.data.cms.entity.CmsInfoContent;
import com.fastretailing.data.cms.entity.CmsInfoContentItem;
import com.fastretailing.data.cms.entity.CmsInfoContentItemChild;
import com.fastretailing.data.cms.entity.CmsInfoResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoContentV1Mapper.kt */
/* loaded from: classes2.dex */
public final class k implements w7.x<am.b, CmsInfo> {
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[LOOP:0: B:6:0x000f->B:31:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList d(String str, CmsInfoResult cmsInfoResult) {
        List<CmsInfoBody> body;
        ArrayList arrayList;
        List<CmsInfoContent> content;
        if (cmsInfoResult == null || (body = cmsInfoResult.getBody()) == null) {
            return null;
        }
        for (CmsInfoBody cmsInfoBody : body) {
            if (cmsInfoBody != null && (content = cmsInfoBody.getContent()) != null) {
                arrayList = new ArrayList();
                for (Object obj : content) {
                    if (Intrinsics.a(((CmsInfoContent) obj).get_type(), str)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (arrayList == null) {
                        return arrayList;
                    }
                }
            }
            arrayList = null;
            if (arrayList == null) {
            }
        }
        return null;
    }

    @Override // w7.x
    public final am.b a(CmsInfo cmsInfo) {
        ArrayList<CmsInfoContent> d5;
        String str;
        boolean z10;
        CmsInfoContentItemChild cmsInfoContentItemChild;
        String str2;
        boolean z11;
        CmsInfoContentItemChild cmsInfoContentItemChild2;
        CmsInfo entity = cmsInfo;
        Intrinsics.checkNotNullParameter(entity, "entity");
        CmsInfoResult result = entity.getResult();
        ArrayList arrayList = new ArrayList();
        ArrayList d10 = d("MediaCarousel", result);
        if (d10 != null) {
            Iterator it = d10.iterator();
            while (it.hasNext()) {
                List<CmsInfoContentItem> items = ((CmsInfoContent) it.next()).getItems();
                if (items != null) {
                    for (CmsInfoContentItem cmsInfoContentItem : items) {
                        List<CmsInfoContentItemChild> content = cmsInfoContentItem.getContent();
                        if (content != null && (cmsInfoContentItemChild2 = (CmsInfoContentItemChild) zr.z.v(content)) != null) {
                            str2 = cmsInfoContentItemChild2.getSrc();
                        } else {
                            str2 = null;
                        }
                        if (str2 != null && !kotlin.text.n.k(str2)) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (!z11) {
                            if (str2 == null) {
                                str2 = "";
                            } else if (kotlin.text.n.p(str2, "//")) {
                                str2 = "https:".concat(str2);
                            }
                            String url = cmsInfoContentItem.getUrl();
                            if (url == null) {
                                url = "";
                            }
                            String gaCategory = cmsInfoContentItem.getGaCategory();
                            if (gaCategory == null) {
                                gaCategory = "";
                            }
                            String gaLabel = cmsInfoContentItem.getGaLabel();
                            if (gaLabel == null) {
                                gaLabel = "";
                            }
                            arrayList.add(new am.a(str2, url, gaCategory, gaLabel));
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty() && (d5 = d("Link", result)) != null) {
            for (CmsInfoContent cmsInfoContent : d5) {
                List<CmsInfoContentItemChild> children = cmsInfoContent.getChildren();
                if (children != null && (cmsInfoContentItemChild = (CmsInfoContentItemChild) zr.z.v(children)) != null) {
                    str = cmsInfoContentItemChild.getSrc();
                } else {
                    str = null;
                }
                if (str != null && !kotlin.text.n.k(str)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    if (str == null) {
                        str = "";
                    } else if (kotlin.text.n.p(str, "//")) {
                        str = "https:".concat(str);
                    }
                    String url2 = cmsInfoContent.getUrl();
                    if (url2 == null) {
                        url2 = "";
                    }
                    String gaCategory2 = cmsInfoContent.getGaCategory();
                    if (gaCategory2 == null) {
                        gaCategory2 = "";
                    }
                    String gaLabel2 = cmsInfoContent.getGaLabel();
                    if (gaLabel2 == null) {
                        gaLabel2 = "";
                    }
                    arrayList.add(new am.a(str, url2, gaCategory2, gaLabel2));
                }
            }
        }
        return new am.b(arrayList);
    }

    @Override // w7.x
    @NotNull
    public final List<am.b> b(@NotNull List<? extends CmsInfo> list) {
        throw a0.a.p(list, "entities", "undefined");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        CmsInfo entity = (CmsInfo) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("undefined");
    }
}
