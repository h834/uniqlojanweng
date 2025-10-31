package kj;

import android.app.Application;
import com.fastretailing.data.product.entity.TaxonomyReaderLocalImpl;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* compiled from: ConditionalMapperModule_ProvideCmsMapperResponsiveFactory.java */
/* loaded from: classes2.dex */
public final class y implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21387a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21388b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21389c;

    public /* synthetic */ y(lp.d dVar, lp.d dVar2, int i10) {
        this.f21387a = i10;
        this.f21388b = dVar;
        this.f21389c = dVar2;
    }

    public final OkHttpClient a() {
        int i10 = this.f21387a;
        wr.a aVar = this.f21389c;
        wr.a aVar2 = this.f21388b;
        switch (i10) {
            case 4:
                OkHttpClient base = (OkHttpClient) aVar2.get();
                Interceptor headerInterceptor = (Interceptor) aVar.get();
                Intrinsics.checkNotNullParameter(base, "base");
                Intrinsics.checkNotNullParameter(headerInterceptor, "headerInterceptor");
                base.getClass();
                OkHttpClient.Builder builder = new OkHttpClient.Builder(base);
                builder.a(headerInterceptor);
                HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new a0.a());
                httpLoggingInterceptor.b(HttpLoggingInterceptor.Level.BODY);
                builder.a(httpLoggingInterceptor);
                return new OkHttpClient(builder);
            case 5:
                OkHttpClient base2 = (OkHttpClient) aVar2.get();
                File cacheDir = (File) aVar.get();
                Intrinsics.checkNotNullParameter(base2, "base");
                Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
                Cache cache = new Cache(cacheDir, 10485760L);
                base2.getClass();
                OkHttpClient.Builder builder2 = new OkHttpClient.Builder(base2);
                builder2.f26094k = cache;
                return new OkHttpClient(builder2);
            default:
                OkHttpClient base3 = (OkHttpClient) aVar2.get();
                Interceptor headerInterceptor2 = (Interceptor) aVar.get();
                Intrinsics.checkNotNullParameter(base3, "base");
                Intrinsics.checkNotNullParameter(headerInterceptor2, "headerInterceptor");
                base3.getClass();
                OkHttpClient.Builder builder3 = new OkHttpClient.Builder(base3);
                builder3.a(headerInterceptor2);
                HttpLoggingInterceptor httpLoggingInterceptor2 = new HttpLoggingInterceptor(new a0.f());
                httpLoggingInterceptor2.b(HttpLoggingInterceptor.Level.BODY);
                builder3.a(httpLoggingInterceptor2);
                return new OkHttpClient(builder3);
        }
    }

    @Override // wr.a
    public final Object get() {
        boolean a10;
        int i10 = this.f21387a;
        wr.a aVar = this.f21389c;
        wr.a aVar2 = this.f21388b;
        switch (i10) {
            case 0:
                k7.b endpoint = (k7.b) aVar2.get();
                w7.b apiParameter = (w7.b) aVar.get();
                Intrinsics.checkNotNullParameter(endpoint, "endpoint");
                Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
                return new ck.c(endpoint, apiParameter);
            case 1:
                Application application = (Application) aVar2.get();
                jh.h gson = (jh.h) aVar.get();
                Intrinsics.checkNotNullParameter(application, "application");
                Intrinsics.checkNotNullParameter(gson, "gson");
                return new w7.h(application, gson);
            case 2:
                w7.h localFactory = (w7.h) aVar2.get();
                w7.b apiParameter2 = (w7.b) aVar.get();
                Intrinsics.checkNotNullParameter(localFactory, "localFactory");
                Intrinsics.checkNotNullParameter(apiParameter2, "apiParameter");
                localFactory.getClass();
                Intrinsics.checkNotNullParameter(apiParameter2, "apiParameter");
                String B0 = apiParameter2.B0();
                if (Intrinsics.a(B0, "jp")) {
                    a10 = true;
                } else {
                    a10 = Intrinsics.a(B0, "us");
                }
                if (a10) {
                    io.objectbox.a C = localFactory.a().C(ProductCache.class);
                    Intrinsics.checkNotNullExpressionValue(C, "boxFor(T::class.java)");
                    io.objectbox.a C2 = localFactory.a().C(ProductSkuCache.class);
                    Intrinsics.checkNotNullExpressionValue(C2, "boxFor(T::class.java)");
                    io.objectbox.a C3 = localFactory.a().C(ProductColorCache.class);
                    Intrinsics.checkNotNullExpressionValue(C3, "boxFor(T::class.java)");
                    return new r8.s0(C, C2, C3);
                }
                io.objectbox.a C4 = localFactory.a().C(ProductCache.class);
                Intrinsics.checkNotNullExpressionValue(C4, "boxFor(T::class.java)");
                io.objectbox.a C5 = localFactory.a().C(ProductColorCache.class);
                Intrinsics.checkNotNullExpressionValue(C5, "boxFor(T::class.java)");
                return new r8.o0(C4, C5);
            case 3:
                w7.h localFactory2 = (w7.h) aVar2.get();
                String filename = (String) aVar.get();
                Intrinsics.checkNotNullParameter(localFactory2, "localFactory");
                Intrinsics.checkNotNullParameter(filename, "filename");
                localFactory2.getClass();
                Intrinsics.checkNotNullParameter(filename, "filename");
                return new TaxonomyReaderLocalImpl(new File(filename), localFactory2.f34079a);
            case 4:
                return a();
            case 5:
                return a();
            case 6:
                return a();
            case 7:
                String brand = (String) aVar2.get();
                q8.a1 regionPreferences = (q8.a1) aVar.get();
                Intrinsics.checkNotNullParameter(brand, "brand");
                Intrinsics.checkNotNullParameter(regionPreferences, "regionPreferences");
                String str = brand + "app-" + lj.l0.a(regionPreferences);
                ac.g.h(str);
                return str;
            case 8:
                return new zl.y((zl.i0) aVar2.get(), (an.a0) aVar.get());
            default:
                return new vm.v((vm.l) aVar2.get(), (an.a0) aVar.get());
        }
    }
}
