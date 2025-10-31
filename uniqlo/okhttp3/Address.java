package okhttp3;

import a2.p;
import androidx.activity.b;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* compiled from: Address.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Address {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Dns f25889a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final SocketFactory f25890b;

    /* renamed from: c, reason: collision with root package name */
    public final SSLSocketFactory f25891c;

    /* renamed from: d, reason: collision with root package name */
    public final HostnameVerifier f25892d;

    /* renamed from: e, reason: collision with root package name */
    public final CertificatePinner f25893e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final Authenticator f25894f;

    /* renamed from: g, reason: collision with root package name */
    public final Proxy f25895g;

    @NotNull
    public final ProxySelector h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final HttpUrl f25896i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final List<Protocol> f25897j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final List<ConnectionSpec> f25898k;

    public Address(@NotNull String uriHost, int i10, @NotNull Dns dns, @NotNull SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, CertificatePinner certificatePinner, @NotNull Authenticator proxyAuthenticator, Proxy proxy, @NotNull List<? extends Protocol> protocols, @NotNull List<ConnectionSpec> connectionSpecs, @NotNull ProxySelector proxySelector) {
        String str;
        Intrinsics.checkNotNullParameter(uriHost, "uriHost");
        Intrinsics.checkNotNullParameter(dns, "dns");
        Intrinsics.checkNotNullParameter(socketFactory, "socketFactory");
        Intrinsics.checkNotNullParameter(proxyAuthenticator, "proxyAuthenticator");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        Intrinsics.checkNotNullParameter(proxySelector, "proxySelector");
        this.f25889a = dns;
        this.f25890b = socketFactory;
        this.f25891c = sSLSocketFactory;
        this.f25892d = hostnameVerifier;
        this.f25893e = certificatePinner;
        this.f25894f = proxyAuthenticator;
        this.f25895g = proxy;
        this.h = proxySelector;
        HttpUrl.Builder builder = new HttpUrl.Builder();
        if (sSLSocketFactory != null) {
            str = "https";
        } else {
            str = "http";
        }
        builder.i(str);
        builder.e(uriHost);
        if (1 <= i10 && i10 < 65536) {
            builder.f26044e = i10;
            this.f25896i = builder.c();
            this.f25897j = Util.x(protocols);
            this.f25898k = Util.x(connectionSpecs);
            return;
        }
        throw new IllegalArgumentException(Intrinsics.i(Integer.valueOf(i10), "unexpected port: ").toString());
    }

    public final boolean a(@NotNull Address that) {
        Intrinsics.checkNotNullParameter(that, "that");
        if (Intrinsics.a(this.f25889a, that.f25889a) && Intrinsics.a(this.f25894f, that.f25894f) && Intrinsics.a(this.f25897j, that.f25897j) && Intrinsics.a(this.f25898k, that.f25898k) && Intrinsics.a(this.h, that.h) && Intrinsics.a(this.f25895g, that.f25895g) && Intrinsics.a(this.f25891c, that.f25891c) && Intrinsics.a(this.f25892d, that.f25892d) && Intrinsics.a(this.f25893e, that.f25893e) && this.f25896i.f26034e == that.f25896i.f26034e) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Address) {
            Address address = (Address) obj;
            if (Intrinsics.a(this.f25896i, address.f25896i) && a(address)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f25893e) + ((Objects.hashCode(this.f25892d) + ((Objects.hashCode(this.f25891c) + ((Objects.hashCode(this.f25895g) + ((this.h.hashCode() + p.c(this.f25898k, p.c(this.f25897j, (this.f25894f.hashCode() + ((this.f25889a.hashCode() + ((this.f25896i.hashCode() + 527) * 31)) * 31)) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        String i10;
        StringBuilder sb2 = new StringBuilder("Address{");
        HttpUrl httpUrl = this.f25896i;
        sb2.append(httpUrl.f26033d);
        sb2.append(':');
        sb2.append(httpUrl.f26034e);
        sb2.append(", ");
        Proxy proxy = this.f25895g;
        if (proxy != null) {
            i10 = Intrinsics.i(proxy, "proxy=");
        } else {
            i10 = Intrinsics.i(this.h, "proxySelector=");
        }
        return b.h(sb2, i10, '}');
    }
}
