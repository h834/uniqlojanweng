package okhttp3.logging;

import a0.a;
import a0.f;
import a2.p;
import aj.t;
import com.facebook.stetho.server.http.HttpHeaders;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import mt.g;
import mt.j;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import zr.d0;

/* compiled from: HttpLoggingInterceptor.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HttpLoggingInterceptor implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Logger f26633a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public volatile d0 f26634b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public volatile Level f26635c;

    /* compiled from: HttpLoggingInterceptor.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* compiled from: HttpLoggingInterceptor.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public interface Logger {

        /* renamed from: m, reason: collision with root package name */
        @NotNull
        public static final Logger f26636m;

        /* compiled from: HttpLoggingInterceptor.kt */
        @Metadata
        /* loaded from: classes2.dex */
        public static final class Companion {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int f26637a = 0;

            /* compiled from: HttpLoggingInterceptor.kt */
            @Metadata
            /* loaded from: classes2.dex */
            public static final class DefaultLogger implements Logger {
                @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
                public final void f(@NotNull String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    Platform.f26585a.getClass();
                    Platform.j(Platform.f26586b, message, 0, 6);
                }
            }

            static {
                new Companion();
            }

            private Companion() {
            }
        }

        static {
            int i10 = Companion.f26637a;
            f26636m = new Companion.DefaultLogger();
        }

        void f(@NotNull String str);
    }

    public HttpLoggingInterceptor(@NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f26633a = logger;
        this.f26634b = d0.f39238a;
        this.f26635c = Level.NONE;
    }

    public static boolean a(Headers headers) {
        String a10 = headers.a("Content-Encoding");
        if (a10 == null || n.j(a10, "identity", true) || n.j(a10, "gzip", true)) {
            return false;
        }
        return true;
    }

    public final void b(@NotNull Level level) {
        Intrinsics.checkNotNullParameter(level, "<set-?>");
        this.f26635c = level;
    }

    public final void c(Headers headers, int i10) {
        this.f26634b.contains(headers.h(i10));
        String m4 = headers.m(i10);
        this.f26633a.f(headers.h(i10) + ": " + m4);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x021b  */
    @Override // okhttp3.Interceptor
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        boolean z10;
        boolean z11;
        String str;
        String str2;
        Response b9;
        long contentLength;
        String str3;
        boolean z12;
        String k10;
        String str4;
        Long l10;
        Charset charset;
        Charset UTF_8;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Level level = this.f26635c;
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.f26363e;
        if (level == Level.NONE) {
            return realInterceptorChain.b(request);
        }
        if (level == Level.BODY) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 && level != Level.HEADERS) {
            z11 = false;
        } else {
            z11 = true;
        }
        RequestBody requestBody = request.f26112d;
        RealConnection c10 = realInterceptorChain.c();
        StringBuilder sb2 = new StringBuilder("--> ");
        sb2.append(request.f26110b);
        sb2.append(' ');
        sb2.append(request.f26109a);
        if (c10 == null) {
            str = "";
        } else {
            Protocol protocol = c10.f26316f;
            Intrinsics.c(protocol);
            str = Intrinsics.i(protocol, " ");
        }
        sb2.append(str);
        String sb3 = sb2.toString();
        if (!z11 && requestBody != null) {
            StringBuilder m4 = p.m(sb3, " (");
            m4.append(requestBody.a());
            m4.append("-byte body)");
            sb3 = m4.toString();
        }
        this.f26633a.f(sb3);
        try {
            if (z11) {
                Headers headers = request.f26111c;
                if (requestBody != null) {
                    MediaType b10 = requestBody.b();
                    if (b10 != null && headers.a(HttpHeaders.CONTENT_TYPE) == null) {
                        this.f26633a.f(Intrinsics.i(b10, "Content-Type: "));
                    }
                    if (requestBody.a() != -1 && headers.a(HttpHeaders.CONTENT_LENGTH) == null) {
                        this.f26633a.f(Intrinsics.i(Long.valueOf(requestBody.a()), "Content-Length: "));
                    }
                }
                int length = headers.f26026a.length / 2;
                for (int i10 = 0; i10 < length; i10++) {
                    c(headers, i10);
                }
                if (!z10 || requestBody == null) {
                    str2 = "UTF_8";
                    this.f26633a.f(Intrinsics.i(request.f26110b, "--> END "));
                } else if (a(request.f26111c)) {
                    this.f26633a.f("--> END " + request.f26110b + " (encoded body omitted)");
                } else {
                    g gVar = new g();
                    requestBody.d(gVar);
                    MediaType b11 = requestBody.b();
                    if (b11 == null) {
                        UTF_8 = null;
                    } else {
                        UTF_8 = b11.a(StandardCharsets.UTF_8);
                    }
                    if (UTF_8 == null) {
                        UTF_8 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                    }
                    this.f26633a.f("");
                    if (!Utf8Kt.a(gVar)) {
                        str2 = "UTF_8";
                        this.f26633a.f("--> END " + request.f26110b + " (binary " + requestBody.a() + "-byte body omitted)");
                    } else {
                        this.f26633a.f(gVar.U(UTF_8));
                        Logger logger = this.f26633a;
                        StringBuilder sb4 = new StringBuilder("--> END ");
                        sb4.append(request.f26110b);
                        sb4.append(" (");
                        str2 = "UTF_8";
                        sb4.append(requestBody.a());
                        sb4.append("-byte body)");
                        logger.f(sb4.toString());
                    }
                }
                long nanoTime = System.nanoTime();
                b9 = realInterceptorChain.b(request);
                long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
                ResponseBody responseBody = b9.f26133i;
                Intrinsics.c(responseBody);
                contentLength = responseBody.contentLength();
                if (contentLength == -1) {
                    str3 = contentLength + "-byte";
                } else {
                    str3 = "unknown-length";
                }
                Logger logger2 = this.f26633a;
                StringBuilder sb5 = new StringBuilder("<-- ");
                sb5.append(b9.f26130d);
                if (b9.f26129c.length() != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    k10 = "";
                } else {
                    k10 = a.k(" ", b9.f26129c);
                }
                sb5.append(k10);
                sb5.append(' ');
                sb5.append(b9.f26127a.f26109a);
                sb5.append(" (");
                sb5.append(millis);
                sb5.append("ms");
                if (!z11) {
                    str4 = "";
                } else {
                    str4 = f.i(", ", str3, " body");
                }
                sb5.append(str4);
                sb5.append(')');
                logger2.f(sb5.toString());
                if (z11) {
                    Headers headers2 = b9.f26132f;
                    int length2 = headers2.f26026a.length / 2;
                    for (int i11 = 0; i11 < length2; i11++) {
                        c(headers2, i11);
                    }
                    if (z10 && okhttp3.internal.http.HttpHeaders.a(b9)) {
                        if (a(b9.f26132f)) {
                            this.f26633a.f("<-- END HTTP (encoded body omitted)");
                        } else {
                            j source = responseBody.source();
                            source.request(Long.MAX_VALUE);
                            g d5 = source.d();
                            if (n.j("gzip", headers2.a("Content-Encoding"), true)) {
                                l10 = Long.valueOf(d5.f23741b);
                                mt.p pVar = new mt.p(d5.clone());
                                try {
                                    d5 = new g();
                                    d5.T(pVar);
                                    charset = null;
                                    t.F(pVar, null);
                                } finally {
                                }
                            } else {
                                l10 = null;
                                charset = null;
                            }
                            MediaType contentType = responseBody.contentType();
                            if (contentType != null) {
                                charset = contentType.a(StandardCharsets.UTF_8);
                            }
                            if (charset == null) {
                                charset = StandardCharsets.UTF_8;
                                Intrinsics.checkNotNullExpressionValue(charset, str2);
                            }
                            if (!Utf8Kt.a(d5)) {
                                this.f26633a.f("");
                                this.f26633a.f("<-- END HTTP (binary " + d5.f23741b + "-byte body omitted)");
                                return b9;
                            }
                            if (contentLength != 0) {
                                this.f26633a.f("");
                                this.f26633a.f(d5.clone().U(charset));
                            }
                            if (l10 != null) {
                                this.f26633a.f("<-- END HTTP (" + d5.f23741b + "-byte, " + l10 + "-gzipped-byte body)");
                            } else {
                                this.f26633a.f("<-- END HTTP (" + d5.f23741b + "-byte body)");
                            }
                        }
                    } else {
                        this.f26633a.f("<-- END HTTP");
                    }
                }
                return b9;
            }
            b9 = realInterceptorChain.b(request);
            long millis2 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
            ResponseBody responseBody2 = b9.f26133i;
            Intrinsics.c(responseBody2);
            contentLength = responseBody2.contentLength();
            if (contentLength == -1) {
            }
            Logger logger22 = this.f26633a;
            StringBuilder sb52 = new StringBuilder("<-- ");
            sb52.append(b9.f26130d);
            if (b9.f26129c.length() != 0) {
            }
            if (!z12) {
            }
            sb52.append(k10);
            sb52.append(' ');
            sb52.append(b9.f26127a.f26109a);
            sb52.append(" (");
            sb52.append(millis2);
            sb52.append("ms");
            if (!z11) {
            }
            sb52.append(str4);
            sb52.append(')');
            logger22.f(sb52.toString());
            if (z11) {
            }
            return b9;
        } catch (Exception e10) {
            this.f26633a.f(Intrinsics.i(e10, "<-- HTTP FAILED: "));
            throw e10;
        }
        str2 = "UTF_8";
        long nanoTime2 = System.nanoTime();
    }

    public HttpLoggingInterceptor() {
        this(Logger.f26636m);
    }
}
