package mp;

import java.security.cert.Certificate;
import java.util.AbstractMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* compiled from: InternalChannelz.java */
/* loaded from: classes2.dex */
public final class w {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f23602d = Logger.getLogger(w.class.getName());

    /* renamed from: e, reason: collision with root package name */
    public static final w f23603e = new w();

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentSkipListMap f23604a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f23605b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f23606c;

    /* compiled from: InternalChannelz.java */
    /* loaded from: classes2.dex */
    public static final class a {
        public a(SSLSession sSLSession) {
            sSLSession.getCipherSuite();
            Certificate[] localCertificates = sSLSession.getLocalCertificates();
            if (localCertificates != null) {
                Certificate certificate = localCertificates[0];
            }
            try {
                Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                if (peerCertificates != null) {
                    Certificate certificate2 = peerCertificates[0];
                }
            } catch (SSLPeerUnverifiedException e10) {
                w.f23602d.log(Level.FINE, String.format("Peer cert not available for peerHost=%s", sSLSession.getPeerHost()), (Throwable) e10);
            }
        }
    }

    public w() {
        new ConcurrentSkipListMap();
        this.f23604a = new ConcurrentSkipListMap();
        this.f23605b = new ConcurrentHashMap();
        this.f23606c = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public static void a(AbstractMap abstractMap, x xVar) {
    }

    public static void b(AbstractMap abstractMap, x xVar) {
    }
}
