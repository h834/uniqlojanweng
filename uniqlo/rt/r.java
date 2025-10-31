package rt;

import com.facebook.stetho.server.http.HttpHeaders;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import rt.x;

/* compiled from: OkHttpCall.java */
/* loaded from: classes2.dex */
public final class r<T> implements rt.b<T> {

    /* renamed from: a, reason: collision with root package name */
    public final y f30113a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f30114b;

    /* renamed from: c, reason: collision with root package name */
    public final Call.Factory f30115c;

    /* renamed from: d, reason: collision with root package name */
    public final f<ResponseBody, T> f30116d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f30117e;

    /* renamed from: f, reason: collision with root package name */
    public Call f30118f;

    /* renamed from: i, reason: collision with root package name */
    public Throwable f30119i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f30120p;

    /* compiled from: OkHttpCall.java */
    /* loaded from: classes2.dex */
    public class a implements Callback {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f30121a;

        public a(d dVar) {
            this.f30121a = dVar;
        }

        @Override // okhttp3.Callback
        public final void a(RealCall realCall, Response response) {
            d dVar = this.f30121a;
            r rVar = r.this;
            try {
                try {
                    dVar.a(rVar, rVar.d(response));
                } catch (Throwable th2) {
                    e0.m(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                e0.m(th3);
                try {
                    dVar.b(rVar, th3);
                } catch (Throwable th4) {
                    e0.m(th4);
                    th4.printStackTrace();
                }
            }
        }

        @Override // okhttp3.Callback
        public final void b(RealCall realCall, IOException iOException) {
            try {
                this.f30121a.b(r.this, iOException);
            } catch (Throwable th2) {
                e0.m(th2);
                th2.printStackTrace();
            }
        }
    }

    /* compiled from: OkHttpCall.java */
    /* loaded from: classes2.dex */
    public static final class b extends ResponseBody {

        /* renamed from: a, reason: collision with root package name */
        public final ResponseBody f30123a;

        /* renamed from: b, reason: collision with root package name */
        public final mt.x f30124b;

        /* renamed from: c, reason: collision with root package name */
        public IOException f30125c;

        /* compiled from: OkHttpCall.java */
        /* loaded from: classes2.dex */
        public class a extends mt.n {
            public a(mt.j jVar) {
                super(jVar);
            }

            @Override // mt.n, mt.d0
            public final long N(mt.g gVar, long j10) {
                try {
                    return super.N(gVar, j10);
                } catch (IOException e10) {
                    b.this.f30125c = e10;
                    throw e10;
                }
            }
        }

        public b(ResponseBody responseBody) {
            this.f30123a = responseBody;
            this.f30124b = mt.s.b(new a(responseBody.source()));
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f30123a.close();
        }

        @Override // okhttp3.ResponseBody
        public final long contentLength() {
            return this.f30123a.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public final MediaType contentType() {
            return this.f30123a.contentType();
        }

        @Override // okhttp3.ResponseBody
        public final mt.j source() {
            return this.f30124b;
        }
    }

    /* compiled from: OkHttpCall.java */
    /* loaded from: classes2.dex */
    public static final class c extends ResponseBody {

        /* renamed from: a, reason: collision with root package name */
        public final MediaType f30127a;

        /* renamed from: b, reason: collision with root package name */
        public final long f30128b;

        public c(MediaType mediaType, long j10) {
            this.f30127a = mediaType;
            this.f30128b = j10;
        }

        @Override // okhttp3.ResponseBody
        public final long contentLength() {
            return this.f30128b;
        }

        @Override // okhttp3.ResponseBody
        public final MediaType contentType() {
            return this.f30127a;
        }

        @Override // okhttp3.ResponseBody
        public final mt.j source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public r(y yVar, Object[] objArr, Call.Factory factory, f<ResponseBody, T> fVar) {
        this.f30113a = yVar;
        this.f30114b = objArr;
        this.f30115c = factory;
        this.f30116d = fVar;
    }

    @Override // rt.b
    public final void C(d<T> dVar) {
        Call call;
        Throwable th2;
        synchronized (this) {
            if (!this.f30120p) {
                this.f30120p = true;
                call = this.f30118f;
                th2 = this.f30119i;
                if (call == null && th2 == null) {
                    try {
                        Call b9 = b();
                        this.f30118f = b9;
                        call = b9;
                    } catch (Throwable th3) {
                        th2 = th3;
                        e0.m(th2);
                        this.f30119i = th2;
                    }
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th2 != null) {
            dVar.b(this, th2);
            return;
        }
        if (this.f30117e) {
            call.cancel();
        }
        FirebasePerfOkHttpClient.enqueue(call, new a(dVar));
    }

    @Override // rt.b
    public final synchronized Request a() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return c().a();
    }

    public final Call b() {
        HttpUrl.Builder builder;
        HttpUrl url;
        y yVar = this.f30113a;
        yVar.getClass();
        Object[] objArr = this.f30114b;
        int length = objArr.length;
        v<?>[] vVarArr = yVar.f30198j;
        if (length == vVarArr.length) {
            x xVar = new x(yVar.f30192c, yVar.f30191b, yVar.f30193d, yVar.f30194e, yVar.f30195f, yVar.f30196g, yVar.h, yVar.f30197i);
            if (yVar.f30199k) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(objArr[i10]);
                vVarArr[i10].a(xVar, objArr[i10]);
            }
            HttpUrl.Builder builder2 = xVar.f30181d;
            if (builder2 != null) {
                url = builder2.c();
            } else {
                String link = xVar.f30180c;
                HttpUrl httpUrl = xVar.f30179b;
                httpUrl.getClass();
                Intrinsics.checkNotNullParameter(link, "link");
                Intrinsics.checkNotNullParameter(link, "link");
                try {
                    builder = new HttpUrl.Builder();
                    builder.f(link, httpUrl);
                } catch (IllegalArgumentException unused) {
                    builder = null;
                }
                if (builder == null) {
                    url = null;
                } else {
                    url = builder.c();
                }
                if (url == null) {
                    throw new IllegalArgumentException("Malformed URL. Base: " + httpUrl + ", Relative: " + xVar.f30180c);
                }
            }
            RequestBody requestBody = xVar.f30187k;
            if (requestBody == null) {
                FormBody.Builder builder3 = xVar.f30186j;
                if (builder3 != null) {
                    requestBody = new FormBody(builder3.f26015b, builder3.f26016c);
                } else {
                    MultipartBody.Builder builder4 = xVar.f30185i;
                    if (builder4 != null) {
                        ArrayList arrayList2 = builder4.f26063c;
                        if (!arrayList2.isEmpty()) {
                            requestBody = new MultipartBody(builder4.f26061a, builder4.f26062b, Util.x(arrayList2));
                        } else {
                            throw new IllegalStateException("Multipart body must have at least one part.".toString());
                        }
                    } else if (xVar.h) {
                        requestBody = RequestBody.c(new byte[0]);
                    }
                }
            }
            MediaType mediaType = xVar.f30184g;
            Headers.Builder builder5 = xVar.f30183f;
            if (mediaType != null) {
                if (requestBody != null) {
                    requestBody = new x.a(requestBody, mediaType);
                } else {
                    builder5.a(HttpHeaders.CONTENT_TYPE, mediaType.f26050a);
                }
            }
            Request.Builder builder6 = xVar.f30182e;
            builder6.getClass();
            Intrinsics.checkNotNullParameter(url, "url");
            builder6.f26115a = url;
            builder6.d(builder5.d());
            builder6.e(xVar.f30178a, requestBody);
            builder6.g(new j(yVar.f30190a, arrayList), j.class);
            RealCall b9 = this.f30115c.b(builder6.b());
            if (b9 != null) {
                return b9;
            }
            throw new NullPointerException("Call.Factory returned null.");
        }
        throw new IllegalArgumentException(a0.f.k(a2.p.l("Argument count (", length, ") doesn't match expected count ("), vVarArr.length, ")"));
    }

    public final Call c() {
        Call call = this.f30118f;
        if (call != null) {
            return call;
        }
        Throwable th2 = this.f30119i;
        if (th2 != null) {
            if (!(th2 instanceof IOException)) {
                if (th2 instanceof RuntimeException) {
                    throw ((RuntimeException) th2);
                }
                throw ((Error) th2);
            }
            throw ((IOException) th2);
        }
        try {
            Call b9 = b();
            this.f30118f = b9;
            return b9;
        } catch (IOException | Error | RuntimeException e10) {
            e0.m(e10);
            this.f30119i = e10;
            throw e10;
        }
    }

    @Override // rt.b
    public final void cancel() {
        Call call;
        this.f30117e = true;
        synchronized (this) {
            call = this.f30118f;
        }
        if (call != null) {
            call.cancel();
        }
    }

    public final Object clone() {
        return new r(this.f30113a, this.f30114b, this.f30115c, this.f30116d);
    }

    public final z<T> d(Response response) {
        ResponseBody responseBody = response.f26133i;
        Response.Builder builder = new Response.Builder(response);
        builder.f26146g = new c(responseBody.contentType(), responseBody.contentLength());
        Response a10 = builder.a();
        int i10 = a10.f26130d;
        if (i10 >= 200 && i10 < 300) {
            if (i10 != 204 && i10 != 205) {
                b bVar = new b(responseBody);
                try {
                    T a11 = this.f30116d.a(bVar);
                    if (a10.C()) {
                        return new z<>(a10, a11, null);
                    }
                    throw new IllegalArgumentException("rawResponse must be successful response");
                } catch (RuntimeException e10) {
                    IOException iOException = bVar.f30125c;
                    if (iOException == null) {
                        throw e10;
                    }
                    throw iOException;
                }
            }
            responseBody.close();
            if (a10.C()) {
                return new z<>(a10, null, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        try {
            mt.g gVar = new mt.g();
            responseBody.source().k(gVar);
            ResponseBody create = ResponseBody.create(responseBody.contentType(), responseBody.contentLength(), gVar);
            Objects.requireNonNull(create, "body == null");
            if (!a10.C()) {
                return new z<>(a10, null, create);
            }
            throw new IllegalArgumentException("rawResponse should not be successful response");
        } finally {
            responseBody.close();
        }
    }

    @Override // rt.b
    public final z<T> execute() {
        Call c10;
        synchronized (this) {
            if (!this.f30120p) {
                this.f30120p = true;
                c10 = c();
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.f30117e) {
            c10.cancel();
        }
        return d(FirebasePerfOkHttpClient.execute(c10));
    }

    @Override // rt.b
    public final boolean h() {
        boolean z10 = true;
        if (this.f30117e) {
            return true;
        }
        synchronized (this) {
            Call call = this.f30118f;
            if (call == null || !call.h()) {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // rt.b
    /* renamed from: clone */
    public final rt.b mo7clone() {
        return new r(this.f30113a, this.f30114b, this.f30115c, this.f30116d);
    }
}
