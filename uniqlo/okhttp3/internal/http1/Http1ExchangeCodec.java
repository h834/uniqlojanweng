package okhttp3.internal.http1;

import com.google.android.gms.common.api.a;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import kotlin.text.r;
import mt.b0;
import mt.d0;
import mt.e0;
import mt.g;
import mt.i;
import mt.j;
import mt.o;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import org.jetbrains.annotations.NotNull;

/* compiled from: Http1ExchangeCodec.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Http1ExchangeCodec implements ExchangeCodec {

    /* renamed from: a, reason: collision with root package name */
    public final OkHttpClient f26378a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final RealConnection f26379b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final j f26380c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final i f26381d;

    /* renamed from: e, reason: collision with root package name */
    public int f26382e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final HeadersReader f26383f;

    /* renamed from: g, reason: collision with root package name */
    public Headers f26384g;

    /* compiled from: Http1ExchangeCodec.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public abstract class AbstractSource implements d0 {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final o f26385a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f26386b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Http1ExchangeCodec f26387c;

        public AbstractSource(Http1ExchangeCodec this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f26387c = this$0;
            this.f26385a = new o(this$0.f26380c.e());
        }

        @Override // mt.d0
        public long N(@NotNull g sink, long j10) {
            Http1ExchangeCodec http1ExchangeCodec = this.f26387c;
            Intrinsics.checkNotNullParameter(sink, "sink");
            try {
                return http1ExchangeCodec.f26380c.N(sink, j10);
            } catch (IOException e10) {
                http1ExchangeCodec.f26379b.k();
                a();
                throw e10;
            }
        }

        public final void a() {
            Http1ExchangeCodec http1ExchangeCodec = this.f26387c;
            int i10 = http1ExchangeCodec.f26382e;
            if (i10 == 6) {
                return;
            }
            if (i10 == 5) {
                Http1ExchangeCodec.i(http1ExchangeCodec, this.f26385a);
                http1ExchangeCodec.f26382e = 6;
                return;
            }
            throw new IllegalStateException(Intrinsics.i(Integer.valueOf(http1ExchangeCodec.f26382e), "state: "));
        }

        @Override // mt.d0
        @NotNull
        public final e0 e() {
            return this.f26385a;
        }
    }

    /* compiled from: Http1ExchangeCodec.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class ChunkedSink implements b0 {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final o f26388a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f26389b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Http1ExchangeCodec f26390c;

        public ChunkedSink(Http1ExchangeCodec this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f26390c = this$0;
            this.f26388a = new o(this$0.f26381d.e());
        }

        @Override // mt.b0
        public final void A(@NotNull g source, long j10) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (!this.f26389b) {
                if (j10 == 0) {
                    return;
                }
                Http1ExchangeCodec http1ExchangeCodec = this.f26390c;
                http1ExchangeCodec.f26381d.Y(j10);
                i iVar = http1ExchangeCodec.f26381d;
                iVar.Q("\r\n");
                iVar.A(source, j10);
                iVar.Q("\r\n");
                return;
            }
            throw new IllegalStateException("closed".toString());
        }

        @Override // mt.b0, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.f26389b) {
                return;
            }
            this.f26389b = true;
            this.f26390c.f26381d.Q("0\r\n\r\n");
            Http1ExchangeCodec.i(this.f26390c, this.f26388a);
            this.f26390c.f26382e = 3;
        }

        @Override // mt.b0
        @NotNull
        public final e0 e() {
            return this.f26388a;
        }

        @Override // mt.b0, java.io.Flushable
        public final synchronized void flush() {
            if (this.f26389b) {
                return;
            }
            this.f26390c.f26381d.flush();
        }
    }

    /* compiled from: Http1ExchangeCodec.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class ChunkedSource extends AbstractSource {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final HttpUrl f26391d;

        /* renamed from: e, reason: collision with root package name */
        public long f26392e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f26393f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ Http1ExchangeCodec f26394i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChunkedSource(@NotNull Http1ExchangeCodec this$0, HttpUrl url) {
            super(this$0);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(url, "url");
            this.f26394i = this$0;
            this.f26391d = url;
            this.f26392e = -1L;
            this.f26393f = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, mt.d0
        public final long N(@NotNull g sink, long j10) {
            boolean z10;
            Intrinsics.checkNotNullParameter(sink, "sink");
            boolean z11 = true;
            if (j10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (!this.f26386b) {
                    if (!this.f26393f) {
                        return -1L;
                    }
                    long j11 = this.f26392e;
                    Http1ExchangeCodec http1ExchangeCodec = this.f26394i;
                    if (j11 == 0 || j11 == -1) {
                        if (j11 != -1) {
                            http1ExchangeCodec.f26380c.g0();
                        }
                        try {
                            this.f26392e = http1ExchangeCodec.f26380c.D0();
                            String obj = r.S(http1ExchangeCodec.f26380c.g0()).toString();
                            if (this.f26392e >= 0) {
                                if (obj.length() <= 0) {
                                    z11 = false;
                                }
                                if (!z11 || n.p(obj, ";")) {
                                    if (this.f26392e == 0) {
                                        this.f26393f = false;
                                        http1ExchangeCodec.f26384g = http1ExchangeCodec.f26383f.a();
                                        OkHttpClient okHttpClient = http1ExchangeCodec.f26378a;
                                        Intrinsics.c(okHttpClient);
                                        Headers headers = http1ExchangeCodec.f26384g;
                                        Intrinsics.c(headers);
                                        HttpHeaders.d(okHttpClient.f26077r, this.f26391d, headers);
                                        a();
                                    }
                                    if (!this.f26393f) {
                                        return -1L;
                                    }
                                }
                            }
                            throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f26392e + obj + '\"');
                        } catch (NumberFormatException e10) {
                            throw new ProtocolException(e10.getMessage());
                        }
                    }
                    long N = super.N(sink, Math.min(j10, this.f26392e));
                    if (N != -1) {
                        this.f26392e -= N;
                        return N;
                    }
                    http1ExchangeCodec.f26379b.k();
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    a();
                    throw protocolException;
                }
                throw new IllegalStateException("closed".toString());
            }
            throw new IllegalArgumentException(Intrinsics.i(Long.valueOf(j10), "byteCount < 0: ").toString());
        }

        @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f26386b) {
                return;
            }
            if (this.f26393f && !Util.g(this, TimeUnit.MILLISECONDS)) {
                this.f26394i.f26379b.k();
                a();
            }
            this.f26386b = true;
        }
    }

    /* compiled from: Http1ExchangeCodec.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    /* compiled from: Http1ExchangeCodec.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class FixedLengthSource extends AbstractSource {

        /* renamed from: d, reason: collision with root package name */
        public long f26395d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Http1ExchangeCodec f26396e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FixedLengthSource(Http1ExchangeCodec this$0, long j10) {
            super(this$0);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f26396e = this$0;
            this.f26395d = j10;
            if (j10 == 0) {
                a();
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, mt.d0
        public final long N(@NotNull g sink, long j10) {
            boolean z10;
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (j10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (!this.f26386b) {
                    long j11 = this.f26395d;
                    if (j11 == 0) {
                        return -1L;
                    }
                    long N = super.N(sink, Math.min(j11, j10));
                    if (N != -1) {
                        long j12 = this.f26395d - N;
                        this.f26395d = j12;
                        if (j12 == 0) {
                            a();
                        }
                        return N;
                    }
                    this.f26396e.f26379b.k();
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    a();
                    throw protocolException;
                }
                throw new IllegalStateException("closed".toString());
            }
            throw new IllegalArgumentException(Intrinsics.i(Long.valueOf(j10), "byteCount < 0: ").toString());
        }

        @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f26386b) {
                return;
            }
            if (this.f26395d != 0 && !Util.g(this, TimeUnit.MILLISECONDS)) {
                this.f26396e.f26379b.k();
                a();
            }
            this.f26386b = true;
        }
    }

    /* compiled from: Http1ExchangeCodec.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class KnownLengthSink implements b0 {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final o f26397a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f26398b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Http1ExchangeCodec f26399c;

        public KnownLengthSink(Http1ExchangeCodec this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f26399c = this$0;
            this.f26397a = new o(this$0.f26381d.e());
        }

        @Override // mt.b0
        public final void A(@NotNull g source, long j10) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (!this.f26398b) {
                long j11 = source.f23741b;
                byte[] bArr = Util.f26162a;
                if ((0 | j10) >= 0 && 0 <= j11 && j11 - 0 >= j10) {
                    this.f26399c.f26381d.A(source, j10);
                    return;
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            throw new IllegalStateException("closed".toString());
        }

        @Override // mt.b0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f26398b) {
                return;
            }
            this.f26398b = true;
            o oVar = this.f26397a;
            Http1ExchangeCodec http1ExchangeCodec = this.f26399c;
            Http1ExchangeCodec.i(http1ExchangeCodec, oVar);
            http1ExchangeCodec.f26382e = 3;
        }

        @Override // mt.b0
        @NotNull
        public final e0 e() {
            return this.f26397a;
        }

        @Override // mt.b0, java.io.Flushable
        public final void flush() {
            if (this.f26398b) {
                return;
            }
            this.f26399c.f26381d.flush();
        }
    }

    /* compiled from: Http1ExchangeCodec.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public final class UnknownLengthSource extends AbstractSource {

        /* renamed from: d, reason: collision with root package name */
        public boolean f26400d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownLengthSource(Http1ExchangeCodec this$0) {
            super(this$0);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, mt.d0
        public final long N(@NotNull g sink, long j10) {
            boolean z10;
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (j10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (!this.f26386b) {
                    if (this.f26400d) {
                        return -1L;
                    }
                    long N = super.N(sink, j10);
                    if (N == -1) {
                        this.f26400d = true;
                        a();
                        return -1L;
                    }
                    return N;
                }
                throw new IllegalStateException("closed".toString());
            }
            throw new IllegalArgumentException(Intrinsics.i(Long.valueOf(j10), "byteCount < 0: ").toString());
        }

        @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f26386b) {
                return;
            }
            if (!this.f26400d) {
                a();
            }
            this.f26386b = true;
        }
    }

    static {
        new Companion(0);
    }

    public Http1ExchangeCodec(OkHttpClient okHttpClient, @NotNull RealConnection connection, @NotNull j source, @NotNull i sink) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f26378a = okHttpClient;
        this.f26379b = connection;
        this.f26380c = source;
        this.f26381d = sink;
        this.f26383f = new HeadersReader(source);
    }

    public static final void i(Http1ExchangeCodec http1ExchangeCodec, o oVar) {
        http1ExchangeCodec.getClass();
        e0 e0Var = oVar.f23751e;
        e0.a delegate = e0.f23736d;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        oVar.f23751e = delegate;
        e0Var.a();
        e0Var.b();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void a() {
        this.f26381d.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void b(@NotNull Request request) {
        boolean z10;
        Intrinsics.checkNotNullParameter(request, "request");
        RequestLine requestLine = RequestLine.f26370a;
        Proxy.Type proxyType = this.f26379b.f26312b.f26160b.type();
        Intrinsics.checkNotNullExpressionValue(proxyType, "connection.route().proxy.type()");
        requestLine.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(proxyType, "proxyType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.f26110b);
        sb2.append(' ');
        HttpUrl httpUrl = request.f26109a;
        if (!httpUrl.f26038j && proxyType == Proxy.Type.HTTP) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            sb2.append(httpUrl);
        } else {
            sb2.append(RequestLine.a(httpUrl));
        }
        sb2.append(" HTTP/1.1");
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
        l(request.f26111c, sb3);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public final d0 c(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!HttpHeaders.a(response)) {
            return j(0L);
        }
        boolean z10 = true;
        if (n.j("chunked", Response.h(response, "Transfer-Encoding"), true)) {
            HttpUrl httpUrl = response.f26127a.f26109a;
            int i10 = this.f26382e;
            if (i10 != 4) {
                z10 = false;
            }
            if (z10) {
                this.f26382e = 5;
                return new ChunkedSource(this, httpUrl);
            }
            throw new IllegalStateException(Intrinsics.i(Integer.valueOf(i10), "state: ").toString());
        }
        long j10 = Util.j(response);
        if (j10 != -1) {
            return j(j10);
        }
        int i11 = this.f26382e;
        if (i11 != 4) {
            z10 = false;
        }
        if (z10) {
            this.f26382e = 5;
            this.f26379b.k();
            return new UnknownLengthSource(this);
        }
        throw new IllegalStateException(Intrinsics.i(Integer.valueOf(i11), "state: ").toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void cancel() {
        Socket socket = this.f26379b.f26313c;
        if (socket != null) {
            Util.d(socket);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Response.Builder d(boolean z10) {
        HeadersReader headersReader = this.f26383f;
        int i10 = this.f26382e;
        boolean z11 = true;
        if (i10 != 1 && i10 != 3) {
            z11 = false;
        }
        if (z11) {
            HttpUrl.Builder builder = null;
            try {
                StatusLine.Companion companion = StatusLine.f26372d;
                String H = headersReader.f26376a.H(headersReader.f26377b);
                headersReader.f26377b -= H.length();
                companion.getClass();
                StatusLine a10 = StatusLine.Companion.a(H);
                int i11 = a10.f26374b;
                Response.Builder builder2 = new Response.Builder();
                Protocol protocol = a10.f26373a;
                Intrinsics.checkNotNullParameter(protocol, "protocol");
                builder2.f26141b = protocol;
                builder2.f26142c = i11;
                String message = a10.f26375c;
                Intrinsics.checkNotNullParameter(message, "message");
                builder2.f26143d = message;
                builder2.c(headersReader.a());
                if (z10 && i11 == 100) {
                    return null;
                }
                if (i11 == 100) {
                    this.f26382e = 3;
                } else {
                    this.f26382e = 4;
                }
                return builder2;
            } catch (EOFException e10) {
                HttpUrl httpUrl = this.f26379b.f26312b.f26159a.f25896i;
                httpUrl.getClass();
                Intrinsics.checkNotNullParameter("/...", "link");
                try {
                    HttpUrl.Builder builder3 = new HttpUrl.Builder();
                    builder3.f("/...", httpUrl);
                    builder = builder3;
                } catch (IllegalArgumentException unused) {
                }
                Intrinsics.c(builder);
                Intrinsics.checkNotNullParameter("", "username");
                HttpUrl.Companion companion2 = HttpUrl.f26028k;
                String a11 = HttpUrl.Companion.a(companion2, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
                Intrinsics.checkNotNullParameter(a11, "<set-?>");
                builder.f26041b = a11;
                Intrinsics.checkNotNullParameter("", "password");
                String a12 = HttpUrl.Companion.a(companion2, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
                Intrinsics.checkNotNullParameter(a12, "<set-?>");
                builder.f26042c = a12;
                throw new IOException(Intrinsics.i(builder.c().f26037i, "unexpected end of stream on "), e10);
            }
        }
        throw new IllegalStateException(Intrinsics.i(Integer.valueOf(i10), "state: ").toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public final RealConnection e() {
        return this.f26379b;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void f() {
        this.f26381d.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final long g(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!HttpHeaders.a(response)) {
            return 0L;
        }
        if (n.j("chunked", Response.h(response, "Transfer-Encoding"), true)) {
            return -1L;
        }
        return Util.j(response);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public final b0 h(@NotNull Request request, long j10) {
        Intrinsics.checkNotNullParameter(request, "request");
        boolean z10 = true;
        if (n.j("chunked", request.a("Transfer-Encoding"), true)) {
            int i10 = this.f26382e;
            if (i10 != 1) {
                z10 = false;
            }
            if (z10) {
                this.f26382e = 2;
                return new ChunkedSink(this);
            }
            throw new IllegalStateException(Intrinsics.i(Integer.valueOf(i10), "state: ").toString());
        }
        if (j10 != -1) {
            int i11 = this.f26382e;
            if (i11 != 1) {
                z10 = false;
            }
            if (z10) {
                this.f26382e = 2;
                return new KnownLengthSink(this);
            }
            throw new IllegalStateException(Intrinsics.i(Integer.valueOf(i11), "state: ").toString());
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    public final d0 j(long j10) {
        boolean z10;
        int i10 = this.f26382e;
        if (i10 == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f26382e = 5;
            return new FixedLengthSource(this, j10);
        }
        throw new IllegalStateException(Intrinsics.i(Integer.valueOf(i10), "state: ").toString());
    }

    public final void k(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        long j10 = Util.j(response);
        if (j10 == -1) {
            return;
        }
        d0 j11 = j(j10);
        Util.u(j11, a.e.API_PRIORITY_OTHER, TimeUnit.MILLISECONDS);
        ((FixedLengthSource) j11).close();
    }

    public final void l(@NotNull Headers headers, @NotNull String requestLine) {
        boolean z10;
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestLine, "requestLine");
        int i10 = this.f26382e;
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i iVar = this.f26381d;
            iVar.Q(requestLine).Q("\r\n");
            int length = headers.f26026a.length / 2;
            for (int i11 = 0; i11 < length; i11++) {
                iVar.Q(headers.h(i11)).Q(": ").Q(headers.m(i11)).Q("\r\n");
            }
            iVar.Q("\r\n");
            this.f26382e = 1;
            return;
        }
        throw new IllegalStateException(Intrinsics.i(Integer.valueOf(i10), "state: ").toString());
    }
}
