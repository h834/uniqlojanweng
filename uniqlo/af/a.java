package af;

import af.f0;

/* compiled from: AutoCrashlyticsReportEncoder.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f474a = new a();

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: af.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0002a implements jf.c<f0.a.AbstractC0003a> {

        /* renamed from: a, reason: collision with root package name */
        public static final C0002a f475a = new C0002a();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f476b = jf.b.a("arch");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f477c = jf.b.a("libraryName");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f478d = jf.b.a("buildId");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.a.AbstractC0003a abstractC0003a = (f0.a.AbstractC0003a) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f476b, abstractC0003a.a());
            dVar2.e(f477c, abstractC0003a.c());
            dVar2.e(f478d, abstractC0003a.b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class b implements jf.c<f0.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f479a = new b();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f480b = jf.b.a("pid");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f481c = jf.b.a("processName");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f482d = jf.b.a("reasonCode");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f483e = jf.b.a("importance");

        /* renamed from: f, reason: collision with root package name */
        public static final jf.b f484f = jf.b.a("pss");

        /* renamed from: g, reason: collision with root package name */
        public static final jf.b f485g = jf.b.a("rss");
        public static final jf.b h = jf.b.a("timestamp");

        /* renamed from: i, reason: collision with root package name */
        public static final jf.b f486i = jf.b.a("traceFile");

        /* renamed from: j, reason: collision with root package name */
        public static final jf.b f487j = jf.b.a("buildIdMappingForArch");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.a aVar = (f0.a) obj;
            jf.d dVar2 = dVar;
            dVar2.d(f480b, aVar.c());
            dVar2.e(f481c, aVar.d());
            dVar2.d(f482d, aVar.f());
            dVar2.d(f483e, aVar.b());
            dVar2.b(f484f, aVar.e());
            dVar2.b(f485g, aVar.g());
            dVar2.b(h, aVar.h());
            dVar2.e(f486i, aVar.i());
            dVar2.e(f487j, aVar.a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class c implements jf.c<f0.c> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f488a = new c();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f489b = jf.b.a("key");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f490c = jf.b.a("value");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.c cVar = (f0.c) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f489b, cVar.a());
            dVar2.e(f490c, cVar.b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class d implements jf.c<f0> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f491a = new d();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f492b = jf.b.a("sdkVersion");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f493c = jf.b.a("gmpAppId");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f494d = jf.b.a("platform");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f495e = jf.b.a("installationUuid");

        /* renamed from: f, reason: collision with root package name */
        public static final jf.b f496f = jf.b.a("firebaseInstallationId");

        /* renamed from: g, reason: collision with root package name */
        public static final jf.b f497g = jf.b.a("firebaseAuthenticationToken");
        public static final jf.b h = jf.b.a("appQualitySessionId");

        /* renamed from: i, reason: collision with root package name */
        public static final jf.b f498i = jf.b.a("buildVersion");

        /* renamed from: j, reason: collision with root package name */
        public static final jf.b f499j = jf.b.a("displayVersion");

        /* renamed from: k, reason: collision with root package name */
        public static final jf.b f500k = jf.b.a("session");

        /* renamed from: l, reason: collision with root package name */
        public static final jf.b f501l = jf.b.a("ndkPayload");

        /* renamed from: m, reason: collision with root package name */
        public static final jf.b f502m = jf.b.a("appExitInfo");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0 f0Var = (f0) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f492b, f0Var.k());
            dVar2.e(f493c, f0Var.g());
            dVar2.d(f494d, f0Var.j());
            dVar2.e(f495e, f0Var.h());
            dVar2.e(f496f, f0Var.f());
            dVar2.e(f497g, f0Var.e());
            dVar2.e(h, f0Var.b());
            dVar2.e(f498i, f0Var.c());
            dVar2.e(f499j, f0Var.d());
            dVar2.e(f500k, f0Var.l());
            dVar2.e(f501l, f0Var.i());
            dVar2.e(f502m, f0Var.a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class e implements jf.c<f0.d> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f503a = new e();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f504b = jf.b.a("files");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f505c = jf.b.a("orgId");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.d dVar2 = (f0.d) obj;
            jf.d dVar3 = dVar;
            dVar3.e(f504b, dVar2.a());
            dVar3.e(f505c, dVar2.b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class f implements jf.c<f0.d.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final f f506a = new f();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f507b = jf.b.a("filename");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f508c = jf.b.a("contents");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.d.a aVar = (f0.d.a) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f507b, aVar.b());
            dVar2.e(f508c, aVar.a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class g implements jf.c<f0.e.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final g f509a = new g();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f510b = jf.b.a("identifier");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f511c = jf.b.a("version");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f512d = jf.b.a("displayVersion");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f513e = jf.b.a("organization");

        /* renamed from: f, reason: collision with root package name */
        public static final jf.b f514f = jf.b.a("installationUuid");

        /* renamed from: g, reason: collision with root package name */
        public static final jf.b f515g = jf.b.a("developmentPlatform");
        public static final jf.b h = jf.b.a("developmentPlatformVersion");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.a aVar = (f0.e.a) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f510b, aVar.d());
            dVar2.e(f511c, aVar.g());
            dVar2.e(f512d, aVar.c());
            dVar2.e(f513e, aVar.f());
            dVar2.e(f514f, aVar.e());
            dVar2.e(f515g, aVar.a());
            dVar2.e(h, aVar.b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class h implements jf.c<f0.e.a.AbstractC0004a> {

        /* renamed from: a, reason: collision with root package name */
        public static final h f516a = new h();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f517b = jf.b.a("clsId");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            ((f0.e.a.AbstractC0004a) obj).a();
            dVar.e(f517b, null);
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class i implements jf.c<f0.e.c> {

        /* renamed from: a, reason: collision with root package name */
        public static final i f518a = new i();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f519b = jf.b.a("arch");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f520c = jf.b.a("model");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f521d = jf.b.a("cores");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f522e = jf.b.a("ram");

        /* renamed from: f, reason: collision with root package name */
        public static final jf.b f523f = jf.b.a("diskSpace");

        /* renamed from: g, reason: collision with root package name */
        public static final jf.b f524g = jf.b.a("simulator");
        public static final jf.b h = jf.b.a("state");

        /* renamed from: i, reason: collision with root package name */
        public static final jf.b f525i = jf.b.a("manufacturer");

        /* renamed from: j, reason: collision with root package name */
        public static final jf.b f526j = jf.b.a("modelClass");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.c cVar = (f0.e.c) obj;
            jf.d dVar2 = dVar;
            dVar2.d(f519b, cVar.a());
            dVar2.e(f520c, cVar.e());
            dVar2.d(f521d, cVar.b());
            dVar2.b(f522e, cVar.g());
            dVar2.b(f523f, cVar.c());
            dVar2.a(f524g, cVar.i());
            dVar2.d(h, cVar.h());
            dVar2.e(f525i, cVar.d());
            dVar2.e(f526j, cVar.f());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class j implements jf.c<f0.e> {

        /* renamed from: a, reason: collision with root package name */
        public static final j f527a = new j();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f528b = jf.b.a("generator");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f529c = jf.b.a("identifier");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f530d = jf.b.a("appQualitySessionId");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f531e = jf.b.a("startedAt");

        /* renamed from: f, reason: collision with root package name */
        public static final jf.b f532f = jf.b.a("endedAt");

        /* renamed from: g, reason: collision with root package name */
        public static final jf.b f533g = jf.b.a("crashed");
        public static final jf.b h = jf.b.a("app");

        /* renamed from: i, reason: collision with root package name */
        public static final jf.b f534i = jf.b.a("user");

        /* renamed from: j, reason: collision with root package name */
        public static final jf.b f535j = jf.b.a("os");

        /* renamed from: k, reason: collision with root package name */
        public static final jf.b f536k = jf.b.a("device");

        /* renamed from: l, reason: collision with root package name */
        public static final jf.b f537l = jf.b.a("events");

        /* renamed from: m, reason: collision with root package name */
        public static final jf.b f538m = jf.b.a("generatorType");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e eVar = (f0.e) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f528b, eVar.f());
            dVar2.e(f529c, eVar.h().getBytes(f0.f683a));
            dVar2.e(f530d, eVar.b());
            dVar2.b(f531e, eVar.j());
            dVar2.e(f532f, eVar.d());
            dVar2.a(f533g, eVar.l());
            dVar2.e(h, eVar.a());
            dVar2.e(f534i, eVar.k());
            dVar2.e(f535j, eVar.i());
            dVar2.e(f536k, eVar.c());
            dVar2.e(f537l, eVar.e());
            dVar2.d(f538m, eVar.g());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class k implements jf.c<f0.e.d.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final k f539a = new k();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f540b = jf.b.a("execution");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f541c = jf.b.a("customAttributes");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f542d = jf.b.a("internalKeys");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f543e = jf.b.a("background");

        /* renamed from: f, reason: collision with root package name */
        public static final jf.b f544f = jf.b.a("currentProcessDetails");

        /* renamed from: g, reason: collision with root package name */
        public static final jf.b f545g = jf.b.a("appProcessDetails");
        public static final jf.b h = jf.b.a("uiOrientation");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.d.a aVar = (f0.e.d.a) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f540b, aVar.e());
            dVar2.e(f541c, aVar.d());
            dVar2.e(f542d, aVar.f());
            dVar2.e(f543e, aVar.b());
            dVar2.e(f544f, aVar.c());
            dVar2.e(f545g, aVar.a());
            dVar2.d(h, aVar.g());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class l implements jf.c<f0.e.d.a.b.AbstractC0006a> {

        /* renamed from: a, reason: collision with root package name */
        public static final l f546a = new l();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f547b = jf.b.a("baseAddress");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f548c = jf.b.a("size");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f549d = jf.b.a("name");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f550e = jf.b.a("uuid");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            byte[] bArr;
            f0.e.d.a.b.AbstractC0006a abstractC0006a = (f0.e.d.a.b.AbstractC0006a) obj;
            jf.d dVar2 = dVar;
            dVar2.b(f547b, abstractC0006a.a());
            dVar2.b(f548c, abstractC0006a.c());
            dVar2.e(f549d, abstractC0006a.b());
            String d5 = abstractC0006a.d();
            if (d5 != null) {
                bArr = d5.getBytes(f0.f683a);
            } else {
                bArr = null;
            }
            dVar2.e(f550e, bArr);
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class m implements jf.c<f0.e.d.a.b> {

        /* renamed from: a, reason: collision with root package name */
        public static final m f551a = new m();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f552b = jf.b.a("threads");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f553c = jf.b.a("exception");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f554d = jf.b.a("appExitInfo");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f555e = jf.b.a("signal");

        /* renamed from: f, reason: collision with root package name */
        public static final jf.b f556f = jf.b.a("binaries");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.d.a.b bVar = (f0.e.d.a.b) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f552b, bVar.e());
            dVar2.e(f553c, bVar.c());
            dVar2.e(f554d, bVar.a());
            dVar2.e(f555e, bVar.d());
            dVar2.e(f556f, bVar.b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class n implements jf.c<f0.e.d.a.b.AbstractC0007b> {

        /* renamed from: a, reason: collision with root package name */
        public static final n f557a = new n();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f558b = jf.b.a("type");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f559c = jf.b.a("reason");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f560d = jf.b.a("frames");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f561e = jf.b.a("causedBy");

        /* renamed from: f, reason: collision with root package name */
        public static final jf.b f562f = jf.b.a("overflowCount");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.d.a.b.AbstractC0007b abstractC0007b = (f0.e.d.a.b.AbstractC0007b) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f558b, abstractC0007b.e());
            dVar2.e(f559c, abstractC0007b.d());
            dVar2.e(f560d, abstractC0007b.b());
            dVar2.e(f561e, abstractC0007b.a());
            dVar2.d(f562f, abstractC0007b.c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class o implements jf.c<f0.e.d.a.b.c> {

        /* renamed from: a, reason: collision with root package name */
        public static final o f563a = new o();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f564b = jf.b.a("name");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f565c = jf.b.a("code");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f566d = jf.b.a("address");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.d.a.b.c cVar = (f0.e.d.a.b.c) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f564b, cVar.c());
            dVar2.e(f565c, cVar.b());
            dVar2.b(f566d, cVar.a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class p implements jf.c<f0.e.d.a.b.AbstractC0008d> {

        /* renamed from: a, reason: collision with root package name */
        public static final p f567a = new p();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f568b = jf.b.a("name");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f569c = jf.b.a("importance");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f570d = jf.b.a("frames");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.d.a.b.AbstractC0008d abstractC0008d = (f0.e.d.a.b.AbstractC0008d) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f568b, abstractC0008d.c());
            dVar2.d(f569c, abstractC0008d.b());
            dVar2.e(f570d, abstractC0008d.a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class q implements jf.c<f0.e.d.a.b.AbstractC0008d.AbstractC0009a> {

        /* renamed from: a, reason: collision with root package name */
        public static final q f571a = new q();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f572b = jf.b.a("pc");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f573c = jf.b.a("symbol");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f574d = jf.b.a("file");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f575e = jf.b.a("offset");

        /* renamed from: f, reason: collision with root package name */
        public static final jf.b f576f = jf.b.a("importance");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.d.a.b.AbstractC0008d.AbstractC0009a abstractC0009a = (f0.e.d.a.b.AbstractC0008d.AbstractC0009a) obj;
            jf.d dVar2 = dVar;
            dVar2.b(f572b, abstractC0009a.d());
            dVar2.e(f573c, abstractC0009a.e());
            dVar2.e(f574d, abstractC0009a.a());
            dVar2.b(f575e, abstractC0009a.c());
            dVar2.d(f576f, abstractC0009a.b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class r implements jf.c<f0.e.d.a.c> {

        /* renamed from: a, reason: collision with root package name */
        public static final r f577a = new r();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f578b = jf.b.a("processName");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f579c = jf.b.a("pid");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f580d = jf.b.a("importance");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f581e = jf.b.a("defaultProcess");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.d.a.c cVar = (f0.e.d.a.c) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f578b, cVar.c());
            dVar2.d(f579c, cVar.b());
            dVar2.d(f580d, cVar.a());
            dVar2.a(f581e, cVar.d());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class s implements jf.c<f0.e.d.c> {

        /* renamed from: a, reason: collision with root package name */
        public static final s f582a = new s();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f583b = jf.b.a("batteryLevel");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f584c = jf.b.a("batteryVelocity");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f585d = jf.b.a("proximityOn");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f586e = jf.b.a("orientation");

        /* renamed from: f, reason: collision with root package name */
        public static final jf.b f587f = jf.b.a("ramUsed");

        /* renamed from: g, reason: collision with root package name */
        public static final jf.b f588g = jf.b.a("diskUsed");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.d.c cVar = (f0.e.d.c) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f583b, cVar.a());
            dVar2.d(f584c, cVar.b());
            dVar2.a(f585d, cVar.f());
            dVar2.d(f586e, cVar.d());
            dVar2.b(f587f, cVar.e());
            dVar2.b(f588g, cVar.c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class t implements jf.c<f0.e.d> {

        /* renamed from: a, reason: collision with root package name */
        public static final t f589a = new t();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f590b = jf.b.a("timestamp");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f591c = jf.b.a("type");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f592d = jf.b.a("app");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f593e = jf.b.a("device");

        /* renamed from: f, reason: collision with root package name */
        public static final jf.b f594f = jf.b.a("log");

        /* renamed from: g, reason: collision with root package name */
        public static final jf.b f595g = jf.b.a("rollouts");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.d dVar2 = (f0.e.d) obj;
            jf.d dVar3 = dVar;
            dVar3.b(f590b, dVar2.e());
            dVar3.e(f591c, dVar2.f());
            dVar3.e(f592d, dVar2.a());
            dVar3.e(f593e, dVar2.b());
            dVar3.e(f594f, dVar2.c());
            dVar3.e(f595g, dVar2.d());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class u implements jf.c<f0.e.d.AbstractC0012d> {

        /* renamed from: a, reason: collision with root package name */
        public static final u f596a = new u();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f597b = jf.b.a("content");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            dVar.e(f597b, ((f0.e.d.AbstractC0012d) obj).a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class v implements jf.c<f0.e.d.AbstractC0013e> {

        /* renamed from: a, reason: collision with root package name */
        public static final v f598a = new v();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f599b = jf.b.a("rolloutVariant");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f600c = jf.b.a("parameterKey");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f601d = jf.b.a("parameterValue");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f602e = jf.b.a("templateVersion");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.d.AbstractC0013e abstractC0013e = (f0.e.d.AbstractC0013e) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f599b, abstractC0013e.c());
            dVar2.e(f600c, abstractC0013e.a());
            dVar2.e(f601d, abstractC0013e.b());
            dVar2.b(f602e, abstractC0013e.d());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class w implements jf.c<f0.e.d.AbstractC0013e.b> {

        /* renamed from: a, reason: collision with root package name */
        public static final w f603a = new w();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f604b = jf.b.a("rolloutId");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f605c = jf.b.a("variantId");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.d.AbstractC0013e.b bVar = (f0.e.d.AbstractC0013e.b) obj;
            jf.d dVar2 = dVar;
            dVar2.e(f604b, bVar.a());
            dVar2.e(f605c, bVar.b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class x implements jf.c<f0.e.d.f> {

        /* renamed from: a, reason: collision with root package name */
        public static final x f606a = new x();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f607b = jf.b.a("assignments");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            dVar.e(f607b, ((f0.e.d.f) obj).a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class y implements jf.c<f0.e.AbstractC0014e> {

        /* renamed from: a, reason: collision with root package name */
        public static final y f608a = new y();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f609b = jf.b.a("platform");

        /* renamed from: c, reason: collision with root package name */
        public static final jf.b f610c = jf.b.a("version");

        /* renamed from: d, reason: collision with root package name */
        public static final jf.b f611d = jf.b.a("buildVersion");

        /* renamed from: e, reason: collision with root package name */
        public static final jf.b f612e = jf.b.a("jailbroken");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            f0.e.AbstractC0014e abstractC0014e = (f0.e.AbstractC0014e) obj;
            jf.d dVar2 = dVar;
            dVar2.d(f609b, abstractC0014e.b());
            dVar2.e(f610c, abstractC0014e.c());
            dVar2.e(f611d, abstractC0014e.a());
            dVar2.a(f612e, abstractC0014e.d());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* loaded from: classes2.dex */
    public static final class z implements jf.c<f0.e.f> {

        /* renamed from: a, reason: collision with root package name */
        public static final z f613a = new z();

        /* renamed from: b, reason: collision with root package name */
        public static final jf.b f614b = jf.b.a("identifier");

        @Override // jf.a
        public final void a(Object obj, jf.d dVar) {
            dVar.e(f614b, ((f0.e.f) obj).a());
        }
    }

    public final void a(kf.a<?> aVar) {
        d dVar = d.f491a;
        lf.e eVar = (lf.e) aVar;
        eVar.a(f0.class, dVar);
        eVar.a(af.b.class, dVar);
        j jVar = j.f527a;
        eVar.a(f0.e.class, jVar);
        eVar.a(af.h.class, jVar);
        g gVar = g.f509a;
        eVar.a(f0.e.a.class, gVar);
        eVar.a(af.i.class, gVar);
        h hVar = h.f516a;
        eVar.a(f0.e.a.AbstractC0004a.class, hVar);
        eVar.a(af.j.class, hVar);
        z zVar = z.f613a;
        eVar.a(f0.e.f.class, zVar);
        eVar.a(a0.class, zVar);
        y yVar = y.f608a;
        eVar.a(f0.e.AbstractC0014e.class, yVar);
        eVar.a(af.z.class, yVar);
        i iVar = i.f518a;
        eVar.a(f0.e.c.class, iVar);
        eVar.a(af.k.class, iVar);
        t tVar = t.f589a;
        eVar.a(f0.e.d.class, tVar);
        eVar.a(af.l.class, tVar);
        k kVar = k.f539a;
        eVar.a(f0.e.d.a.class, kVar);
        eVar.a(af.m.class, kVar);
        m mVar = m.f551a;
        eVar.a(f0.e.d.a.b.class, mVar);
        eVar.a(af.n.class, mVar);
        p pVar = p.f567a;
        eVar.a(f0.e.d.a.b.AbstractC0008d.class, pVar);
        eVar.a(af.r.class, pVar);
        q qVar = q.f571a;
        eVar.a(f0.e.d.a.b.AbstractC0008d.AbstractC0009a.class, qVar);
        eVar.a(af.s.class, qVar);
        n nVar = n.f557a;
        eVar.a(f0.e.d.a.b.AbstractC0007b.class, nVar);
        eVar.a(af.p.class, nVar);
        b bVar = b.f479a;
        eVar.a(f0.a.class, bVar);
        eVar.a(af.c.class, bVar);
        C0002a c0002a = C0002a.f475a;
        eVar.a(f0.a.AbstractC0003a.class, c0002a);
        eVar.a(af.d.class, c0002a);
        o oVar = o.f563a;
        eVar.a(f0.e.d.a.b.c.class, oVar);
        eVar.a(af.q.class, oVar);
        l lVar = l.f546a;
        eVar.a(f0.e.d.a.b.AbstractC0006a.class, lVar);
        eVar.a(af.o.class, lVar);
        c cVar = c.f488a;
        eVar.a(f0.c.class, cVar);
        eVar.a(af.e.class, cVar);
        r rVar = r.f577a;
        eVar.a(f0.e.d.a.c.class, rVar);
        eVar.a(af.t.class, rVar);
        s sVar = s.f582a;
        eVar.a(f0.e.d.c.class, sVar);
        eVar.a(af.u.class, sVar);
        u uVar = u.f596a;
        eVar.a(f0.e.d.AbstractC0012d.class, uVar);
        eVar.a(af.v.class, uVar);
        x xVar = x.f606a;
        eVar.a(f0.e.d.f.class, xVar);
        eVar.a(af.y.class, xVar);
        v vVar = v.f598a;
        eVar.a(f0.e.d.AbstractC0013e.class, vVar);
        eVar.a(af.w.class, vVar);
        w wVar = w.f603a;
        eVar.a(f0.e.d.AbstractC0013e.b.class, wVar);
        eVar.a(af.x.class, wVar);
        e eVar2 = e.f503a;
        eVar.a(f0.d.class, eVar2);
        eVar.a(af.f.class, eVar2);
        f fVar = f.f506a;
        eVar.a(f0.d.a.class, fVar);
        eVar.a(af.g.class, fVar);
    }
}
