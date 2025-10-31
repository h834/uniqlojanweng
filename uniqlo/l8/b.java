package l8;

import a2.p;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.navigation.entity.CmsResultEr;
import hr.a0;
import ir.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s7.j;
import w7.s;
import w7.x;
import w7.y;

/* compiled from: CmsERDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class b<CMS_ER_BUSINESS_MODEL> implements l8.a<CMS_ER_BUSINESS_MODEL> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final j f22330a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final a8.f f22331b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x<CMS_ER_BUSINESS_MODEL, CmsResultEr> f22332c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final l8.d f22333d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final y<CMS_ER_BUSINESS_MODEL> f22334e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f22335f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f22336g;

    @NotNull
    public final y<CMS_ER_BUSINESS_MODEL> h;

    /* compiled from: CmsERDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final a<T, R> f22337a = new a<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            CmsResultEr cmsResultEr = (CmsResultEr) it.getResult();
            if (cmsResultEr == null) {
                return new CmsResultEr();
            }
            return cmsResultEr;
        }
    }

    /* compiled from: CmsERDataManagerV1Impl.kt */
    /* renamed from: l8.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0289b<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<CMS_ER_BUSINESS_MODEL> f22338a;

        public C0289b(b<CMS_ER_BUSINESS_MODEL> bVar) {
            this.f22338a = bVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            CmsResultEr navigationResult = (CmsResultEr) obj;
            Intrinsics.checkNotNullParameter(navigationResult, "navigationResult");
            b<CMS_ER_BUSINESS_MODEL> bVar = this.f22338a;
            bVar.f22333d.c(navigationResult);
            bVar.f22334e.b(bVar.f22332c.a(navigationResult), "NAVIGATION");
            bVar.f22335f.c(Boolean.TRUE);
            bVar.f22336g.c(Boolean.FALSE);
        }
    }

    /* compiled from: CmsERDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class c<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<CMS_ER_BUSINESS_MODEL> f22339a;

        public c(b<CMS_ER_BUSINESS_MODEL> bVar) {
            this.f22339a = bVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b<CMS_ER_BUSINESS_MODEL> bVar = this.f22339a;
            bVar.f22336g.c(Boolean.FALSE);
            l8.d dVar = bVar.f22333d;
            if (dVar.a()) {
                bVar.f22334e.b(bVar.f22332c.a(dVar.b()), "NAVIGATION");
                bVar.f22335f.c(Boolean.TRUE);
            }
        }
    }

    /* compiled from: CmsERDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class d extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<CMS_ER_BUSINESS_MODEL> f22340a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(b<CMS_ER_BUSINESS_MODEL> bVar) {
            super(0);
            this.f22340a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f22340a.v0();
        }
    }

    /* compiled from: CmsERDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class e<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final e<T, R> f22341a = new e<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            CmsResultEr cmsResultEr = (CmsResultEr) it.getResult();
            if (cmsResultEr == null) {
                return new CmsResultEr();
            }
            return cmsResultEr;
        }
    }

    /* compiled from: CmsERDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class f<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<CMS_ER_BUSINESS_MODEL> f22342a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f22343b;

        public f(b<CMS_ER_BUSINESS_MODEL> bVar, String str) {
            this.f22342a = bVar;
            this.f22343b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            CmsResultEr plpResult = (CmsResultEr) obj;
            Intrinsics.checkNotNullParameter(plpResult, "plpResult");
            b<CMS_ER_BUSINESS_MODEL> bVar = this.f22342a;
            bVar.h.b(bVar.f22332c.a(plpResult), this.f22343b);
            bVar.f22336g.c(Boolean.FALSE);
        }
    }

    /* compiled from: CmsERDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class g<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<CMS_ER_BUSINESS_MODEL> f22344a;

        public g(b<CMS_ER_BUSINESS_MODEL> bVar) {
            this.f22344a = bVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            this.f22344a.f22336g.c(Boolean.FALSE);
        }
    }

    /* compiled from: CmsERDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class h extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<CMS_ER_BUSINESS_MODEL> f22345a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(b<CMS_ER_BUSINESS_MODEL> bVar) {
            super(0);
            this.f22345a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f22345a.a("");
        }
    }

    public b(@NotNull j cmsRemoteV1, @NotNull a8.f devicesDataManager, @NotNull x<CMS_ER_BUSINESS_MODEL, CmsResultEr> cmsMapperER, @NotNull l8.d localNavigationReader) {
        Intrinsics.checkNotNullParameter(cmsRemoteV1, "cmsRemoteV1");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(cmsMapperER, "cmsMapperER");
        Intrinsics.checkNotNullParameter(localNavigationReader, "localNavigationReader");
        this.f22330a = cmsRemoteV1;
        this.f22331b = devicesDataManager;
        this.f22332c = cmsMapperER;
        this.f22333d = localNavigationReader;
        this.f22334e = new y<>(0);
        tr.a<Boolean> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f22335f = D;
        tr.a<Boolean> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f22336g = D2;
        this.h = new y<>(0);
    }

    @Override // l8.a
    @NotNull
    public final wq.j<Boolean> A0() {
        tr.a<Boolean> aVar = this.f22336g;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // l8.a
    @NotNull
    public final wq.b a(@NotNull String path) {
        CMS_ER_BUSINESS_MODEL cms_er_business_model;
        boolean z10;
        Intrinsics.checkNotNullParameter(path, "plpPath");
        Boolean bool = Boolean.TRUE;
        tr.a<Boolean> aVar = this.f22336g;
        aVar.c(bool);
        y<CMS_ER_BUSINESS_MODEL> yVar = this.h;
        yVar.getClass();
        Intrinsics.checkNotNullParameter(path, "key");
        yVar.c();
        y<CMS_ER_BUSINESS_MODEL>.a aVar2 = yVar.f34100b.get(path);
        Boolean bool2 = null;
        if (aVar2 != null) {
            cms_er_business_model = aVar2.f34102a;
        } else {
            cms_er_business_model = null;
        }
        if (cms_er_business_model != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Boolean valueOf = Boolean.valueOf(z10);
        if (valueOf.booleanValue()) {
            bool2 = valueOf;
        }
        if (bool2 != null) {
            bool2.booleanValue();
            aVar.c(Boolean.FALSE);
            dr.f fVar = dr.f.f12276a;
            Intrinsics.checkNotNullExpressionValue(fVar, "complete(...)");
            return fVar;
        }
        j jVar = this.f22330a;
        jVar.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        w7.b bVar = jVar.f30564b;
        dr.j jVar2 = new dr.j(new ir.d(new ir.f(new n(s.d(jVar.f30563a.e(bVar.a(), bVar.B0(), bVar.getLocale(), path), jVar.f30565c), e.f22341a), new f(this, path)), new g(this)));
        Intrinsics.checkNotNullExpressionValue(jVar2, "ignoreElement(...)");
        return s.a(jVar2, this.f22331b, true, new h(this));
    }

    @Override // l8.a
    @NotNull
    public final wq.j<CMS_ER_BUSINESS_MODEL> b(@NotNull String plpPath) {
        Intrinsics.checkNotNullParameter(plpPath, "plpPath");
        a0 a0Var = new a0(this.h.a(plpPath));
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }

    @Override // l8.a
    @NotNull
    public final wq.j<CMS_ER_BUSINESS_MODEL> c() {
        a0 a0Var = new a0(this.f22334e.a("NAVIGATION"));
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }

    @Override // l8.a
    @NotNull
    public final wq.b v0() {
        CMS_ER_BUSINESS_MODEL cms_er_business_model;
        boolean z10;
        Boolean bool = Boolean.TRUE;
        tr.a<Boolean> aVar = this.f22336g;
        aVar.c(bool);
        y<CMS_ER_BUSINESS_MODEL> yVar = this.f22334e;
        yVar.getClass();
        Intrinsics.checkNotNullParameter("NAVIGATION", "key");
        yVar.c();
        y<CMS_ER_BUSINESS_MODEL>.a aVar2 = yVar.f34100b.get("NAVIGATION");
        Boolean bool2 = null;
        if (aVar2 != null) {
            cms_er_business_model = aVar2.f34102a;
        } else {
            cms_er_business_model = null;
        }
        if (cms_er_business_model != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Boolean valueOf = Boolean.valueOf(z10);
        if (valueOf.booleanValue()) {
            bool2 = valueOf;
        }
        if (bool2 != null) {
            bool2.booleanValue();
            this.f22335f.c(bool);
            aVar.c(Boolean.FALSE);
            dr.f fVar = dr.f.f12276a;
            Intrinsics.checkNotNullExpressionValue(fVar, "complete(...)");
            return fVar;
        }
        j jVar = this.f22330a;
        w7.b bVar = jVar.f30564b;
        dr.j jVar2 = new dr.j(new ir.d(new ir.f(new n(s.d(jVar.f30563a.a(bVar.a(), bVar.B0(), bVar.getLocale(), "navigation"), jVar.f30565c), a.f22337a), new C0289b(this)), new c(this)));
        Intrinsics.checkNotNullExpressionValue(jVar2, "ignoreElement(...)");
        return s.a(jVar2, this.f22331b, true, new d(this));
    }
}
