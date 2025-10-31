package s7;

import a2.p;
import aj.t;
import android.content.SharedPreferences;
import com.fastretailing.data.cms.entity.CmsInfoBodySpa;
import com.fastretailing.data.cms.entity.CmsInfoChildren;
import com.fastretailing.data.cms.entity.CmsInfoResultSpa;
import com.fastretailing.data.cms.entity.CmsInfoResultSpaList;
import com.fastretailing.data.cms.entity.CmsMembershipBannerSpa;
import com.fastretailing.data.common.entity.SPAResponseT;
import hr.a0;
import hr.f0;
import ir.n;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;
import w7.x;
import w7.y;
import zr.b0;
import zr.o;
import zr.q;
import zr.z;

/* compiled from: CmsDataManagerResponsiveImpl.kt */
/* loaded from: classes.dex */
public final class d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> implements s7.a<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final s7.i f30519a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k f30520b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x<LIST_BUSINESS_MODEL, CmsInfoResultSpaList> f30521c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final x<CATEGORY_BUSINESS_MODEL, LIST_BUSINESS_MODEL> f30522d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final x<TICKER_BUSINESS_MODEL, CmsInfoChildren> f30523e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final x<BANNER_BUSINESS_MODEL, CmsMembershipBannerSpa> f30524f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f30525g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public List<String> f30526i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<List<String>, Boolean>> f30527j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<List<String>, LIST_BUSINESS_MODEL>> f30528k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final tr.a<List<String>> f30529l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final y<CATEGORY_BUSINESS_MODEL> f30530m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final tr.a<LIST_BUSINESS_MODEL> f30531n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final tr.a<TICKER_BUSINESS_MODEL> f30532o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final tr.a<String> f30533p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.a<BANNER_BUSINESS_MODEL> f30534q;

    /* compiled from: CmsDataManagerResponsiveImpl.kt */
    /* loaded from: classes.dex */
    public static final class a<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f30535a;

        public a(String str) {
            this.f30535a = str;
        }

        @Override // yq.j
        public final Object apply(Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new Pair(this.f30535a, it);
        }
    }

    /* compiled from: CmsDataManagerResponsiveImpl.kt */
    /* loaded from: classes.dex */
    public static final class b<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30536a;

        public b(d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar) {
            this.f30536a = dVar;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            CmsInfoResultSpaList cmsInfoResultSpaList;
            d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar = this.f30536a;
            List<String> list = dVar.f30526i;
            s7.i iVar = dVar.f30519a;
            File file = iVar.f30561a;
            try {
                if (file.exists()) {
                    FileReader fileReader = new FileReader(file);
                    try {
                        try {
                            Object b9 = iVar.f30562b.b(fileReader, CmsInfoResultSpaList.class);
                            Intrinsics.c(b9);
                            cmsInfoResultSpaList = (CmsInfoResultSpaList) b9;
                        } catch (Exception unused) {
                            cmsInfoResultSpaList = new CmsInfoResultSpaList(b0.f39229a, false, 2, null);
                        }
                        t.F(fileReader, null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            t.F(fileReader, th2);
                            throw th3;
                        }
                    }
                } else {
                    cmsInfoResultSpaList = new CmsInfoResultSpaList(b0.f39229a, false, 2, null);
                }
            } catch (Exception unused2) {
                cmsInfoResultSpaList = new CmsInfoResultSpaList(b0.f39229a, false, 2, null);
            }
            return new Pair(list, dVar.f30521c.a(cmsInfoResultSpaList));
        }
    }

    /* compiled from: CmsDataManagerResponsiveImpl.kt */
    /* loaded from: classes.dex */
    public static final class c<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30537a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f30538b;

        public c(d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar, String str) {
            this.f30537a = dVar;
            this.f30538b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar = this.f30537a;
            x<LIST_BUSINESS_MODEL, CmsInfoResultSpaList> xVar = dVar.f30521c;
            CmsInfoResultSpa cmsInfoResultSpa = (CmsInfoResultSpa) it.getResult();
            if (cmsInfoResultSpa == null) {
                cmsInfoResultSpa = new CmsInfoResultSpa();
            }
            dVar.f30530m.b(dVar.f30522d.a(xVar.a(new CmsInfoResultSpaList(o.b(cmsInfoResultSpa), false, 2, null))), this.f30538b);
        }
    }

    /* compiled from: CmsDataManagerResponsiveImpl.kt */
    /* renamed from: s7.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0428d<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30539a;

        public C0428d(d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar) {
            this.f30539a = dVar;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            ArrayList arrayList;
            Object[] it = (Object[]) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it != null) {
                arrayList = new ArrayList();
                for (Object obj2 : it) {
                    if (obj2 instanceof CmsInfoResultSpa) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            CmsInfoResultSpaList item = new CmsInfoResultSpaList(arrayList, false, 2, null);
            d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar = this.f30539a;
            s7.i iVar = dVar.f30519a;
            iVar.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            try {
                FileWriter fileWriter = new FileWriter(iVar.f30561a, false);
                try {
                    iVar.f30562b.k(item, fileWriter);
                    Unit unit = Unit.f21786a;
                    t.F(fileWriter, null);
                } finally {
                }
            } catch (IOException unused) {
            }
            dVar.f30527j.c(new Pair<>(dVar.f30526i, Boolean.valueOf(dVar.f30525g.getBoolean("key_show_home_tutorial", true))));
            dVar.f30528k.c(new Pair<>(dVar.f30526i, dVar.f30521c.a(item)));
            return Unit.f21786a;
        }
    }

    /* compiled from: CmsDataManagerResponsiveImpl.kt */
    /* loaded from: classes.dex */
    public static final class e<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final e<T, R> f30540a = new e<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            CmsInfoResultSpa cmsInfoResultSpa = (CmsInfoResultSpa) it.getResult();
            if (cmsInfoResultSpa == null) {
                return new CmsInfoResultSpa();
            }
            return cmsInfoResultSpa;
        }
    }

    /* compiled from: CmsDataManagerResponsiveImpl.kt */
    /* loaded from: classes.dex */
    public static final class f<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30541a;

        public f(d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar) {
            this.f30541a = dVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            SPAResponseT response = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(response, "response");
            CmsMembershipBannerSpa cmsMembershipBannerSpa = (CmsMembershipBannerSpa) response.getResult();
            if (cmsMembershipBannerSpa != null) {
                d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar = this.f30541a;
                dVar.f30534q.c(dVar.f30524f.a(cmsMembershipBannerSpa));
            }
        }
    }

    /* compiled from: CmsDataManagerResponsiveImpl.kt */
    /* loaded from: classes.dex */
    public static final class g<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final g<T, R> f30542a = new g<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            CmsInfoResultSpa cmsInfoResultSpa = (CmsInfoResultSpa) it.getResult();
            if (cmsInfoResultSpa == null) {
                return new CmsInfoResultSpa();
            }
            return cmsInfoResultSpa;
        }
    }

    /* compiled from: CmsDataManagerResponsiveImpl.kt */
    /* loaded from: classes.dex */
    public static final class h<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30543a;

        public h(d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar) {
            this.f30543a = dVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            CmsInfoResultSpa it = (CmsInfoResultSpa) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar = this.f30543a;
            dVar.f30531n.c(dVar.f30521c.a(new CmsInfoResultSpaList(o.b(it), true)));
        }
    }

    /* compiled from: CmsDataManagerResponsiveImpl.kt */
    /* loaded from: classes.dex */
    public static final class i<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final i<T, R> f30544a = new i<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            CmsInfoResultSpa cmsInfoResultSpa = (CmsInfoResultSpa) it.getResult();
            if (cmsInfoResultSpa == null) {
                return new CmsInfoResultSpa();
            }
            return cmsInfoResultSpa;
        }
    }

    /* compiled from: CmsDataManagerResponsiveImpl.kt */
    /* loaded from: classes.dex */
    public static final class j<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30545a;

        public j(d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar) {
            this.f30545a = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.e
        public final void accept(Object obj) {
            CmsInfoResultSpa it = (CmsInfoResultSpa) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            d<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> dVar = this.f30545a;
            dVar.f30532o.c(dVar.f30523e.a(z.t(((CmsInfoBodySpa) z.t(it.getBody())).getChildren())));
        }
    }

    public d(@NotNull s7.i local, @NotNull k remote, @NotNull x<LIST_BUSINESS_MODEL, CmsInfoResultSpaList> cmsMapper, @NotNull x<CATEGORY_BUSINESS_MODEL, LIST_BUSINESS_MODEL> cmsToCategoryMapper, @NotNull x<TICKER_BUSINESS_MODEL, CmsInfoChildren> tickerMapper, @NotNull x<BANNER_BUSINESS_MODEL, CmsMembershipBannerSpa> bannerMapper, @NotNull SharedPreferences sharedPreferences, boolean z10) {
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(cmsMapper, "cmsMapper");
        Intrinsics.checkNotNullParameter(cmsToCategoryMapper, "cmsToCategoryMapper");
        Intrinsics.checkNotNullParameter(tickerMapper, "tickerMapper");
        Intrinsics.checkNotNullParameter(bannerMapper, "bannerMapper");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f30519a = local;
        this.f30520b = remote;
        this.f30521c = cmsMapper;
        this.f30522d = cmsToCategoryMapper;
        this.f30523e = tickerMapper;
        this.f30524f = bannerMapper;
        this.f30525g = sharedPreferences;
        this.h = z10;
        this.f30526i = b0.f39229a;
        this.f30527j = androidx.activity.b.l("create(...)");
        tr.a<Pair<List<String>, LIST_BUSINESS_MODEL>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f30528k = D;
        tr.a<List<String>> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f30529l = D2;
        this.f30530m = new y<>(0);
        tr.a<LIST_BUSINESS_MODEL> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.f30531n = D3;
        tr.a<TICKER_BUSINESS_MODEL> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.f30532o = D4;
        tr.a<String> D5 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D5, "create(...)");
        this.f30533p = D5;
        tr.a<BANNER_BUSINESS_MODEL> D6 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D6, "create(...)");
        this.f30534q = D6;
    }

    @Override // s7.a
    @NotNull
    public final wq.b A0() {
        k kVar = this.f30520b;
        w7.b bVar = kVar.f30567b;
        return ag.x.d(new ir.f(new n(s.f(kVar.f30566a.b(bVar.B0(), bVar.getLocale(), "/app/membership/information", bVar.b(true)), kVar.f30568c), i.f30544a), new j(this)), "ignoreElement(...)");
    }

    @Override // s7.a
    @NotNull
    public final wq.b B0(boolean z10) {
        String k10;
        List<String> list = this.f30526i;
        ArrayList arrayList = new ArrayList(q.i(list));
        for (String str : list) {
            if (Intrinsics.a(str, "top")) {
                k10 = "/";
            } else {
                k10 = a0.a.k("/", str);
            }
            if (this.h) {
                k10 = a0.f.i("/", str, "canarytest");
            }
            arrayList.add(new n(this.f30520b.a(k10), e.f30540a));
        }
        dr.j jVar = new dr.j(new ir.x(arrayList, new C0428d(this)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return jVar;
    }

    @Override // s7.a
    @NotNull
    public final wq.b C0(boolean z10) {
        k kVar = this.f30520b;
        w7.b bVar = kVar.f30567b;
        return ag.x.d(new ir.f(new n(s.f(kVar.f30566a.b(bVar.B0(), bVar.getLocale(), "/notification/message", bVar.b(true)), kVar.f30568c), g.f30542a), new h(this)), "ignoreElement(...)");
    }

    @Override // s7.a
    @NotNull
    public final wq.b D0(@NotNull String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        StringBuilder sb2 = new StringBuilder("/app/");
        String lowerCase = gender.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        sb2.append(lowerCase);
        sb2.append("-categorymenu");
        return ag.x.d(new ir.f(this.f30520b.a(sb2.toString()), new c(this, gender)), "ignoreElement(...)");
    }

    @Override // s7.a
    @NotNull
    public final a0 E0() {
        tr.a<LIST_BUSINESS_MODEL> aVar = this.f30531n;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // s7.a
    @NotNull
    public final wq.j<Pair<List<String>, LIST_BUSINESS_MODEL>> F0() {
        tr.a<Pair<List<String>, LIST_BUSINESS_MODEL>> aVar = this.f30528k;
        aVar.getClass();
        f0 f0Var = new f0(new a0(aVar).r(sr.a.f31337c), new b(this));
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // s7.a
    @NotNull
    public final hr.g G0() {
        tr.b<Pair<List<String>, Boolean>> bVar = this.f30527j;
        bVar.getClass();
        hr.g t7 = new a0(bVar).t(new Pair(this.f30526i, Boolean.valueOf(this.f30525g.getBoolean("key_show_home_tutorial", true))));
        Intrinsics.checkNotNullExpressionValue(t7, "startWithItem(...)");
        return t7;
    }

    @Override // s7.a
    @NotNull
    public final wq.j<List<String>> L() {
        tr.a<List<String>> aVar = this.f30529l;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // s7.a
    @NotNull
    public final wq.j<TICKER_BUSINESS_MODEL> S() {
        tr.a<TICKER_BUSINESS_MODEL> aVar = this.f30532o;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // s7.a
    @NotNull
    public final wq.b c0() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // s7.a
    @NotNull
    public final wq.j<String> h0() {
        tr.a<String> aVar = this.f30533p;
        aVar.getClass();
        a0 a0Var = new a0(aVar);
        String str = "";
        String string = this.f30525g.getString("key_ticker", "");
        if (string != null) {
            str = string;
        }
        hr.g t7 = a0Var.t(str);
        Intrinsics.checkNotNullExpressionValue(t7, "startWithItem(...)");
        return t7;
    }

    @Override // s7.a
    @NotNull
    public final dr.h j0() {
        dr.h hVar = new dr.h(new s7.c(this, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // s7.a
    public final void n0(@NotNull String ticker) {
        Intrinsics.checkNotNullParameter(ticker, "ticker");
        a0.a.r(this.f30525g, "key_ticker", ticker);
    }

    @Override // s7.a
    @NotNull
    public final wq.j<Pair<String, CATEGORY_BUSINESS_MODEL>> q0(@NotNull String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        f0 f0Var = new f0(this.f30530m.a(gender), new a(gender));
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // s7.a
    @NotNull
    public final wq.j<BANNER_BUSINESS_MODEL> t0() {
        tr.a<BANNER_BUSINESS_MODEL> aVar = this.f30534q;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // s7.a
    @NotNull
    public final wq.j<PDP_CMS_BUSINESS_MODEL> x0() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // s7.a
    public final void y0(@NotNull List<String> genders) {
        Intrinsics.checkNotNullParameter(genders, "genders");
        this.f30526i = genders;
        this.f30529l.c(genders);
    }

    @Override // s7.a
    @NotNull
    public final wq.b z0() {
        k kVar = this.f30520b;
        w7.b bVar = kVar.f30567b;
        return ag.x.d(new ir.f(s.f(kVar.f30566a.a(bVar.B0(), bVar.getLocale()), kVar.f30568c), new f(this)), "ignoreElement(...)");
    }
}
