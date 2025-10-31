package okhttp3.internal.http2;

import a2.p;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import mt.b0;
import mt.d0;
import mt.k;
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
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.http2.Http2Stream;
import org.jetbrains.annotations.NotNull;

/* compiled from: Http2ExchangeCodec.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Http2ExchangeCodec implements ExchangeCodec {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final Companion f26491g = new Companion(0);

    @NotNull
    public static final List<String> h = Util.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final List<String> f26492i = Util.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final RealConnection f26493a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final RealInterceptorChain f26494b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Http2Connection f26495c;

    /* renamed from: d, reason: collision with root package name */
    public volatile Http2Stream f26496d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Protocol f26497e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f26498f;

    /* compiled from: Http2ExchangeCodec.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    public Http2ExchangeCodec(@NotNull OkHttpClient client, @NotNull RealConnection connection, @NotNull RealInterceptorChain chain, @NotNull Http2Connection http2Connection) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(http2Connection, "http2Connection");
        this.f26493a = connection;
        this.f26494b = chain;
        this.f26495c = http2Connection;
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f26497e = client.B.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void a() {
        Http2Stream http2Stream = this.f26496d;
        Intrinsics.c(http2Stream);
        http2Stream.f().close();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ff A[Catch: all -> 0x01a8, TryCatch #0 {, blocks: (B:30:0x00c2, B:32:0x00c9, B:33:0x00ce, B:35:0x00d2, B:37:0x00e5, B:39:0x00ed, B:43:0x00f9, B:45:0x00ff, B:46:0x0108, B:87:0x01a2, B:88:0x01a7), top: B:29:0x00c2, outer: #2 }] */
    @Override // okhttp3.internal.http.ExchangeCodec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(@NotNull Request request) {
        boolean z10;
        int i10;
        Http2Stream http2Stream;
        boolean z11;
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.f26496d != null) {
            return;
        }
        int i11 = 0;
        if (request.f26112d != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        f26491g.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        Headers headers = request.f26111c;
        ArrayList headerBlock = new ArrayList((headers.f26026a.length / 2) + 4);
        headerBlock.add(new Header(Header.f26403f, request.f26110b));
        k kVar = Header.f26404g;
        RequestLine requestLine = RequestLine.f26370a;
        HttpUrl httpUrl = request.f26109a;
        requestLine.getClass();
        headerBlock.add(new Header(kVar, RequestLine.a(httpUrl)));
        String a10 = request.a("Host");
        if (a10 != null) {
            headerBlock.add(new Header(Header.f26405i, a10));
        }
        headerBlock.add(new Header(Header.h, httpUrl.f26030a));
        int length = headers.f26026a.length / 2;
        int i12 = 0;
        while (i12 < length) {
            int i13 = i12 + 1;
            String h10 = headers.h(i12);
            Locale locale = Locale.US;
            String k10 = p.k(locale, "US", h10, locale, "this as java.lang.String).toLowerCase(locale)");
            if (!h.contains(k10) || (Intrinsics.a(k10, "te") && Intrinsics.a(headers.m(i12), "trailers"))) {
                headerBlock.add(new Header(k10, headers.m(i12)));
            }
            i12 = i13;
        }
        Http2Connection http2Connection = this.f26495c;
        http2Connection.getClass();
        Intrinsics.checkNotNullParameter(headerBlock, "requestHeaders");
        boolean z12 = !z10;
        synchronized (http2Connection.G) {
            synchronized (http2Connection) {
                if (http2Connection.f26437f > 1073741823) {
                    http2Connection.d0(ErrorCode.REFUSED_STREAM);
                }
                if (!http2Connection.f26438i) {
                    i10 = http2Connection.f26437f;
                    http2Connection.f26437f = i10 + 2;
                    http2Stream = new Http2Stream(i10, http2Connection, z12, false, null);
                    if (z10 && http2Connection.D < http2Connection.E && http2Stream.f26515e < http2Stream.f26516f) {
                        z11 = false;
                        if (http2Stream.h()) {
                            http2Connection.f26434c.put(Integer.valueOf(i10), http2Stream);
                        }
                        Unit unit = Unit.f21786a;
                    }
                    z11 = true;
                    if (http2Stream.h()) {
                    }
                    Unit unit2 = Unit.f21786a;
                } else {
                    throw new ConnectionShutdownException();
                }
            }
            Http2Writer http2Writer = http2Connection.G;
            synchronized (http2Writer) {
                Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
                if (!http2Writer.f26540e) {
                    http2Writer.f26541f.d(headerBlock);
                    long j10 = http2Writer.f26538c.f23741b;
                    long min = Math.min(http2Writer.f26539d, j10);
                    if (j10 == min) {
                        i11 = 4;
                    }
                    if (z12) {
                        i11 |= 1;
                    }
                    http2Writer.h(i10, (int) min, 1, i11);
                    http2Writer.f26536a.A(http2Writer.f26538c, min);
                    if (j10 > min) {
                        http2Writer.d0(i10, j10 - min);
                    }
                } else {
                    throw new IOException("closed");
                }
            }
        }
        if (z11) {
            Http2Writer http2Writer2 = http2Connection.G;
            synchronized (http2Writer2) {
                if (!http2Writer2.f26540e) {
                    http2Writer2.f26536a.flush();
                } else {
                    throw new IOException("closed");
                }
            }
        }
        this.f26496d = http2Stream;
        if (!this.f26498f) {
            Http2Stream http2Stream2 = this.f26496d;
            Intrinsics.c(http2Stream2);
            Http2Stream.StreamTimeout streamTimeout = http2Stream2.f26520k;
            long j11 = this.f26494b.f26365g;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            streamTimeout.g(j11, timeUnit);
            Http2Stream http2Stream3 = this.f26496d;
            Intrinsics.c(http2Stream3);
            http2Stream3.f26521l.g(this.f26494b.h, timeUnit);
            return;
        }
        Http2Stream http2Stream4 = this.f26496d;
        Intrinsics.c(http2Stream4);
        http2Stream4.e(ErrorCode.CANCEL);
        throw new IOException("Canceled");
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public final d0 c(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Http2Stream http2Stream = this.f26496d;
        Intrinsics.c(http2Stream);
        return http2Stream.f26518i;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void cancel() {
        this.f26498f = true;
        Http2Stream http2Stream = this.f26496d;
        if (http2Stream != null) {
            http2Stream.e(ErrorCode.CANCEL);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Response.Builder d(boolean z10) {
        Headers headerBlock;
        Http2Stream http2Stream = this.f26496d;
        Intrinsics.c(http2Stream);
        synchronized (http2Stream) {
            http2Stream.f26520k.h();
            while (http2Stream.f26517g.isEmpty() && http2Stream.f26522m == null) {
                try {
                    http2Stream.j();
                } catch (Throwable th2) {
                    http2Stream.f26520k.l();
                    throw th2;
                }
            }
            http2Stream.f26520k.l();
            if (!http2Stream.f26517g.isEmpty()) {
                Headers removeFirst = http2Stream.f26517g.removeFirst();
                Intrinsics.checkNotNullExpressionValue(removeFirst, "headersQueue.removeFirst()");
                headerBlock = removeFirst;
            } else {
                IOException iOException = http2Stream.f26523n;
                if (iOException == null) {
                    ErrorCode errorCode = http2Stream.f26522m;
                    Intrinsics.c(errorCode);
                    throw new StreamResetException(errorCode);
                }
                throw iOException;
            }
        }
        Companion companion = f26491g;
        Protocol protocol = this.f26497e;
        companion.getClass();
        Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Headers.Builder builder = new Headers.Builder();
        int length = headerBlock.f26026a.length / 2;
        int i10 = 0;
        StatusLine statusLine = null;
        while (i10 < length) {
            int i11 = i10 + 1;
            String h10 = headerBlock.h(i10);
            String m4 = headerBlock.m(i10);
            if (Intrinsics.a(h10, ":status")) {
                StatusLine.Companion companion2 = StatusLine.f26372d;
                String i12 = Intrinsics.i(m4, "HTTP/1.1 ");
                companion2.getClass();
                statusLine = StatusLine.Companion.a(i12);
            } else if (!f26492i.contains(h10)) {
                builder.c(h10, m4);
            }
            i10 = i11;
        }
        if (statusLine != null) {
            Response.Builder builder2 = new Response.Builder();
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            builder2.f26141b = protocol;
            builder2.f26142c = statusLine.f26374b;
            String message = statusLine.f26375c;
            Intrinsics.checkNotNullParameter(message, "message");
            builder2.f26143d = message;
            builder2.c(builder.d());
            if (z10 && builder2.f26142c == 100) {
                return null;
            }
            return builder2;
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public final RealConnection e() {
        return this.f26493a;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void f() {
        this.f26495c.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final long g(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!HttpHeaders.a(response)) {
            return 0L;
        }
        return Util.j(response);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    @NotNull
    public final b0 h(@NotNull Request request, long j10) {
        Intrinsics.checkNotNullParameter(request, "request");
        Http2Stream http2Stream = this.f26496d;
        Intrinsics.c(http2Stream);
        return http2Stream.f();
    }
}
