package kj;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;

/* compiled from: VideoNetworkModule_ProvideVideoCacheControlInterceptorFactory.java */
/* loaded from: classes2.dex */
public final class w6 implements lp.b<Interceptor> {

    /* compiled from: VideoNetworkModule_ProvideVideoCacheControlInterceptorFactory.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final w6 f21372a = new w6();
    }

    @Override // wr.a
    public final Object get() {
        return new Interceptor() { // from class: kj.t6
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
                Response b9 = realInterceptorChain.b(realInterceptorChain.f26363e);
                if (!b9.a().f25929a && b9.a().f25931c < 0) {
                    CacheControl.Builder builder = new CacheControl.Builder();
                    builder.b(1, TimeUnit.HOURS);
                    CacheControl a10 = builder.a();
                    Response.Builder builder2 = new Response.Builder(b9);
                    Intrinsics.checkNotNullParameter("Cache-Control", "name");
                    builder2.f26145f.f("Cache-Control");
                    String value = a10.toString();
                    Intrinsics.checkNotNullParameter("Cache-Control", "name");
                    Intrinsics.checkNotNullParameter(value, "value");
                    Headers.Builder builder3 = builder2.f26145f;
                    builder3.getClass();
                    Intrinsics.checkNotNullParameter("Cache-Control", "name");
                    Intrinsics.checkNotNullParameter(value, "value");
                    Headers.f26025b.getClass();
                    Headers.Companion.a("Cache-Control");
                    Headers.Companion.b(value, "Cache-Control");
                    builder3.f("Cache-Control");
                    builder3.c("Cache-Control", value);
                    return builder2.a();
                }
                return b9;
            }
        };
    }
}
