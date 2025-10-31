package op;

import aj.t;
import io.grpc.okhttp.internal.b;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: OkHttpTlsUpgrader.java */
/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final List<io.grpc.okhttp.internal.j> f26878a = Collections.unmodifiableList(Arrays.asList(io.grpc.okhttp.internal.j.HTTP_2));

    public static SSLSocket a(SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, Socket socket, String str, int i10, io.grpc.okhttp.internal.b bVar) {
        String[] strArr;
        String str2;
        t.t(sSLSocketFactory, "sslSocketFactory");
        t.t(socket, "socket");
        t.t(bVar, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i10, true);
        List<io.grpc.okhttp.internal.j> list = null;
        String[] strArr2 = bVar.f17260b;
        if (strArr2 != null) {
            strArr = (String[]) io.grpc.okhttp.internal.m.a(strArr2, sSLSocket.getEnabledCipherSuites());
        } else {
            strArr = null;
        }
        String[] strArr3 = (String[]) io.grpc.okhttp.internal.m.a(bVar.f17261c, sSLSocket.getEnabledProtocols());
        b.a aVar = new b.a(bVar);
        boolean z10 = aVar.f17263a;
        if (z10) {
            if (strArr == null) {
                aVar.f17264b = null;
            } else {
                aVar.f17264b = (String[]) strArr.clone();
            }
            if (z10) {
                if (strArr3 == null) {
                    aVar.f17265c = null;
                } else {
                    aVar.f17265c = (String[]) strArr3.clone();
                }
                io.grpc.okhttp.internal.b bVar2 = new io.grpc.okhttp.internal.b(aVar);
                sSLSocket.setEnabledProtocols(bVar2.f17261c);
                String[] strArr4 = bVar2.f17260b;
                if (strArr4 != null) {
                    sSLSocket.setEnabledCipherSuites(strArr4);
                }
                l lVar = l.f26863d;
                boolean z11 = bVar.f17262d;
                List<io.grpc.okhttp.internal.j> list2 = f26878a;
                if (z11) {
                    list = list2;
                }
                String d5 = lVar.d(sSLSocket, str, list);
                t.B(d5, "Only " + list2 + " are supported, but negotiated protocol is %s", list2.contains(io.grpc.okhttp.internal.j.get(d5)));
                if (hostnameVerifier == null) {
                    hostnameVerifier = io.grpc.okhttp.internal.e.f17276a;
                }
                if (str.startsWith("[") && str.endsWith("]")) {
                    str2 = str.substring(1, str.length() - 1);
                } else {
                    str2 = str;
                }
                if (hostnameVerifier.verify(str2, sSLSocket.getSession())) {
                    return sSLSocket;
                }
                throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(str));
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        throw new IllegalStateException("no cipher suites for cleartext connections");
    }
}
