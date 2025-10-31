package okhttp3.internal.http;

import com.google.android.gms.common.api.a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.ExchangeFinder;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http2.ConnectionShutdownException;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.z;

/* compiled from: RetryAndFollowUpInterceptor.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f26371a;

    /* compiled from: RetryAndFollowUpInterceptor.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    static {
        new Companion(0);
    }

    public RetryAndFollowUpInterceptor(@NotNull OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f26371a = client;
    }

    public static int c(Response response, int i10) {
        String h = Response.h(response, "Retry-After");
        if (h == null) {
            return i10;
        }
        if (new Regex("\\d+").c(h)) {
            Integer valueOf = Integer.valueOf(h);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(header)");
            return valueOf.intValue();
        }
        return a.e.API_PRIORITY_OTHER;
    }

    public final Request a(Response response, Exchange exchange) {
        Route route;
        String link;
        HttpUrl.Builder builder;
        HttpUrl url;
        RealConnection realConnection;
        RequestBody requestBody = null;
        if (exchange == null || (realConnection = exchange.f26269f) == null) {
            route = null;
        } else {
            route = realConnection.f26312b;
        }
        int i10 = response.f26130d;
        String method = response.f26127a.f26110b;
        boolean z10 = false;
        if (i10 != 307 && i10 != 308) {
            if (i10 != 401) {
                if (i10 != 421) {
                    if (i10 != 503) {
                        if (i10 != 407) {
                            if (i10 != 408) {
                                switch (i10) {
                                    case 300:
                                    case 301:
                                    case 302:
                                    case 303:
                                        break;
                                    default:
                                        return null;
                                }
                            } else {
                                if (!this.f26371a.f26073f) {
                                    return null;
                                }
                                Response response2 = response.f26136r;
                                if ((response2 != null && response2.f26130d == 408) || c(response, 0) > 0) {
                                    return null;
                                }
                                return response.f26127a;
                            }
                        } else {
                            Intrinsics.c(route);
                            if (route.f26160b.type() == Proxy.Type.HTTP) {
                                return this.f26371a.f26081w.a(route, response);
                            }
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                    } else {
                        Response response3 = response.f26136r;
                        if ((response3 != null && response3.f26130d == 503) || c(response, a.e.API_PRIORITY_OTHER) != 0) {
                            return null;
                        }
                        return response.f26127a;
                    }
                } else {
                    if (exchange == null || !(!Intrinsics.a(exchange.f26266c.f26282b.f25896i.f26033d, exchange.f26269f.f26312b.f26159a.f25896i.f26033d))) {
                        return null;
                    }
                    RealConnection realConnection2 = exchange.f26269f;
                    synchronized (realConnection2) {
                        realConnection2.f26320k = true;
                    }
                    return response.f26127a;
                }
            } else {
                return this.f26371a.f26074i.a(route, response);
            }
        }
        OkHttpClient okHttpClient = this.f26371a;
        if (!okHttpClient.f26075p || (link = Response.h(response, "Location")) == null) {
            return null;
        }
        Request request = response.f26127a;
        HttpUrl httpUrl = request.f26109a;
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
            return null;
        }
        if (!Intrinsics.a(url.f26030a, request.f26109a.f26030a) && !okHttpClient.f26076q) {
            return null;
        }
        Request.Builder builder2 = new Request.Builder(request);
        if (HttpMethod.b(method)) {
            HttpMethod.f26358a.getClass();
            Intrinsics.checkNotNullParameter(method, "method");
            boolean a10 = Intrinsics.a(method, "PROPFIND");
            int i11 = response.f26130d;
            if (a10 || i11 == 308 || i11 == 307) {
                z10 = true;
            }
            Intrinsics.checkNotNullParameter(method, "method");
            if ((true ^ Intrinsics.a(method, "PROPFIND")) && i11 != 308 && i11 != 307) {
                builder2.e("GET", null);
            } else {
                if (z10) {
                    requestBody = request.f26112d;
                }
                builder2.e(method, requestBody);
            }
            if (!z10) {
                builder2.f("Transfer-Encoding");
                builder2.f(com.facebook.stetho.server.http.HttpHeaders.CONTENT_LENGTH);
                builder2.f(com.facebook.stetho.server.http.HttpHeaders.CONTENT_TYPE);
            }
        }
        if (!Util.a(request.f26109a, url)) {
            builder2.f("Authorization");
        }
        Intrinsics.checkNotNullParameter(url, "url");
        builder2.f26115a = url;
        return builder2.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(IOException iOException, RealCall realCall, Request request, boolean z10) {
        boolean z11;
        boolean z12;
        Route route;
        boolean z13;
        RouteSelector routeSelector;
        RealConnection realConnection;
        if (!this.f26371a.f26073f) {
            return false;
        }
        if (z10 && (iOException instanceof FileNotFoundException)) {
            return false;
        }
        if ((iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !((!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) : !((iOException instanceof SocketTimeoutException) && !z10))) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            return false;
        }
        ExchangeFinder exchangeFinder = realCall.f26298q;
        Intrinsics.c(exchangeFinder);
        int i10 = exchangeFinder.f26287g;
        if (i10 == 0 && exchangeFinder.h == 0 && exchangeFinder.f26288i == 0) {
            z12 = false;
        } else {
            if (exchangeFinder.f26289j == null) {
                if (i10 <= 1 && exchangeFinder.h <= 1 && exchangeFinder.f26288i <= 0 && (realConnection = exchangeFinder.f26283c.f26299r) != null) {
                    synchronized (realConnection) {
                        if (realConnection.f26321l == 0) {
                            if (Util.a(realConnection.f26312b.f26159a.f25896i, exchangeFinder.f26282b.f25896i)) {
                                route = realConnection.f26312b;
                            }
                        }
                    }
                    if (route == null) {
                        exchangeFinder.f26289j = route;
                    } else {
                        RouteSelector.Selection selection = exchangeFinder.f26285e;
                        if (selection != null && selection.a()) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (!z13 && (routeSelector = exchangeFinder.f26286f) != null) {
                            z12 = routeSelector.a();
                        }
                    }
                }
                route = null;
                if (route == null) {
                }
            }
            z12 = true;
        }
        if (!z12) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d1, code lost:
    
        throw new java.lang.IllegalArgumentException("priorResponse.body != null".toString());
     */
    @Override // okhttp3.Interceptor
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        boolean z10;
        List list;
        int i10;
        boolean z11;
        Exchange exchange;
        boolean z12;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        Intrinsics.checkNotNullParameter(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.f26363e;
        RealCall realCall = realInterceptorChain.f26359a;
        boolean z13 = true;
        List list2 = b0.f39229a;
        int i11 = 0;
        Response response = null;
        Request request2 = request;
        boolean z14 = true;
        while (true) {
            realCall.getClass();
            Intrinsics.checkNotNullParameter(request2, "request");
            if (realCall.f26301t == null) {
                z10 = z13;
            } else {
                z10 = false;
            }
            if (z10) {
                synchronized (realCall) {
                    if (realCall.f26302v ^ z13) {
                        if (realCall.u ^ z13) {
                            Unit unit = Unit.f21786a;
                        } else {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                    } else {
                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                    }
                }
                if (z14) {
                    RealConnectionPool realConnectionPool = realCall.f26293d;
                    HttpUrl httpUrl = request2.f26109a;
                    boolean z15 = httpUrl.f26038j;
                    OkHttpClient okHttpClient = realCall.f26290a;
                    if (z15) {
                        SSLSocketFactory sSLSocketFactory2 = okHttpClient.f26083y;
                        if (sSLSocketFactory2 != null) {
                            HostnameVerifier hostnameVerifier2 = okHttpClient.C;
                            certificatePinner = okHttpClient.D;
                            sSLSocketFactory = sSLSocketFactory2;
                            hostnameVerifier = hostnameVerifier2;
                        } else {
                            throw new IllegalStateException("CLEARTEXT-only client");
                        }
                    } else {
                        sSLSocketFactory = null;
                        hostnameVerifier = null;
                        certificatePinner = null;
                    }
                    list = list2;
                    i10 = i11;
                    realCall.f26298q = new ExchangeFinder(realConnectionPool, new Address(httpUrl.f26033d, httpUrl.f26034e, okHttpClient.f26079t, okHttpClient.f26082x, sSLSocketFactory, hostnameVerifier, certificatePinner, okHttpClient.f26081w, okHttpClient.u, okHttpClient.B, okHttpClient.A, okHttpClient.f26080v), realCall, realCall.f26294e);
                } else {
                    list = list2;
                    i10 = i11;
                }
                try {
                    if (!realCall.f26304x) {
                        try {
                            Response b9 = realInterceptorChain.b(request2);
                            if (response != null) {
                                Response.Builder builder = new Response.Builder(b9);
                                Response.Builder builder2 = new Response.Builder(response);
                                builder2.f26146g = null;
                                Response a10 = builder2.a();
                                if (a10.f26133i == null) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (!z12) {
                                    break;
                                }
                                builder.f26148j = a10;
                                b9 = builder.a();
                            }
                            response = b9;
                            exchange = realCall.f26301t;
                        } catch (IOException e10) {
                            if (!(e10 instanceof ConnectionShutdownException)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (b(e10, realCall, request2, z11)) {
                                list2 = z.E(e10, list);
                                realCall.e(true);
                                z13 = true;
                                i11 = i10;
                                z14 = false;
                            } else {
                                Util.A(e10, list);
                                throw e10;
                            }
                        } catch (RouteException e11) {
                            List list3 = list;
                            if (b(e11.f26340b, realCall, request2, false)) {
                                list2 = z.E(e11.f26339a, list3);
                                realCall.e(true);
                                z13 = true;
                                z14 = false;
                                i11 = i10;
                            } else {
                                IOException iOException = e11.f26339a;
                                Util.A(iOException, list3);
                                throw iOException;
                            }
                        }
                        try {
                            request2 = a(response, exchange);
                            if (request2 == null) {
                                if (exchange != null && exchange.f26268e) {
                                    if (!realCall.f26300s) {
                                        realCall.f26300s = true;
                                        realCall.f26295f.i();
                                    } else {
                                        throw new IllegalStateException("Check failed.".toString());
                                    }
                                }
                                realCall.e(false);
                                return response;
                            }
                            ResponseBody responseBody = response.f26133i;
                            if (responseBody != null) {
                                Util.c(responseBody);
                            }
                            i11 = i10 + 1;
                            if (i11 <= 20) {
                                realCall.e(true);
                                list2 = list;
                                z14 = true;
                                z13 = true;
                            } else {
                                throw new ProtocolException(Intrinsics.i(Integer.valueOf(i11), "Too many follow-up requests: "));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            realCall.e(true);
                            throw th;
                        }
                    } else {
                        throw new IOException("Canceled");
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
    }
}
