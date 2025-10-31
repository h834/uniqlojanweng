package kj;

import okhttp3.Interceptor;
import okhttp3.logging.HttpLoggingInterceptor;

/* compiled from: VideoNetworkModule_ProvideVideoHttpLoggingInterceptorFactory.java */
/* loaded from: classes2.dex */
public final class x6 implements lp.b<Interceptor> {

    /* compiled from: VideoNetworkModule_ProvideVideoHttpLoggingInterceptorFactory.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final x6 f21386a = new x6();
    }

    @Override // wr.a
    public final Object get() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new a2.c(1));
        httpLoggingInterceptor.b(HttpLoggingInterceptor.Level.HEADERS);
        return httpLoggingInterceptor;
    }
}
