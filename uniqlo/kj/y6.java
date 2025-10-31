package kj;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;

/* compiled from: VideoNetworkModule_ProvideVideoResponseCacheInterceptorFactory.java */
/* loaded from: classes2.dex */
public final class y6 implements lp.b<Interceptor> {

    /* compiled from: VideoNetworkModule_ProvideVideoResponseCacheInterceptorFactory.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final y6 f21401a = new y6();
    }

    @Override // wr.a
    public final Object get() {
        return new Interceptor() { // from class: kj.v6
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
                Response b9 = realInterceptorChain.b(realInterceptorChain.f26363e);
                if (!b9.C()) {
                    vt.a.f33658a.a("response failed...", new Object[0]);
                } else {
                    Response response = b9.f26134p;
                    Response response2 = b9.f26135q;
                    Request request = b9.f26127a;
                    if (response != null && response2 != null) {
                        vt.a.f33658a.a("response from CACHE(304)... " + request.f26109a, new Object[0]);
                    } else if (response2 != null) {
                        vt.a.f33658a.a("response from CACHE... " + request.f26109a, new Object[0]);
                    } else {
                        vt.a.f33658a.a("response from NETWORK... " + request.f26109a, new Object[0]);
                    }
                }
                return b9;
            }
        };
    }
}
