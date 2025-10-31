package kj;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;

/* compiled from: VideoNetworkModule_ProvideVideoResponseCodeInterceptorFactory.java */
/* loaded from: classes2.dex */
public final class z6 implements lp.b<Interceptor> {

    /* compiled from: VideoNetworkModule_ProvideVideoResponseCodeInterceptorFactory.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final z6 f21415a = new z6();
    }

    @Override // wr.a
    public final Object get() {
        return new Interceptor() { // from class: kj.u6
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
                Response b9 = realInterceptorChain.b(realInterceptorChain.f26363e);
                vt.a.f33658a.a("response STATUS CODE " + b9.f26130d + "... " + b9.f26127a.f26109a, new Object[0]);
                return b9;
            }
        };
    }
}
