package j9;

import a8.f;
import ac.g;
import an.a0;
import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import h9.q;
import h9.t0;
import hj.i;
import j8.h;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kj.j0;
import kj.s;
import kotlin.jvm.internal.Intrinsics;
import nm.j;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.internal.Util;
import r8.k2;
import r8.x0;
import s7.e;
import w7.x;
import wq.o;

/* compiled from: PaymentDataModule_ProvidePaymentDataManagerFactory.java */
/* loaded from: classes.dex */
public final class b implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17868a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f17869b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f17870c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f17871d;

    public /* synthetic */ b(wr.a aVar, wr.a aVar2, wr.a aVar3, int i10) {
        this.f17868a = i10;
        this.f17869b = aVar;
        this.f17870c = aVar2;
        this.f17871d = aVar3;
    }

    public static e a(a0 config, jp.a cmsInfoDataManagerV1, jp.a cmsInfoDataManagerV2) {
        e eVar;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(cmsInfoDataManagerV1, "cmsInfoDataManagerV1");
        Intrinsics.checkNotNullParameter(cmsInfoDataManagerV2, "cmsInfoDataManagerV2");
        if (kj.a.f20870a[config.x().ordinal()] == 1) {
            Object obj = cmsInfoDataManagerV2.get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            eVar = (e) obj;
        } else {
            Object obj2 = cmsInfoDataManagerV1.get();
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            eVar = (e) obj2;
        }
        g.h(eVar);
        return eVar;
    }

    @Override // wr.a
    public final Object get() {
        r8.a aVar;
        x xVar;
        h hVar;
        int i10 = this.f17868a;
        wr.a aVar2 = this.f17871d;
        wr.a aVar3 = this.f17870c;
        wr.a aVar4 = this.f17869b;
        switch (i10) {
            case 0:
                Application application = (Application) aVar4.get();
                f devicesDataManager = (f) aVar3.get();
                t0 remote = (t0) aVar2.get();
                Intrinsics.checkNotNullParameter(application, "application");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                Intrinsics.checkNotNullParameter(remote, "remote");
                Context applicationContext = application.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return new q(applicationContext, devicesDataManager, remote);
            case 1:
                return new p9.h((l7.a) aVar3.get(), (g9.h) aVar2.get(), (q) aVar4.get());
            case 2:
                return a((a0) aVar4.get(), lp.a.a(aVar3), lp.a.a(aVar2));
            case 3:
                a0 config = (a0) aVar4.get();
                jp.a productDataManagerV1 = lp.a.a(aVar3);
                jp.a productDataManagerV2 = lp.a.a(aVar2);
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(productDataManagerV1, "productDataManagerV1");
                Intrinsics.checkNotNullParameter(productDataManagerV2, "productDataManagerV2");
                vt.a.f33658a.a("Initializing PDM", new Object[0]);
                if (kj.a.f20870a[config.x().ordinal()] == 1) {
                    Object obj = productDataManagerV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    aVar = (r8.a) obj;
                } else {
                    Object obj2 = productDataManagerV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    aVar = (r8.a) obj2;
                }
                g.h(aVar);
                return aVar;
            case 4:
                x0 remote2 = (x0) aVar4.get();
                x mapper = (x) aVar3.get();
                f devicesDataManager2 = (f) aVar2.get();
                Intrinsics.checkNotNullParameter(remote2, "remote");
                Intrinsics.checkNotNullParameter(mapper, "mapper");
                Intrinsics.checkNotNullParameter(devicesDataManager2, "devicesDataManager");
                return new k2(remote2, mapper, devicesDataManager2);
            case 5:
                a0 config2 = (a0) aVar4.get();
                jp.a favoriteAllMapperV1 = lp.a.a(aVar3);
                jp.a favoriteAllMapperV2 = lp.a.a(aVar2);
                Intrinsics.checkNotNullParameter(config2, "config");
                Intrinsics.checkNotNullParameter(favoriteAllMapperV1, "favoriteAllMapperV1");
                Intrinsics.checkNotNullParameter(favoriteAllMapperV2, "favoriteAllMapperV2");
                if (s.f21289a[config2.x().ordinal()] == 1) {
                    Object obj3 = favoriteAllMapperV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    xVar = (x) obj3;
                } else {
                    Object obj4 = favoriteAllMapperV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                    xVar = (x) obj4;
                }
                g.h(xVar);
                return xVar;
            case 6:
                a0 config3 = (a0) aVar4.get();
                jp.a mappingRemoteV1 = lp.a.a(aVar3);
                jp.a mappingRemoteV2 = lp.a.a(aVar2);
                Intrinsics.checkNotNullParameter(config3, "config");
                Intrinsics.checkNotNullParameter(mappingRemoteV1, "mappingRemoteV1");
                Intrinsics.checkNotNullParameter(mappingRemoteV2, "mappingRemoteV2");
                if (j0.f21064a[config3.x().ordinal()] == 1) {
                    Object obj5 = mappingRemoteV2.get();
                    Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
                    hVar = (h) obj5;
                } else {
                    Object obj6 = mappingRemoteV1.get();
                    Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                    hVar = (h) obj6;
                }
                g.h(hVar);
                return hVar;
            case 7:
                r7.c certonaRemote = (r7.c) aVar4.get();
                q8.a accountPreferences = (q8.a) aVar3.get();
                a0 featureFlagsConfiguration = (a0) aVar2.get();
                Intrinsics.checkNotNullParameter(certonaRemote, "certonaRemote");
                Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
                Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
                if (featureFlagsConfiguration.I()) {
                    kr.f fVar = sr.a.f31337c;
                    Intrinsics.checkNotNullExpressionValue(fVar, "io(...)");
                    return new hj.f(certonaRemote, accountPreferences, featureFlagsConfiguration, fVar);
                }
                return new i();
            case 8:
                w7.h localFactory = (w7.h) aVar4.get();
                String localFilename = (String) aVar3.get();
                String cacheFilenameFilter = (String) aVar2.get();
                Intrinsics.checkNotNullParameter(localFactory, "localFactory");
                Intrinsics.checkNotNullParameter(localFilename, "filename");
                Intrinsics.checkNotNullParameter(cacheFilenameFilter, "cacheFilename");
                localFactory.getClass();
                Intrinsics.checkNotNullParameter(localFilename, "localFilename");
                Intrinsics.checkNotNullParameter(cacheFilenameFilter, "cacheFilenameFilter");
                Object value = localFactory.f34081c.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return new j8.g(localFilename, (AssetManager) value, new File(cacheFilenameFilter), localFactory.f34079a);
            case 9:
                Interceptor networkInterceptor = (Interceptor) aVar4.get();
                Interceptor interceptor = (Interceptor) aVar3.get();
                Interceptor loggingInterceptor = (Interceptor) aVar2.get();
                Intrinsics.checkNotNullParameter(networkInterceptor, "networkInterceptor");
                Intrinsics.checkNotNullParameter(interceptor, "apiCacheInterceptor");
                Intrinsics.checkNotNullParameter(loggingInterceptor, "loggingInterceptor");
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                builder.h = false;
                builder.f26092i = false;
                TimeUnit unit = TimeUnit.SECONDS;
                Intrinsics.checkNotNullParameter(unit, "unit");
                builder.f26107y = Util.b(unit);
                Intrinsics.checkNotNullParameter(unit, "unit");
                builder.f26108z = Util.b(unit);
                Intrinsics.checkNotNullParameter(unit, "unit");
                builder.A = Util.b(unit);
                builder.a(networkInterceptor);
                Intrinsics.checkNotNullParameter(interceptor, "interceptor");
                builder.f26088d.add(interceptor);
                return new OkHttpClient(builder);
            case 10:
                String loginScheme = (String) aVar4.get();
                k7.b endpoint = (k7.b) aVar3.get();
                w7.b apiParameter = (w7.b) aVar2.get();
                Intrinsics.checkNotNullParameter(loginScheme, "loginScheme");
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
                return new bl.d(loginScheme, endpoint, apiParameter);
            default:
                return new j((nm.b) aVar4.get(), (o) aVar3.get(), (o) aVar2.get());
        }
    }
}
