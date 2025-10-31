package okhttp3;

import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.internal.connection.Exchange;
import org.jetbrains.annotations.NotNull;

/* compiled from: Response.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Response implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Request f26127a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Protocol f26128b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f26129c;

    /* renamed from: d, reason: collision with root package name */
    public final int f26130d;

    /* renamed from: e, reason: collision with root package name */
    public final Handshake f26131e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final Headers f26132f;

    /* renamed from: i, reason: collision with root package name */
    public final ResponseBody f26133i;

    /* renamed from: p, reason: collision with root package name */
    public final Response f26134p;

    /* renamed from: q, reason: collision with root package name */
    public final Response f26135q;

    /* renamed from: r, reason: collision with root package name */
    public final Response f26136r;

    /* renamed from: s, reason: collision with root package name */
    public final long f26137s;

    /* renamed from: t, reason: collision with root package name */
    public final long f26138t;
    public final Exchange u;

    /* renamed from: v, reason: collision with root package name */
    public CacheControl f26139v;

    public Response(@NotNull Request request, @NotNull Protocol protocol, @NotNull String message, int i10, Handshake handshake, @NotNull Headers headers, ResponseBody responseBody, Response response, Response response2, Response response3, long j10, long j11, Exchange exchange) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f26127a = request;
        this.f26128b = protocol;
        this.f26129c = message;
        this.f26130d = i10;
        this.f26131e = handshake;
        this.f26132f = headers;
        this.f26133i = responseBody;
        this.f26134p = response;
        this.f26135q = response2;
        this.f26136r = response3;
        this.f26137s = j10;
        this.f26138t = j11;
        this.u = exchange;
    }

    public static String h(Response response, String name) {
        response.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        String a10 = response.f26132f.a(name);
        if (a10 == null) {
            return null;
        }
        return a10;
    }

    public final boolean C() {
        int i10 = this.f26130d;
        if (200 > i10 || i10 >= 300) {
            return false;
        }
        return true;
    }

    @NotNull
    public final CacheControl a() {
        CacheControl cacheControl = this.f26139v;
        if (cacheControl == null) {
            CacheControl.f25928n.getClass();
            CacheControl b9 = CacheControl.Companion.b(this.f26132f);
            this.f26139v = b9;
            return b9;
        }
        return cacheControl;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ResponseBody responseBody = this.f26133i;
        if (responseBody != null) {
            responseBody.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
    }

    @NotNull
    public final String toString() {
        return "Response{protocol=" + this.f26128b + ", code=" + this.f26130d + ", message=" + this.f26129c + ", url=" + this.f26127a.f26109a + '}';
    }

    /* compiled from: Response.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        public Request f26140a;

        /* renamed from: b, reason: collision with root package name */
        public Protocol f26141b;

        /* renamed from: c, reason: collision with root package name */
        public int f26142c;

        /* renamed from: d, reason: collision with root package name */
        public String f26143d;

        /* renamed from: e, reason: collision with root package name */
        public Handshake f26144e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public Headers.Builder f26145f;

        /* renamed from: g, reason: collision with root package name */
        public ResponseBody f26146g;
        public Response h;

        /* renamed from: i, reason: collision with root package name */
        public Response f26147i;

        /* renamed from: j, reason: collision with root package name */
        public Response f26148j;

        /* renamed from: k, reason: collision with root package name */
        public long f26149k;

        /* renamed from: l, reason: collision with root package name */
        public long f26150l;

        /* renamed from: m, reason: collision with root package name */
        public Exchange f26151m;

        public Builder() {
            this.f26142c = -1;
            this.f26145f = new Headers.Builder();
        }

        public static void b(String str, Response response) {
            boolean z10;
            boolean z11;
            boolean z12;
            if (response != null) {
                boolean z13 = true;
                if (response.f26133i == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (response.f26134p == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        if (response.f26135q == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            if (response.f26136r != null) {
                                z13 = false;
                            }
                            if (z13) {
                                return;
                            } else {
                                throw new IllegalArgumentException(Intrinsics.i(".priorResponse != null", str).toString());
                            }
                        }
                        throw new IllegalArgumentException(Intrinsics.i(".cacheResponse != null", str).toString());
                    }
                    throw new IllegalArgumentException(Intrinsics.i(".networkResponse != null", str).toString());
                }
                throw new IllegalArgumentException(Intrinsics.i(".body != null", str).toString());
            }
        }

        @NotNull
        public final Response a() {
            boolean z10;
            int i10 = this.f26142c;
            if (i10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                Request request = this.f26140a;
                if (request != null) {
                    Protocol protocol = this.f26141b;
                    if (protocol != null) {
                        String str = this.f26143d;
                        if (str != null) {
                            return new Response(request, protocol, str, i10, this.f26144e, this.f26145f.d(), this.f26146g, this.h, this.f26147i, this.f26148j, this.f26149k, this.f26150l, this.f26151m);
                        }
                        throw new IllegalStateException("message == null".toString());
                    }
                    throw new IllegalStateException("protocol == null".toString());
                }
                throw new IllegalStateException("request == null".toString());
            }
            throw new IllegalStateException(Intrinsics.i(Integer.valueOf(i10), "code < 0: ").toString());
        }

        @NotNull
        public final void c(@NotNull Headers headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            Headers.Builder j10 = headers.j();
            Intrinsics.checkNotNullParameter(j10, "<set-?>");
            this.f26145f = j10;
        }

        public Builder(@NotNull Response response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.f26142c = -1;
            this.f26140a = response.f26127a;
            this.f26141b = response.f26128b;
            this.f26142c = response.f26130d;
            this.f26143d = response.f26129c;
            this.f26144e = response.f26131e;
            this.f26145f = response.f26132f.j();
            this.f26146g = response.f26133i;
            this.h = response.f26134p;
            this.f26147i = response.f26135q;
            this.f26148j = response.f26136r;
            this.f26149k = response.f26137s;
            this.f26150l = response.f26138t;
            this.f26151m = response.u;
        }
    }
}
