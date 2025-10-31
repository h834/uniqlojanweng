package okhttp3.internal.connection;

import a0.f;
import com.google.android.gms.common.api.a;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.g;
import kotlin.text.n;
import mt.e0;
import mt.k;
import mt.s;
import mt.w;
import mt.x;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.CipherSuite;
import okhttp3.Connection;
import okhttp3.ConnectionSpec;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Http2Writer;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: RealConnection.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RealConnection extends Http2Connection.Listener implements Connection {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Route f26312b;

    /* renamed from: c, reason: collision with root package name */
    public Socket f26313c;

    /* renamed from: d, reason: collision with root package name */
    public Socket f26314d;

    /* renamed from: e, reason: collision with root package name */
    public Handshake f26315e;

    /* renamed from: f, reason: collision with root package name */
    public Protocol f26316f;

    /* renamed from: g, reason: collision with root package name */
    public Http2Connection f26317g;
    public x h;

    /* renamed from: i, reason: collision with root package name */
    public w f26318i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f26319j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f26320k;

    /* renamed from: l, reason: collision with root package name */
    public int f26321l;

    /* renamed from: m, reason: collision with root package name */
    public int f26322m;

    /* renamed from: n, reason: collision with root package name */
    public int f26323n;

    /* renamed from: o, reason: collision with root package name */
    public int f26324o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final ArrayList f26325p;

    /* renamed from: q, reason: collision with root package name */
    public long f26326q;

    /* compiled from: RealConnection.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    /* compiled from: RealConnection.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26327a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            iArr[Proxy.Type.HTTP.ordinal()] = 2;
            f26327a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public RealConnection(@NotNull RealConnectionPool connectionPool, @NotNull Route route) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(route, "route");
        this.f26312b = route;
        this.f26324o = 1;
        this.f26325p = new ArrayList();
        this.f26326q = Long.MAX_VALUE;
    }

    public static void d(@NotNull OkHttpClient client, @NotNull Route failedRoute, @NotNull IOException failure) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
        Intrinsics.checkNotNullParameter(failure, "failure");
        if (failedRoute.f26160b.type() != Proxy.Type.DIRECT) {
            Address address = failedRoute.f26159a;
            address.h.connectFailed(address.f25896i.g(), failedRoute.f26160b.address(), failure);
        }
        RouteDatabase routeDatabase = client.L;
        synchronized (routeDatabase) {
            Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
            routeDatabase.f26338a.add(failedRoute);
        }
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final synchronized void a(@NotNull Http2Connection connection, @NotNull Settings settings) {
        int i10;
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(settings, "settings");
        if ((settings.f26551a & 16) != 0) {
            i10 = settings.f26552b[4];
        } else {
            i10 = a.e.API_PRIORITY_OTHER;
        }
        this.f26324o = i10;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final void b(@NotNull Http2Stream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        stream.c(ErrorCode.REFUSED_STREAM, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i10, int i11, int i12, int i13, boolean z10, @NotNull RealCall call, @NotNull EventListener eventListener) {
        boolean z11;
        Socket socket;
        Socket socket2;
        boolean z12;
        boolean z13;
        Route route;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        boolean z14 = false;
        if (this.f26316f == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            List<ConnectionSpec> list = this.f26312b.f26159a.f25898k;
            ConnectionSpecSelector connectionSpecSelector = new ConnectionSpecSelector(list);
            Address address = this.f26312b.f26159a;
            if (address.f25891c == null) {
                if (list.contains(ConnectionSpec.f25977f)) {
                    String str = this.f26312b.f26159a.f25896i.f26033d;
                    Platform.f26585a.getClass();
                    if (!Platform.f26586b.h(str)) {
                        throw new RouteException(new UnknownServiceException(f.i("CLEARTEXT communication to ", str, " not permitted by network security policy")));
                    }
                } else {
                    throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
                }
            } else if (address.f25897j.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
                throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
            }
            RouteException routeException = null;
            do {
                try {
                    Route route2 = this.f26312b;
                    if (route2.f26159a.f25891c != null && route2.f26160b.type() == Proxy.Type.HTTP) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                } catch (IOException e10) {
                    e = e10;
                }
                try {
                    if (z13) {
                        f(i10, i11, i12, call, eventListener);
                        if (this.f26313c == null) {
                            route = this.f26312b;
                            if (route.f26159a.f25891c != null && route.f26160b.type() == Proxy.Type.HTTP) {
                                z14 = true;
                            }
                            if (!z14 && this.f26313c == null) {
                                throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
                            }
                            this.f26326q = System.nanoTime();
                            return;
                        }
                    } else {
                        try {
                            e(i10, i11, call, eventListener);
                        } catch (IOException e11) {
                            e = e11;
                            socket = this.f26314d;
                            if (socket != null) {
                                Util.d(socket);
                            }
                            socket2 = this.f26313c;
                            if (socket2 != null) {
                                Util.d(socket2);
                            }
                            this.f26314d = null;
                            this.f26313c = null;
                            this.h = null;
                            this.f26318i = null;
                            this.f26315e = null;
                            this.f26316f = null;
                            this.f26317g = null;
                            this.f26324o = 1;
                            Route route3 = this.f26312b;
                            eventListener.i(call, route3.f26161c, route3.f26160b, e);
                            if (routeException != null) {
                                routeException = new RouteException(e);
                            } else {
                                Intrinsics.checkNotNullParameter(e, "e");
                                yr.a.a(routeException.f26339a, e);
                                routeException.f26340b = e;
                            }
                            if (!z10) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                connectionSpecSelector.f26263d = true;
                                if (connectionSpecSelector.f26262c && !(e instanceof ProtocolException) && !(e instanceof InterruptedIOException) && ((!(e instanceof SSLHandshakeException) || !(e.getCause() instanceof CertificateException)) && !(e instanceof SSLPeerUnverifiedException) && (e instanceof SSLException))) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                            } else {
                                throw routeException;
                            }
                        }
                    }
                    g(connectionSpecSelector, i13, call, eventListener);
                    Route route4 = this.f26312b;
                    eventListener.h(call, route4.f26161c, route4.f26160b, this.f26316f);
                    route = this.f26312b;
                    if (route.f26159a.f25891c != null) {
                        z14 = true;
                    }
                    if (!z14) {
                    }
                    this.f26326q = System.nanoTime();
                    return;
                } catch (IOException e12) {
                    e = e12;
                    socket = this.f26314d;
                    if (socket != null) {
                    }
                    socket2 = this.f26313c;
                    if (socket2 != null) {
                    }
                    this.f26314d = null;
                    this.f26313c = null;
                    this.h = null;
                    this.f26318i = null;
                    this.f26315e = null;
                    this.f26316f = null;
                    this.f26317g = null;
                    this.f26324o = 1;
                    Route route32 = this.f26312b;
                    eventListener.i(call, route32.f26161c, route32.f26160b, e);
                    if (routeException != null) {
                    }
                    if (!z10) {
                    }
                }
            } while (z12);
            throw routeException;
        }
        throw new IllegalStateException("already connected".toString());
    }

    public final void e(int i10, int i11, RealCall realCall, EventListener eventListener) {
        int i12;
        Socket createSocket;
        Route route = this.f26312b;
        Proxy proxy = route.f26160b;
        Address address = route.f26159a;
        Proxy.Type type = proxy.type();
        if (type == null) {
            i12 = -1;
        } else {
            i12 = WhenMappings.f26327a[type.ordinal()];
        }
        if (i12 != 1 && i12 != 2) {
            createSocket = new Socket(proxy);
        } else {
            createSocket = address.f25890b.createSocket();
            Intrinsics.c(createSocket);
        }
        this.f26313c = createSocket;
        eventListener.j(realCall, this.f26312b.f26161c, proxy);
        createSocket.setSoTimeout(i11);
        try {
            Platform.f26585a.getClass();
            Platform.f26586b.e(createSocket, this.f26312b.f26161c, i10);
            try {
                this.h = s.b(s.f(createSocket));
                this.f26318i = s.a(s.d(createSocket));
            } catch (NullPointerException e10) {
                if (!Intrinsics.a(e10.getMessage(), "throw with null exception")) {
                } else {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException(Intrinsics.i(this.f26312b.f26161c, "Failed to connect to "));
            connectException.initCause(e11);
            throw connectException;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0166, code lost:
    
        if (r12 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0169, code lost:
    
        r2 = r17.f26313c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x016b, code lost:
    
        if (r2 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x016e, code lost:
    
        okhttp3.internal.Util.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0171, code lost:
    
        r17.f26313c = null;
        r17.f26318i = null;
        r17.h = null;
        r22.h(r21, r7.f26161c, r7.f26160b, null);
        r1 = r19;
        r5 = r7;
        r9 = r8;
        r3 = r22;
        r4 = r16;
        r7 = null;
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0196, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i10, int i11, int i12, RealCall realCall, EventListener eventListener) {
        boolean z10;
        int i13 = i11;
        RealCall realCall2 = realCall;
        EventListener eventListener2 = eventListener;
        Request.Builder builder = new Request.Builder();
        Route route = this.f26312b;
        HttpUrl url = route.f26159a.f25896i;
        Intrinsics.checkNotNullParameter(url, "url");
        builder.f26115a = url;
        OkHttpClient okHttpClient = null;
        builder.e("CONNECT", null);
        Address address = route.f26159a;
        boolean z11 = true;
        builder.c("Host", Util.w(address.f25896i, true));
        builder.c("Proxy-Connection", "Keep-Alive");
        builder.c("User-Agent", "okhttp/4.10.0");
        Request request = builder.b();
        Response.Builder builder2 = new Response.Builder();
        Intrinsics.checkNotNullParameter(request, "request");
        builder2.f26140a = request;
        Protocol protocol = Protocol.HTTP_1_1;
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        builder2.f26141b = protocol;
        builder2.f26142c = 407;
        Intrinsics.checkNotNullParameter("Preemptive Authenticate", "message");
        builder2.f26143d = "Preemptive Authenticate";
        builder2.f26146g = Util.f26164c;
        builder2.f26149k = -1L;
        builder2.f26150l = -1L;
        Intrinsics.checkNotNullParameter("Proxy-Authenticate", "name");
        Intrinsics.checkNotNullParameter("OkHttp-Preemptive", "value");
        Headers.Builder builder3 = builder2.f26145f;
        builder3.getClass();
        Intrinsics.checkNotNullParameter("Proxy-Authenticate", "name");
        Intrinsics.checkNotNullParameter("OkHttp-Preemptive", "value");
        Headers.f26025b.getClass();
        Headers.Companion.a("Proxy-Authenticate");
        Headers.Companion.b("OkHttp-Preemptive", "Proxy-Authenticate");
        builder3.f("Proxy-Authenticate");
        builder3.c("Proxy-Authenticate", "OkHttp-Preemptive");
        Request a10 = address.f25894f.a(route, builder2.a());
        if (a10 != null) {
            request = a10;
        }
        Request request2 = request;
        int i14 = 0;
        while (i14 < 21) {
            i14++;
            e(i10, i13, realCall2, eventListener2);
            String str = "CONNECT " + Util.w(request.f26109a, z11) + " HTTP/1.1";
            while (true) {
                x xVar = this.h;
                Intrinsics.c(xVar);
                w wVar = this.f26318i;
                Intrinsics.c(wVar);
                Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(okHttpClient, this, xVar, wVar);
                e0 e10 = xVar.e();
                long j10 = i13;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                e10.g(j10, timeUnit);
                Request request3 = request;
                Route route2 = route;
                wVar.e().g(i12, timeUnit);
                http1ExchangeCodec.l(request2.f26111c, str);
                http1ExchangeCodec.a();
                Response.Builder d5 = http1ExchangeCodec.d(false);
                Intrinsics.c(d5);
                Intrinsics.checkNotNullParameter(request2, "request");
                d5.f26140a = request2;
                Response a11 = d5.a();
                http1ExchangeCodec.k(a11);
                int i15 = a11.f26130d;
                if (i15 != 200) {
                    if (i15 == 407) {
                        request2 = address.f25894f.a(route2, a11);
                        if (request2 != null) {
                            z10 = true;
                            if (n.j("close", Response.h(a11, "Connection"), true)) {
                                break;
                            }
                            i13 = i11;
                            route = route2;
                            request = request3;
                            okHttpClient = null;
                        } else {
                            throw new IOException("Failed to authenticate with proxy");
                        }
                    } else {
                        throw new IOException(Intrinsics.i(Integer.valueOf(i15), "Unexpected response code for CONNECT: "));
                    }
                } else {
                    z10 = true;
                    if (xVar.f23773b.z() && wVar.f23770b.z()) {
                        request2 = null;
                    } else {
                        throw new IOException("TLS tunnel buffered too many bytes!");
                    }
                }
            }
        }
    }

    public final void g(ConnectionSpecSelector connectionSpecSelector, int i10, RealCall realCall, EventListener eventListener) {
        Protocol protocol;
        Address address = this.f26312b.f26159a;
        if (address.f25891c == null) {
            List<Protocol> list = address.f25897j;
            Protocol protocol2 = Protocol.H2_PRIOR_KNOWLEDGE;
            if (list.contains(protocol2)) {
                this.f26314d = this.f26313c;
                this.f26316f = protocol2;
                l(i10);
                return;
            } else {
                this.f26314d = this.f26313c;
                this.f26316f = Protocol.HTTP_1_1;
                return;
            }
        }
        eventListener.C(realCall);
        Address address2 = this.f26312b.f26159a;
        SSLSocketFactory sSLSocketFactory = address2.f25891c;
        SSLSocket sSLSocket = null;
        String str = null;
        try {
            Intrinsics.c(sSLSocketFactory);
            Socket socket = this.f26313c;
            HttpUrl httpUrl = address2.f25896i;
            Socket createSocket = sSLSocketFactory.createSocket(socket, httpUrl.f26033d, httpUrl.f26034e, true);
            if (createSocket != null) {
                SSLSocket sSLSocket2 = (SSLSocket) createSocket;
                try {
                    ConnectionSpec a10 = connectionSpecSelector.a(sSLSocket2);
                    if (a10.f25979b) {
                        Platform.f26585a.getClass();
                        Platform.f26586b.d(sSLSocket2, address2.f25896i.f26033d, address2.f25897j);
                    }
                    sSLSocket2.startHandshake();
                    SSLSession sslSocketSession = sSLSocket2.getSession();
                    Handshake.Companion companion = Handshake.f26017e;
                    Intrinsics.checkNotNullExpressionValue(sslSocketSession, "sslSocketSession");
                    companion.getClass();
                    Handshake a11 = Handshake.Companion.a(sslSocketSession);
                    HostnameVerifier hostnameVerifier = address2.f25892d;
                    Intrinsics.c(hostnameVerifier);
                    if (!hostnameVerifier.verify(address2.f25896i.f26033d, sslSocketSession)) {
                        List<Certificate> a12 = a11.a();
                        if (!a12.isEmpty()) {
                            X509Certificate certificate = (X509Certificate) a12.get(0);
                            StringBuilder sb2 = new StringBuilder("\n              |Hostname ");
                            sb2.append(address2.f25896i.f26033d);
                            sb2.append(" not verified:\n              |    certificate: ");
                            CertificatePinner.f25946c.getClass();
                            Intrinsics.checkNotNullParameter(certificate, "certificate");
                            if (certificate instanceof X509Certificate) {
                                Intrinsics.checkNotNullParameter(certificate, "<this>");
                                k kVar = k.f23745d;
                                byte[] encoded = certificate.getPublicKey().getEncoded();
                                Intrinsics.checkNotNullExpressionValue(encoded, "publicKey.encoded");
                                sb2.append(Intrinsics.i(k.a.d(encoded).h("SHA-256").d(), "sha256/"));
                                sb2.append("\n              |    DN: ");
                                sb2.append((Object) certificate.getSubjectDN().getName());
                                sb2.append("\n              |    subjectAltNames: ");
                                OkHostnameVerifier.f26625a.getClass();
                                Intrinsics.checkNotNullParameter(certificate, "certificate");
                                sb2.append(z.D(OkHostnameVerifier.a(certificate, 2), OkHostnameVerifier.a(certificate, 7)));
                                sb2.append("\n              ");
                                throw new SSLPeerUnverifiedException(g.c(sb2.toString()));
                            }
                            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
                        }
                        throw new SSLPeerUnverifiedException("Hostname " + address2.f25896i.f26033d + " not verified (no certificates)");
                    }
                    CertificatePinner certificatePinner = address2.f25893e;
                    Intrinsics.c(certificatePinner);
                    this.f26315e = new Handshake(a11.f26018a, a11.f26019b, a11.f26020c, new RealConnection$connectTls$1(certificatePinner, a11, address2));
                    certificatePinner.b(address2.f25896i.f26033d, new RealConnection$connectTls$2(this));
                    if (a10.f25979b) {
                        Platform.f26585a.getClass();
                        str = Platform.f26586b.f(sSLSocket2);
                    }
                    this.f26314d = sSLSocket2;
                    this.h = s.b(s.f(sSLSocket2));
                    this.f26318i = s.a(s.d(sSLSocket2));
                    if (str != null) {
                        Protocol.Companion.getClass();
                        protocol = Protocol.Companion.a(str);
                    } else {
                        protocol = Protocol.HTTP_1_1;
                    }
                    this.f26316f = protocol;
                    Platform.f26585a.getClass();
                    Platform.f26586b.a(sSLSocket2);
                    eventListener.B(realCall, this.f26315e);
                    if (this.f26316f == Protocol.HTTP_2) {
                        l(i10);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        Platform.f26585a.getClass();
                        Platform.f26586b.a(sSLSocket);
                    }
                    if (sSLSocket != null) {
                        Util.d(sSLSocket);
                    }
                    throw th;
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ca, code lost:
    
        if (r10 == false) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(@NotNull Address address, List<Route> list) {
        boolean z10;
        boolean z11;
        OkHostnameVerifier okHostnameVerifier;
        boolean z12;
        Handshake handshake;
        boolean z13;
        Intrinsics.checkNotNullParameter(address, "address");
        byte[] bArr = Util.f26162a;
        if (this.f26325p.size() < this.f26324o && !this.f26319j) {
            Route route = this.f26312b;
            if (!route.f26159a.a(address)) {
                return false;
            }
            HttpUrl httpUrl = address.f25896i;
            String str = httpUrl.f26033d;
            Address address2 = route.f26159a;
            if (Intrinsics.a(str, address2.f25896i.f26033d)) {
                return true;
            }
            if (this.f26317g != null && list != null) {
                List<Route> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (Route route2 : list2) {
                        if (route2.f26160b.type() == Proxy.Type.DIRECT && route.f26160b.type() == Proxy.Type.DIRECT && Intrinsics.a(route.f26161c, route2.f26161c)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            z11 = true;
                            break;
                        }
                    }
                }
                z11 = false;
                if (!z11 || address.f25892d != (okHostnameVerifier = OkHostnameVerifier.f26625a)) {
                    return false;
                }
                byte[] bArr2 = Util.f26162a;
                HttpUrl httpUrl2 = address2.f25896i;
                int i10 = httpUrl2.f26034e;
                String str2 = httpUrl.f26033d;
                if (httpUrl.f26034e == i10) {
                    if (!Intrinsics.a(str2, httpUrl2.f26033d)) {
                        if (!this.f26320k && (handshake = this.f26315e) != null) {
                            List<Certificate> a10 = handshake.a();
                            if (!a10.isEmpty()) {
                                X509Certificate x509Certificate = (X509Certificate) a10.get(0);
                                okHostnameVerifier.getClass();
                                if (OkHostnameVerifier.c(str2, x509Certificate)) {
                                    z13 = true;
                                }
                            }
                            z13 = false;
                        }
                    }
                    z12 = true;
                    if (z12) {
                        return false;
                    }
                    try {
                        CertificatePinner certificatePinner = address.f25893e;
                        Intrinsics.c(certificatePinner);
                        Handshake handshake2 = this.f26315e;
                        Intrinsics.c(handshake2);
                        certificatePinner.a(str2, handshake2.a());
                        return true;
                    } catch (SSLPeerUnverifiedException unused) {
                    }
                }
                z12 = false;
                if (z12) {
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z10) {
        long j10;
        byte[] bArr = Util.f26162a;
        long nanoTime = System.nanoTime();
        Socket socket = this.f26313c;
        Intrinsics.c(socket);
        Socket socket2 = this.f26314d;
        Intrinsics.c(socket2);
        x source = this.h;
        Intrinsics.c(source);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        Http2Connection http2Connection = this.f26317g;
        if (http2Connection != null) {
            synchronized (http2Connection) {
                if (http2Connection.f26438i) {
                    return false;
                }
                if (http2Connection.f26446x < http2Connection.f26445w) {
                    if (nanoTime >= http2Connection.f26447y) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j10 = nanoTime - this.f26326q;
        }
        if (j10 < 10000000000L || !z10) {
            return true;
        }
        Intrinsics.checkNotNullParameter(socket2, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                boolean z11 = !source.z();
                socket2.setSoTimeout(soTimeout);
                return z11;
            } catch (Throwable th2) {
                socket2.setSoTimeout(soTimeout);
                throw th2;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    @NotNull
    public final ExchangeCodec j(@NotNull OkHttpClient client, @NotNull RealInterceptorChain chain) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Socket socket = this.f26314d;
        Intrinsics.c(socket);
        x xVar = this.h;
        Intrinsics.c(xVar);
        w wVar = this.f26318i;
        Intrinsics.c(wVar);
        Http2Connection http2Connection = this.f26317g;
        if (http2Connection != null) {
            return new Http2ExchangeCodec(client, this, chain, http2Connection);
        }
        int i10 = chain.f26365g;
        socket.setSoTimeout(i10);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xVar.e().g(i10, timeUnit);
        wVar.e().g(chain.h, timeUnit);
        return new Http1ExchangeCodec(client, this, xVar, wVar);
    }

    public final synchronized void k() {
        this.f26319j = true;
    }

    public final void l(int i10) {
        String i11;
        int i12;
        int i13;
        Socket socket = this.f26314d;
        Intrinsics.c(socket);
        x source = this.h;
        Intrinsics.c(source);
        w sink = this.f26318i;
        Intrinsics.c(sink);
        socket.setSoTimeout(0);
        TaskRunner taskRunner = TaskRunner.f26248i;
        Http2Connection.Builder builder = new Http2Connection.Builder(taskRunner);
        String peerName = this.f26312b.f26159a.f25896i.f26033d;
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(peerName, "peerName");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(socket, "<set-?>");
        builder.f26482c = socket;
        if (builder.f26480a) {
            i11 = Util.f26168g + ' ' + peerName;
        } else {
            i11 = Intrinsics.i(peerName, "MockWebServer ");
        }
        Intrinsics.checkNotNullParameter(i11, "<set-?>");
        builder.f26483d = i11;
        Intrinsics.checkNotNullParameter(source, "<set-?>");
        builder.f26484e = source;
        Intrinsics.checkNotNullParameter(sink, "<set-?>");
        builder.f26485f = sink;
        Intrinsics.checkNotNullParameter(this, "listener");
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        builder.f26486g = this;
        builder.f26487i = i10;
        Http2Connection http2Connection = new Http2Connection(builder);
        this.f26317g = http2Connection;
        Http2Connection.J.getClass();
        Settings settings = Http2Connection.K;
        if ((settings.f26551a & 16) != 0) {
            i12 = settings.f26552b[4];
        } else {
            i12 = a.e.API_PRIORITY_OTHER;
        }
        this.f26324o = i12;
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Http2Writer http2Writer = http2Connection.G;
        synchronized (http2Writer) {
            if (!http2Writer.f26540e) {
                if (http2Writer.f26537b) {
                    Logger logger = Http2Writer.f26535i;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(Util.h(Intrinsics.i(Http2.f26428b.j(), ">> CONNECTION "), new Object[0]));
                    }
                    http2Writer.f26536a.p(Http2.f26428b);
                    http2Writer.f26536a.flush();
                }
            } else {
                throw new IOException("closed");
            }
        }
        Http2Writer http2Writer2 = http2Connection.G;
        Settings settings2 = http2Connection.f26448z;
        synchronized (http2Writer2) {
            Intrinsics.checkNotNullParameter(settings2, "settings");
            if (!http2Writer2.f26540e) {
                http2Writer2.h(0, Integer.bitCount(settings2.f26551a) * 6, 4, 0);
                int i14 = 0;
                while (i14 < 10) {
                    int i15 = i14 + 1;
                    boolean z10 = true;
                    if (((1 << i14) & settings2.f26551a) == 0) {
                        z10 = false;
                    }
                    if (z10) {
                        if (i14 != 4) {
                            if (i14 != 7) {
                                i13 = i14;
                            } else {
                                i13 = 4;
                            }
                        } else {
                            i13 = 3;
                        }
                        http2Writer2.f26536a.writeShort(i13);
                        http2Writer2.f26536a.writeInt(settings2.f26552b[i14]);
                    }
                    i14 = i15;
                }
                http2Writer2.f26536a.flush();
            } else {
                throw new IOException("closed");
            }
        }
        if (http2Connection.f26448z.a() != 65535) {
            http2Connection.G.f(0, r0 - 65535);
        }
        TaskQueue f10 = taskRunner.f();
        final String str = http2Connection.f26435d;
        final Http2Connection.ReaderRunnable readerRunnable = http2Connection.H;
        f10.c(new Task(str) { // from class: okhttp3.internal.concurrent.TaskQueue$execute$1
            @Override // okhttp3.internal.concurrent.Task
            public final long a() {
                readerRunnable.invoke();
                return -1L;
            }
        }, 0L);
    }

    @NotNull
    public final String toString() {
        CipherSuite cipherSuite;
        StringBuilder sb2 = new StringBuilder("Connection{");
        Route route = this.f26312b;
        sb2.append(route.f26159a.f25896i.f26033d);
        sb2.append(':');
        sb2.append(route.f26159a.f25896i.f26034e);
        sb2.append(", proxy=");
        sb2.append(route.f26160b);
        sb2.append(" hostAddress=");
        sb2.append(route.f26161c);
        sb2.append(" cipherSuite=");
        Handshake handshake = this.f26315e;
        Object obj = "none";
        if (handshake != null && (cipherSuite = handshake.f26019b) != null) {
            obj = cipherSuite;
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.f26316f);
        sb2.append('}');
        return sb2.toString();
    }
}
