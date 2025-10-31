package okhttp3.logging;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoggingEventListener.kt */
@Metadata
/* loaded from: classes2.dex */
public final class LoggingEventListener extends EventListener {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final HttpLoggingInterceptor.Logger f26638b;

    /* renamed from: c, reason: collision with root package name */
    public long f26639c;

    /* compiled from: LoggingEventListener.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static class Factory implements EventListener.Factory {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final HttpLoggingInterceptor.Logger f26640a;

        public Factory() {
            HttpLoggingInterceptor.Logger logger = HttpLoggingInterceptor.Logger.f26636m;
            Intrinsics.checkNotNullParameter(logger, "logger");
            this.f26640a = logger;
        }

        @Override // okhttp3.EventListener.Factory
        @NotNull
        public final EventListener c(@NotNull Call call) {
            Intrinsics.checkNotNullParameter(call, "call");
            return new LoggingEventListener(this.f26640a);
        }
    }

    public LoggingEventListener(HttpLoggingInterceptor.Logger logger) {
        this.f26638b = logger;
    }

    @Override // okhttp3.EventListener
    public final void A(@NotNull Call call, @NotNull Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        D(Intrinsics.i(response, "satisfactionFailure: "));
    }

    @Override // okhttp3.EventListener
    public final void B(@NotNull RealCall call, Handshake handshake) {
        Intrinsics.checkNotNullParameter(call, "call");
        D(Intrinsics.i(handshake, "secureConnectEnd: "));
    }

    @Override // okhttp3.EventListener
    public final void C(@NotNull RealCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        D("secureConnectStart");
    }

    public final void D(String str) {
        this.f26638b.f("[" + TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.f26639c) + " ms] " + str);
    }

    @Override // okhttp3.EventListener
    public final void a(@NotNull Call call, @NotNull Response cachedResponse) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(cachedResponse, "cachedResponse");
        D(Intrinsics.i(cachedResponse, "cacheConditionalHit: "));
    }

    @Override // okhttp3.EventListener
    public final void b(@NotNull Call call, @NotNull Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        D(Intrinsics.i(response, "cacheHit: "));
    }

    @Override // okhttp3.EventListener
    public final void c(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        D("cacheMiss");
    }

    @Override // okhttp3.EventListener
    public final void d(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        D("callEnd");
    }

    @Override // okhttp3.EventListener
    public final void e(@NotNull Call call, @NotNull IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        D(Intrinsics.i(ioe, "callFailed: "));
    }

    @Override // okhttp3.EventListener
    public final void f(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.f26639c = System.nanoTime();
        D(Intrinsics.i(call.a(), "callStart: "));
    }

    @Override // okhttp3.EventListener
    public final void g(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        D("canceled");
    }

    @Override // okhttp3.EventListener
    public final void h(@NotNull RealCall call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, Protocol protocol) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        D(Intrinsics.i(protocol, "connectEnd: "));
    }

    @Override // okhttp3.EventListener
    public final void i(@NotNull RealCall call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @NotNull IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        D("connectFailed: null " + ioe);
    }

    @Override // okhttp3.EventListener
    public final void j(@NotNull RealCall call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        D("connectStart: " + inetSocketAddress + ' ' + proxy);
    }

    @Override // okhttp3.EventListener
    public final void k(@NotNull RealCall call, @NotNull RealConnection connection) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(connection, "connection");
        D(Intrinsics.i(connection, "connectionAcquired: "));
    }

    @Override // okhttp3.EventListener
    public final void l(@NotNull Call call, @NotNull RealConnection connection) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(connection, "connection");
        D("connectionReleased");
    }

    @Override // okhttp3.EventListener
    public final void m(@NotNull Call call, @NotNull String domainName, @NotNull List<? extends InetAddress> inetAddressList) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        Intrinsics.checkNotNullParameter(inetAddressList, "inetAddressList");
        D(Intrinsics.i(inetAddressList, "dnsEnd: "));
    }

    @Override // okhttp3.EventListener
    public final void n(@NotNull Call call, @NotNull String domainName) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        D(Intrinsics.i(domainName, "dnsStart: "));
    }

    @Override // okhttp3.EventListener
    public final void o(@NotNull Call call, @NotNull HttpUrl url, @NotNull List<? extends Proxy> proxies) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(proxies, "proxies");
        D(Intrinsics.i(proxies, "proxySelectEnd: "));
    }

    @Override // okhttp3.EventListener
    public final void p(@NotNull Call call, @NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(url, "url");
        D(Intrinsics.i(url, "proxySelectStart: "));
    }

    @Override // okhttp3.EventListener
    public final void q(@NotNull RealCall call, long j10) {
        Intrinsics.checkNotNullParameter(call, "call");
        D(Intrinsics.i(Long.valueOf(j10), "requestBodyEnd: byteCount="));
    }

    @Override // okhttp3.EventListener
    public final void r(@NotNull RealCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        D("requestBodyStart");
    }

    @Override // okhttp3.EventListener
    public final void s(@NotNull RealCall call, @NotNull IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        D(Intrinsics.i(ioe, "requestFailed: "));
    }

    @Override // okhttp3.EventListener
    public final void t(@NotNull RealCall call, @NotNull Request request) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(request, "request");
        D("requestHeadersEnd");
    }

    @Override // okhttp3.EventListener
    public final void u(@NotNull RealCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        D("requestHeadersStart");
    }

    @Override // okhttp3.EventListener
    public final void v(@NotNull RealCall call, long j10) {
        Intrinsics.checkNotNullParameter(call, "call");
        D(Intrinsics.i(Long.valueOf(j10), "responseBodyEnd: byteCount="));
    }

    @Override // okhttp3.EventListener
    public final void w(@NotNull RealCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        D("responseBodyStart");
    }

    @Override // okhttp3.EventListener
    public final void x(@NotNull RealCall call, @NotNull IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        D(Intrinsics.i(ioe, "responseFailed: "));
    }

    @Override // okhttp3.EventListener
    public final void y(@NotNull RealCall call, @NotNull Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        D(Intrinsics.i(response, "responseHeadersEnd: "));
    }

    @Override // okhttp3.EventListener
    public final void z(@NotNull RealCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        D("responseHeadersStart");
    }
}
