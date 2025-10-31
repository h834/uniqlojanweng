package okhttp3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;
import zr.b0;
import zr.q;

/* compiled from: Handshake.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Handshake {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Companion f26017e = new Companion(0);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final TlsVersion f26018a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final CipherSuite f26019b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<Certificate> f26020c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final d f26021d;

    /* compiled from: Handshake.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        @NotNull
        public static Handshake a(@NotNull SSLSession sSLSession) {
            boolean a10;
            List list;
            List list2;
            Intrinsics.checkNotNullParameter(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite != null) {
                if (Intrinsics.a(cipherSuite, "TLS_NULL_WITH_NULL_NULL")) {
                    a10 = true;
                } else {
                    a10 = Intrinsics.a(cipherSuite, "SSL_NULL_WITH_NULL_NULL");
                }
                if (!a10) {
                    CipherSuite b9 = CipherSuite.f25956b.b(cipherSuite);
                    String protocol = sSLSession.getProtocol();
                    if (protocol != null) {
                        if (!Intrinsics.a("NONE", protocol)) {
                            TlsVersion.Companion.getClass();
                            TlsVersion a11 = TlsVersion.Companion.a(protocol);
                            try {
                                Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                                if (peerCertificates != null) {
                                    list = Util.k(Arrays.copyOf(peerCertificates, peerCertificates.length));
                                } else {
                                    list = b0.f39229a;
                                }
                            } catch (SSLPeerUnverifiedException unused) {
                                list = b0.f39229a;
                            }
                            Certificate[] localCertificates = sSLSession.getLocalCertificates();
                            if (localCertificates != null) {
                                list2 = Util.k(Arrays.copyOf(localCertificates, localCertificates.length));
                            } else {
                                list2 = b0.f39229a;
                            }
                            return new Handshake(a11, b9, list2, new Handshake$Companion$handshake$1(list));
                        }
                        throw new IOException("tlsVersion == NONE");
                    }
                    throw new IllegalStateException("tlsVersion == null".toString());
                }
                throw new IOException(Intrinsics.i(cipherSuite, "cipherSuite == "));
            }
            throw new IllegalStateException("cipherSuite == null".toString());
        }

        @NotNull
        public static Handshake b(@NotNull TlsVersion tlsVersion, @NotNull CipherSuite cipherSuite, @NotNull List peerCertificates, @NotNull List localCertificates) {
            Intrinsics.checkNotNullParameter(tlsVersion, "tlsVersion");
            Intrinsics.checkNotNullParameter(cipherSuite, "cipherSuite");
            Intrinsics.checkNotNullParameter(peerCertificates, "peerCertificates");
            Intrinsics.checkNotNullParameter(localCertificates, "localCertificates");
            return new Handshake(tlsVersion, cipherSuite, Util.x(localCertificates), new Handshake$Companion$get$1(Util.x(peerCertificates)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Handshake(@NotNull TlsVersion tlsVersion, @NotNull CipherSuite cipherSuite, @NotNull List<? extends Certificate> localCertificates, @NotNull Function0<? extends List<? extends Certificate>> peerCertificatesFn) {
        Intrinsics.checkNotNullParameter(tlsVersion, "tlsVersion");
        Intrinsics.checkNotNullParameter(cipherSuite, "cipherSuite");
        Intrinsics.checkNotNullParameter(localCertificates, "localCertificates");
        Intrinsics.checkNotNullParameter(peerCertificatesFn, "peerCertificatesFn");
        this.f26018a = tlsVersion;
        this.f26019b = cipherSuite;
        this.f26020c = localCertificates;
        this.f26021d = e.a(new Handshake$peerCertificates$2(peerCertificatesFn));
    }

    @NotNull
    public final List<Certificate> a() {
        return (List) this.f26021d.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Handshake) {
            Handshake handshake = (Handshake) obj;
            if (handshake.f26018a == this.f26018a && Intrinsics.a(handshake.f26019b, this.f26019b) && Intrinsics.a(handshake.a(), a()) && Intrinsics.a(handshake.f26020c, this.f26020c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f26020c.hashCode() + ((a().hashCode() + ((this.f26019b.hashCode() + ((this.f26018a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        String type;
        String type2;
        List<Certificate> a10 = a();
        ArrayList arrayList = new ArrayList(q.i(a10));
        for (Certificate certificate : a10) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                Intrinsics.checkNotNullExpressionValue(type2, "type");
            }
            arrayList.add(type2);
        }
        String obj = arrayList.toString();
        StringBuilder sb2 = new StringBuilder("Handshake{tlsVersion=");
        sb2.append(this.f26018a);
        sb2.append(" cipherSuite=");
        sb2.append(this.f26019b);
        sb2.append(" peerCertificates=");
        sb2.append(obj);
        sb2.append(" localCertificates=");
        List<Certificate> list = this.f26020c;
        ArrayList arrayList2 = new ArrayList(q.i(list));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                Intrinsics.checkNotNullExpressionValue(type, "type");
            }
            arrayList2.add(type);
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
