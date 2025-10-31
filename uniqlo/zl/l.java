package zl;

import com.fastretailing.data.cms.entity.CmsInfoBodySpa;
import com.fastretailing.data.cms.entity.CmsInfoContentSpa;
import com.fastretailing.data.cms.entity.CmsInfoResultSpa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoContentV2Mapper.kt */
/* loaded from: classes2.dex */
public final class l implements w7.x<am.b, CmsInfoResultSpa> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k7.b f38722a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f38723b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final yr.d f38724c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final yr.d f38725d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final yr.d f38726e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final yr.d f38727f;

    /* compiled from: CmsInfoContentV2Mapper.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<String> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            l.this.f38722a.f();
            return "https://";
        }
    }

    /* compiled from: CmsInfoContentV2Mapper.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return l.this.f38723b.getLocale();
        }
    }

    /* compiled from: CmsInfoContentV2Mapper.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return l.this.f38722a.d();
        }
    }

    /* compiled from: CmsInfoContentV2Mapper.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return l.this.f38722a.f20611b;
        }
    }

    public l(@NotNull k7.b endpoint, @NotNull w7.b apiParameter) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        this.f38722a = endpoint;
        this.f38723b = apiParameter;
        this.f38724c = yr.e.a(new a());
        this.f38725d = yr.e.a(new c());
        this.f38726e = yr.e.a(new d());
        this.f38727f = yr.e.a(new b());
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017f A[SYNTHETIC] */
    @Override // w7.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final am.b a(CmsInfoResultSpa cmsInfoResultSpa) {
        Iterator it;
        List list;
        Iterator it2;
        Iterator it3;
        List list2;
        List<CmsInfoContentSpa> children;
        Iterator it4;
        Iterator it5;
        List list3;
        List<CmsInfoContentSpa> children2;
        CmsInfoContentSpa cmsInfoContentSpa;
        boolean z10;
        String str;
        boolean a10;
        boolean a11;
        CmsInfoResultSpa entity = cmsInfoResultSpa;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<CmsInfoBodySpa> body = entity.getBody();
        ArrayList arrayList = new ArrayList();
        for (Object obj : body) {
            if (Intrinsics.a(((CmsInfoBodySpa) obj).get_type(), "CmsContentsCard")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            List<CmsInfoContentSpa> content = ((CmsInfoBodySpa) it6.next()).getContent();
            if (content != null) {
                List arrayList3 = new ArrayList();
                Iterator it7 = content.iterator();
                while (it7.hasNext()) {
                    CmsInfoContentSpa cmsInfoContentSpa2 = (CmsInfoContentSpa) it7.next();
                    if (Intrinsics.a(cmsInfoContentSpa2.get_type(), "CmsMediaCarousel") && (children = cmsInfoContentSpa2.getChildren()) != null) {
                        list2 = new ArrayList();
                        for (CmsInfoContentSpa cmsInfoContentSpa3 : children) {
                            if (Intrinsics.a(cmsInfoContentSpa3.get_type(), "CmsLink") && (children2 = cmsInfoContentSpa3.getChildren()) != null && (cmsInfoContentSpa = (CmsInfoContentSpa) zr.z.v(children2)) != null) {
                                String url = cmsInfoContentSpa3.getUrl();
                                String gaLabel = cmsInfoContentSpa3.getGaLabel();
                                String gaCategory = cmsInfoContentSpa3.getGaCategory();
                                if (Intrinsics.a(cmsInfoContentSpa.get_type(), "CmsImage")) {
                                    String smallMediumImageUrl = cmsInfoContentSpa.getSmallMediumImageUrl();
                                    if (smallMediumImageUrl != null && smallMediumImageUrl.length() != 0) {
                                        z10 = false;
                                    } else {
                                        z10 = true;
                                    }
                                    if (!z10 && !kotlin.text.n.p(smallMediumImageUrl, "https:")) {
                                        smallMediumImageUrl = "https:".concat(smallMediumImageUrl);
                                    }
                                    if (smallMediumImageUrl == null) {
                                        smallMediumImageUrl = "";
                                    }
                                    if (url == null) {
                                        str = "";
                                    } else {
                                        str = url;
                                    }
                                    it4 = it6;
                                    it5 = it7;
                                    String str2 = ((String) this.f38725d.getValue()) + "/" + ((String) this.f38726e.getValue()) + "/" + ((String) this.f38727f.getValue());
                                    if (Intrinsics.a(str, "/")) {
                                        a10 = true;
                                    } else {
                                        a10 = Intrinsics.a(str, str2);
                                    }
                                    if (a10) {
                                        a11 = true;
                                    } else {
                                        a11 = Intrinsics.a(str, str2 + "/");
                                    }
                                    if (a11) {
                                        url = d("/app/home");
                                    } else if (!kotlin.text.n.p(str, (String) this.f38724c.getValue())) {
                                        url = d(str);
                                    }
                                    if (url == null) {
                                        url = "";
                                    }
                                    if (gaLabel == null) {
                                        gaLabel = "";
                                    }
                                    if (gaCategory == null) {
                                        gaCategory = "";
                                    }
                                    list3 = zr.o.b(new am.a(smallMediumImageUrl, url, gaCategory, gaLabel));
                                    if (list3 != null) {
                                        list3 = zr.b0.f39229a;
                                    }
                                    zr.u.l(list3, list2);
                                    it6 = it4;
                                    it7 = it5;
                                }
                            }
                            it4 = it6;
                            it5 = it7;
                            list3 = null;
                            if (list3 != null) {
                            }
                            zr.u.l(list3, list2);
                            it6 = it4;
                            it7 = it5;
                        }
                        it2 = it6;
                        it3 = it7;
                    } else {
                        it2 = it6;
                        it3 = it7;
                        list2 = null;
                    }
                    if (list2 == null) {
                        list2 = zr.b0.f39229a;
                    }
                    zr.u.l(list2, arrayList3);
                    it6 = it2;
                    it7 = it3;
                }
                it = it6;
                list = arrayList3;
            } else {
                it = it6;
                list = null;
            }
            if (list == null) {
                list = zr.b0.f39229a;
            }
            zr.u.l(list, arrayList2);
            it6 = it;
        }
        return new am.b(arrayList2);
    }

    @Override // w7.x
    @NotNull
    public final List<am.b> b(@NotNull List<? extends CmsInfoResultSpa> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        CmsInfoResultSpa entity = (CmsInfoResultSpa) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    public final String d(String str) {
        boolean p10 = kotlin.text.n.p(str, "/");
        yr.d dVar = this.f38727f;
        yr.d dVar2 = this.f38726e;
        yr.d dVar3 = this.f38725d;
        if (p10) {
            return ((String) dVar3.getValue()) + "/" + ((String) dVar2.getValue()) + "/" + ((String) dVar.getValue()) + str;
        }
        String str2 = (String) dVar3.getValue();
        String str3 = (String) dVar2.getValue();
        String str4 = (String) dVar.getValue();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("/");
        sb2.append(str3);
        sb2.append("/");
        sb2.append(str4);
        return a0.a.n(sb2, "/", str);
    }
}
