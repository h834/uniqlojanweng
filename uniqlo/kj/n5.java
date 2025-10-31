package kj;

import android.app.Application;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.Util;

/* compiled from: NetworkModule_ProvideSpaBffHeaderInterceptorFactory.java */
/* loaded from: classes2.dex */
public final class n5 implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21158a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21159b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21160c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21161d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f21162e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f21163f;

    public /* synthetic */ n5(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, int i10) {
        this.f21158a = i10;
        this.f21159b = dVar;
        this.f21160c = dVar2;
        this.f21161d = dVar3;
        this.f21162e = dVar4;
        this.f21163f = dVar5;
    }

    @Override // wr.a
    public final Object get() {
        boolean z10;
        boolean z11;
        int i10 = this.f21158a;
        boolean z12 = false;
        wr.a aVar = this.f21163f;
        wr.a aVar2 = this.f21162e;
        wr.a aVar3 = this.f21161d;
        wr.a aVar4 = this.f21160c;
        wr.a aVar5 = this.f21159b;
        switch (i10) {
            case 0:
                an.a0 config = (an.a0) aVar5.get();
                Application application = (Application) aVar4.get();
                q8.a accountPreferences = (q8.a) aVar3.get();
                w7.b0 userAgentProvider = (w7.b0) aVar2.get();
                k7.b endpoint = (k7.b) aVar.get();
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(application, "application");
                Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
                Intrinsics.checkNotNullParameter(userAgentProvider, "userAgentProvider");
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                if (config.x() == an.l.V2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                return new t8.h(z10, application, accountPreferences, userAgentProvider.a(), endpoint);
            case 1:
                Cache cache = (Cache) aVar5.get();
                Interceptor interceptor = (Interceptor) aVar4.get();
                Interceptor responseCodeInterceptor = (Interceptor) aVar3.get();
                Interceptor httpLoggingInterceptor = (Interceptor) aVar2.get();
                Interceptor responseCacheInterceptor = (Interceptor) aVar.get();
                Intrinsics.checkNotNullParameter(cache, "cache");
                Intrinsics.checkNotNullParameter(interceptor, "cacheControlInterceptor");
                Intrinsics.checkNotNullParameter(responseCodeInterceptor, "responseCodeInterceptor");
                Intrinsics.checkNotNullParameter(httpLoggingInterceptor, "httpLoggingInterceptor");
                Intrinsics.checkNotNullParameter(responseCacheInterceptor, "responseCacheInterceptor");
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
                Protocol protocol = Protocol.HTTP_1_1;
                List protocols = zr.o.b(protocol);
                Intrinsics.checkNotNullParameter(protocols, "protocols");
                ArrayList O = zr.z.O(protocols);
                Protocol protocol2 = Protocol.H2_PRIOR_KNOWLEDGE;
                if (!O.contains(protocol2) && !O.contains(protocol)) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    if (!O.contains(protocol2) || O.size() <= 1) {
                        z12 = true;
                    }
                    if (z12) {
                        if (!O.contains(Protocol.HTTP_1_0)) {
                            if (true ^ O.contains(null)) {
                                O.remove(Protocol.SPDY_3);
                                if (!Intrinsics.a(O, builder.f26103t)) {
                                    builder.D = null;
                                }
                                List<? extends Protocol> unmodifiableList = Collections.unmodifiableList(O);
                                Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(protocolsCopy)");
                                Intrinsics.checkNotNullParameter(unmodifiableList, "<set-?>");
                                builder.f26103t = unmodifiableList;
                                builder.f26094k = cache;
                                Intrinsics.checkNotNullParameter(interceptor, "interceptor");
                                builder.f26088d.add(interceptor);
                                return new OkHttpClient(builder);
                            }
                            throw new IllegalArgumentException("protocols must not contain null".toString());
                        }
                        throw new IllegalArgumentException(Intrinsics.i(O, "protocols must not contain http/1.0: ").toString());
                    }
                    throw new IllegalArgumentException(Intrinsics.i(O, "protocols containing h2_prior_knowledge cannot use other protocols: ").toString());
                }
                throw new IllegalArgumentException(Intrinsics.i(O, "protocols must contain h2_prior_knowledge or http/1.1: ").toString());
            case 2:
                wq.o oVar = (wq.o) aVar5.get();
                wq.o oVar2 = (wq.o) aVar4.get();
                return new rk.g((q8.w) aVar.get(), (s8.a) aVar2.get(), (an.i1) aVar3.get(), oVar, oVar2);
            case 3:
                return new ml.c((wq.o) aVar5.get(), (wq.o) aVar4.get(), (an.i1) aVar3.get(), (i8.a) aVar2.get(), (q8.b) aVar.get());
            case 4:
                return new wl.l2((q8.w) aVar2.get(), (s8.a) aVar.get(), (an.i1) aVar3.get(), (wq.o) aVar5.get(), (wq.o) aVar4.get());
            default:
                return new gm.f((wq.o) aVar5.get(), (wq.o) aVar4.get(), (wq.o) aVar3.get(), (an.i1) aVar2.get(), (u8.a) aVar.get());
        }
    }
}
