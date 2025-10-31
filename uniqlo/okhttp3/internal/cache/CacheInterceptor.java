package okhttp3.internal.cache;

import com.facebook.stetho.server.http.HttpHeaders;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import mt.d0;
import mt.e0;
import mt.g;
import mt.i;
import mt.j;
import mt.s;
import mt.w;
import okhttp3.Cache;
import okhttp3.CacheControl;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RealResponseBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheInterceptor.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CacheInterceptor implements Interceptor {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f26171b = new Companion(0);

    /* renamed from: a, reason: collision with root package name */
    public final Cache f26172a;

    /* compiled from: CacheInterceptor.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        public static final Response a(Companion companion, Response response) {
            ResponseBody responseBody;
            companion.getClass();
            if (response == null) {
                responseBody = null;
            } else {
                responseBody = response.f26133i;
            }
            if (responseBody != null) {
                response.getClass();
                Response.Builder builder = new Response.Builder(response);
                builder.f26146g = null;
                return builder.a();
            }
            return response;
        }

        public static boolean b(String str) {
            if (!n.j("Connection", str, true) && !n.j("Keep-Alive", str, true) && !n.j("Proxy-Authenticate", str, true) && !n.j("Proxy-Authorization", str, true) && !n.j("TE", str, true) && !n.j("Trailers", str, true) && !n.j("Transfer-Encoding", str, true) && !n.j("Upgrade", str, true)) {
                return true;
            }
            return false;
        }
    }

    public CacheInterceptor(Cache cache) {
        this.f26172a = cache;
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x0103, code lost:
    
        if (r0 > 0) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0284 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0295 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02f2  */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [okhttp3.EventListener] */
    /* JADX WARN: Type inference failed for: r5v14, types: [okhttp3.EventListener$Companion$NONE$1] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v17 */
    @Override // okhttp3.Interceptor
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        Response a10;
        RealInterceptorChain realInterceptorChain;
        RealCall realCall;
        Response response;
        Request request;
        CacheStrategy cacheStrategy;
        boolean z10;
        long j10;
        String sb2;
        Long valueOf;
        long longValue;
        long j11;
        long j12;
        Long valueOf2;
        long longValue2;
        String str;
        Date date;
        long j13;
        long j14;
        boolean z11;
        int i10;
        RealCall realCall2;
        Request request2;
        Cache cache;
        RealCall realCall3;
        RealCall realCall4;
        ?? r52;
        Response response2;
        ResponseBody responseBody;
        boolean z12;
        boolean z13;
        boolean z14;
        Intrinsics.checkNotNullParameter(chain, "chain");
        RealInterceptorChain realInterceptorChain2 = (RealInterceptorChain) chain;
        RealCall realCall5 = realInterceptorChain2.f26359a;
        Cache cache2 = this.f26172a;
        if (cache2 == null) {
            a10 = null;
        } else {
            a10 = cache2.a(realInterceptorChain2.f26363e);
        }
        CacheStrategy.Factory factory = new CacheStrategy.Factory(System.currentTimeMillis(), realInterceptorChain2.f26363e, a10);
        Request request3 = factory.f26181b;
        Response response3 = factory.f26182c;
        if (response3 == null) {
            cacheStrategy = new CacheStrategy(request3, null);
        } else if (request3.f26109a.f26038j && response3.f26131e == null) {
            cacheStrategy = new CacheStrategy(request3, null);
        } else {
            CacheStrategy.f26177c.getClass();
            if (!CacheStrategy.Companion.a(request3, response3)) {
                cacheStrategy = new CacheStrategy(request3, null);
            } else {
                CacheControl cacheControl = request3.f26114f;
                if (cacheControl == null) {
                    CacheControl.f25928n.getClass();
                    cacheControl = CacheControl.Companion.b(request3.f26111c);
                    request3.f26114f = cacheControl;
                }
                if (!cacheControl.f25929a) {
                    String str2 = "If-Modified-Since";
                    if (request3.a("If-Modified-Since") == null && request3.a("If-None-Match") == null) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (!z10) {
                        CacheControl a11 = response3.a();
                        long j15 = factory.f26188j;
                        Date date2 = factory.f26183d;
                        if (date2 != null) {
                            realInterceptorChain = realInterceptorChain2;
                            realCall = realCall5;
                            j10 = Math.max(0L, j15 - date2.getTime());
                        } else {
                            realInterceptorChain = realInterceptorChain2;
                            realCall = realCall5;
                            j10 = 0;
                        }
                        int i11 = factory.f26190l;
                        if (i11 != -1) {
                            response = a10;
                            j10 = Math.max(j10, TimeUnit.SECONDS.toMillis(i11));
                        } else {
                            response = a10;
                        }
                        long j16 = factory.f26187i;
                        long j17 = j10 + (j15 - j16) + (factory.f26180a - j15);
                        CacheControl a12 = response3.a();
                        Date date3 = factory.f26185f;
                        Date date4 = factory.h;
                        int i12 = a12.f25931c;
                        if (i12 != -1) {
                            j12 = TimeUnit.SECONDS.toMillis(i12);
                        } else {
                            if (date4 != null) {
                                if (date2 == null) {
                                    valueOf2 = null;
                                } else {
                                    valueOf2 = Long.valueOf(date2.getTime());
                                }
                                if (valueOf2 == null) {
                                    longValue2 = j15;
                                } else {
                                    longValue2 = valueOf2.longValue();
                                }
                                j12 = date4.getTime() - longValue2;
                            } else if (date3 != null) {
                                List<String> list = response3.f26127a.f26109a.f26036g;
                                if (list == null) {
                                    sb2 = null;
                                } else {
                                    StringBuilder sb3 = new StringBuilder();
                                    HttpUrl.f26028k.getClass();
                                    HttpUrl.Companion.h(list, sb3);
                                    sb2 = sb3.toString();
                                }
                                if (sb2 == null) {
                                    if (date2 == null) {
                                        valueOf = null;
                                    } else {
                                        valueOf = Long.valueOf(date2.getTime());
                                    }
                                    if (valueOf == null) {
                                        longValue = j16;
                                    } else {
                                        longValue = valueOf.longValue();
                                    }
                                    long time = longValue - date3.getTime();
                                    if (time > 0) {
                                        j11 = time / 10;
                                        j12 = j11;
                                    }
                                }
                            }
                            j11 = 0;
                            j12 = j11;
                        }
                        int i13 = cacheControl.f25931c;
                        if (i13 != -1) {
                            str = "If-None-Match";
                            date = date2;
                            j12 = Math.min(j12, TimeUnit.SECONDS.toMillis(i13));
                        } else {
                            str = "If-None-Match";
                            date = date2;
                        }
                        int i14 = cacheControl.f25936i;
                        if (i14 != -1) {
                            j13 = TimeUnit.SECONDS.toMillis(i14);
                        } else {
                            j13 = 0;
                        }
                        if (!a11.f25935g && (i10 = cacheControl.h) != -1) {
                            j14 = TimeUnit.SECONDS.toMillis(i10);
                        } else {
                            j14 = 0;
                        }
                        if (!a11.f25929a) {
                            long j18 = j13 + j17;
                            if (j18 < j14 + j12) {
                                Response.Builder builder = new Response.Builder(response3);
                                if (j18 >= j12) {
                                    Intrinsics.checkNotNullParameter("Warning", "name");
                                    Intrinsics.checkNotNullParameter("110 HttpURLConnection \"Response is stale\"", "value");
                                    builder.f26145f.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                                }
                                if (j17 > 86400000) {
                                    if (response3.a().f25931c == -1 && date4 == null) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        Intrinsics.checkNotNullParameter("Warning", "name");
                                        Intrinsics.checkNotNullParameter("113 HttpURLConnection \"Heuristic expiration\"", "value");
                                        builder.f26145f.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                    }
                                }
                                cacheStrategy = new CacheStrategy(null, builder.a());
                                request = request3;
                                if (cacheStrategy.f26178a != null) {
                                    CacheControl cacheControl2 = request.f26114f;
                                    if (cacheControl2 == null) {
                                        CacheControl.f25928n.getClass();
                                        cacheControl2 = CacheControl.Companion.b(request.f26111c);
                                        request.f26114f = cacheControl2;
                                    }
                                    if (cacheControl2.f25937j) {
                                        realCall2 = null;
                                        cacheStrategy = new CacheStrategy(null, null);
                                        request2 = cacheStrategy.f26178a;
                                        Response response4 = cacheStrategy.f26179b;
                                        cache = this.f26172a;
                                        if (cache != null) {
                                            synchronized (cache) {
                                                Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
                                                if (cacheStrategy.f26178a == null) {
                                                    Response response5 = cacheStrategy.f26179b;
                                                }
                                            }
                                        }
                                        realCall3 = realCall;
                                        if (!(realCall3 instanceof RealCall)) {
                                            realCall4 = realCall3;
                                        } else {
                                            realCall4 = realCall2;
                                        }
                                        if (realCall4 != null) {
                                            r52 = realCall2;
                                        } else {
                                            r52 = realCall4.f26294e;
                                        }
                                        if (r52 == 0) {
                                            r52 = EventListener.f26010a;
                                        }
                                        if (response == null && response4 == null) {
                                            response2 = response;
                                            ResponseBody responseBody2 = response2.f26133i;
                                            if (responseBody2 != null) {
                                                Util.c(responseBody2);
                                            }
                                        } else {
                                            response2 = response;
                                        }
                                        if (request2 != null && response4 == null) {
                                            Response.Builder builder2 = new Response.Builder();
                                            Request request4 = realInterceptorChain.f26363e;
                                            Intrinsics.checkNotNullParameter(request4, "request");
                                            builder2.f26140a = request4;
                                            Protocol protocol = Protocol.HTTP_1_1;
                                            Intrinsics.checkNotNullParameter(protocol, "protocol");
                                            builder2.f26141b = protocol;
                                            builder2.f26142c = 504;
                                            Intrinsics.checkNotNullParameter("Unsatisfiable Request (only-if-cached)", "message");
                                            builder2.f26143d = "Unsatisfiable Request (only-if-cached)";
                                            builder2.f26146g = Util.f26164c;
                                            builder2.f26149k = -1L;
                                            builder2.f26150l = System.currentTimeMillis();
                                            Response a13 = builder2.a();
                                            r52.A(realCall3, a13);
                                            return a13;
                                        }
                                        if (request2 != null) {
                                            Intrinsics.c(response4);
                                            Response.Builder builder3 = new Response.Builder(response4);
                                            Response a14 = Companion.a(f26171b, response4);
                                            Response.Builder.b("cacheResponse", a14);
                                            builder3.f26147i = a14;
                                            Response a15 = builder3.a();
                                            r52.b(realCall3, a15);
                                            return a15;
                                        }
                                        if (response4 != null) {
                                            r52.a(realCall3, response4);
                                        } else if (this.f26172a != null) {
                                            r52.c(realCall3);
                                        }
                                        try {
                                            Response b9 = ((RealInterceptorChain) chain).b(request2);
                                            if (response4 != null) {
                                                if (b9.f26130d == 304) {
                                                    z12 = true;
                                                } else {
                                                    z12 = false;
                                                }
                                                if (z12) {
                                                    Response.Builder builder4 = new Response.Builder(response4);
                                                    Companion companion = f26171b;
                                                    Headers headers = response4.f26132f;
                                                    Headers headers2 = b9.f26132f;
                                                    companion.getClass();
                                                    Headers.Builder builder5 = new Headers.Builder();
                                                    int length = headers.f26026a.length / 2;
                                                    int i15 = 0;
                                                    while (i15 < length) {
                                                        int i16 = i15 + 1;
                                                        String h = headers.h(i15);
                                                        String m4 = headers.m(i15);
                                                        if (!n.j("Warning", h, true) || !n.p(m4, "1")) {
                                                            if (!n.j(HttpHeaders.CONTENT_LENGTH, h, true) && !n.j("Content-Encoding", h, true) && !n.j(HttpHeaders.CONTENT_TYPE, h, true)) {
                                                                z14 = false;
                                                            } else {
                                                                z14 = true;
                                                            }
                                                            if (z14 || !Companion.b(h) || headers2.a(h) == null) {
                                                                builder5.c(h, m4);
                                                            }
                                                        }
                                                        i15 = i16;
                                                    }
                                                    int length2 = headers2.f26026a.length / 2;
                                                    int i17 = 0;
                                                    while (i17 < length2) {
                                                        int i18 = i17 + 1;
                                                        String h10 = headers2.h(i17);
                                                        if (!n.j(HttpHeaders.CONTENT_LENGTH, h10, true) && !n.j("Content-Encoding", h10, true) && !n.j(HttpHeaders.CONTENT_TYPE, h10, true)) {
                                                            z13 = false;
                                                        } else {
                                                            z13 = true;
                                                        }
                                                        if (!z13 && Companion.b(h10)) {
                                                            builder5.c(h10, headers2.m(i17));
                                                        }
                                                        i17 = i18;
                                                    }
                                                    builder4.c(builder5.d());
                                                    builder4.f26149k = b9.f26137s;
                                                    builder4.f26150l = b9.f26138t;
                                                    Companion companion2 = f26171b;
                                                    Response a16 = Companion.a(companion2, response4);
                                                    Response.Builder.b("cacheResponse", a16);
                                                    builder4.f26147i = a16;
                                                    Response a17 = Companion.a(companion2, b9);
                                                    Response.Builder.b("networkResponse", a17);
                                                    builder4.h = a17;
                                                    Response a18 = builder4.a();
                                                    ResponseBody responseBody3 = b9.f26133i;
                                                    Intrinsics.c(responseBody3);
                                                    responseBody3.close();
                                                    Cache cache3 = this.f26172a;
                                                    Intrinsics.c(cache3);
                                                    synchronized (cache3) {
                                                    }
                                                    this.f26172a.getClass();
                                                    Cache.C(response4, a18);
                                                    r52.b(realCall3, a18);
                                                    return a18;
                                                }
                                                ResponseBody responseBody4 = response4.f26133i;
                                                if (responseBody4 != null) {
                                                    Util.c(responseBody4);
                                                }
                                            }
                                            Response.Builder builder6 = new Response.Builder(b9);
                                            Companion companion3 = f26171b;
                                            Response a19 = Companion.a(companion3, response4);
                                            Response.Builder.b("cacheResponse", a19);
                                            builder6.f26147i = a19;
                                            Response a20 = Companion.a(companion3, b9);
                                            Response.Builder.b("networkResponse", a20);
                                            builder6.h = a20;
                                            Response a21 = builder6.a();
                                            if (this.f26172a != null) {
                                                if (okhttp3.internal.http.HttpHeaders.a(a21)) {
                                                    CacheStrategy.f26177c.getClass();
                                                    if (CacheStrategy.Companion.a(request2, a21)) {
                                                        final CacheRequest h11 = this.f26172a.h(a21);
                                                        if (h11 != null) {
                                                            Cache.RealCacheRequest.AnonymousClass1 body = h11.body();
                                                            ResponseBody responseBody5 = a21.f26133i;
                                                            Intrinsics.c(responseBody5);
                                                            final j source = responseBody5.source();
                                                            final w a22 = s.a(body);
                                                            d0 d0Var = new d0() { // from class: okhttp3.internal.cache.CacheInterceptor$cacheWritingResponse$cacheWritingSource$1

                                                                /* renamed from: a, reason: collision with root package name */
                                                                public boolean f26173a;

                                                                @Override // mt.d0
                                                                public final long N(@NotNull g sink, long j19) {
                                                                    Intrinsics.checkNotNullParameter(sink, "sink");
                                                                    try {
                                                                        long N = j.this.N(sink, j19);
                                                                        i iVar = a22;
                                                                        if (N == -1) {
                                                                            if (!this.f26173a) {
                                                                                this.f26173a = true;
                                                                                iVar.close();
                                                                            }
                                                                            return -1L;
                                                                        }
                                                                        sink.i0(sink.f23741b - N, N, iVar.d());
                                                                        iVar.F();
                                                                        return N;
                                                                    } catch (IOException e10) {
                                                                        if (!this.f26173a) {
                                                                            this.f26173a = true;
                                                                            h11.abort();
                                                                        }
                                                                        throw e10;
                                                                    }
                                                                }

                                                                @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
                                                                public final void close() {
                                                                    if (!this.f26173a && !Util.g(this, TimeUnit.MILLISECONDS)) {
                                                                        this.f26173a = true;
                                                                        h11.abort();
                                                                    }
                                                                    j.this.close();
                                                                }

                                                                @Override // mt.d0
                                                                @NotNull
                                                                public final e0 e() {
                                                                    return j.this.e();
                                                                }
                                                            };
                                                            String h12 = Response.h(a21, HttpHeaders.CONTENT_TYPE);
                                                            long contentLength = a21.f26133i.contentLength();
                                                            Response.Builder builder7 = new Response.Builder(a21);
                                                            builder7.f26146g = new RealResponseBody(h12, contentLength, s.b(d0Var));
                                                            a21 = builder7.a();
                                                        }
                                                        if (response4 != null) {
                                                            r52.c(realCall3);
                                                        }
                                                        return a21;
                                                    }
                                                }
                                                HttpMethod httpMethod = HttpMethod.f26358a;
                                                String str3 = request2.f26110b;
                                                httpMethod.getClass();
                                                if (HttpMethod.a(str3)) {
                                                    try {
                                                        Cache cache4 = this.f26172a;
                                                        cache4.getClass();
                                                        Intrinsics.checkNotNullParameter(request2, "request");
                                                        HttpUrl httpUrl = request2.f26109a;
                                                        Cache.f25901b.getClass();
                                                        String key = Cache.Companion.a(httpUrl);
                                                        DiskLruCache diskLruCache = cache4.f25902a;
                                                        synchronized (diskLruCache) {
                                                            Intrinsics.checkNotNullParameter(key, "key");
                                                            diskLruCache.d0();
                                                            diskLruCache.a();
                                                            DiskLruCache.u0(key);
                                                            DiskLruCache.Entry entry = diskLruCache.f26201s.get(key);
                                                            if (entry != null) {
                                                                diskLruCache.s0(entry);
                                                                if (diskLruCache.f26199q <= diskLruCache.f26195e) {
                                                                    diskLruCache.f26206y = false;
                                                                }
                                                            }
                                                        }
                                                    } catch (IOException unused) {
                                                    }
                                                }
                                            }
                                            return a21;
                                        } catch (Throwable th2) {
                                            if (response2 != null && (responseBody = response2.f26133i) != null) {
                                                Util.c(responseBody);
                                            }
                                            throw th2;
                                        }
                                    }
                                }
                                realCall2 = null;
                                request2 = cacheStrategy.f26178a;
                                Response response42 = cacheStrategy.f26179b;
                                cache = this.f26172a;
                                if (cache != null) {
                                }
                                realCall3 = realCall;
                                if (!(realCall3 instanceof RealCall)) {
                                }
                                if (realCall4 != null) {
                                }
                                if (r52 == 0) {
                                }
                                if (response == null) {
                                }
                                response2 = response;
                                if (request2 != null) {
                                }
                                if (request2 != null) {
                                }
                            }
                        }
                        String str4 = factory.f26189k;
                        if (str4 != null) {
                            request = request3;
                            str2 = str;
                        } else {
                            if (date3 != null) {
                                str4 = factory.f26186g;
                            } else if (date != null) {
                                str4 = factory.f26184e;
                            } else {
                                request = request3;
                                cacheStrategy = new CacheStrategy(request, null);
                                if (cacheStrategy.f26178a != null) {
                                }
                                realCall2 = null;
                                request2 = cacheStrategy.f26178a;
                                Response response422 = cacheStrategy.f26179b;
                                cache = this.f26172a;
                                if (cache != null) {
                                }
                                realCall3 = realCall;
                                if (!(realCall3 instanceof RealCall)) {
                                }
                                if (realCall4 != null) {
                                }
                                if (r52 == 0) {
                                }
                                if (response == null) {
                                }
                                response2 = response;
                                if (request2 != null) {
                                }
                                if (request2 != null) {
                                }
                            }
                            request = request3;
                        }
                        Headers.Builder j19 = request.f26111c.j();
                        Intrinsics.c(str4);
                        j19.c(str2, str4);
                        Request.Builder builder8 = new Request.Builder(request);
                        builder8.d(j19.d());
                        cacheStrategy = new CacheStrategy(builder8.b(), response3);
                        if (cacheStrategy.f26178a != null) {
                        }
                        realCall2 = null;
                        request2 = cacheStrategy.f26178a;
                        Response response4222 = cacheStrategy.f26179b;
                        cache = this.f26172a;
                        if (cache != null) {
                        }
                        realCall3 = realCall;
                        if (!(realCall3 instanceof RealCall)) {
                        }
                        if (realCall4 != null) {
                        }
                        if (r52 == 0) {
                        }
                        if (response == null) {
                        }
                        response2 = response;
                        if (request2 != null) {
                        }
                        if (request2 != null) {
                        }
                    }
                }
                realInterceptorChain = realInterceptorChain2;
                realCall = realCall5;
                response = a10;
                request = request3;
                cacheStrategy = new CacheStrategy(request, null);
                if (cacheStrategy.f26178a != null) {
                }
                realCall2 = null;
                request2 = cacheStrategy.f26178a;
                Response response42222 = cacheStrategy.f26179b;
                cache = this.f26172a;
                if (cache != null) {
                }
                realCall3 = realCall;
                if (!(realCall3 instanceof RealCall)) {
                }
                if (realCall4 != null) {
                }
                if (r52 == 0) {
                }
                if (response == null) {
                }
                response2 = response;
                if (request2 != null) {
                }
                if (request2 != null) {
                }
            }
        }
        realInterceptorChain = realInterceptorChain2;
        realCall = realCall5;
        response = a10;
        request = request3;
        if (cacheStrategy.f26178a != null) {
        }
        realCall2 = null;
        request2 = cacheStrategy.f26178a;
        Response response422222 = cacheStrategy.f26179b;
        cache = this.f26172a;
        if (cache != null) {
        }
        realCall3 = realCall;
        if (!(realCall3 instanceof RealCall)) {
        }
        if (realCall4 != null) {
        }
        if (r52 == 0) {
        }
        if (response == null) {
        }
        response2 = response;
        if (request2 != null) {
        }
        if (request2 != null) {
        }
    }
}
