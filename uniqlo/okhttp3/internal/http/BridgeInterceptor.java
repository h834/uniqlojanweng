package okhttp3.internal.http;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import mt.s;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.p;

/* compiled from: BridgeInterceptor.kt */
@Metadata
/* loaded from: classes2.dex */
public final class BridgeInterceptor implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final CookieJar f26351a;

    public BridgeInterceptor(@NotNull CookieJar cookieJar) {
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        this.f26351a = cookieJar;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        BridgeInterceptor bridgeInterceptor;
        boolean z10;
        ResponseBody responseBody;
        Intrinsics.checkNotNullParameter(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.f26363e;
        request.getClass();
        Request.Builder builder = new Request.Builder(request);
        RequestBody requestBody = request.f26112d;
        if (requestBody != null) {
            MediaType b9 = requestBody.b();
            if (b9 != null) {
                builder.c(com.facebook.stetho.server.http.HttpHeaders.CONTENT_TYPE, b9.f26050a);
            }
            long a10 = requestBody.a();
            if (a10 != -1) {
                builder.c(com.facebook.stetho.server.http.HttpHeaders.CONTENT_LENGTH, String.valueOf(a10));
                builder.f("Transfer-Encoding");
            } else {
                builder.c("Transfer-Encoding", "chunked");
                builder.f(com.facebook.stetho.server.http.HttpHeaders.CONTENT_LENGTH);
            }
        }
        String a11 = request.a("Host");
        int i10 = 0;
        HttpUrl httpUrl = request.f26109a;
        if (a11 == null) {
            builder.c("Host", Util.w(httpUrl, false));
        }
        if (request.a("Connection") == null) {
            builder.c("Connection", "Keep-Alive");
        }
        if (request.a("Accept-Encoding") == null && request.a("Range") == null) {
            builder.c("Accept-Encoding", "gzip");
            bridgeInterceptor = this;
            z10 = true;
        } else {
            bridgeInterceptor = this;
            z10 = false;
        }
        CookieJar cookieJar = bridgeInterceptor.f26351a;
        b0 b10 = cookieJar.b(httpUrl);
        if (!b10.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : b10) {
                int i11 = i10 + 1;
                if (i10 >= 0) {
                    Cookie cookie = (Cookie) obj;
                    if (i10 > 0) {
                        sb2.append("; ");
                    }
                    sb2.append(cookie.f25991a);
                    sb2.append('=');
                    sb2.append(cookie.f25992b);
                    i10 = i11;
                } else {
                    p.h();
                    throw null;
                }
            }
            String sb3 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
            builder.c("Cookie", sb3);
        }
        if (request.a("User-Agent") == null) {
            builder.c("User-Agent", "okhttp/4.10.0");
        }
        Response b11 = realInterceptorChain.b(builder.b());
        Headers headers = b11.f26132f;
        HttpHeaders.d(cookieJar, httpUrl, headers);
        Response.Builder builder2 = new Response.Builder(b11);
        Intrinsics.checkNotNullParameter(request, "request");
        builder2.f26140a = request;
        if (z10 && n.j("gzip", Response.h(b11, "Content-Encoding"), true) && HttpHeaders.a(b11) && (responseBody = b11.f26133i) != null) {
            mt.p pVar = new mt.p(responseBody.source());
            Headers.Builder j10 = headers.j();
            j10.f("Content-Encoding");
            j10.f(com.facebook.stetho.server.http.HttpHeaders.CONTENT_LENGTH);
            builder2.c(j10.d());
            builder2.f26146g = new RealResponseBody(Response.h(b11, com.facebook.stetho.server.http.HttpHeaders.CONTENT_TYPE), -1L, s.b(pVar));
        }
        return builder2.a();
    }
}
