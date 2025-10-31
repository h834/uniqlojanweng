package okhttp3;

import a1.b;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.WebSocket;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import org.jetbrains.annotations.NotNull;
import zr.u;

/* compiled from: OkHttpClient.kt */
@Metadata
/* loaded from: classes2.dex */
public class OkHttpClient implements Cloneable, Call.Factory, WebSocket.Factory {

    @NotNull
    public static final Companion M = new Companion(0);

    @NotNull
    public static final List<Protocol> N = Util.k(Protocol.HTTP_2, Protocol.HTTP_1_1);

    @NotNull
    public static final List<ConnectionSpec> O = Util.k(ConnectionSpec.f25976e, ConnectionSpec.f25977f);

    @NotNull
    public final List<ConnectionSpec> A;

    @NotNull
    public final List<Protocol> B;

    @NotNull
    public final HostnameVerifier C;

    @NotNull
    public final CertificatePinner D;
    public final CertificateChainCleaner E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final long K;

    @NotNull
    public final RouteDatabase L;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Dispatcher f26068a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConnectionPool f26069b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<Interceptor> f26070c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<Interceptor> f26071d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final EventListener.Factory f26072e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f26073f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final Authenticator f26074i;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f26075p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f26076q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final CookieJar f26077r;

    /* renamed from: s, reason: collision with root package name */
    public final Cache f26078s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final Dns f26079t;
    public final Proxy u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final ProxySelector f26080v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final Authenticator f26081w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final SocketFactory f26082x;

    /* renamed from: y, reason: collision with root package name */
    public final SSLSocketFactory f26083y;

    /* renamed from: z, reason: collision with root package name */
    public final X509TrustManager f26084z;

    /* compiled from: OkHttpClient.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    public OkHttpClient(@NotNull Builder builder) {
        ProxySelector proxySelector;
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f26068a = builder.f26085a;
        this.f26069b = builder.f26086b;
        this.f26070c = Util.x(builder.f26087c);
        this.f26071d = Util.x(builder.f26088d);
        this.f26072e = builder.f26089e;
        this.f26073f = builder.f26090f;
        this.f26074i = builder.f26091g;
        this.f26075p = builder.h;
        this.f26076q = builder.f26092i;
        this.f26077r = builder.f26093j;
        this.f26078s = builder.f26094k;
        this.f26079t = builder.f26095l;
        Proxy proxy = builder.f26096m;
        this.u = proxy;
        if (proxy != null) {
            proxySelector = NullProxySelector.f26614a;
        } else {
            proxySelector = builder.f26097n;
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = NullProxySelector.f26614a;
            }
        }
        this.f26080v = proxySelector;
        this.f26081w = builder.f26098o;
        this.f26082x = builder.f26099p;
        List<ConnectionSpec> list = builder.f26102s;
        this.A = list;
        this.B = builder.f26103t;
        this.C = builder.u;
        this.F = builder.f26106x;
        this.G = builder.f26107y;
        this.H = builder.f26108z;
        this.I = builder.A;
        this.J = builder.B;
        this.K = builder.C;
        RouteDatabase routeDatabase = builder.D;
        this.L = routeDatabase == null ? new RouteDatabase() : routeDatabase;
        List<ConnectionSpec> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((ConnectionSpec) it.next()).f25978a) {
                    z10 = false;
                    break;
                }
            }
        }
        z10 = true;
        if (z10) {
            this.f26083y = null;
            this.E = null;
            this.f26084z = null;
            this.D = CertificatePinner.f25947d;
        } else {
            SSLSocketFactory sSLSocketFactory = builder.f26100q;
            if (sSLSocketFactory != null) {
                this.f26083y = sSLSocketFactory;
                CertificateChainCleaner certificateChainCleaner = builder.f26105w;
                Intrinsics.c(certificateChainCleaner);
                this.E = certificateChainCleaner;
                X509TrustManager x509TrustManager = builder.f26101r;
                Intrinsics.c(x509TrustManager);
                this.f26084z = x509TrustManager;
                CertificatePinner certificatePinner = builder.f26104v;
                certificatePinner.getClass();
                Intrinsics.checkNotNullParameter(certificateChainCleaner, "certificateChainCleaner");
                this.D = Intrinsics.a(certificatePinner.f25949b, certificateChainCleaner) ? certificatePinner : new CertificatePinner(certificatePinner.f25948a, certificateChainCleaner);
            } else {
                Platform.f26585a.getClass();
                X509TrustManager trustManager = Platform.f26586b.n();
                this.f26084z = trustManager;
                Platform platform = Platform.f26586b;
                Intrinsics.c(trustManager);
                this.f26083y = platform.m(trustManager);
                CertificateChainCleaner.f26624a.getClass();
                Intrinsics.checkNotNullParameter(trustManager, "trustManager");
                CertificateChainCleaner certificateChainCleaner2 = Platform.f26586b.b(trustManager);
                this.E = certificateChainCleaner2;
                CertificatePinner certificatePinner2 = builder.f26104v;
                Intrinsics.c(certificateChainCleaner2);
                certificatePinner2.getClass();
                Intrinsics.checkNotNullParameter(certificateChainCleaner2, "certificateChainCleaner");
                this.D = Intrinsics.a(certificatePinner2.f25949b, certificateChainCleaner2) ? certificatePinner2 : new CertificatePinner(certificatePinner2.f25948a, certificateChainCleaner2);
            }
        }
        List<Interceptor> list3 = this.f26070c;
        if (!list3.contains(null)) {
            List<Interceptor> list4 = this.f26071d;
            if (!list4.contains(null)) {
                List<ConnectionSpec> list5 = this.A;
                if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                    Iterator<T> it2 = list5.iterator();
                    while (it2.hasNext()) {
                        if (((ConnectionSpec) it2.next()).f25978a) {
                            z11 = false;
                            break;
                        }
                    }
                }
                z11 = true;
                X509TrustManager x509TrustManager2 = this.f26084z;
                CertificateChainCleaner certificateChainCleaner3 = this.E;
                SSLSocketFactory sSLSocketFactory2 = this.f26083y;
                if (!z11) {
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("sslSocketFactory == null".toString());
                    }
                    if (certificateChainCleaner3 == null) {
                        throw new IllegalStateException("certificateChainCleaner == null".toString());
                    }
                    if (x509TrustManager2 == null) {
                        throw new IllegalStateException("x509TrustManager == null".toString());
                    }
                    return;
                }
                if (!(sSLSocketFactory2 == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (!(certificateChainCleaner3 == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (x509TrustManager2 == null) {
                    if (!Intrinsics.a(this.D, CertificatePinner.f25947d)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    return;
                }
                throw new IllegalStateException("Check failed.".toString());
            }
            throw new IllegalStateException(Intrinsics.i(list4, "Null network interceptor: ").toString());
        }
        throw new IllegalStateException(Intrinsics.i(list3, "Null interceptor: ").toString());
    }

    @Override // okhttp3.Call.Factory
    @NotNull
    public final RealCall b(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new RealCall(this, request, false);
    }

    @NotNull
    public final Object clone() {
        return super.clone();
    }

    /* compiled from: OkHttpClient.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Builder {
        public int A;
        public final int B;
        public final long C;
        public RouteDatabase D;

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Dispatcher f26085a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final ConnectionPool f26086b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final ArrayList f26087c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final ArrayList f26088d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final EventListener.Factory f26089e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f26090f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final Authenticator f26091g;
        public boolean h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f26092i;

        /* renamed from: j, reason: collision with root package name */
        @NotNull
        public final CookieJar f26093j;

        /* renamed from: k, reason: collision with root package name */
        public Cache f26094k;

        /* renamed from: l, reason: collision with root package name */
        @NotNull
        public final Dns f26095l;

        /* renamed from: m, reason: collision with root package name */
        public final Proxy f26096m;

        /* renamed from: n, reason: collision with root package name */
        public final ProxySelector f26097n;

        /* renamed from: o, reason: collision with root package name */
        @NotNull
        public final Authenticator f26098o;

        /* renamed from: p, reason: collision with root package name */
        @NotNull
        public final SocketFactory f26099p;

        /* renamed from: q, reason: collision with root package name */
        public final SSLSocketFactory f26100q;

        /* renamed from: r, reason: collision with root package name */
        public final X509TrustManager f26101r;

        /* renamed from: s, reason: collision with root package name */
        @NotNull
        public final List<ConnectionSpec> f26102s;

        /* renamed from: t, reason: collision with root package name */
        @NotNull
        public List<? extends Protocol> f26103t;

        @NotNull
        public final HostnameVerifier u;

        /* renamed from: v, reason: collision with root package name */
        @NotNull
        public final CertificatePinner f26104v;

        /* renamed from: w, reason: collision with root package name */
        public final CertificateChainCleaner f26105w;

        /* renamed from: x, reason: collision with root package name */
        public final int f26106x;

        /* renamed from: y, reason: collision with root package name */
        public int f26107y;

        /* renamed from: z, reason: collision with root package name */
        public int f26108z;

        public Builder() {
            this.f26085a = new Dispatcher();
            this.f26086b = new ConnectionPool();
            this.f26087c = new ArrayList();
            this.f26088d = new ArrayList();
            EventListener$Companion$NONE$1 eventListener$Companion$NONE$1 = EventListener.f26010a;
            byte[] bArr = Util.f26162a;
            Intrinsics.checkNotNullParameter(eventListener$Companion$NONE$1, "<this>");
            this.f26089e = new b(eventListener$Companion$NONE$1, 17);
            this.f26090f = true;
            Authenticator authenticator = Authenticator.f25899a;
            this.f26091g = authenticator;
            this.h = true;
            this.f26092i = true;
            this.f26093j = CookieJar.f25999a;
            this.f26095l = Dns.f26008a;
            this.f26098o = authenticator;
            SocketFactory socketFactory = SocketFactory.getDefault();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "getDefault()");
            this.f26099p = socketFactory;
            OkHttpClient.M.getClass();
            this.f26102s = OkHttpClient.O;
            this.f26103t = OkHttpClient.N;
            this.u = OkHostnameVerifier.f26625a;
            this.f26104v = CertificatePinner.f25947d;
            this.f26107y = 10000;
            this.f26108z = 10000;
            this.A = 10000;
            this.C = 1024L;
        }

        @NotNull
        public final void a(@NotNull Interceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.f26087c.add(interceptor);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull OkHttpClient okHttpClient) {
            this();
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            this.f26085a = okHttpClient.f26068a;
            this.f26086b = okHttpClient.f26069b;
            u.l(okHttpClient.f26070c, this.f26087c);
            u.l(okHttpClient.f26071d, this.f26088d);
            this.f26089e = okHttpClient.f26072e;
            this.f26090f = okHttpClient.f26073f;
            this.f26091g = okHttpClient.f26074i;
            this.h = okHttpClient.f26075p;
            this.f26092i = okHttpClient.f26076q;
            this.f26093j = okHttpClient.f26077r;
            this.f26094k = okHttpClient.f26078s;
            this.f26095l = okHttpClient.f26079t;
            this.f26096m = okHttpClient.u;
            this.f26097n = okHttpClient.f26080v;
            this.f26098o = okHttpClient.f26081w;
            this.f26099p = okHttpClient.f26082x;
            this.f26100q = okHttpClient.f26083y;
            this.f26101r = okHttpClient.f26084z;
            this.f26102s = okHttpClient.A;
            this.f26103t = okHttpClient.B;
            this.u = okHttpClient.C;
            this.f26104v = okHttpClient.D;
            this.f26105w = okHttpClient.E;
            this.f26106x = okHttpClient.F;
            this.f26107y = okHttpClient.G;
            this.f26108z = okHttpClient.H;
            this.A = okHttpClient.I;
            this.B = okHttpClient.J;
            this.C = okHttpClient.K;
            this.D = okHttpClient.L;
        }
    }

    public OkHttpClient() {
        this(new Builder());
    }
}
