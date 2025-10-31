package kj;

import okhttp3.Interceptor;
import okhttp3.logging.HttpLoggingInterceptor;

/* compiled from: NetworkModule_ProvideLoggingInterceptorFactory.java */
/* loaded from: classes2.dex */
public final class k5 implements lp.b<Interceptor> {

    /* compiled from: NetworkModule_ProvideLoggingInterceptorFactory.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final k5 f21095a = new k5();
    }

    @Override // wr.a
    public final Object get() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new a2.p());
        httpLoggingInterceptor.b(HttpLoggingInterceptor.Level.BODY);
        return httpLoggingInterceptor;
    }
}
