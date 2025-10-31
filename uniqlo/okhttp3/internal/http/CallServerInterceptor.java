package okhttp3.internal.http;

import a2.p;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import mt.s;
import mt.w;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;

/* compiled from: CallServerInterceptor.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CallServerInterceptor implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f26352a;

    public CallServerInterceptor(boolean z10) {
        this.f26352a = z10;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        Response a10;
        long contentLength;
        Long valueOf;
        Response.Builder c10;
        boolean z10;
        Intrinsics.checkNotNullParameter(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Exchange exchange = realInterceptorChain.f26362d;
        Intrinsics.c(exchange);
        ExchangeCodec exchangeCodec = exchange.f26267d;
        EventListener eventListener = exchange.f26265b;
        RealCall realCall = exchange.f26264a;
        Request request = realInterceptorChain.f26363e;
        RequestBody requestBody = request.f26112d;
        long currentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            eventListener.u(realCall);
            exchangeCodec.b(request);
            eventListener.t(realCall, request);
            boolean b9 = HttpMethod.b(request.f26110b);
            Response.Builder builder = null;
            boolean z11 = true;
            RealConnection realConnection = exchange.f26269f;
            if (b9 && requestBody != null) {
                if (n.j("100-continue", request.a("Expect"), true)) {
                    try {
                        exchangeCodec.f();
                        c10 = exchange.c(true);
                        eventListener.z(realCall);
                        z10 = false;
                    } catch (IOException e10) {
                        eventListener.s(realCall, e10);
                        exchange.d(e10);
                        throw e10;
                    }
                } else {
                    c10 = null;
                    z10 = true;
                }
                if (c10 == null) {
                    w a11 = s.a(exchange.b(request));
                    requestBody.d(a11);
                    a11.close();
                } else {
                    realCall.g(exchange, true, false, null);
                    if (realConnection.f26317g == null) {
                        z11 = false;
                    }
                    if (!z11) {
                        exchangeCodec.e().k();
                    }
                }
                builder = c10;
                z11 = z10;
            } else {
                realCall.g(exchange, true, false, null);
            }
            try {
                exchangeCodec.a();
                if (builder == null) {
                    builder = exchange.c(false);
                    Intrinsics.c(builder);
                    if (z11) {
                        eventListener.z(realCall);
                        z11 = false;
                    }
                }
                Intrinsics.checkNotNullParameter(request, "request");
                builder.f26140a = request;
                builder.f26144e = realConnection.f26315e;
                builder.f26149k = currentTimeMillis;
                builder.f26150l = System.currentTimeMillis();
                Response response = builder.a();
                int i10 = response.f26130d;
                if (i10 == 100) {
                    Response.Builder c11 = exchange.c(false);
                    Intrinsics.c(c11);
                    if (z11) {
                        eventListener.z(realCall);
                    }
                    Intrinsics.checkNotNullParameter(request, "request");
                    c11.f26140a = request;
                    c11.f26144e = realConnection.f26315e;
                    c11.f26149k = currentTimeMillis;
                    c11.f26150l = System.currentTimeMillis();
                    response = c11.a();
                    i10 = response.f26130d;
                }
                Intrinsics.checkNotNullParameter(response, "response");
                eventListener.y(realCall, response);
                if (this.f26352a && i10 == 101) {
                    Response.Builder builder2 = new Response.Builder(response);
                    builder2.f26146g = Util.f26164c;
                    a10 = builder2.a();
                } else {
                    Response.Builder builder3 = new Response.Builder(response);
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        String h = Response.h(response, com.facebook.stetho.server.http.HttpHeaders.CONTENT_TYPE);
                        long g4 = exchangeCodec.g(response);
                        builder3.f26146g = new RealResponseBody(h, g4, s.b(new Exchange.ResponseBodySource(exchange, exchangeCodec.c(response), g4)));
                        a10 = builder3.a();
                    } catch (IOException e11) {
                        eventListener.x(realCall, e11);
                        exchange.d(e11);
                        throw e11;
                    }
                }
                if (n.j("close", a10.f26127a.a("Connection"), true) || n.j("close", Response.h(a10, "Connection"), true)) {
                    exchangeCodec.e().k();
                }
                if (i10 == 204 || i10 == 205) {
                    ResponseBody responseBody = a10.f26133i;
                    if (responseBody == null) {
                        contentLength = -1;
                    } else {
                        contentLength = responseBody.contentLength();
                    }
                    if (contentLength > 0) {
                        StringBuilder l10 = p.l("HTTP ", i10, " had non-zero Content-Length: ");
                        if (responseBody == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(responseBody.contentLength());
                        }
                        l10.append(valueOf);
                        throw new ProtocolException(l10.toString());
                    }
                }
                return a10;
            } catch (IOException e12) {
                eventListener.s(realCall, e12);
                exchange.d(e12);
                throw e12;
            }
        } catch (IOException e13) {
            eventListener.s(realCall, e13);
            exchange.d(e13);
            throw e13;
        }
    }
}
