package kj;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* compiled from: DataModule_ProvideUserAgentProviderFactory.java */
/* loaded from: classes2.dex */
public final class e3 implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20966a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f20967b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f20968c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f20969d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f20970e;

    public /* synthetic */ e3(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, int i10) {
        this.f20966a = i10;
        this.f20967b = dVar;
        this.f20968c = dVar2;
        this.f20969d = dVar3;
        this.f20970e = dVar4;
    }

    public final OkHttpClient a() {
        int i10 = this.f20966a;
        wr.a aVar = this.f20970e;
        wr.a aVar2 = this.f20969d;
        wr.a aVar3 = this.f20968c;
        wr.a aVar4 = this.f20967b;
        switch (i10) {
            case 1:
                OkHttpClient okHttpClient = (OkHttpClient) aVar4.get();
                Interceptor queueITInterceptor = (Interceptor) aVar3.get();
                Interceptor receivedCookiesInterceptor = (Interceptor) aVar2.get();
                Interceptor addQueueItCookiesInterceptor = (Interceptor) aVar.get();
                Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
                Intrinsics.checkNotNullParameter(queueITInterceptor, "queueITInterceptor");
                Intrinsics.checkNotNullParameter(receivedCookiesInterceptor, "receivedCookiesInterceptor");
                Intrinsics.checkNotNullParameter(addQueueItCookiesInterceptor, "addQueueItCookiesInterceptor");
                okHttpClient.getClass();
                OkHttpClient.Builder builder = new OkHttpClient.Builder(okHttpClient);
                builder.a(queueITInterceptor);
                builder.a(addQueueItCookiesInterceptor);
                builder.a(receivedCookiesInterceptor);
                return new OkHttpClient(builder);
            default:
                OkHttpClient okHttpClient2 = (OkHttpClient) aVar4.get();
                Interceptor queueITInterceptor2 = (Interceptor) aVar3.get();
                Interceptor receivedCookiesInterceptor2 = (Interceptor) aVar2.get();
                Interceptor addQueueItCookiesInterceptor2 = (Interceptor) aVar.get();
                Intrinsics.checkNotNullParameter(okHttpClient2, "okHttpClient");
                Intrinsics.checkNotNullParameter(queueITInterceptor2, "queueITInterceptor");
                Intrinsics.checkNotNullParameter(receivedCookiesInterceptor2, "receivedCookiesInterceptor");
                Intrinsics.checkNotNullParameter(addQueueItCookiesInterceptor2, "addQueueItCookiesInterceptor");
                okHttpClient2.getClass();
                OkHttpClient.Builder builder2 = new OkHttpClient.Builder(okHttpClient2);
                builder2.a(queueITInterceptor2);
                builder2.a(addQueueItCookiesInterceptor2);
                builder2.a(receivedCookiesInterceptor2);
                return new OkHttpClient(builder2);
        }
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f20966a;
        wr.a aVar = this.f20970e;
        wr.a aVar2 = this.f20969d;
        wr.a aVar3 = this.f20968c;
        wr.a aVar4 = this.f20967b;
        switch (i10) {
            case 0:
                String brand = (String) aVar4.get();
                String region = (String) aVar3.get();
                String versionName = (String) aVar2.get();
                String applicationId = (String) aVar.get();
                Intrinsics.checkNotNullParameter(brand, "brand");
                Intrinsics.checkNotNullParameter(region, "region");
                Intrinsics.checkNotNullParameter(versionName, "versionName");
                Intrinsics.checkNotNullParameter(applicationId, "applicationId");
                return new w7.b0(brand, region, versionName, applicationId);
            case 1:
                return a();
            case 2:
                return a();
            case 3:
                return new wj.e((wj.f) aVar4.get(), (hj.j) aVar3.get(), (wq.o) aVar2.get(), (wq.o) aVar.get());
            case 4:
                return new yj.b((yj.c) aVar4.get(), (an.a0) aVar3.get(), (wq.o) aVar2.get(), (wq.o) aVar.get());
            case 5:
                return new ak.c((wq.o) aVar4.get(), (wq.o) aVar3.get(), (an.i1) aVar2.get(), (s7.a) aVar.get());
            case 6:
                return new ml.d((ml.b) aVar4.get(), (hj.a) aVar3.get(), (gk.t) aVar2.get(), (wq.o) aVar.get());
            default:
                return new vm.f((vm.l) aVar4.get(), (an.a0) aVar3.get(), (wq.o) aVar2.get(), (hj.j) aVar.get());
        }
    }
}
