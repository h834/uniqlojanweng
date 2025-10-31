package okhttp3.internal.authenticator;

import java.io.EOFException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import mt.g;
import mt.k;
import okhttp3.Address;
import okhttp3.Authenticator;
import okhttp3.Challenge;
import okhttp3.Credentials;
import okhttp3.Dns;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.z;

/* compiled from: JavaNetAuthenticator.kt */
@Metadata
/* loaded from: classes2.dex */
public final class JavaNetAuthenticator implements Authenticator {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Dns f26169b;

    /* compiled from: JavaNetAuthenticator.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26170a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            f26170a = iArr;
        }
    }

    public JavaNetAuthenticator() {
        this(0);
    }

    public static InetAddress b(Proxy proxy, HttpUrl httpUrl, Dns dns) {
        int i10;
        Proxy.Type type = proxy.type();
        if (type == null) {
            i10 = -1;
        } else {
            i10 = WhenMappings.f26170a[type.ordinal()];
        }
        if (i10 == 1) {
            return (InetAddress) z.t(dns.a(httpUrl.f26033d));
        }
        SocketAddress address = proxy.address();
        if (address != null) {
            InetAddress address2 = ((InetSocketAddress) address).getAddress();
            Intrinsics.checkNotNullExpressionValue(address2, "address() as InetSocketAddress).address");
            return address2;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0072  */
    @Override // okhttp3.Authenticator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Request a(Route route, @NotNull Response response) {
        String str;
        List<Challenge> list;
        Proxy proxy;
        Dns dns;
        PasswordAuthentication requestPasswordAuthentication;
        String str2;
        Charset charset;
        Address address;
        Intrinsics.checkNotNullParameter(response, "response");
        Headers headers = response.f26132f;
        int i10 = response.f26130d;
        boolean z10 = false;
        boolean z11 = true;
        if (i10 != 401) {
            if (i10 != 407) {
                list = b0.f39229a;
                Request request = response.f26127a;
                HttpUrl httpUrl = request.f26109a;
                if (response.f26130d == 407) {
                    z10 = true;
                }
                if (route != null) {
                    proxy = null;
                } else {
                    proxy = route.f26160b;
                }
                if (proxy == null) {
                    proxy = Proxy.NO_PROXY;
                }
                for (Challenge challenge : list) {
                    if (n.j("Basic", challenge.f25954a, z11)) {
                        if (route == null || (address = route.f26159a) == null) {
                            dns = null;
                        } else {
                            dns = address.f25889a;
                        }
                        if (dns == null) {
                            dns = this.f26169b;
                        }
                        if (z10) {
                            SocketAddress address2 = proxy.address();
                            if (address2 != null) {
                                InetSocketAddress inetSocketAddress = (InetSocketAddress) address2;
                                String hostName = inetSocketAddress.getHostName();
                                Intrinsics.checkNotNullExpressionValue(proxy, "proxy");
                                requestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(hostName, b(proxy, httpUrl, dns), inetSocketAddress.getPort(), httpUrl.f26030a, challenge.f25955b.get("realm"), challenge.f25954a, httpUrl.h(), Authenticator.RequestorType.PROXY);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
                            }
                        } else {
                            String str3 = httpUrl.f26033d;
                            Intrinsics.checkNotNullExpressionValue(proxy, "proxy");
                            requestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(str3, b(proxy, httpUrl, dns), httpUrl.f26034e, httpUrl.f26030a, challenge.f25955b.get("realm"), challenge.f25954a, httpUrl.h(), Authenticator.RequestorType.SERVER);
                        }
                        if (requestPasswordAuthentication != null) {
                            if (z10) {
                                str2 = "Proxy-Authorization";
                            } else {
                                str2 = "Authorization";
                            }
                            String username = requestPasswordAuthentication.getUserName();
                            Intrinsics.checkNotNullExpressionValue(username, "auth.userName");
                            char[] password = requestPasswordAuthentication.getPassword();
                            Intrinsics.checkNotNullExpressionValue(password, "auth.password");
                            String password2 = new String(password);
                            String str4 = challenge.f25955b.get("charset");
                            if (str4 != null) {
                                try {
                                    charset = Charset.forName(str4);
                                    Intrinsics.checkNotNullExpressionValue(charset, "forName(charset)");
                                } catch (Exception unused) {
                                }
                                int i11 = Credentials.f26001a;
                                Intrinsics.checkNotNullParameter(username, "username");
                                Intrinsics.checkNotNullParameter(password2, "password");
                                Intrinsics.checkNotNullParameter(charset, "charset");
                                String str5 = username + ':' + password2;
                                k kVar = k.f23745d;
                                Intrinsics.checkNotNullParameter(str5, "<this>");
                                Intrinsics.checkNotNullParameter(charset, "charset");
                                byte[] bytes = str5.getBytes(charset);
                                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                                String i12 = Intrinsics.i(new k(bytes).d(), "Basic ");
                                Request.Builder builder = new Request.Builder(request);
                                builder.c(str2, i12);
                                return builder.b();
                            }
                            charset = StandardCharsets.ISO_8859_1;
                            Intrinsics.checkNotNullExpressionValue(charset, "ISO_8859_1");
                            int i112 = Credentials.f26001a;
                            Intrinsics.checkNotNullParameter(username, "username");
                            Intrinsics.checkNotNullParameter(password2, "password");
                            Intrinsics.checkNotNullParameter(charset, "charset");
                            String str52 = username + ':' + password2;
                            k kVar2 = k.f23745d;
                            Intrinsics.checkNotNullParameter(str52, "<this>");
                            Intrinsics.checkNotNullParameter(charset, "charset");
                            byte[] bytes2 = str52.getBytes(charset);
                            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
                            String i122 = Intrinsics.i(new k(bytes2).d(), "Basic ");
                            Request.Builder builder2 = new Request.Builder(request);
                            builder2.c(str2, i122);
                            return builder2.b();
                        }
                        z11 = true;
                    }
                }
                return null;
            }
            str = "Proxy-Authenticate";
        } else {
            str = "WWW-Authenticate";
        }
        String headerName = str;
        k kVar3 = HttpHeaders.f26356a;
        Intrinsics.checkNotNullParameter(headers, "<this>");
        Intrinsics.checkNotNullParameter(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int length = headers.f26026a.length / 2;
        int i13 = 0;
        while (i13 < length) {
            int i14 = i13 + 1;
            if (n.j(headerName, headers.h(i13), true)) {
                g gVar = new g();
                gVar.U0(headers.m(i13));
                try {
                    HttpHeaders.b(gVar, arrayList);
                } catch (EOFException e10) {
                    Platform.f26585a.getClass();
                    Platform.f26586b.getClass();
                    Platform.i(5, "Unable to parse challenge", e10);
                }
            }
            i13 = i14;
        }
        list = arrayList;
        Request request2 = response.f26127a;
        HttpUrl httpUrl2 = request2.f26109a;
        if (response.f26130d == 407) {
        }
        if (route != null) {
        }
        if (proxy == null) {
        }
        while (r0.hasNext()) {
        }
        return null;
    }

    public JavaNetAuthenticator(int i10) {
        Dns defaultDns = Dns.f26008a;
        Intrinsics.checkNotNullParameter(defaultDns, "defaultDns");
        this.f26169b = defaultDns;
    }
}
