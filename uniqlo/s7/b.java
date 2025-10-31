package s7;

import a2.p;
import aj.t;
import android.content.SharedPreferences;
import com.fastretailing.data.cms.entity.CmsInfoResultSpa;
import com.fastretailing.data.cms.entity.CmsV2;
import com.fastretailing.data.common.entity.SPAResponseT;
import hr.a0;
import ir.n;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;
import w7.s;
import w7.x;
import zr.b0;
import zr.z;

/* compiled from: CmsDataManagerNormalImpl.kt */
/* loaded from: classes.dex */
public final class b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> implements s7.a<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final i f30497a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final j f30498b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x<LIST_BUSINESS_MODEL, CmsV2> f30499c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final x<LIST_BUSINESS_MODEL, u7.a> f30500d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f30501e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final a8.f f30502f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final x<PDP_CMS_BUSINESS_MODEL, CmsInfoResultSpa> f30503g;

    @NotNull
    public final tr.b<Pair<List<String>, Boolean>> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<List<String>, LIST_BUSINESS_MODEL>> f30504i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.a<LIST_BUSINESS_MODEL> f30505j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final tr.a<PDP_CMS_BUSINESS_MODEL> f30506k;

    /* compiled from: CmsDataManagerNormalImpl.kt */
    /* loaded from: classes.dex */
    public static final class a<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final a<T, R> f30507a = new a<>();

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

    /* compiled from: CmsDataManagerNormalImpl.kt */
    /* renamed from: s7.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0427b<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30508a;

        public C0427b(b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> bVar) {
            this.f30508a = bVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            CmsInfoResultSpa it = (CmsInfoResultSpa) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> bVar = this.f30508a;
            bVar.f30506k.c(bVar.f30503g.a(it));
        }
    }

    /* compiled from: CmsDataManagerNormalImpl.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30509a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> bVar) {
            super(0);
            this.f30509a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f30509a.c0();
        }
    }

    /* compiled from: CmsDataManagerNormalImpl.kt */
    /* loaded from: classes.dex */
    public static final class d<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final d<T, R> f30510a = new d<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            return wq.j.p(((Pair) obj).f21784a);
        }
    }

    /* compiled from: CmsDataManagerNormalImpl.kt */
    /* loaded from: classes.dex */
    public static final class e<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30511a;

        public e(b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> bVar) {
            this.f30511a = bVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            boolean z10;
            u7.e eVar;
            List<u7.d> c10;
            u7.a item = (u7.a) obj;
            Intrinsics.checkNotNullParameter(item, "cms");
            ArrayList arrayList = new ArrayList();
            u7.b a10 = item.a();
            if (a10 != null) {
                List<u7.e> a11 = a10.a();
                if (a11 != null && (!a11.isEmpty())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (eVar = (u7.e) z.v(a11)) != null && (c10 = eVar.c()) != null) {
                    Iterator<T> it = c10.iterator();
                    while (it.hasNext()) {
                        String c11 = ((u7.d) it.next()).c();
                        if (c11 != null) {
                            arrayList.add(r.S(c11).toString());
                        }
                    }
                }
            }
            b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> bVar = this.f30511a;
            bVar.f30501e.edit().putString("key_genders_string_for_spinner", z.z(arrayList, ",", null, null, null, 62)).apply();
            bVar.h.c(new Pair<>(z.M(arrayList), Boolean.valueOf(bVar.f30501e.getBoolean("key_show_home_tutorial", true))));
            bVar.f30504i.c(new Pair<>(z.M(arrayList), bVar.f30500d.a(item)));
            i iVar = bVar.f30497a;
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
        }
    }

    /* compiled from: CmsDataManagerNormalImpl.kt */
    /* loaded from: classes.dex */
    public static final class f extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30512a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f30513b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> bVar, boolean z10) {
            super(0);
            this.f30512a = bVar;
            this.f30513b = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f30512a.B0(this.f30513b);
        }
    }

    /* compiled from: CmsDataManagerNormalImpl.kt */
    /* loaded from: classes.dex */
    public static final class g<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30514a;

        public g(b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> bVar) {
            this.f30514a = bVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            CmsV2 it = (CmsV2) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> bVar = this.f30514a;
            bVar.f30505j.c(bVar.f30499c.a(it));
        }
    }

    /* compiled from: CmsDataManagerNormalImpl.kt */
    /* loaded from: classes.dex */
    public static final class h extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> f30515a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f30516b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(b<LIST_BUSINESS_MODEL, TICKER_BUSINESS_MODEL, CATEGORY_BUSINESS_MODEL, BANNER_BUSINESS_MODEL, PDP_CMS_BUSINESS_MODEL> bVar, boolean z10) {
            super(0);
            this.f30515a = bVar;
            this.f30516b = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f30515a.C0(this.f30516b);
        }
    }

    public b(@NotNull i local, @NotNull j remote, @NotNull x<LIST_BUSINESS_MODEL, CmsV2> cmsMapper, @NotNull x<LIST_BUSINESS_MODEL, u7.a> cmsMapperEr, @NotNull SharedPreferences sharedPreferences, @NotNull a8.f devicesDataManager, @NotNull x<PDP_CMS_BUSINESS_MODEL, CmsInfoResultSpa> tickerMapper) {
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(cmsMapper, "cmsMapper");
        Intrinsics.checkNotNullParameter(cmsMapperEr, "cmsMapperEr");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(tickerMapper, "tickerMapper");
        this.f30497a = local;
        this.f30498b = remote;
        this.f30499c = cmsMapper;
        this.f30500d = cmsMapperEr;
        this.f30501e = sharedPreferences;
        this.f30502f = devicesDataManager;
        this.f30503g = tickerMapper;
        this.h = androidx.activity.b.l("create(...)");
        tr.a<Pair<List<String>, LIST_BUSINESS_MODEL>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f30504i = D;
        tr.a<LIST_BUSINESS_MODEL> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f30505j = D2;
        tr.a<PDP_CMS_BUSINESS_MODEL> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.f30506k = D3;
    }

    @Override // s7.a
    @NotNull
    public final wq.b A0() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // s7.a
    @NotNull
    public final wq.b B0(boolean z10) {
        j jVar = this.f30498b;
        w7.b bVar = jVar.f30564b;
        return s.a(ag.x.d(new ir.f(s.d(jVar.f30563a.c(bVar.a(), bVar.B0(), bVar.getLocale(), "home"), jVar.f30565c), new e(this)), "ignoreElement(...)"), this.f30502f, z10, new f(this, z10));
    }

    @Override // s7.a
    @NotNull
    public final wq.b C0(boolean z10) {
        j jVar = this.f30498b;
        w7.b bVar = jVar.f30564b;
        return s.a(ag.x.d(new ir.f(s.d(jVar.f30563a.b(bVar.a(), bVar.B0(), bVar.getLocale()), jVar.f30565c), new g(this)), "ignoreElement(...)"), this.f30502f, z10, new h(this, z10));
    }

    @Override // s7.a
    @NotNull
    public final wq.b D0(@NotNull String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // s7.a
    @NotNull
    public final a0 E0() {
        tr.a<LIST_BUSINESS_MODEL> aVar = this.f30505j;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // s7.a
    @NotNull
    public final wq.j<Pair<List<String>, LIST_BUSINESS_MODEL>> F0() {
        tr.a<Pair<List<String>, LIST_BUSINESS_MODEL>> aVar = this.f30504i;
        aVar.getClass();
        hr.g t7 = new a0(aVar).t(new Pair(a(), b()));
        Intrinsics.checkNotNullExpressionValue(t7, "startWithItem(...)");
        return t7;
    }

    @Override // s7.a
    @NotNull
    public final hr.g G0() {
        Object obj;
        tr.b<Pair<List<String>, Boolean>> bVar = this.h;
        bVar.getClass();
        a0 a0Var = new a0(bVar);
        SharedPreferences sharedPreferences = this.f30501e;
        String string = sharedPreferences.getString("key_genders_string_for_spinner", "");
        if (string == null || (obj = r.L(string, new String[]{","})) == null) {
            obj = b0.f39229a;
        }
        hr.g t7 = a0Var.t(new Pair(obj, Boolean.valueOf(sharedPreferences.getBoolean("key_show_home_tutorial", true))));
        Intrinsics.checkNotNullExpressionValue(t7, "startWithItem(...)");
        return t7;
    }

    @Override // s7.a
    @NotNull
    public final wq.j<List<String>> L() {
        tr.a<Pair<List<String>, LIST_BUSINESS_MODEL>> aVar = this.f30504i;
        aVar.getClass();
        wq.j m4 = new a0(aVar).t(new Pair(a(), b())).m(d.f30510a);
        Intrinsics.checkNotNullExpressionValue(m4, "flatMap(...)");
        return m4;
    }

    @Override // s7.a
    @NotNull
    public final wq.j<TICKER_BUSINESS_MODEL> S() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    public final List<String> a() {
        List<String> L;
        String string = this.f30501e.getString("key_genders_string_for_spinner", "");
        if (string == null || (L = r.L(string, new String[]{","})) == null) {
            return b0.f39229a;
        }
        return L;
    }

    public final LIST_BUSINESS_MODEL b() {
        u7.a aVar;
        i iVar = this.f30497a;
        File file = iVar.f30561a;
        try {
            if (file.exists()) {
                FileReader fileReader = new FileReader(file);
                try {
                    try {
                        Object b9 = iVar.f30562b.b(fileReader, u7.a.class);
                        Intrinsics.c(b9);
                        aVar = (u7.a) b9;
                    } catch (Exception unused) {
                        aVar = new u7.a();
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
                aVar = new u7.a();
            }
        } catch (Exception unused2) {
            aVar = new u7.a();
        }
        return this.f30500d.a(aVar);
    }

    @Override // s7.a
    @NotNull
    public final wq.b c0() {
        j jVar = this.f30498b;
        w7.b bVar = jVar.f30564b;
        return s.a(ag.x.d(new ir.f(new n(s.d(jVar.f30563a.d(bVar.a(), bVar.B0(), bVar.getLocale()), jVar.f30565c), a.f30507a), new C0427b(this)), "ignoreElement(...)"), this.f30502f, true, new c(this));
    }

    @Override // s7.a
    @NotNull
    public final wq.j<String> h0() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // s7.a
    @NotNull
    public final dr.h j0() {
        dr.h hVar = new dr.h(new l7.b(this, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // s7.a
    public final void n0(@NotNull String ticker) {
        Intrinsics.checkNotNullParameter(ticker, "ticker");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // s7.a
    @NotNull
    public final wq.j<Pair<String, CATEGORY_BUSINESS_MODEL>> q0(@NotNull String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // s7.a
    @NotNull
    public final wq.j<BANNER_BUSINESS_MODEL> t0() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // s7.a
    @NotNull
    public final wq.j<PDP_CMS_BUSINESS_MODEL> x0() {
        tr.a<PDP_CMS_BUSINESS_MODEL> aVar = this.f30506k;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // s7.a
    public final void y0(@NotNull List<String> genders) {
        Intrinsics.checkNotNullParameter(genders, "genders");
    }

    @Override // s7.a
    @NotNull
    public final wq.b z0() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
