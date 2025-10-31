package s9;

import an.f2;
import an.r1;
import an.s1;
import cn.b;
import java.io.File;
import k7.b;
import kj.v2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import q8.a1;

/* compiled from: PaymentCardViewModel_Factory.java */
/* loaded from: classes.dex */
public final class y implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30632a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f30633b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f30634c;

    public /* synthetic */ y(lp.d dVar, lp.d dVar2, int i10) {
        this.f30632a = i10;
        this.f30633b = dVar;
        this.f30634c = dVar2;
    }

    @Override // wr.a
    public final Object get() {
        r1 r1Var;
        s1 s1Var;
        b.f fVar;
        int i10 = this.f30632a;
        wr.a aVar = this.f30634c;
        wr.a aVar2 = this.f30633b;
        switch (i10) {
            case 0:
                return new k((h9.q) aVar2.get(), (g9.h) aVar.get());
            case 1:
                s8.e remote = (s8.e) aVar2.get();
                w7.x remoteConfigMapper = (w7.x) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(remoteConfigMapper, "remoteConfigMapper");
                return new s8.c(remote, remoteConfigMapper);
            case 2:
                a1 regionPreferences = (a1) aVar2.get();
                an.a0 config = (an.a0) aVar.get();
                Intrinsics.checkNotNullParameter(regionPreferences, "regionPreferences");
                Intrinsics.checkNotNullParameter(config, "config");
                r1.Companion.getClass();
                r1Var = r1.DEFAULT;
                String code = r1Var.getCode();
                s1.Companion.getClass();
                s1Var = s1.DEFAULT;
                String b9 = regionPreferences.b(s1Var.getCode());
                if (v2.f21349a[config.x().ordinal()] == 1) {
                    fVar = b.f.V2;
                } else {
                    fVar = b.f.V1;
                }
                b.c cVar = b.c.f7565a;
                if (Intrinsics.a(cVar, cVar)) {
                    return new b.C0270b(code, b9, fVar);
                }
                if (Intrinsics.a(cVar, b.C0092b.f7564a)) {
                    return new b.c(code, b9, fVar);
                }
                if (Intrinsics.a(cVar, b.a.f7563a)) {
                    return new b.a(code, b9, fVar);
                }
                if (Intrinsics.a(cVar, b.d.f7567a)) {
                    return new b.e(code, b9, fVar);
                }
                return new b.d(code, b9, fVar);
            case 3:
                k7.b endpoint = (k7.b) aVar2.get();
                w7.b parameter = (w7.b) aVar.get();
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                Intrinsics.checkNotNullParameter(parameter, "parameter");
                return new f2(endpoint, parameter);
            case 4:
                w7.h localFactory = (w7.h) aVar2.get();
                String filename = (String) aVar.get();
                Intrinsics.checkNotNullParameter(localFactory, "localFactory");
                Intrinsics.checkNotNullParameter(filename, "filename");
                localFactory.getClass();
                Intrinsics.checkNotNullParameter(filename, "filename");
                return new s7.i(new File(filename), localFactory.f34079a);
            case 5:
                k7.b endpoint2 = (k7.b) aVar2.get();
                w7.b apiParameter = (w7.b) aVar.get();
                Intrinsics.checkNotNullParameter(endpoint2, "endpoint");
                Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
                return new dk.a(endpoint2, apiParameter);
            case 6:
                OkHttpClient base = (OkHttpClient) aVar2.get();
                Interceptor headerInterceptor = (Interceptor) aVar.get();
                Intrinsics.checkNotNullParameter(base, "base");
                Intrinsics.checkNotNullParameter(headerInterceptor, "headerInterceptor");
                base.getClass();
                OkHttpClient.Builder builder = new OkHttpClient.Builder(base);
                builder.a(headerInterceptor);
                HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new a2.c(0));
                httpLoggingInterceptor.b(HttpLoggingInterceptor.Level.BODY);
                builder.a(httpLoggingInterceptor);
                return new OkHttpClient(builder);
            case 7:
                return new uj.i((hj.j) aVar2.get(), (uj.k) aVar.get());
            case 8:
                return new ol.s((ol.o) aVar2.get(), (an.a0) aVar.get());
            default:
                return new vm.c((vm.l) aVar2.get(), (an.a0) aVar.get());
        }
    }
}
